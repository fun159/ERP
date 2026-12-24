package cn.weiyisoft.platform.maindata.service;

import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.domain.maindata.dao.CarrierMapper;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierDto;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierEditDto;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierQueryDto;
import cn.weiyisoft.platform.domain.maindata.service.CarrierService;
import cn.weiyisoft.platform.domain.sys.dto.UserSession;
import cn.weiyisoft.platform.maindata.CarrierTestDatabase;
import com.github.pagehelper.PageInfo;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.Assert.*;

public class CarrierServiceTest {

    @EnableTransactionManagement(proxyTargetClass = true)
    static class Transactions {
    }

    private CarrierTestDatabase database;
    private AnnotationConfigApplicationContext context;
    private CarrierService service;
    private final UserSession user = new UserSession();

    @Before
    public void setUp() throws Exception {
        database = new CarrierTestDatabase();
        context = new AnnotationConfigApplicationContext();
        context.register(Transactions.class, CarrierService.class, LocalValidatorFactoryBean.class);
        context.registerBean(CarrierMapper.class, () -> database.mapper);
        context.registerBean(DataSourceTransactionManager.class, () -> new DataSourceTransactionManager(database.db));
        context.refresh();
        service = context.getBean(CarrierService.class);
        user.setTenantId(1L);
        user.setUserName("editor");
        user.setDeptId(8L);
    }

    @After
    public void close() {
        if (context != null) {
            context.close();
        }
        if (database != null) {
            database.close();
        }
    }

    private CarrierEditDto form() {
        CarrierEditDto form = new CarrierEditDto();
        form.setName(" 华通物流 ");
        form.setContactPeople("陈明");
        form.setPhone("010-00000005");
        return form;
    }

    private void expectFailure(Runnable action) {
        try {
            action.run();
            fail("应拒绝本次操作");
        } catch (BusException expected) {
            assertFalse(expected.getMessage().isEmpty());
        }
    }

    @Test
    public void savesAndRenamesWithPinyinAndAuditFields() {
        CarrierEditDto form = form();
        assertEquals(1, service.save(form, user));
        CarrierQueryDto query = CarrierQueryDto.builder().searchTxt("htwl").build();
        CarrierDto saved = service.list(query, new PageParameter(), user).get(0);
        assertEquals("华通物流", saved.getName());
        assertEquals("huatongwuliu", saved.getFullPinyin());
        assertEquals("8", saved.getDeptId());
        assertEquals(user.getTenantId(), saved.getTenantId());
        assertEquals("editor", saved.getCreateUserName());
        assertNotNull(saved.getCreateTime());
        assertEquals(Integer.valueOf(1), saved.getStatus());

        form.setId(saved.getId());
        form.setName("远航物流");
        form.setStatus(0);
        user.setUserName("reviewer");
        assertEquals(1, service.update(form, user));
        CarrierDto edited = service.findById(saved.getId(), user);
        assertEquals("yhwl", edited.getFirstPinyin());
        assertEquals("yuanhangwuliu", edited.getFullPinyin());
        assertEquals(Integer.valueOf(0), edited.getStatus());
        assertEquals("editor", edited.getCreateUserName());
        assertEquals("reviewer", edited.getUpdateUserName());
        assertNotNull(edited.getUpdateTime());
    }

    @Test
    public void scopesPaginationToSessionEvenWhenQueryRequestsAnotherTenant() {
        CarrierQueryDto query = CarrierQueryDto.builder().tenantId(2L).build();
        PageInfo<CarrierDto> page = new PageInfo<>(service.list(query, new PageParameter(1, 1, "t.id ASC"), user));
        assertEquals(2, page.getTotal());
        assertEquals(Long.valueOf(1), page.getList().get(0).getId());
        assertEquals(Long.valueOf(2), query.getTenantId());
        assertEquals(Long.valueOf(2), service.list(query, new PageParameter(1, 1, "t.sortBy desc"), user).get(0).getId());
        assertEquals(Long.valueOf(1), service.list(query, new PageParameter(2, 1, "t.sortBy desc"), user).get(0).getId());
    }

    @Test
    public void switchingTenantsDoesNotReusePreviousResults() {
        CarrierQueryDto query = new CarrierQueryDto();
        PageParameter page = new PageParameter(1, 10, "t.id ASC");
        assertEquals(2, service.list(query, page, user).size());
        user.setTenantId(2L);
        assertEquals(1, service.list(query, page, user).size());
        assertEquals(Long.valueOf(3L), service.list(query, page, user).get(0).getId());
        expectFailure(() -> service.findById(1L, user));
        user.setTenantId(99L);
        assertTrue(service.list(query, page, user).isEmpty());
        expectFailure(() -> service.findById(3L, user));
        user.setTenantId(1L);
        assertEquals(2, service.list(query, page, user).size());
    }

    @Test
    public void rejectsInvalidFormsAndPagination() {
        CarrierEditDto form = form();
        expectFailure(() -> service.update(form, user));
        form.setId(1L);
        expectFailure(() -> service.save(form, user));
        form.setPhone("invalid");
        expectFailure(() -> service.update(form, user));
        expectFailure(() -> service.list(null, new PageParameter(0, 10, ""), user));
        expectFailure(() -> service.list(null, new PageParameter(1, 10, "unknown asc"), user));
        assertEquals(2, service.list(null, new PageParameter(), user).size());
    }

    @Test
    public void preventsCrossTenantAccessAndRejectsMissingSession() {
        CarrierEditDto form = form();
        form.setId(3L);
        expectFailure(() -> service.update(form, user));
        expectFailure(() -> service.findById(3L, user));
        expectFailure(() -> service.logicalDeleteById(3L, user));
        user.setTenantId(2L);
        assertEquals("顺达物流", service.findById(3L, user).getName());
        user.setTenantId(null);
        expectFailure(() -> service.save(form(), user));
        expectFailure(() -> service.list(null, new PageParameter(), null));
    }

    @Test
    public void rollsBackTheWholeBatchIfOneRowIsUnavailable() {
        expectFailure(() -> service.logicalDeleteByIds(Arrays.asList(1L, 2L, 3L), user));
        assertNotNull(service.findById(1L, user));
        assertNotNull(service.findById(2L, user));
        expectFailure(() -> service.logicalDeleteByIds(Arrays.asList(1L, 4L), user));
        assertNotNull(service.findById(1L, user));
    }

    @Test
    public void handlesSingleAndRepeatedIdsWithoutPhysicalDeletion() {
        expectFailure(() -> service.logicalDeleteByIds(Collections.emptyList(), user));
        expectFailure(() -> service.logicalDeleteByIds(Arrays.asList(1L, null), user));
        assertEquals(1, service.logicalDeleteById(1L, user));
        assertEquals(1, service.logicalDeleteByIds(Arrays.asList(2L, 2L), user));
        expectFailure(() -> service.findById(1L, user));
        assertTrue(service.list(null, new PageParameter(), user).isEmpty());
        assertEquals("editor", database.mapper.selectByPrimaryKey(2L).getUpdateUserName());
    }

    @Test
    public void preservesLongNamesWithoutOverflowingPinyinColumn() {
        CarrierEditDto form = form();
        String name = String.join("", Collections.nCopies(128, "运"));
        form.setName(name);
        assertEquals(1, service.save(form, user));
        CarrierDto row = service.list(CarrierQueryDto.builder().name(name).build(), new PageParameter(), user).get(0);
        assertEquals(name, row.getName());
        assertEquals(255, row.getFullPinyin().length());
        form.setName(name + "运");
        expectFailure(() -> service.save(form, user));
    }
}

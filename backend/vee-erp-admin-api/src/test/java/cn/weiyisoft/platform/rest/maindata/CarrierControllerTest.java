package cn.weiyisoft.platform.rest.maindata;

import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierDto;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierEditDto;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierQueryDto;
import cn.weiyisoft.platform.domain.maindata.service.CarrierService;
import cn.weiyisoft.platform.domain.sys.dto.UserSession;
import com.github.pagehelper.Page;
import org.apache.shiro.authz.UnauthorizedException;
import org.apache.shiro.spring.security.interceptor.AuthorizationAttributeSourceAdvisor;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.util.ThreadContext;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.springframework.aop.framework.ProxyFactory;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;

import static org.junit.Assert.fail;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class CarrierControllerTest {
    private static final String URL = "/adminapi/carrier/";
    private final UserSession user = new UserSession();
    private final CarrierService service = mock(CarrierService.class);
    private final Subject subject = mock(Subject.class);
    private CarrierController controller;
    private MockMvc mvc;

    @Before
    public void setUp() {
        user.setTenantId(1L);
        user.setUserName("operator");
        AdminSessionHolder.USER_SESSION.set(user);
        ThreadContext.bind(subject);
        doThrow(new UnauthorizedException()).when(subject).checkPermission(anyString());
        ProxyFactory proxy = new ProxyFactory(new CarrierController(service));
        proxy.addAdvisor(new AuthorizationAttributeSourceAdvisor());
        controller = (CarrierController) proxy.getProxy();
        mvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @After
    public void clearSession() {
        ThreadContext.unbindSubject();
        AdminSessionHolder.USER_SESSION.remove();
    }

    @Test
    public void listsAndReadsDetailsWithCurrentSession() throws Exception {
        when(subject.isPermitted("CARRIER_SELECT")).thenReturn(true);
        CarrierDto dto = new CarrierDto();
        dto.setId(7L);
        Page<CarrierDto> page = new Page<>(2, 10);
        page.setTotal(11);
        page.add(dto);
        when(service.list(any(), any(), same(user))).thenReturn(page);
        when(service.findById(7L, user)).thenReturn(dto);

        mvc.perform(get(URL + "carrierList").param("name", "顺达").param("page", "2")
                        .param("size", "10").param("tenantId", "9"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.data.total").value(11))
                .andExpect(jsonPath("$.data.list[0].id").value(7));
        verify(service).list(argThat(q -> "顺达".equals(q.getName()) && q.getTenantId() == null),
                argThat(p -> p.getPage() == 2 && p.getSize() == 10), same(user));
        mvc.perform(get(URL + "getInfo").param("id", "7"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.data.id").value(7));
    }

    @Test
    public void createsAndEditsUsingTheFormAndSession() throws Exception {
        when(subject.isPermitted("CARRIER_ADD")).thenReturn(true);
        String fields = "\"name\":\"顺达物流\",\"contactPeople\":\"张伟\",\"phone\":\"010-00000001\"";
        mvc.perform(post(URL + "add").contentType(MediaType.APPLICATION_JSON).content("{" + fields + "}"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.code").value(200));
        verify(service).save(argThat(form -> form.getId() == null && "顺达物流".equals(form.getName())), same(user));

        when(subject.isPermitted("CARRIER_EDIT")).thenReturn(true);
        mvc.perform(put(URL + "edit").contentType(MediaType.APPLICATION_JSON).content("{\"id\":7," + fields + "}"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.code").value(200));
        verify(service).update(argThat(form -> Long.valueOf(7).equals(form.getId())), same(user));
    }

    @Test
    public void deletesByQueryParameterOrJsonArray() throws Exception {
        when(subject.isPermitted("CARRIER_DELETE")).thenReturn(true);
        mvc.perform(delete(URL + "delete").param("id", "7")).andExpect(status().isOk());
        mvc.perform(post(URL + "batchDelete").contentType(MediaType.APPLICATION_JSON).content("[8,9]"))
                .andExpect(status().isOk());
        verify(service).logicalDeleteById(7L, user);
        verify(service).logicalDeleteByIds(Arrays.asList(8L, 9L), user);
    }

    @Test
    public void rejectsInvalidParametersBeforeWriting() throws Exception {
        when(subject.isPermitted("ADMIN")).thenReturn(true);
        mvc.perform(post(URL + "add").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest());
        mvc.perform(delete(URL + "delete")).andExpect(status().isBadRequest());
        verifyZeroInteractions(service);
    }

    @Test
    public void purchaseOrderPermissionAloneCannotReadCarriers() {
        when(subject.isPermitted("PURCHASEORDER_SELECT")).thenReturn(true);
        assertDenied(() -> controller.carrierList(new PageParameter(), new CarrierQueryDto()));
        assertDenied(() -> controller.getInfo(7L));
        verifyZeroInteractions(service);
    }

    @Test
    public void readOnlyUserCannotChangeCarriers() {
        when(subject.isPermitted("CARRIER_SELECT")).thenReturn(true);
        CarrierEditDto form = new CarrierEditDto();
        form.setName("实训物流");
        form.setContactPeople("测试员");
        form.setPhone("010-00000001");
        assertDenied(() -> controller.create(form));
        form.setId(7L);
        assertDenied(() -> controller.update(form));
        assertDenied(() -> controller.delete(7L));
        assertDenied(() -> controller.batchDelete(Arrays.asList(7L, 8L)));
        verifyZeroInteractions(service);
    }

    private void assertDenied(Runnable request) {
        try {
            request.run();
            fail("缺少承运商权限时应拒绝访问");
        } catch (UnauthorizedException expected) {
            // Shiro 在调用业务层前拦截请求。
        }
    }
}

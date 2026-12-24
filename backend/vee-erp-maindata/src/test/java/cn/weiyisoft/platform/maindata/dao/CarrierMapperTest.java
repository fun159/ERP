package cn.weiyisoft.platform.maindata.dao;

import cn.weiyisoft.platform.domain.maindata.dao.CarrierMapper;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierDto;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Carrier;
import cn.weiyisoft.platform.maindata.CarrierTestDatabase;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.*;

public class CarrierMapperTest {
    private CarrierTestDatabase database;
    private CarrierMapper mapper;

    @Before
    public void setUp() throws Exception {
        database = new CarrierTestDatabase();
        mapper = database.mapper;
    }

    @After
    public void close() {
        if (database != null) {
            database.close();
        }
    }

    @Test
    public void filtersAndMapsOnlyActiveRowsInCurrentTenant() {
        CarrierQueryDto query = CarrierQueryDto.builder().tenantId(1L)
                .name("顺达").contactPeople("张").phone("010-00000001").status(0).build();
        List<CarrierDto> result = mapper.list(query);
        assertEquals(1, result.size());
        assertEquals(Long.valueOf(1), result.get(0).getId());
        assertEquals("张伟", result.get(0).getContactPeople());
        assertTrue(mapper.list(query.toBuilder().status(1).build()).isEmpty());
        assertTrue(mapper.list(query.toBuilder().phone("010").build()).isEmpty());
        assertTrue(mapper.list(new CarrierQueryDto()).isEmpty());
    }

    @Test
    public void searchesNamesContactsPhoneAndPinyin() {
        for (String value : Arrays.asList("顺达", "张伟", "0001", "sdwl", " shunda ")) {
            List<CarrierDto> rows = mapper.list(CarrierQueryDto.builder().tenantId(1L).searchTxt(value).build());
            assertEquals(value, 1, rows.size());
            assertEquals(Long.valueOf(1), rows.get(0).getId());
        }
    }

    @Test
    public void pagesInStableOrderWithTenantSpecificTotal() {
        CarrierQueryDto query = CarrierQueryDto.builder().tenantId(1L).name("  ").build();
        PageHelper.startPage(2, 1);
        PageInfo<CarrierDto> page = new PageInfo<>(mapper.list(query));
        assertEquals(2, page.getTotal());
        assertEquals(1, page.getList().size());
        assertEquals(Long.valueOf(1), page.getList().get(0).getId());
    }

    @Test
    public void appliesPageHelperSortToKeywordSearch() {
        CarrierQueryDto query = CarrierQueryDto.builder().tenantId(1L).searchTxt("010").build();
        PageHelper.startPage(1, 1).setOrderBy("t.id asc");
        PageInfo<CarrierDto> page = new PageInfo<>(mapper.list(query));
        assertEquals(2, page.getTotal());
        assertEquals(Long.valueOf(1), page.getList().get(0).getId());
    }

    @Test
    public void insertsWithDatabaseDefaults() {
        Carrier carrier = new Carrier();
        carrier.setName("新承运商");
        carrier.setTenantId(2L);
        assertEquals(1, mapper.insertSelective(carrier));
        CarrierDto row = mapper.list(CarrierQueryDto.builder().tenantId(2L).name("新承运商").build()).get(0);
        assertEquals(Integer.valueOf(1), row.getStatus());
        assertEquals(Integer.valueOf(99), row.getSortBy());
    }

    @Test
    public void limitsDetailsAndEditsToTheOwner() {
        assertNull(mapper.findByIdForTenant(1L, 2L));
        assertNull(mapper.findByIdForTenant(4L, 1L));
        Carrier edit = mapper.findByIdForTenant(1L, 1L);
        edit.setContactPeople("李华");
        edit.setTenantId(2L);
        edit.setIsDeleted(1);
        assertEquals(0, mapper.updateForTenant(edit, 2L));
        assertEquals(1, mapper.updateForTenant(edit, 1L));
        assertEquals("李华", mapper.findByIdForTenant(1L, 1L).getContactPeople());
        edit.setId(4L);
        assertEquals(0, mapper.updateForTenant(edit, 1L));
    }

    @Test
    public void deletesOnlyTheRequestedRowAndKeepsTheAuditRecord() {
        List<Long> one = Collections.singletonList(1L);
        assertEquals(0, mapper.logicalDeleteByIdsForTenant(one, 2L, "other"));
        assertEquals(1, mapper.logicalDeleteByIdsForTenant(one, 1L, "editor"));
        assertNull(mapper.findByIdForTenant(1L, 1L));
        assertNotNull(mapper.findByIdForTenant(2L, 1L));
        Carrier deleted = mapper.selectByPrimaryKey(1L);
        assertEquals(Integer.valueOf(1), deleted.getIsDeleted());
        assertEquals("editor", deleted.getUpdateUserName());
        assertNotNull(deleted.getUpdateTime());
    }

    @Test
    public void ignoresEmptyDeletesAndPreservesOtherTenants() {
        assertEquals(0, mapper.logicalDeleteByIdsForTenant(null, 1L, "test"));
        assertEquals(0, mapper.logicalDeleteByIdsForTenant(Collections.emptyList(), 1L, "test"));
        List<Long> ids = Arrays.asList(1L, 2L, 3L, 4L);
        assertEquals(0, mapper.logicalDeleteByIdsForTenant(ids, null, "test"));
        assertEquals(2, mapper.logicalDeleteByIdsForTenant(ids, 1L, "test"));
        assertEquals(0, mapper.logicalDeleteByIdsForTenant(Collections.singletonList(1L), 1L, "test"));
        assertTrue(mapper.list(CarrierQueryDto.builder().tenantId(1L).build()).isEmpty());
        assertNotNull(mapper.findByIdForTenant(3L, 2L));
    }
}

package cn.weiyisoft.platform.maindata.dto;

import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierDto;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierEditDto;
import cn.weiyisoft.platform.domain.maindata.dto.carrier.CarrierQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Carrier;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.AfterClass;
import org.junit.Test;
import org.springframework.beans.MutablePropertyValues;
import org.springframework.validation.DataBinder;

import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;
import java.util.Collections;

import static org.junit.Assert.*;

public class CarrierDtoTest {

    private static final ValidatorFactory FACTORY = Validation.buildDefaultValidatorFactory();
    private final Validator validator = FACTORY.getValidator();

    @AfterClass
    public static void closeValidator() {
        FACTORY.close();
    }

    private CarrierEditDto form() {
        CarrierEditDto form = new CarrierEditDto();
        form.setName("顺达物流");
        form.setContactPeople("张伟");
        form.setPhone("010-00000001");
        form.setStatus(0);
        return form;
    }

    @Test
    public void convertsFormToEntityAndDetail() {
        CarrierEditDto form = form();
        assertTrue(validator.validate(form).isEmpty());
        Carrier carrier = form.convertTo();
        carrier.setId(7L);
        CarrierDto detail = CarrierDto.convertFrom(carrier);
        assertEquals(Long.valueOf(7), detail.getId());
        assertEquals(form.getName(), detail.getName());
        assertEquals(form.getContactPeople(), detail.getContactPeople());
        assertEquals(form.getPhone(), detail.getPhone());
        assertEquals(Integer.valueOf(0), detail.getStatus());
    }

    @Test
    public void respectsColumnLengths() {
        CarrierEditDto form = form();
        form.setName(String.join("", Collections.nCopies(128, "运")));
        form.setPhone(String.join("", Collections.nCopies(50, "1")));
        assertTrue(validator.validate(form).isEmpty());
        form.setName(form.getName() + "运");
        form.setPhone(form.getPhone() + "1");
        assertFalse(validator.validateProperty(form, "name").isEmpty());
        assertFalse(validator.validateProperty(form, "phone").isEmpty());
    }

    @Test
    public void rejectsMissingFieldsAndInvalidInput() {
        CarrierEditDto form = form();
        form.setName("  ");
        form.setContactPeople(null);
        form.setPhone("abc");
        form.setEmail("invalid");
        form.setStatus(2);
        for (String property : new String[]{"name", "contactPeople", "phone", "email", "status"}) {
            assertFalse(property, validator.validateProperty(form, property).isEmpty());
        }
    }

    @Test
    public void ignoresServerManagedFieldsInForm() throws Exception {
        ObjectMapper mapper = new ObjectMapper()
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        String json = "{\"name\":\"顺达物流\",\"tenantId\":2,\"isDeleted\":1,\"deptId\":\"9\",\"firstPinyin\":\"x\"}";
        Carrier carrier = mapper.readValue(json, CarrierEditDto.class).convertTo();
        assertEquals("顺达物流", carrier.getName());
        assertNull(carrier.getTenantId());
        assertNull(carrier.getIsDeleted());
        assertNull(carrier.getDeptId());
        assertNull(carrier.getFirstPinyin());
    }

    @Test
    public void bindsSearchButTakesTenantOnlyFromServer() {
        CarrierQueryDto query = new CarrierQueryDto();
        MutablePropertyValues params = new MutablePropertyValues();
        params.add("searchTxt", "顺达");
        params.add("tenantId", "2");
        new DataBinder(query).bind(params);
        assertNull(query.getTenantId());
        CarrierQueryDto scoped = query.toBuilder().tenantId(1L).build();
        assertEquals("顺达", scoped.getSearchTxt());
        assertEquals(Long.valueOf(1), scoped.getTenantId());
    }
}

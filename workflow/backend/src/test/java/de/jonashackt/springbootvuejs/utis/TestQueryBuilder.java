package de.jonashackt.springbootvuejs.utis;

import de.jonashackt.springbootvuejs.utils.FormDataQueryBuilder;
import org.junit.Assert;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

public class TestQueryBuilder {

    @Test
    public void testEQ() {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("k", "eq:q");
        String expect = " and form_data->>'k' = 'q'";
        Assert.assertEquals(expect, FormDataQueryBuilder.buildSQL(queryParams));
    }

    @Test
    public void testLike() {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("k", "like:q");
        String expect = " and form_data->>'k' like '%q%'";
        Assert.assertEquals(expect, FormDataQueryBuilder.buildSQL(queryParams));
    }

    @Test
    public void testNotEQ() {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("k", "neq:q");
        String expect = " and form_data->>'k' != 'q'";
        Assert.assertEquals(expect, FormDataQueryBuilder.buildSQL(queryParams));
    }

    @Test
    public void testGT() {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("k", "gt:q");
        String expect = " and (form_data->>'k')::int > q";
        Assert.assertEquals(expect, FormDataQueryBuilder.buildSQL(queryParams));
    }

    @Test
    public void testGTE() {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("k", "gte:q");
        String expect = " and (form_data->>'k')::int >= q";
        Assert.assertEquals(expect, FormDataQueryBuilder.buildSQL(queryParams));
    }

    @Test
    public void testLT() {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("k", "lt:q");
        String expect = " and (form_data->>'k')::int < q";
        Assert.assertEquals(expect, FormDataQueryBuilder.buildSQL(queryParams));
    }

    @Test
    public void testLTE() {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("k", "lte:q");
        String expect = " and (form_data->>'k')::int <= q";
        Assert.assertEquals(expect, FormDataQueryBuilder.buildSQL(queryParams));
    }

    @Test
    public void testIN() {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("k", "in:[1,2,3]");
        String expect = " and (form_data->>'k')::jsonb @> '[1,2,3]'";
        Assert.assertEquals(expect, FormDataQueryBuilder.buildSQL(queryParams));
    }

    @Test
    public void testBTN() {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("k", "btn:q");
        String expect = " and (form_data->>'k')::int >= q and (form_data->>'k')::int <= q";
        Assert.assertEquals(expect, FormDataQueryBuilder.buildSQL(queryParams));
    }
}

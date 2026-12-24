package de.jonashackt.springbootvuejs.utis;

import de.jonashackt.springbootvuejs.utils.ShaUtil;
import org.junit.Assert;
import org.junit.Test;

import java.security.DigestException;
import java.util.HashMap;
import java.util.Map;

public class TestUtils {

    @Test
    public void testSha() throws DigestException {
        String query = "app=wf&callSource=pc&callTimestamp=1582620442000&searchText=管&tenantId=22zXlLy9wMrggV3eebFdSnS7EwjwqsF3d";
        String expect = "2b9786cddb42da5fa46aab3535f085411f9ead30";
        Assert.assertEquals(expect, ShaUtil.SHA1Algo(query));
    }

    @Test
    public void testSha2() throws DigestException {
        String query = "app=wf&callSource=pc&callTimestamp=15863295748072zXlLy9wMrggV3eebFdSnS7EwjwqsF3d";
        System.out.println(ShaUtil.SHA1Algo(query));
    }

    @Test
    public void testQuery() throws DigestException {
        Map<String, String> query = new HashMap<>();
        query.put("searchText", "管");
        query.put("tenantId", 2 + "");
        query.put("app", "wf");
        query.put("callSource", "pc");
        query.put("callTimestamp", "1582620442000");
        String expect = "2b9786cddb42da5fa46aab3535f085411f9ead30";
        Assert.assertEquals(expect, ShaUtil.SHA1(query, "2zXlLy9wMrggV3eebFdSnS7EwjwqsF3d"));
    }
}

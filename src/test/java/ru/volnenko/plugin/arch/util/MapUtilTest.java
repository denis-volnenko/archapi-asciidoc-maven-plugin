package ru.volnenko.plugin.arch.util;

import org.junit.Assert;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

/**
 * Tests for {@link MapUtil}.
 */
public final class MapUtilTest {

    @Test
    public void testApplyFieldWithEscapedXml() {
        StringBuilder sb = new StringBuilder();
        MapUtil.apply(sb, "attr", "<value>" );
        Assert.assertEquals("attr=\"&lt;value&gt;\" ", sb.toString());
    }

    @Test
    public void testApplyFieldWithNullValue() {
        StringBuilder sb = new StringBuilder();
        MapUtil.apply(sb, "attr", null);
        Assert.assertEquals("", sb.toString());
    }

    @Test
    public void testApplyMapWithEntries() {
        Map<String, String> map = new HashMap<>();
        map.put("k1", "v1");
        map.put("k2", "v2");
        StringBuilder sb = new StringBuilder();
        MapUtil.apply(sb, map);
        // Order is unspecified because HashMap, but both entries should be present
        String result = sb.toString();
        Assert.assertTrue(result.contains(" k1=\"v1\"") );
        Assert.assertTrue(result.contains(" k2=\"v2\"") );
    }

    @Test
    public void testApplyMapIgnoresNullOrEmptyKeysValues() {
        Map<String, String> map = new HashMap<>();
        map.put(null, "value");
        map.put("k1", "");
        map.put("k2", "v2");
        StringBuilder sb = new StringBuilder();
        MapUtil.apply(sb, map);
        Assert.assertEquals(" k2=\"v2\"",(sb.toString()));
    }

    @Test
    public void testApplyEmptyMap() {
        Map<String, String> map = new HashMap<>();
        StringBuilder sb = new StringBuilder();
        MapUtil.apply(sb, map);
        Assert.assertEquals("", sb.toString());
    }
}

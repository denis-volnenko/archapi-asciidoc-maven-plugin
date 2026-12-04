package ru.volnenko.plugin.arch.util;

// import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Assert;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

/**
 * Tests for {@link MapperUtil}.
 */
public final class MapperUtilTest {

    /**
     * A minimal POJO with no properties. Serializing this should not fail because
     * {@link MapperUtil} configures {@code FAIL_ON_EMPTY_BEANS} to {@code false}.
     */
    private static final class Empty {
        // no fields
    }

    @Test
    public final void testJsonMapperSingleton() {
        Assert.assertSame(MapperUtil.json(), MapperUtil.json());
        Assert.assertTrue(MapperUtil.json() instanceof ObjectMapper);
    }

    @Test
    public final void testYamlMapperSingleton() {
        Assert.assertSame(MapperUtil.yaml(), MapperUtil.yaml());
        Assert.assertTrue(MapperUtil.yaml() instanceof ObjectMapper);
    }

    @Test
    public final void testJsonSerializationOfEmptyPojo() throws Exception {
        Empty empty = new Empty();
        String json = MapperUtil.json().writeValueAsString(empty);
        Assert.assertEquals("{}", json);
    }

    @Test
    public final void testYamlSerializationOfEmptyPojo() throws Exception {
        Empty empty = new Empty();
        String yaml = MapperUtil.yaml().writeValueAsString(empty);
        // YAMLMapper serializes an empty bean as "{}" as well.
        Assert.assertTrue(yaml.trim().contains("{}"));
    }

    @Test
    public final void testJsonAndYamlRoundTrip() throws Exception {
        Map<String, Object> map = new HashMap<>();
        map.put("a", 1);
        map.put("b", "two");

        // JSON round trip
        String json = MapperUtil.json().writeValueAsString(map);
        Map<String, Object> mapFromJson = MapperUtil.json().readValue(json, Map.class);
        Assert.assertEquals(map, mapFromJson);

        // YAML round trip
        String yaml = MapperUtil.yaml().writeValueAsString(map);
        Map<String, Object> mapFromYaml = MapperUtil.yaml().readValue(yaml, Map.class);
        Assert.assertEquals(map, mapFromYaml);
    }
}

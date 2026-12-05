package ru.volnenko.plugin.arch.model.impl;

import org.junit.Assert;
import org.junit.Test;
import ru.volnenko.plugin.arch.model.maven.bean.MavenDependencyDto;
import ru.volnenko.plugin.arch.model.maven.bean.MavenProjectDto;

public final class MavenProjectDtoTest {

    @Test
    public void testDefaultConstructor() {
        MavenProjectDto dto = new MavenProjectDto();
        Assert.assertEquals("", dto.getGroupId());
        Assert.assertEquals("", dto.getArtifactId());
        Assert.assertEquals("", dto.getVersion());
        Assert.assertEquals("", dto.getPackaging());
        Assert.assertEquals("", dto.getUrl());
        Assert.assertEquals("", dto.getName());
        Assert.assertEquals("", dto.getDescription());
        Assert.assertNotNull(dto.getProperties());
        Assert.assertNotNull(dto.getDependencies());
    }

    @Test
    public void testSettersAndGetters() {
        MavenProjectDto dto = new MavenProjectDto();
        dto.setGroupId("org.example");
        dto.setArtifactId("demo");
        dto.setVersion("1.0.0");
        dto.setPackaging("jar");
        dto.setUrl("http://example.com");
        dto.setName("Demo");
        dto.setDescription("Demo description");
        dto.getProperties().put("archapi.title", "Demo Project");
        MavenDependencyDto dep = new MavenDependencyDto();
        dep.setGroupId("com.google");
        dep.setArtifactId("guava");
        dep.setVersion("30.1.1");
        dep.setScope("compile");
        dto.getDependencies().add(dep);

        Assert.assertEquals("org.example", dto.getGroupId());
        Assert.assertEquals("demo", dto.getArtifactId());
        Assert.assertEquals("1.0.0", dto.getVersion());
        Assert.assertEquals("jar", dto.getPackaging());
        Assert.assertEquals("http://example.com", dto.getUrl());
        Assert.assertEquals("Demo", dto.getName());
        Assert.assertEquals("Demo description", dto.getDescription());
        Assert.assertEquals("Demo Project", dto.getProperties().get("archapi.title"));
        Assert.assertEquals(1, dto.getDependencies().size());
        MavenDependencyDto stored = dto.getDependencies().get(0);
        Assert.assertEquals("com.google", stored.getGroupId());
        Assert.assertEquals("guava", stored.getArtifactId());
        Assert.assertEquals("30.1.1", stored.getVersion());
        Assert.assertEquals("compile", stored.getScope());
    }

    @Test
    public void testEqualsAndHashCode() {
        MavenProjectDto a = new MavenProjectDto();
        a.setGroupId("g");
        a.setArtifactId("a");
        a.setVersion("1.0");
        a.setPackaging("jar");

        MavenProjectDto b = new MavenProjectDto();
        b.setGroupId("g");
        b.setArtifactId("a");
        b.setVersion("1.0");
        b.setPackaging("jar");

        MavenProjectDto c = new MavenProjectDto();
        c.setGroupId("x");
        c.setArtifactId("a");
        c.setVersion("1.0");
        c.setPackaging("jar");

        Assert.assertEquals(a, b);
        Assert.assertEquals(a.hashCode(), b.hashCode());
        Assert.assertNotEquals(a, c);
    }

    @Test
    public void testCompareToAndToString() {
        MavenProjectDto first = new MavenProjectDto();
        first.setName("A");
        first.setGroupId("g");
        first.setArtifactId("a");
        first.setPackaging("jar");

        MavenProjectDto second = new MavenProjectDto();
        second.setName("B");
        second.setGroupId("g");
        second.setArtifactId("a");
        second.setPackaging("jar");

        Assert.assertTrue(first.compareTo(second) < 0);
        Assert.assertEquals("g:a:jar", first.toString());
    }

    @Test
    public void testPropertyConvenienceMethods() {
        MavenProjectDto dto = new MavenProjectDto();
        dto.getProperties().put("archapi.subtitle", "Sub");
        dto.getProperties().put("archapi.title", "Title");
        dto.getProperties().put("archapi.archapi", "api");
        dto.getProperties().put("archapi.type", "type");
        dto.getProperties().put("archapi.subtype", "subtype");
        dto.getProperties().put("archapi.port", "8080");
        dto.getProperties().put("archapi.protocol", "http");
        dto.getProperties().put("archapi.comment", "cmt");
        dto.getProperties().put("archapi.component.view.enabled", "true");
        dto.getProperties().put("archapi.context.view.enabled", "true");
        dto.getProperties().put("archapi.logical.view.enabled", "true");
        dto.getProperties().put("archapi.physical.view.enabled", "true");

        Assert.assertEquals("Sub", dto.subtitle());
        Assert.assertEquals("Title", dto.title());
        Assert.assertEquals("api", dto.archapi());
        Assert.assertEquals("type", dto.type());
        Assert.assertEquals("subtype", dto.subtype());
        Assert.assertEquals("8080", dto.port());
        Assert.assertEquals("http", dto.protocol());
        Assert.assertEquals("cmt", dto.comment());
        Assert.assertTrue(dto.componentViewEnabled());
        Assert.assertTrue(dto.contextViewEnabled());
        Assert.assertTrue(dto.logicalViewEnabled());
        Assert.assertTrue(dto.physicalViewEnabled());
    }
}

package ru.volnenko.plugin.arch.util;

import org.junit.Assert;
import org.junit.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/**
 * Unit tests for {@link StringUtil}.
 */
public final class StringUtilTest {

    @Test
    public void testExists() {
        Assert.assertFalse(StringUtil.exists(null));
        Assert.assertFalse(StringUtil.exists(""));
        Assert.assertTrue(StringUtil.exists("non-empty"));
    }

    @Test
    public void testFormatInteger() {
        Assert.assertEquals("", StringUtil.format((Integer) null));
        Assert.assertEquals("01", StringUtil.format(1));
        Assert.assertEquals("12", StringUtil.format(12));
    }

    @Test
    public void testFormatBooleanPrimitive() {
        Assert.assertEquals(StringUtil.EMPTY, StringUtil.format(false));
        Assert.assertEquals("✓", StringUtil.format(true));
    }

    @Test
    public void testFormatBooleanObject() {
        Assert.assertEquals(StringUtil.EMPTY, StringUtil.format((Boolean) null));
        Assert.assertEquals(StringUtil.EMPTY, StringUtil.format(false));
        Assert.assertEquals("✓", StringUtil.format(true));
    }

    @Test
    public void testFormatString() {
        Assert.assertEquals("", StringUtil.format((String) null));
        Assert.assertEquals("text", StringUtil.format("text"));
    }

    @Test
    public void testFormatInputStream() {
        String content = "line1\nline2";
        InputStream is = new ByteArrayInputStream(content.getBytes(StandardCharsets.UTF_8));
        String expected = "line1" + System.lineSeparator() + "line2";
        Assert.assertEquals(expected, StringUtil.format(is));
    }

    @Test
    public void testPrepare() {
        // null and empty
        Assert.assertEquals("", StringUtil.prepare(null));
        Assert.assertEquals("", StringUtil.prepare(""));

        // remove newlines, quotes, tabs, double spaces
        String input = "Service \n Test"; // contains space, newline sequence and actual newline
        String expected = "Service Test"; // newline removed, single space
        Assert.assertEquals(expected, StringUtil.prepare(input));

        String withQuotes = "He said \"hello\"";
        Assert.assertEquals("He said hello", StringUtil.prepare(withQuotes));

        String withTab = "Tab\tSeparated";
        Assert.assertEquals("TabSeparated", StringUtil.prepare(withTab));

        String doubleSpace = "a  b"; // double space
        Assert.assertEquals("a b", StringUtil.prepare(doubleSpace));
    }
}

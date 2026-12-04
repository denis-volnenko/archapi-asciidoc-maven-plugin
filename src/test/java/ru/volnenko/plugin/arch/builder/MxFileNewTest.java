package ru.volnenko.plugin.arch.builder;

import org.junit.Assert;
import org.junit.Test;

import ru.volnenko.plugin.arch.mx.MxCell;
import ru.volnenko.plugin.arch.mx.MxFile;
import ru.volnenko.plugin.arch.mx.MxGraphModel;
import ru.volnenko.plugin.arch.mx.Root;

import java.util.List;

/**
 * Tests for {@link MxFileNew}.
 */
public final class MxFileNewTest {

    @Test
    public void testBuild() {
        // Build the mxfile
        MxFile mxFile = MxFileNew.build();
        Assert.assertNotNull(mxFile);

        // Basic attributes of mxfile
        Assert.assertEquals("drawio-plugin", mxFile.getHost());
        Assert.assertEquals("2026-09-24T06:54:14.262Z", mxFile.getModified());
        Assert.assertEquals("Mozilla", mxFile.getAgent());
        Assert.assertEquals("BRWCp266IsyFUOcJYXh5", mxFile.getEtag());
        Assert.assertEquals("22.1.22", mxFile.getVersion());
        Assert.assertEquals("embed", mxFile.getType());

        // Diagram list
        Assert.assertNotNull(mxFile.getDiagram());
        Assert.assertEquals(1, mxFile.getDiagram().size());
        ru.volnenko.plugin.arch.mx.Diagram diagram = mxFile.getDiagram().get(0);
        Assert.assertEquals("view", diagram.getId());
        Assert.assertEquals("view", diagram.getName());

        // Graph model
        MxGraphModel graphModel = diagram.getMxGraphModel();
        Assert.assertNotNull(graphModel);
        Assert.assertEquals("433", graphModel.getDx());
        Assert.assertEquals("565", graphModel.getDy());
        Assert.assertEquals("1", graphModel.getGrid());
        Assert.assertEquals("10", graphModel.getGridSize());
        Assert.assertEquals("1", graphModel.getGuides());
        Assert.assertEquals("1", graphModel.getTooltips());
        Assert.assertEquals("1", graphModel.getConnect());
        Assert.assertEquals("1", graphModel.getArrows());
        Assert.assertEquals("1", graphModel.getFold());
        Assert.assertEquals("1", graphModel.getPage());
        Assert.assertEquals("1", graphModel.getPageScale());
        Assert.assertEquals("827", graphModel.getPageWidth());
        Assert.assertEquals("1169", graphModel.getPageHeight());
        Assert.assertEquals("0", graphModel.getMath());
        Assert.assertEquals("0", graphModel.getShadow());

        // Root and cells
        Root root = graphModel.getRoot();
        Assert.assertNotNull(root);
        List<MxCell> cells = root.getMxCells();
        Assert.assertNotNull(cells);
        Assert.assertEquals(2, cells.size());

        MxCell cell0 = cells.get(0);
        MxCell cell1 = cells.get(1);
        Assert.assertEquals("0", cell0.getId());
        Assert.assertEquals("1", cell1.getId());
        Assert.assertEquals("0", cell1.getParent());
    }
}

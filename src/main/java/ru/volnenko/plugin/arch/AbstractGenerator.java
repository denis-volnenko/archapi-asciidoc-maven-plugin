package ru.volnenko.plugin.arch;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.SneakyThrows;
import org.apache.maven.model.Model;
import org.apache.maven.model.io.xpp3.MavenXpp3Reader;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;
import org.apache.maven.settings.Settings;
import ru.volnenko.plugin.arch.builder.MavenProjectBuilder;
import ru.volnenko.plugin.arch.generator.*;
import ru.volnenko.plugin.arch.model.base.bean.Root;
import ru.volnenko.plugin.arch.util.MapperUtil;

import java.io.File;
import java.io.FileReader;

public abstract class AbstractGenerator  extends AbstractMojo {

    @Getter
    @Setter
    @Parameter(property = "serviceName")
    protected String serviceName = "Сервис";

    @Getter
    @Setter
    @Parameter(property = "headerFirstEnabled")
    protected boolean headerFirstEnabled = true;

    @Getter
    @Setter
    @Parameter(property = "headerComponentEnabled")
    protected boolean headerComponentEnabled = true;

    @Getter
    @Setter
    @Parameter(property = "headerSecondEnabled")
    protected boolean headerSecondEnabled = true;

    @Getter
    @Setter
    @Parameter(property = "tableOfContentsEnabled")
    protected boolean tableOfContentsEnabled = true;

    @Getter
    @Setter
    @Parameter(property = "archdocEnabled")
    protected boolean archdocEnabled = true;

    @Getter
    @Setter
    @Parameter(property = "agentsMdEnabled")
    protected boolean agentsMdEnabled = true;

    @Getter
    @Setter
    @Parameter(property = "contextViewEnabled")
    protected boolean contextViewEnabled = true;

    @NonNull
    protected final String archdocFilename = "src/main/asciidoc/archdoc.adoc";

    @NonNull
    protected final String contextViewDiagramFilename = "src/main/asciidoc/images/context-view.puml";

    @NonNull
    protected final String logicalViewDiagramFilename = "src/main/asciidoc/images/logical-view.puml";

    @NonNull
    protected final String physicalViewDiagramFilename = "src/main/asciidoc/images/physical-view.drawio.xml";

    @NonNull
    protected final String logicalViewCompileFilename = "src/main/asciidoc/images/logical-view.svg";

    @NonNull
    protected final String contextViewCompileFilename = "src/main/asciidoc/images/context-view.svg";

    @NonNull
    protected final String logicalViewIncludeFilename = "src/main/asciidoc/images/logical-view-include.puml";

    @NonNull
    protected final String contextViewIncludeFilename = "src/main/asciidoc/images/context-view-include.puml";

    @NonNull
    protected final String vocabularyDocumentFilename = "src/main/asciidoc/include/vocabulary.adoc";

    @NonNull
    protected final String componentsDocumentFilename = "src/main/asciidoc/include/components.adoc";

    @NonNull
    protected final String libraryDiagramFilename = "src/main/asciidoc/images/base-library.puml";

    @NonNull
    protected final String agentsDocumentFilename = "AGENTS.md";

    @Getter
    @Setter
    @Parameter(property = "contextViewDiagramEnabled")
    protected boolean contextViewDiagramEnabled = true;

    @Getter
    @Setter
    @Parameter(property = "logicalViewDiagramEnabled")
    protected boolean logicalViewDiagramEnabled = true;

    @Getter
    @Setter
    @Parameter(property = "physicalViewDiagramEnabled")
    protected boolean physicalViewDiagramEnabled = true;

    @Getter
    @Setter
    @Parameter(property = "logicViewEnabled")
    protected boolean logicViewEnabled = true;

    @Getter
    @Setter
    @Parameter(property = "vocabularyEnabled")
    protected boolean vocabularyEnabled = true;

    @Getter
    @Setter
    @Parameter(property = "componentsEnabled")
    protected boolean componentsEnabled = true;

    @Parameter(defaultValue = "${project}", required = true)
    protected MavenProject project;

    @Parameter(defaultValue = "${settings}", required = true)
    protected Settings settings;

    @NonNull
    @SneakyThrows
    private Model model() {
        final File pomFile = project.getFile(); // Path to target pom.xml
        final MavenXpp3Reader reader = new MavenXpp3Reader();
        final Model model = reader.read(new FileReader(pomFile));
        return model;
    }

    private void generatorVocabulary(@NonNull final Root root) {
        GeneratorVocabulary.create()
                .root(root)
                .enabled(vocabularyEnabled)
                .filename(vocabularyDocumentFilename)
                .execute();
    }

    private void generatorComponent(@NonNull final Root root) {
        GeneratorComponent.create()
                .root(root)
                .enabled(componentsEnabled)
                .headerComponentEnabled(headerComponentEnabled)
                .filename(componentsDocumentFilename)
                .execute();
    }

    private void generatorArchdoc(@NonNull final Root root) {
        GeneratorArchdoc.create()
                .root(root)
                .contextViewEnabled(contextViewEnabled)
                .logicalViewEnabled(logicViewEnabled)
                .componentsEnabled(contextViewEnabled)
                .vocabularyEnabled(vocabularyEnabled)
                .enabled(archdocEnabled)
                .filename(archdocFilename)
                .execute();
    }

    private void generatorLibraryDiagram(@NonNull final Root root) {
        GeneratorLibraryDiagram.create()
                .root(root)
                .enabled(contextViewDiagramEnabled || logicalViewDiagramEnabled)
                .filename(libraryDiagramFilename)
                .execute();
    }

    private void generatorContextViewInclude(@NonNull final Root root) {
        GeneratorContextViewInclude.create()
                .root(root)
                .enabled(contextViewDiagramEnabled)
                .filename(contextViewIncludeFilename)
                .execute();
    }

    private void generatorContextViewDiagram(@NonNull final Root root) {
        GeneratorContextViewDiagram.create()
                .root(root)
                .enabled(contextViewDiagramEnabled)
                .filename(contextViewDiagramFilename)
                .execute();
    }

    private void generatorContextViewCompile(@NonNull final Root root) {
        GeneratorContextViewCompile.create()
                .enabled(logicalViewDiagramEnabled)
                .source(contextViewDiagramFilename)
                .target(contextViewCompileFilename)
                .execute();
    }

    private void generatorLogicalViewInclude(@NonNull final Root root) {
        GeneratorLogicalViewInclude.create()
                .root(root)
                .enabled(logicalViewDiagramEnabled)
                .filename(logicalViewIncludeFilename)
                .execute();
    }

    private void generatorLogicalViewDiagram(@NonNull final Root root) {
        GeneratorLogicalViewDiagram.create()
                .root(root)
                .enabled(logicalViewDiagramEnabled)
                .filename(logicalViewDiagramFilename)
                .execute();
    }

    private void generatorLogicalViewCompile(@NonNull final Root root) {
        GeneratorLogicalViewCompile.create()
                .enabled(logicalViewDiagramEnabled)
                .source(logicalViewDiagramFilename)
                .target(logicalViewCompileFilename)
                .execute();
    }

    private void generatorPhysicalDiagram(@NonNull final Root root) {
        GeneratorPhysicalDiagram.create()
                .root(root)
                .enabled(physicalViewDiagramEnabled)
                .filename(physicalViewDiagramFilename)
                .execute();
    }

    private void generatorAgentsMd(@NonNull final Root root) {
        final String pathName = project.getFile().getParent();
        System.out.println(pathName + "/" + agentsDocumentFilename);
        GeneratorAgentsMd.create()
                .root(root)
                .enabled(agentsMdEnabled)
                .filename(pathName + "/" + agentsDocumentFilename)
                .execute();
    }

    @SneakyThrows
    public void generate() {
        if ("pom".equals(project.getPackaging())) return;
        @NonNull final Model model = model();
        @NonNull final MavenProjectBuilder mavenProjectBuilder = new MavenProjectBuilder(settings);
        @NonNull final String yaml = mavenProjectBuilder.yaml(model());
        @NonNull final Root root = MapperUtil.yaml().readValue(yaml, Root.class);

        boolean hasDependencies = model.getDependencies() != null && !model.getDependencies().isEmpty();
        generatorAgentsMd(root);

        if (!"ArchApi".equals(model.getPackaging())) return;
        generatorArchdoc(root);

        if (!hasDependencies) return;
        generatorVocabulary(root);
        generatorComponent(root);
        generatorLibraryDiagram(root);
        generatorContextViewInclude(root);
        generatorContextViewDiagram(root);
        generatorContextViewCompile(root);
        generatorLogicalViewInclude(root);
        generatorLogicalViewDiagram(root);
        generatorLogicalViewCompile(root);
        generatorPhysicalDiagram(root);
    }

}

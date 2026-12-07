package ru.volnenko.plugin.arch.generator;

import lombok.NonNull;
import ru.volnenko.plugin.arch.model.bean.ArchApi;
import ru.volnenko.plugin.arch.model.bean.Root;
import ru.volnenko.plugin.arch.model.maven.bean.MavenProjectDto;
import ru.volnenko.plugin.arch.util.StringUtil;
import static ru.volnenko.plugin.arch.util.StringUtil.prepare;

/**
 * Generates the AGENTS.md file based on the {@link Root} model.
 * The generated file contains the project coordinates:
 * groupId, artifactId, version, name, description and url.
 */
public final class GeneratorAgentsMd extends AbstractGenerator {

    @NonNull
    public static GeneratorAgentsMd create() {
        return new GeneratorAgentsMd();
    }

    @Override
    public boolean rewrite() {
        return true;
    }

    @NonNull
    @Override
    public String generate() {
        @NonNull final Root root = root();
        final MavenProjectDto first = root.components().first();
        if (first == null) return "";
        @NonNull final StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("# ").append(StringUtil.format(first.name())).append("\n").append("\n");

        stringBuilder
                .append("## Project info").append("\n").append("\n")
                .append("- **name**: ").append(StringUtil.format(prepare(first.name()))).append("\n")
                .append("- **description**: ").append(StringUtil.format(prepare(first.description()))).append("\n")
                .append("- **url**: ").append(StringUtil.format(first.url())).append("\n").append("\n");

        stringBuilder
                .append("## Project coordinates").append("\n").append("\n")
                .append("- **groupId**: `").append(first.groupId()).append("`\n")
                .append("- **artifactId**: `").append(first.artifactId()).append("`\n")
                .append("- **version**: `").append(first.version()).append("`\n")
                .append("- **packaging**: `").append(first.packaging()).append("`\n").append("\n");

        stringBuilder
                .append("## Technology stack").append("\n").append("\n")
                .append("- **Java 8**").append("\n")
                .append("- **Maven 3**").append("\n")
                .append("- **ArchApi**").append("\n")
                .append("- **AsciiDoc**").append("\n")
                .append("- **MarkDown**").append("\n")
                .append("- **PlantUML**").append("\n").append("\n");
        stringBuilder
                .append("## Maven dependency").append("\n").append("\n")
                .append("````").append("\n")
                .append("<dependency>").append("\n")
                .append("    <groupId>").append(first.groupId()).append("</groupId>").append("\n")
                .append("    <artifactId>").append(first.artifactId()).append("</artifactId>").append("\n")
                .append("    <version>").append(first.version()).append("</version>").append("\n")
                .append("    <type>").append(first.packaging()).append("</type>").append("\n")
                .append("    <scope>compile</scope>").append("\n")
                .append("</dependency>").append("\n")
                .append("````").append("\n").append("\n")

                .append("## Maven commands").append("\n").append("\n")

                .append("### build maven project").append("\n").append("\n")
                .append("````").append("\n")
                .append("mvn clean install").append("\n")
                .append("````").append("\n").append("\n")

                .append("### reformat maven project").append("\n").append("\n")
                .append("````").append("\n")
                .append("mvn archapi-asciidoc:reformat -f pom.xml").append("\n")
                .append("````").append("\n").append("\n")

                .append("### refresh generated archdoc").append("\n").append("\n")
                .append("````").append("\n")
                .append("mvn archapi-asciidoc:generate -f pom.xml").append("\n")
                .append("````").append("\n")
        ;
        return stringBuilder.toString();
    }

    @NonNull
    @Override
    public GeneratorAgentsMd root(@NonNull final Root root) {
        super.root(root);
        return this;
    }

    @NonNull
    @Override
    public GeneratorAgentsMd enabled(final boolean enabled) {
        super.enabled(enabled);
        return this;
    }

    @NonNull
    @Override
    public GeneratorAgentsMd filename(@NonNull final String filename) {
        super.filename(filename);
        return this;
    }

}
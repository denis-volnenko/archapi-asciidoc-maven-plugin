package ru.volnenko.plugin.arch.generator;

import lombok.NonNull;
import ru.volnenko.plugin.arch.model.base.bean.*;
import ru.volnenko.plugin.arch.model.base.bean.System;
import ru.volnenko.plugin.arch.model.maven.ICoordinate;
import ru.volnenko.plugin.arch.model.maven.bean.MavenCoordinateDto;
import ru.volnenko.plugin.arch.model.maven.bean.MavenExclusion;
import ru.volnenko.plugin.arch.model.maven.bean.MavenProjectDto;

import java.util.*;

public final class GeneratorContextViewInclude extends AbstractGenerator {

    @NonNull
    public static GeneratorContextViewInclude create() {
        return new GeneratorContextViewInclude();
    }

    @NonNull
    @Override
    public String generate() {
        @NonNull final StringBuilder stringBuilder = new StringBuilder();
        @NonNull final Map<ICoordinate, MavenProjectDto> variables = new LinkedHashMap<>();
        @NonNull final Map<ICoordinate, Set<ICoordinate>> dependencies = new LinkedHashMap<>();
        @NonNull final Set<MavenExclusion> exclusions = new LinkedHashSet<>();

        for (@NonNull final User item : root().users()) {
            renderUser(stringBuilder, item, variables, item.contextViewEnabled(), null);
            dependencies(dependencies, exclusions, item);
        }

        for (@NonNull final Service item :  root().services()) {
            renderComponent("Container", stringBuilder, item, variables);
            dependencies(dependencies, exclusions, item);
        }

        for (@NonNull final System item: root().systems()) {
            renderComponent("System", stringBuilder, item, variables);
            dependencies(dependencies, exclusions, item);
        }

        renderDependencies(stringBuilder, dependencies, exclusions, variables);

        @NonNull final String result = stringBuilder.toString();
        if (result.isEmpty()) stringBuilder.append("\n\n");

        return result;
    }

    private void renderDependencies(
            @NonNull final StringBuilder stringBuilder,
            @NonNull final Map<ICoordinate, Set<ICoordinate>> dependencies,
            @NonNull final Set<MavenExclusion> exclusions,
            @NonNull final Map<ICoordinate, MavenProjectDto> variables
    ) {
        @NonNull final ArchApi archApi = root().components().getArchApi();
        @NonNull final Set<Map.Entry<ICoordinate, Set<ICoordinate>>> set = dependencies.entrySet();
        for (@NonNull final Map.Entry<ICoordinate, Set<ICoordinate>> entry : set) {
            @NonNull final ICoordinate source = entry.getKey();
            for (@NonNull final ICoordinate target: entry.getValue()) {
                final MavenProjectDto sourceRef = variables.get(source);
                final MavenProjectDto targetRef = variables.get(target);
                if (sourceRef == null) continue;

                final Boolean componentViewEnabled = sourceRef.componentViewEnabled();
                if (componentViewEnabled != null && !componentViewEnabled) continue;

                if (targetRef == null) continue;
                if (exclusions.contains(new MavenExclusion(sourceRef, targetRef))) continue;

                @NonNull final String sourceRefUrl = sourceRef.url();
                @NonNull final String targetRefUrl = targetRef.url();

                final String referenceName = archApi.contextViewReferenceName(sourceRefUrl, targetRefUrl);
                if (referenceName == null || referenceName.isEmpty()) continue;
                final String referenceType = archApi.contextViewReferenceType(sourceRefUrl, targetRefUrl);

                String type = "Rel";
                if ("UP".equals(referenceType)) type = "Rel_U";
                if ("DOWN".equals(referenceType)) type = "Rel_D";
                if ("LEFT".equals(referenceType)) type = "Rel_L";
                if ("RIGHT".equals(referenceType)) type = "Rel_R";
                stringBuilder
                        .append(type).append("(")
                        .append(sourceRefUrl).append(", ")
                        .append(targetRefUrl).append(", ")
                        .append("\"").append(referenceName).append("\"")
                        .append(")").append("\n");

                final String referenceDistance = archApi.contextViewReferenceDistance(sourceRefUrl, targetRefUrl);
                if (referenceDistance == null || referenceDistance.isEmpty()) continue;
                stringBuilder.append("Lay_Distance(")
                        .append(sourceRefUrl).append(", ")
                        .append(targetRefUrl).append(", ")
                        .append(referenceDistance)
                        .append(")");
            }
        }
    }

    private void renderComponent(
            @NonNull final String component,
            @NonNull final StringBuilder stringBuilder,
            @NonNull final MavenProjectDto mavenProjectDto,
            @NonNull final Map<ICoordinate, MavenProjectDto> variables
    ) {
        final Boolean contextViewEnabled = mavenProjectDto.contextViewEnabled();
        if (contextViewEnabled != null && !contextViewEnabled) return;

        @NonNull final List<Environment> environments = boundaries(mavenProjectDto.dependencies());
        startBoundary(stringBuilder, environments);
        for (int i = 0; i < environments.size(); i++) stringBuilder.append("\t");
        @NonNull final String url = mavenProjectDto.url();
        @NonNull final String description = mavenProjectDto.description();
        @NonNull String name = mavenProjectDto.name();
        if (name.equals(description)) name = "";
        String scope = root().scope(mavenProjectDto);
        if (scope == null) scope = "compile";
        String componentName = component;
        String tags = "";
        if ("provided".equals(scope)) componentName += "_Ext";
        if ("compile".equals(scope)) tags = "selected";
        stringBuilder.append(renderComponent(componentName, url, description, "", name, tags));
        endBoundary(stringBuilder, environments);
        stringBuilder.append("\n");
        variables.put(new MavenCoordinateDto(mavenProjectDto), mavenProjectDto);
    }

}

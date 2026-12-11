package ru.volnenko.plugin.arch.generator;

import lombok.NonNull;
import ru.volnenko.plugin.arch.model.base.bean.Components;
import ru.volnenko.plugin.arch.model.base.bean.Root;
import ru.volnenko.plugin.arch.model.maven.bean.MavenProjectDto;
import ru.volnenko.plugin.arch.util.StringUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static ru.volnenko.plugin.arch.util.StringUtil.prepare;

public final class GeneratorComponent extends AbstractGenerator {

    private boolean headerComponentEnabled = true;

    @NonNull
    public static GeneratorComponent create() {
        return new GeneratorComponent();
    }

    @NonNull
    public GeneratorComponent headerComponentEnabled(boolean value) {
        headerComponentEnabled = value;
        return this;
    }

    @NonNull
    @Override
    public String generate() {
        @NonNull final StringBuilder stringBuilder = new StringBuilder();
        if (headerComponentEnabled)
        stringBuilder.append("== Архитектурно значимые компоненты").append("\n").append("\n");

        stringBuilder.append("[cols=\"0,30,70\"]").append("\n");
        stringBuilder.append("!===").append("\n");
        stringBuilder.append("|№ ").append("|Название ").append("|Описание ").append("\n").append("\n");

        @NonNull final List<MavenProjectDto> models = new ArrayList<>();
        @NonNull final Components components = root().components();
        if (components.getServices() != null) models.addAll(components.getServices().values());
        if (components.getDatabases() != null) models.addAll(components.getDatabases().values());
        if (components.getBalancers() != null) models.addAll(components.getBalancers().values());
        if (components.getSystems() != null) models.addAll(components.getSystems().values());
        if (components.getQueues() != null) models.addAll(components.getQueues().values());

        int index = 1;
        Collections.sort(models);
        for (@NonNull final MavenProjectDto model : models) {
            final Boolean logicalViewEnabled = model.logicalViewEnabled();
            final Boolean componentViewEnabled = model.componentViewEnabled();
            if (logicalViewEnabled != null && !logicalViewEnabled) continue;
            if (componentViewEnabled != null && !componentViewEnabled) continue;
            stringBuilder.append("|").append(StringUtil.format(index)).append(". ").append("\n");
            stringBuilder.append("|").append(prepare(model.name())).append(" ").append("\n");
            @NonNull String text = model.description();
            if (!model.comment().isEmpty()) text = model.comment();
            stringBuilder.append("|").append(prepare(text)).append(" ").append("\n");
            stringBuilder.append("\n");
            index++;
        }

        stringBuilder.append("!===").append("\n").append("\n");
        return stringBuilder.toString();
    }

    @NonNull
    @Override
    public GeneratorComponent root(@NonNull final Root root) {
        super.root(root);
        return this;
    }

    @NonNull
    @Override
    public GeneratorComponent enabled(boolean enabled) {
        super.enabled(enabled);
        return this;
    }

    @NonNull
    @Override
    public GeneratorComponent filename(@NonNull String filename) {
        super.filename(filename);
        return this;
    }

}

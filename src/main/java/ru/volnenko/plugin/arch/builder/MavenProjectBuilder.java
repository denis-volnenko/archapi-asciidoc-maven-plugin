package ru.volnenko.plugin.arch.builder;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.hemantsonu20.json.JsonMerge;
import lombok.NonNull;
import lombok.SneakyThrows;
import org.apache.maven.model.Dependency;
import org.apache.maven.model.Model;
import org.apache.maven.settings.Settings;
import ru.volnenko.plugin.arch.model.base.bean.*;
import ru.volnenko.plugin.arch.model.base.bean.Queue;
import ru.volnenko.plugin.arch.model.base.bean.System;
import ru.volnenko.plugin.arch.model.bean.ArchApi;
import ru.volnenko.plugin.arch.model.bean.Tag;
import ru.volnenko.plugin.arch.model.base.bean.ArchApi;
import ru.volnenko.plugin.arch.model.database.bean.*;
import ru.volnenko.plugin.arch.model.maven.bean.MavenDependencyDto;
import ru.volnenko.plugin.arch.model.maven.bean.MavenProjectDto;
import ru.volnenko.plugin.arch.model.stack.Framework;
import ru.volnenko.plugin.arch.model.stack.Language;
import ru.volnenko.plugin.arch.model.stack.Library;
import ru.volnenko.plugin.arch.model.stack.Tool;
import ru.volnenko.plugin.arch.util.MapperUtil;
import ru.volnenko.plugin.arch.util.StringUtil;

import java.io.File;
import java.util.*;

public final class MavenProjectBuilder {

    @NonNull
    private final Settings settings;

    @NonNull
    private static final Map<String, Class> MAP = new LinkedHashMap<>();

    @NonNull
    private static final Map<String, String> PLURALS = new LinkedHashMap<>();

    static {
        registry(ArchApi.class, "archapi");
        registry(Balancer.class, "balancers");
        registry(Database.class, "databases");
        registry(Service.class, "services");
        registry(System.class, "systems");
        registry(Vocabulary.class, "vocabularies");
        registry(User.class, "users");
        registry(Queue.class, "queues");
        registry(Environment.class, "environments");
        registry(Column.class, "columns");
        registry(Table.class, "tables");
        registry(Type.class, "types");
        registry(Server.class, "servers");
        registry(Tool.class, "tools");
        registry(Language.class, "languages");
        registry(Framework.class, "frameworks");
        registry(Library.class, "libraries");
        registry(Tag.class, "tags");
    }

    public MavenProjectBuilder(@NonNull final Settings settings) {
        this.settings = settings;
    }

    private static <T extends MavenProjectDto> void registry(@NonNull final Class<T> clazz, @NonNull final String plural) {
        MAP.put(clazz.getSimpleName(), clazz);
        PLURALS.put(clazz.getSimpleName(), plural);
    }

    public static boolean support(@NonNull final String name) {
        return MAP.containsKey(name);
    }

    @NonNull
    private static String plural(@NonNull final String name) {
        return PLURALS.get(name);
    }

    @NonNull
    private Map<String, Object> component(@NonNull final Model mavenProject) {
        @NonNull final Map<String, Object> component = new LinkedHashMap<>();
        component.put("groupId", mavenProject.getGroupId());
        component.put("artifactId", mavenProject.getArtifactId());
        component.put("name", mavenProject.getName());
        component.put("url", mavenProject.getUrl());
        component.put("version", mavenProject.getVersion());
        component.put("packaging", mavenProject.getPackaging());
        component.put("description", mavenProject.getDescription());
        component.put("properties", mavenProject.getProperties());
        component.put("dependencies", dep(mavenProject.getDependencies()));

        @NonNull final Map<String, Object> wrapper = new LinkedHashMap<>();
        wrapper.put(mavenProject.getGroupId() + ":" +mavenProject.getArtifactId(), component);
        return wrapper;
    }

    public List<MavenDependencyDto> dep(List<Dependency> dependencies) {
        final List<MavenDependencyDto> result = new ArrayList<>();
        for (Dependency dependency : dependencies) {
            result.add(new MavenDependencyDto(dependency));
        }
        return result;
    }

    @NonNull
    @SneakyThrows
    public <T extends MavenProjectDto> JsonNode getDependencyComponents(
            @NonNull final List<Dependency> dependencies
    ) {
        List<String> files = new ArrayList<>();
        for (final Dependency dependency: dependencies) {
            if (dependency == null) continue;
                String classifier = dependency.getClassifier();
                if (classifier == null) classifier = "";
                else classifier = "-" + classifier;
                @NonNull final String name = dependency.getGroupId().replace(".", "/") + "/"
                        + dependency.getArtifactId() + "/" + dependency.getVersion() + "/"
                        + dependency.getArtifactId() + "-" + dependency.getVersion() + classifier
                        + "." + dependency.getType();
                @NonNull final File file = new File(settings.getLocalRepository(), name);
                @NonNull final String filename = file.getAbsolutePath();
                files.add(filename);
            }
        return jsonNode(files);
    }

    @NonNull
    @SneakyThrows
    public String yaml(@NonNull final Model model) {
        @NonNull final Map<String, Object> result = new LinkedHashMap<>();
        @NonNull final String type = model.getPackaging();
        @NonNull final String plural = plural(type);

        @NonNull final Map<String, Object> pluralMap = new LinkedHashMap<>();
        pluralMap.put(plural, component(model));

        if ("ArchApi".equals(type)) {
            result.put("archapi", "1.0.0");

            result.put("name", StringUtil.format(model.getName()));
            result.put("description", StringUtil.format(model.getDescription()));
            result.put("url", StringUtil.format(model.getUrl()));

            result.put("components", pluralMap);
            JsonNode root = MapperUtil.json().readTree(
                    MapperUtil.json().writeValueAsString(result)
            );
            JsonNode dependencies = getDependencyComponents(model.getDependencies());
            JsonNode node = JsonMerge.merge(root, dependencies);
            return MapperUtil.yaml().writeValueAsString(node);
        }

        result.put("components", pluralMap);
        return MapperUtil.yaml().writeValueAsString(result);
    }

    @NonNull
    @SneakyThrows
    private JsonNode map(@NonNull final String file) {
        @NonNull final ObjectMapper objectMapper = objectMapper(file);
        return objectMapper.readTree(new File(file));
    }

    private ObjectMapper objectMapper(@NonNull final String file) {
        return MapperUtil.yaml();
    }

    @NonNull
    @SneakyThrows
    public List<JsonNode> all(@NonNull final List<String> files) {
        @NonNull final List<JsonNode> result = new ArrayList<>();
        for (final String file : files) {
            if (file == null || file.isEmpty()) continue;
            result.add(map(file));
        }
        return result;
    }

    @NonNull
    public JsonNode jsonNode(@NonNull final List<String> files) {
        @NonNull final List<JsonNode> jsonNodes = all(files);
        @NonNull JsonNode mergedNodes = jsonNodes.get(0);
        for (int i = 1; i < jsonNodes.size(); i++) {
            mergedNodes = JsonMerge.merge(mergedNodes, jsonNodes.get(i));
        }
        return mergedNodes;
    }

}

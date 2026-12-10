package ru.volnenko.plugin.arch.model.bean;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import ru.volnenko.plugin.arch.model.base.bean.*;
import ru.volnenko.plugin.arch.model.base.bean.Queue;
import ru.volnenko.plugin.arch.model.base.bean.System;
import ru.volnenko.plugin.arch.model.database.bean.*;
import ru.volnenko.plugin.arch.model.maven.bean.MavenProjectDto;
import ru.volnenko.plugin.arch.model.stack.Framework;
import ru.volnenko.plugin.arch.model.stack.Language;
import ru.volnenko.plugin.arch.model.stack.Library;
import ru.volnenko.plugin.arch.model.stack.Tool;

import java.util.*;
import java.util.stream.Stream;

@Getter
@Setter
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public final class Components {

    private Map<String, ArchApi> archapi = new LinkedHashMap<>();

    private Map<String, Environment> environments = new LinkedHashMap<>();

    private Map<String, Balancer> balancers = new LinkedHashMap<>();

    private Map<String, Database> databases = new LinkedHashMap<>();

    private Map<String, Service> services = new LinkedHashMap<>();

    private Map<String, Server> servers = new LinkedHashMap<>();

    private Map<String, Type> types = new LinkedHashMap<>();

    private Map<String, Table> tables = new LinkedHashMap<>();

    private Map<String, Column> columns = new LinkedHashMap<>();

    private Map<String, ru.volnenko.plugin.arch.model.base.bean.System> systems = new LinkedHashMap<>();

    private Map<String, Queue> queues = new LinkedHashMap<>();

    private Map<String, Vocabulary> vocabularies = new LinkedHashMap<>();

    private Map<String, User> users = new LinkedHashMap<>();

    private Map<String, Library> libraries = new LinkedHashMap<>();

    private Map<String, Framework> frameworks = new LinkedHashMap<>();

    private Map<String, Tool> tools = new LinkedHashMap<>();

    private Map<String, Language> languages = new LinkedHashMap<>();

    private Map<String, Tag> tags = new LinkedHashMap<>();

    Collection<? extends MavenProjectDto> collection(Map<String, ? extends  MavenProjectDto> collection) {
        return collection == null
                ? Collections.emptySet()
                : collection.values();
    }

    public MavenProjectDto first() {
        Set<MavenProjectDto> values = new LinkedHashSet<>();
        values.addAll(collection(archapi));
        values.addAll(collection(environments));
        values.addAll(collection(balancers));
        values.addAll(collection(databases));
        values.addAll(collection(services));
        values.addAll(collection(servers));
        values.addAll(collection(types));
        values.addAll(collection(tables));
        values.addAll(collection(columns));
        values.addAll(collection(systems));
        values.addAll(collection(queues));
        values.addAll(collection(vocabularies));
        values.addAll(collection(users));
        values.addAll(collection(libraries));
        values.addAll(collection(frameworks));
        values.addAll(collection(tools));
        values.addAll(collection(languages));
        values.addAll(collection(tags));
        return values.stream().findFirst().orElse(null);
    }

    @NonNull
    public Map<String, ArchApi> archapi() {
        if (archapi == null) archapi = new LinkedHashMap<>();
        return archapi;
    }

    public ArchApi getArchApi() {
       return archapi.values().stream().findFirst().orElse(null);
    }

    @NonNull
    public Map<String, Environment> environments() {
        if (environments == null) environments = new LinkedHashMap<>();
        return environments;
    }

    @NonNull
    public Map<String, Balancer> balancers() {
        if (balancers == null) balancers = new LinkedHashMap<>();
        return balancers;
    }

    @NonNull
    public Map<String, Database> databases() {
        if (databases == null) databases = new LinkedHashMap<>();
        return databases;
    }

    @NonNull
    public Map<String, Service> services() {
        if (services == null) services = new LinkedHashMap<>();
        return services;
    }

    @NonNull
    public Map<String, System> systems() {
        if (systems == null) systems = new LinkedHashMap<>();
        return systems;
    }

    @NonNull
    public Map<String, Queue> queues() {
        if (queues == null) queues = new LinkedHashMap<>();
        return queues;
    }

    @NonNull
    public Map<String, User> users() {
        if (users == null) users = new LinkedHashMap<>();
        return users;
    }

    @NonNull
    public Map<String, Vocabulary> vocabularies() {
        if (vocabularies == null) vocabularies = new LinkedHashMap<>();
        return vocabularies;
    }

}

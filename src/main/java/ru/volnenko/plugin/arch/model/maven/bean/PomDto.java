package ru.volnenko.plugin.arch.model.maven.bean;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public final class PomDto {

    private String groupId;

    private String artifactId;

    private String version;

    private String type;

    private String name;

    private String description;

    private String url;

}

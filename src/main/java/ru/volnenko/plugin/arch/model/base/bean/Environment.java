package ru.volnenko.plugin.arch.model.base.bean;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.volnenko.plugin.arch.model.base.IEnvironment;
import ru.volnenko.plugin.arch.model.maven.bean.MavenProjectDto;

@Getter
@Setter
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public final class Environment extends MavenProjectDto implements IEnvironment {

}

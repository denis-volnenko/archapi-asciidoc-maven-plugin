package ru.volnenko.plugin.arch.model.data.bean;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.volnenko.plugin.arch.model.data.IVocabulary;
import ru.volnenko.plugin.arch.model.maven.bean.MavenProjectDto;

@Getter
@Setter
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public final class Vocabulary extends MavenProjectDto implements IVocabulary {

}

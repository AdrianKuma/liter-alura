package com.example.literalura.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RespuestaDatos(
        @JsonAlias("count") Integer cantidad,
        @JsonAlias("results") List<DatosLibro> resultados

) {

}

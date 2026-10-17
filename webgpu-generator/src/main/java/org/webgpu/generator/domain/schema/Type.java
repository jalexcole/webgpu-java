package org.webgpu.generator.domain.schema;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum Type {
    @JsonProperty("extensible")
    EXTENSIBLE,
    @JsonProperty("extensible_callback_arg")
    EXTENSIBLE_CALLBACK_ARG,
    @JsonProperty("extension")
    EXTENSION,
    @JsonProperty("standalone")
    STANDALONE;
}

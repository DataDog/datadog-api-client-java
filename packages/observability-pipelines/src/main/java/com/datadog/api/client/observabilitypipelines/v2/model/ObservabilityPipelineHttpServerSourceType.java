/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.observabilitypipelines.v2.model;

import com.datadog.api.client.core.ModelEnum;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/** The source type. The value should always be <code>http_server</code>. */
@JsonSerialize(
    using =
        ObservabilityPipelineHttpServerSourceType
            .ObservabilityPipelineHttpServerSourceTypeSerializer.class)
public class ObservabilityPipelineHttpServerSourceType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("http_server"));

  public static final ObservabilityPipelineHttpServerSourceType HTTP_SERVER =
      new ObservabilityPipelineHttpServerSourceType("http_server");

  ObservabilityPipelineHttpServerSourceType(String value) {
    super(value, allowedValues);
  }

  public static class ObservabilityPipelineHttpServerSourceTypeSerializer
      extends StdSerializer<ObservabilityPipelineHttpServerSourceType> {
    public ObservabilityPipelineHttpServerSourceTypeSerializer(
        Class<ObservabilityPipelineHttpServerSourceType> t) {
      super(t);
    }

    public ObservabilityPipelineHttpServerSourceTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ObservabilityPipelineHttpServerSourceType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ObservabilityPipelineHttpServerSourceType fromValue(String value) {
    return new ObservabilityPipelineHttpServerSourceType(value);
  }
}

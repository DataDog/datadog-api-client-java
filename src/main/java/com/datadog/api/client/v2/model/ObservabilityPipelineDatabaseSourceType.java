/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.datadog.api.client.ModelEnum;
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

/** The source type. Always <code>database</code>. */
@JsonSerialize(
    using =
        ObservabilityPipelineDatabaseSourceType.ObservabilityPipelineDatabaseSourceTypeSerializer
            .class)
public class ObservabilityPipelineDatabaseSourceType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("database"));

  public static final ObservabilityPipelineDatabaseSourceType DATABASE =
      new ObservabilityPipelineDatabaseSourceType("database");

  ObservabilityPipelineDatabaseSourceType(String value) {
    super(value, allowedValues);
  }

  public static class ObservabilityPipelineDatabaseSourceTypeSerializer
      extends StdSerializer<ObservabilityPipelineDatabaseSourceType> {
    public ObservabilityPipelineDatabaseSourceTypeSerializer(
        Class<ObservabilityPipelineDatabaseSourceType> t) {
      super(t);
    }

    public ObservabilityPipelineDatabaseSourceTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ObservabilityPipelineDatabaseSourceType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ObservabilityPipelineDatabaseSourceType fromValue(String value) {
    return new ObservabilityPipelineDatabaseSourceType(value);
  }
}

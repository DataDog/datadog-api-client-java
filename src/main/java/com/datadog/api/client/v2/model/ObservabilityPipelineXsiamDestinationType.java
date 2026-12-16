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

/** The destination type. The value should always be <code>xsiam</code>. */
@JsonSerialize(
    using =
        ObservabilityPipelineXsiamDestinationType
            .ObservabilityPipelineXsiamDestinationTypeSerializer.class)
public class ObservabilityPipelineXsiamDestinationType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("xsiam"));

  public static final ObservabilityPipelineXsiamDestinationType XSIAM =
      new ObservabilityPipelineXsiamDestinationType("xsiam");

  ObservabilityPipelineXsiamDestinationType(String value) {
    super(value, allowedValues);
  }

  public static class ObservabilityPipelineXsiamDestinationTypeSerializer
      extends StdSerializer<ObservabilityPipelineXsiamDestinationType> {
    public ObservabilityPipelineXsiamDestinationTypeSerializer(
        Class<ObservabilityPipelineXsiamDestinationType> t) {
      super(t);
    }

    public ObservabilityPipelineXsiamDestinationTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ObservabilityPipelineXsiamDestinationType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ObservabilityPipelineXsiamDestinationType fromValue(String value) {
    return new ObservabilityPipelineXsiamDestinationType(value);
  }
}

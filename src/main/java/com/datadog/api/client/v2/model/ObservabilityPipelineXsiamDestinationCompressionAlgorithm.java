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

/** The compression algorithm used for the Xsiam destination. */
@JsonSerialize(
    using =
        ObservabilityPipelineXsiamDestinationCompressionAlgorithm
            .ObservabilityPipelineXsiamDestinationCompressionAlgorithmSerializer.class)
public class ObservabilityPipelineXsiamDestinationCompressionAlgorithm extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("gzip", "zlib"));

  public static final ObservabilityPipelineXsiamDestinationCompressionAlgorithm GZIP =
      new ObservabilityPipelineXsiamDestinationCompressionAlgorithm("gzip");
  public static final ObservabilityPipelineXsiamDestinationCompressionAlgorithm ZLIB =
      new ObservabilityPipelineXsiamDestinationCompressionAlgorithm("zlib");

  ObservabilityPipelineXsiamDestinationCompressionAlgorithm(String value) {
    super(value, allowedValues);
  }

  public static class ObservabilityPipelineXsiamDestinationCompressionAlgorithmSerializer
      extends StdSerializer<ObservabilityPipelineXsiamDestinationCompressionAlgorithm> {
    public ObservabilityPipelineXsiamDestinationCompressionAlgorithmSerializer(
        Class<ObservabilityPipelineXsiamDestinationCompressionAlgorithm> t) {
      super(t);
    }

    public ObservabilityPipelineXsiamDestinationCompressionAlgorithmSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ObservabilityPipelineXsiamDestinationCompressionAlgorithm value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ObservabilityPipelineXsiamDestinationCompressionAlgorithm fromValue(String value) {
    return new ObservabilityPipelineXsiamDestinationCompressionAlgorithm(value);
  }
}

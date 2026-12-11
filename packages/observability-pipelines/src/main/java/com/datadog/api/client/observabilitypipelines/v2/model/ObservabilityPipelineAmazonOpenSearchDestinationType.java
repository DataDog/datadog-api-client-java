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

/** The destination type. The value should always be <code>amazon_opensearch</code>. */
@JsonSerialize(
    using =
        ObservabilityPipelineAmazonOpenSearchDestinationType
            .ObservabilityPipelineAmazonOpenSearchDestinationTypeSerializer.class)
public class ObservabilityPipelineAmazonOpenSearchDestinationType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("amazon_opensearch"));

  public static final ObservabilityPipelineAmazonOpenSearchDestinationType AMAZON_OPENSEARCH =
      new ObservabilityPipelineAmazonOpenSearchDestinationType("amazon_opensearch");

  ObservabilityPipelineAmazonOpenSearchDestinationType(String value) {
    super(value, allowedValues);
  }

  public static class ObservabilityPipelineAmazonOpenSearchDestinationTypeSerializer
      extends StdSerializer<ObservabilityPipelineAmazonOpenSearchDestinationType> {
    public ObservabilityPipelineAmazonOpenSearchDestinationTypeSerializer(
        Class<ObservabilityPipelineAmazonOpenSearchDestinationType> t) {
      super(t);
    }

    public ObservabilityPipelineAmazonOpenSearchDestinationTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ObservabilityPipelineAmazonOpenSearchDestinationType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ObservabilityPipelineAmazonOpenSearchDestinationType fromValue(String value) {
    return new ObservabilityPipelineAmazonOpenSearchDestinationType(value);
  }
}

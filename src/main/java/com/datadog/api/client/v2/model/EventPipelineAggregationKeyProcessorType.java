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

/** Type of aggregation key processor. */
@JsonSerialize(
    using =
        EventPipelineAggregationKeyProcessorType.EventPipelineAggregationKeyProcessorTypeSerializer
            .class)
public class EventPipelineAggregationKeyProcessorType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("aggregation-key-processor"));

  public static final EventPipelineAggregationKeyProcessorType AGGREGATION_KEY_PROCESSOR =
      new EventPipelineAggregationKeyProcessorType("aggregation-key-processor");

  EventPipelineAggregationKeyProcessorType(String value) {
    super(value, allowedValues);
  }

  public static class EventPipelineAggregationKeyProcessorTypeSerializer
      extends StdSerializer<EventPipelineAggregationKeyProcessorType> {
    public EventPipelineAggregationKeyProcessorTypeSerializer(
        Class<EventPipelineAggregationKeyProcessorType> t) {
      super(t);
    }

    public EventPipelineAggregationKeyProcessorTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        EventPipelineAggregationKeyProcessorType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static EventPipelineAggregationKeyProcessorType fromValue(String value) {
    return new EventPipelineAggregationKeyProcessorType(value);
  }
}

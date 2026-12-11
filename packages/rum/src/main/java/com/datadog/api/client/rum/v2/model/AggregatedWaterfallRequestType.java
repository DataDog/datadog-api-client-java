/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.rum.v2.model;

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

/** The JSON:API type for aggregated waterfall requests. */
@JsonSerialize(
    using = AggregatedWaterfallRequestType.AggregatedWaterfallRequestTypeSerializer.class)
public class AggregatedWaterfallRequestType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("aggregated_waterfall"));

  public static final AggregatedWaterfallRequestType AGGREGATED_WATERFALL =
      new AggregatedWaterfallRequestType("aggregated_waterfall");

  AggregatedWaterfallRequestType(String value) {
    super(value, allowedValues);
  }

  public static class AggregatedWaterfallRequestTypeSerializer
      extends StdSerializer<AggregatedWaterfallRequestType> {
    public AggregatedWaterfallRequestTypeSerializer(Class<AggregatedWaterfallRequestType> t) {
      super(t);
    }

    public AggregatedWaterfallRequestTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        AggregatedWaterfallRequestType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static AggregatedWaterfallRequestType fromValue(String value) {
    return new AggregatedWaterfallRequestType(value);
  }
}

/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.cloudcostmanagement.v2.model;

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

/** Cost recommendations aggregate resource type. */
@JsonSerialize(
    using =
        RecommendationsAggregateResponseDataType.RecommendationsAggregateResponseDataTypeSerializer
            .class)
public class RecommendationsAggregateResponseDataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("recommendations_aggregate"));

  public static final RecommendationsAggregateResponseDataType RECOMMENDATIONS_AGGREGATE =
      new RecommendationsAggregateResponseDataType("recommendations_aggregate");

  RecommendationsAggregateResponseDataType(String value) {
    super(value, allowedValues);
  }

  public static class RecommendationsAggregateResponseDataTypeSerializer
      extends StdSerializer<RecommendationsAggregateResponseDataType> {
    public RecommendationsAggregateResponseDataTypeSerializer(
        Class<RecommendationsAggregateResponseDataType> t) {
      super(t);
    }

    public RecommendationsAggregateResponseDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RecommendationsAggregateResponseDataType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RecommendationsAggregateResponseDataType fromValue(String value) {
    return new RecommendationsAggregateResponseDataType(value);
  }
}

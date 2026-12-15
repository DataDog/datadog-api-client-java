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

/** Cost recommendations aggregate request resource type. */
@JsonSerialize(
    using =
        RecommendationsAggregateRequestDataType.RecommendationsAggregateRequestDataTypeSerializer
            .class)
public class RecommendationsAggregateRequestDataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("recommendations_aggregate_request"));

  public static final RecommendationsAggregateRequestDataType RECOMMENDATIONS_AGGREGATE_REQUEST =
      new RecommendationsAggregateRequestDataType("recommendations_aggregate_request");

  RecommendationsAggregateRequestDataType(String value) {
    super(value, allowedValues);
  }

  public static class RecommendationsAggregateRequestDataTypeSerializer
      extends StdSerializer<RecommendationsAggregateRequestDataType> {
    public RecommendationsAggregateRequestDataTypeSerializer(
        Class<RecommendationsAggregateRequestDataType> t) {
      super(t);
    }

    public RecommendationsAggregateRequestDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RecommendationsAggregateRequestDataType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RecommendationsAggregateRequestDataType fromValue(String value) {
    return new RecommendationsAggregateRequestDataType(value);
  }
}

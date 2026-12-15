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

/**
 * <code>alphabetical</code> orders by the field's value; <code>measure</code> orders by one of the
 * request's computes.
 */
@JsonSerialize(
    using = RecommendationsAggregateSortType.RecommendationsAggregateSortTypeSerializer.class)
public class RecommendationsAggregateSortType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("alphabetical", "measure"));

  public static final RecommendationsAggregateSortType ALPHABETICAL =
      new RecommendationsAggregateSortType("alphabetical");
  public static final RecommendationsAggregateSortType MEASURE =
      new RecommendationsAggregateSortType("measure");

  RecommendationsAggregateSortType(String value) {
    super(value, allowedValues);
  }

  public static class RecommendationsAggregateSortTypeSerializer
      extends StdSerializer<RecommendationsAggregateSortType> {
    public RecommendationsAggregateSortTypeSerializer(Class<RecommendationsAggregateSortType> t) {
      super(t);
    }

    public RecommendationsAggregateSortTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RecommendationsAggregateSortType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RecommendationsAggregateSortType fromValue(String value) {
    return new RecommendationsAggregateSortType(value);
  }
}

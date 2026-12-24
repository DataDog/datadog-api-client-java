/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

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

/** Composite Referential Data Query Compute Item Aggregation. */
@JsonSerialize(
    using =
        CompositeReferentialDataQueryComputeItemAggregation
            .CompositeReferentialDataQueryComputeItemAggregationSerializer.class)
public class CompositeReferentialDataQueryComputeItemAggregation extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("min", "avg", "sum", "max", "count"));

  public static final CompositeReferentialDataQueryComputeItemAggregation MIN =
      new CompositeReferentialDataQueryComputeItemAggregation("min");
  public static final CompositeReferentialDataQueryComputeItemAggregation AVG =
      new CompositeReferentialDataQueryComputeItemAggregation("avg");
  public static final CompositeReferentialDataQueryComputeItemAggregation SUM =
      new CompositeReferentialDataQueryComputeItemAggregation("sum");
  public static final CompositeReferentialDataQueryComputeItemAggregation MAX =
      new CompositeReferentialDataQueryComputeItemAggregation("max");
  public static final CompositeReferentialDataQueryComputeItemAggregation COUNT =
      new CompositeReferentialDataQueryComputeItemAggregation("count");

  CompositeReferentialDataQueryComputeItemAggregation(String value) {
    super(value, allowedValues);
  }

  public static class CompositeReferentialDataQueryComputeItemAggregationSerializer
      extends StdSerializer<CompositeReferentialDataQueryComputeItemAggregation> {
    public CompositeReferentialDataQueryComputeItemAggregationSerializer(
        Class<CompositeReferentialDataQueryComputeItemAggregation> t) {
      super(t);
    }

    public CompositeReferentialDataQueryComputeItemAggregationSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CompositeReferentialDataQueryComputeItemAggregation value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CompositeReferentialDataQueryComputeItemAggregation fromValue(String value) {
    return new CompositeReferentialDataQueryComputeItemAggregation(value);
  }
}

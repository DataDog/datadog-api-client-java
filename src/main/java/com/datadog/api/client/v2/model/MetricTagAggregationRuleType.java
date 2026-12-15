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

/** Tag aggregation rule resource type. */
@JsonSerialize(using = MetricTagAggregationRuleType.MetricTagAggregationRuleTypeSerializer.class)
public class MetricTagAggregationRuleType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("metric_tag_aggregation_rules"));

  public static final MetricTagAggregationRuleType METRIC_TAG_AGGREGATION_RULES =
      new MetricTagAggregationRuleType("metric_tag_aggregation_rules");

  MetricTagAggregationRuleType(String value) {
    super(value, allowedValues);
  }

  public static class MetricTagAggregationRuleTypeSerializer
      extends StdSerializer<MetricTagAggregationRuleType> {
    public MetricTagAggregationRuleTypeSerializer(Class<MetricTagAggregationRuleType> t) {
      super(t);
    }

    public MetricTagAggregationRuleTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MetricTagAggregationRuleType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MetricTagAggregationRuleType fromValue(String value) {
    return new MetricTagAggregationRuleType(value);
  }
}

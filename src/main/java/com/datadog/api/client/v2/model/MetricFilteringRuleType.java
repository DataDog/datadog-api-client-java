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

/** Filtering rule resource type. */
@JsonSerialize(using = MetricFilteringRuleType.MetricFilteringRuleTypeSerializer.class)
public class MetricFilteringRuleType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("metric_agent_filtering_rules", "metric_server_filtering_rules"));

  public static final MetricFilteringRuleType METRIC_AGENT_FILTERING_RULES =
      new MetricFilteringRuleType("metric_agent_filtering_rules");
  public static final MetricFilteringRuleType METRIC_SERVER_FILTERING_RULES =
      new MetricFilteringRuleType("metric_server_filtering_rules");

  MetricFilteringRuleType(String value) {
    super(value, allowedValues);
  }

  public static class MetricFilteringRuleTypeSerializer
      extends StdSerializer<MetricFilteringRuleType> {
    public MetricFilteringRuleTypeSerializer(Class<MetricFilteringRuleType> t) {
      super(t);
    }

    public MetricFilteringRuleTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MetricFilteringRuleType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MetricFilteringRuleType fromValue(String value) {
    return new MetricFilteringRuleType(value);
  }
}

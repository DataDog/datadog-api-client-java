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

/** Agent filtering entry type. */
@JsonSerialize(using = MetricAgentFilteringEntryType.MetricAgentFilteringEntryTypeSerializer.class)
public class MetricAgentFilteringEntryType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "metric_agent_filtering_metric_names",
              "metric_agent_filtering_prefixes",
              "metric_agent_filtering_except_prefixes",
              "metric_agent_filtering_except_metric_names"));

  public static final MetricAgentFilteringEntryType METRIC_AGENT_FILTERING_METRIC_NAMES =
      new MetricAgentFilteringEntryType("metric_agent_filtering_metric_names");
  public static final MetricAgentFilteringEntryType METRIC_AGENT_FILTERING_PREFIXES =
      new MetricAgentFilteringEntryType("metric_agent_filtering_prefixes");
  public static final MetricAgentFilteringEntryType METRIC_AGENT_FILTERING_EXCEPT_PREFIXES =
      new MetricAgentFilteringEntryType("metric_agent_filtering_except_prefixes");
  public static final MetricAgentFilteringEntryType METRIC_AGENT_FILTERING_EXCEPT_METRIC_NAMES =
      new MetricAgentFilteringEntryType("metric_agent_filtering_except_metric_names");

  MetricAgentFilteringEntryType(String value) {
    super(value, allowedValues);
  }

  public static class MetricAgentFilteringEntryTypeSerializer
      extends StdSerializer<MetricAgentFilteringEntryType> {
    public MetricAgentFilteringEntryTypeSerializer(Class<MetricAgentFilteringEntryType> t) {
      super(t);
    }

    public MetricAgentFilteringEntryTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MetricAgentFilteringEntryType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MetricAgentFilteringEntryType fromValue(String value) {
    return new MetricAgentFilteringEntryType(value);
  }
}

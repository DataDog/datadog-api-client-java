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

/**
 * Deployment status of the rule to the Agents. - <code>deployed</code>: every Agent applied the
 * latest version of the rule. - <code>in_progress</code>: the rule changed less than 5 minutes ago
 * and some Agents haven't applied it yet. - <code>partially_deployed</code>: some Agents still
 * hadn't applied the rule 5 minutes after it changed. - <code>unknown</code>: the deployment status
 * couldn't be retrieved.
 */
@JsonSerialize(
    using =
        MetricTagAggregationRuleDeploymentStatus.MetricTagAggregationRuleDeploymentStatusSerializer
            .class)
public class MetricTagAggregationRuleDeploymentStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("deployed", "in_progress", "partially_deployed", "unknown"));

  public static final MetricTagAggregationRuleDeploymentStatus DEPLOYED =
      new MetricTagAggregationRuleDeploymentStatus("deployed");
  public static final MetricTagAggregationRuleDeploymentStatus IN_PROGRESS =
      new MetricTagAggregationRuleDeploymentStatus("in_progress");
  public static final MetricTagAggregationRuleDeploymentStatus PARTIALLY_DEPLOYED =
      new MetricTagAggregationRuleDeploymentStatus("partially_deployed");
  public static final MetricTagAggregationRuleDeploymentStatus UNKNOWN =
      new MetricTagAggregationRuleDeploymentStatus("unknown");

  MetricTagAggregationRuleDeploymentStatus(String value) {
    super(value, allowedValues);
  }

  public static class MetricTagAggregationRuleDeploymentStatusSerializer
      extends StdSerializer<MetricTagAggregationRuleDeploymentStatus> {
    public MetricTagAggregationRuleDeploymentStatusSerializer(
        Class<MetricTagAggregationRuleDeploymentStatus> t) {
      super(t);
    }

    public MetricTagAggregationRuleDeploymentStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MetricTagAggregationRuleDeploymentStatus value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MetricTagAggregationRuleDeploymentStatus fromValue(String value) {
    return new MetricTagAggregationRuleDeploymentStatus(value);
  }
}

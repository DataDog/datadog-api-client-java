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
 * The health status of a rule. - <code>UNSUPPORTED</code>: the rule has no health data. - <code>
 * MONITORING</code>: no issue was found with the fields the rule relies on. - <code>NEEDS_ATTENTION
 * </code>: one or more fields the rule relies on show an issue. - <code>MUTED</code>: a <code>MUTED
 * </code> hygiene action overrides the status, for 30 days. - <code>ACK</code>: an <code>ACK</code>
 * hygiene action overrides the status, until the rule's detection logic changes and the rule has
 * health data for the new version. Updates that only change the rule's name, message, tags, or
 * notifications do not end an <code>ACK</code>.
 */
@JsonSerialize(
    using = SecurityMonitoringRuleHealthStatus.SecurityMonitoringRuleHealthStatusSerializer.class)
public class SecurityMonitoringRuleHealthStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("UNSUPPORTED", "MONITORING", "NEEDS_ATTENTION", "MUTED", "ACK"));

  public static final SecurityMonitoringRuleHealthStatus UNSUPPORTED =
      new SecurityMonitoringRuleHealthStatus("UNSUPPORTED");
  public static final SecurityMonitoringRuleHealthStatus MONITORING =
      new SecurityMonitoringRuleHealthStatus("MONITORING");
  public static final SecurityMonitoringRuleHealthStatus NEEDS_ATTENTION =
      new SecurityMonitoringRuleHealthStatus("NEEDS_ATTENTION");
  public static final SecurityMonitoringRuleHealthStatus MUTED =
      new SecurityMonitoringRuleHealthStatus("MUTED");
  public static final SecurityMonitoringRuleHealthStatus ACK =
      new SecurityMonitoringRuleHealthStatus("ACK");

  SecurityMonitoringRuleHealthStatus(String value) {
    super(value, allowedValues);
  }

  public static class SecurityMonitoringRuleHealthStatusSerializer
      extends StdSerializer<SecurityMonitoringRuleHealthStatus> {
    public SecurityMonitoringRuleHealthStatusSerializer(
        Class<SecurityMonitoringRuleHealthStatus> t) {
      super(t);
    }

    public SecurityMonitoringRuleHealthStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityMonitoringRuleHealthStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityMonitoringRuleHealthStatus fromValue(String value) {
    return new SecurityMonitoringRuleHealthStatus(value);
  }
}

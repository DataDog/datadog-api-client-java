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
 * A hygiene action on a rule. - <code>MUTED</code>: overrides the rule's health status for 30 days.
 * - <code>ACK</code>: overrides the rule's health status until the rule's detection logic changes
 * and the rule has health data for the new version. Updates that only change the rule's name,
 * message, tags, or notifications do not end an <code>ACK</code>. - <code>NO_ACTION</code>: clears
 * any previous override.
 */
@JsonSerialize(
    using =
        SecurityMonitoringRuleHygieneActionType.SecurityMonitoringRuleHygieneActionTypeSerializer
            .class)
public class SecurityMonitoringRuleHygieneActionType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("MUTED", "ACK", "NO_ACTION"));

  public static final SecurityMonitoringRuleHygieneActionType MUTED =
      new SecurityMonitoringRuleHygieneActionType("MUTED");
  public static final SecurityMonitoringRuleHygieneActionType ACK =
      new SecurityMonitoringRuleHygieneActionType("ACK");
  public static final SecurityMonitoringRuleHygieneActionType NO_ACTION =
      new SecurityMonitoringRuleHygieneActionType("NO_ACTION");

  SecurityMonitoringRuleHygieneActionType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityMonitoringRuleHygieneActionTypeSerializer
      extends StdSerializer<SecurityMonitoringRuleHygieneActionType> {
    public SecurityMonitoringRuleHygieneActionTypeSerializer(
        Class<SecurityMonitoringRuleHygieneActionType> t) {
      super(t);
    }

    public SecurityMonitoringRuleHygieneActionTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityMonitoringRuleHygieneActionType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityMonitoringRuleHygieneActionType fromValue(String value) {
    return new SecurityMonitoringRuleHygieneActionType(value);
  }
}

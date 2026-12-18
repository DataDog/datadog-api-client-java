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

/** The failing scheduled rule resource type. */
@JsonSerialize(
    using =
        SecurityMonitoringFailedScheduledRuleType
            .SecurityMonitoringFailedScheduledRuleTypeSerializer.class)
public class SecurityMonitoringFailedScheduledRuleType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("failed_scheduled_rule"));

  public static final SecurityMonitoringFailedScheduledRuleType FAILED_SCHEDULED_RULE =
      new SecurityMonitoringFailedScheduledRuleType("failed_scheduled_rule");

  SecurityMonitoringFailedScheduledRuleType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityMonitoringFailedScheduledRuleTypeSerializer
      extends StdSerializer<SecurityMonitoringFailedScheduledRuleType> {
    public SecurityMonitoringFailedScheduledRuleTypeSerializer(
        Class<SecurityMonitoringFailedScheduledRuleType> t) {
      super(t);
    }

    public SecurityMonitoringFailedScheduledRuleTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityMonitoringFailedScheduledRuleType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityMonitoringFailedScheduledRuleType fromValue(String value) {
    return new SecurityMonitoringFailedScheduledRuleType(value);
  }
}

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
 * The presence status of a field. - <code>MONITORING</code>: no issue was found with the field. -
 * <code>DRIFTING</code>: the field's log volume drifted from its baseline. - <code>TRAILING_SILENCE
 * </code>: the field stopped appearing in recent logs. - <code>NO_MATCHES</code>: the field did not
 * appear in any log of the period. - <code>UNSUPPORTED</code>: the field has no presence data.
 */
@JsonSerialize(
    using =
        SecurityMonitoringRuleHealthFieldPresenceStatus
            .SecurityMonitoringRuleHealthFieldPresenceStatusSerializer.class)
public class SecurityMonitoringRuleHealthFieldPresenceStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("MONITORING", "DRIFTING", "TRAILING_SILENCE", "NO_MATCHES", "UNSUPPORTED"));

  public static final SecurityMonitoringRuleHealthFieldPresenceStatus MONITORING =
      new SecurityMonitoringRuleHealthFieldPresenceStatus("MONITORING");
  public static final SecurityMonitoringRuleHealthFieldPresenceStatus DRIFTING =
      new SecurityMonitoringRuleHealthFieldPresenceStatus("DRIFTING");
  public static final SecurityMonitoringRuleHealthFieldPresenceStatus TRAILING_SILENCE =
      new SecurityMonitoringRuleHealthFieldPresenceStatus("TRAILING_SILENCE");
  public static final SecurityMonitoringRuleHealthFieldPresenceStatus NO_MATCHES =
      new SecurityMonitoringRuleHealthFieldPresenceStatus("NO_MATCHES");
  public static final SecurityMonitoringRuleHealthFieldPresenceStatus UNSUPPORTED =
      new SecurityMonitoringRuleHealthFieldPresenceStatus("UNSUPPORTED");

  SecurityMonitoringRuleHealthFieldPresenceStatus(String value) {
    super(value, allowedValues);
  }

  public static class SecurityMonitoringRuleHealthFieldPresenceStatusSerializer
      extends StdSerializer<SecurityMonitoringRuleHealthFieldPresenceStatus> {
    public SecurityMonitoringRuleHealthFieldPresenceStatusSerializer(
        Class<SecurityMonitoringRuleHealthFieldPresenceStatus> t) {
      super(t);
    }

    public SecurityMonitoringRuleHealthFieldPresenceStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityMonitoringRuleHealthFieldPresenceStatus value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityMonitoringRuleHealthFieldPresenceStatus fromValue(String value) {
    return new SecurityMonitoringRuleHealthFieldPresenceStatus(value);
  }
}

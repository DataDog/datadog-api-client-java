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
 * The most recent completed execution's status on the current compatible version. Null if no
 * execution is recorded for that version.
 */
@JsonSerialize(
    using =
        SecurityMonitoringScheduledRuleLastStatus
            .SecurityMonitoringScheduledRuleLastStatusSerializer.class)
public class SecurityMonitoringScheduledRuleLastStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("success", "failed"));

  public static final SecurityMonitoringScheduledRuleLastStatus SUCCESS =
      new SecurityMonitoringScheduledRuleLastStatus("success");
  public static final SecurityMonitoringScheduledRuleLastStatus FAILED =
      new SecurityMonitoringScheduledRuleLastStatus("failed");

  SecurityMonitoringScheduledRuleLastStatus(String value) {
    super(value, allowedValues);
  }

  public static class SecurityMonitoringScheduledRuleLastStatusSerializer
      extends StdSerializer<SecurityMonitoringScheduledRuleLastStatus> {
    public SecurityMonitoringScheduledRuleLastStatusSerializer(
        Class<SecurityMonitoringScheduledRuleLastStatus> t) {
      super(t);
    }

    public SecurityMonitoringScheduledRuleLastStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityMonitoringScheduledRuleLastStatus value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityMonitoringScheduledRuleLastStatus fromValue(String value) {
    return new SecurityMonitoringScheduledRuleLastStatus(value);
  }
}

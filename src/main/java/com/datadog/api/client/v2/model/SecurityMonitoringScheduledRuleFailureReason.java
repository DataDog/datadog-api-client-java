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
 * The failure category. <code>rule_configuration</code> means the rule, or the dataset it
 * references, can't run as written. <code>query_result_too_large</code> means the query result is
 * too large. <code>internal_error</code> means an internal error occurred, usually temporary.
 * <code>unknown</code> means the failure details are unavailable, for example because they aged out
 * of the history.
 */
@JsonSerialize(
    using =
        SecurityMonitoringScheduledRuleFailureReason
            .SecurityMonitoringScheduledRuleFailureReasonSerializer.class)
public class SecurityMonitoringScheduledRuleFailureReason extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "rule_configuration", "query_result_too_large", "internal_error", "unknown"));

  public static final SecurityMonitoringScheduledRuleFailureReason RULE_CONFIGURATION =
      new SecurityMonitoringScheduledRuleFailureReason("rule_configuration");
  public static final SecurityMonitoringScheduledRuleFailureReason QUERY_RESULT_TOO_LARGE =
      new SecurityMonitoringScheduledRuleFailureReason("query_result_too_large");
  public static final SecurityMonitoringScheduledRuleFailureReason INTERNAL_ERROR =
      new SecurityMonitoringScheduledRuleFailureReason("internal_error");
  public static final SecurityMonitoringScheduledRuleFailureReason UNKNOWN =
      new SecurityMonitoringScheduledRuleFailureReason("unknown");

  SecurityMonitoringScheduledRuleFailureReason(String value) {
    super(value, allowedValues);
  }

  public static class SecurityMonitoringScheduledRuleFailureReasonSerializer
      extends StdSerializer<SecurityMonitoringScheduledRuleFailureReason> {
    public SecurityMonitoringScheduledRuleFailureReasonSerializer(
        Class<SecurityMonitoringScheduledRuleFailureReason> t) {
      super(t);
    }

    public SecurityMonitoringScheduledRuleFailureReasonSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityMonitoringScheduledRuleFailureReason value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityMonitoringScheduledRuleFailureReason fromValue(String value) {
    return new SecurityMonitoringScheduledRuleFailureReason(value);
  }
}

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
 * The lowest signal severity that Bits Security Analyst investigates automatically. It is <code>
 * medium</code> until the organization changes it, and goes back to <code>medium</code> when Bits
 * Security Analyst is turned off. It does not turn on any detection rule: a lower severity adds
 * investigations only for rules that Bits Security Analyst is already turned on for. The query
 * filter and the supported sources still apply. It does not apply to investigations started by a
 * person or through the API.
 */
@JsonSerialize(using = SecurityAgentMinimumSeverity.SecurityAgentMinimumSeveritySerializer.class)
public class SecurityAgentMinimumSeverity extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("info", "low", "medium", "high", "critical"));

  public static final SecurityAgentMinimumSeverity INFO = new SecurityAgentMinimumSeverity("info");
  public static final SecurityAgentMinimumSeverity LOW = new SecurityAgentMinimumSeverity("low");
  public static final SecurityAgentMinimumSeverity MEDIUM =
      new SecurityAgentMinimumSeverity("medium");
  public static final SecurityAgentMinimumSeverity HIGH = new SecurityAgentMinimumSeverity("high");
  public static final SecurityAgentMinimumSeverity CRITICAL =
      new SecurityAgentMinimumSeverity("critical");

  SecurityAgentMinimumSeverity(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentMinimumSeveritySerializer
      extends StdSerializer<SecurityAgentMinimumSeverity> {
    public SecurityAgentMinimumSeveritySerializer(Class<SecurityAgentMinimumSeverity> t) {
      super(t);
    }

    public SecurityAgentMinimumSeveritySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentMinimumSeverity value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentMinimumSeverity fromValue(String value) {
    return new SecurityAgentMinimumSeverity(value);
  }
}

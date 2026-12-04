/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.codesecurity.v2.model;

import com.datadog.api.client.core.ModelEnum;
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
 * The severity of the findings that the rule reports. - <code>critical</code>: The highest
 * severity. - <code>high</code>: The second highest severity. - <code>medium</code>: The middle
 * severity. - <code>low</code>: The second lowest severity. - <code>info</code>: The lowest
 * severity, for informational findings.
 */
@JsonSerialize(using = SecurityIaCCustomRuleSeverity.SecurityIaCCustomRuleSeveritySerializer.class)
public class SecurityIaCCustomRuleSeverity extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("critical", "high", "medium", "low", "info"));

  public static final SecurityIaCCustomRuleSeverity CRITICAL =
      new SecurityIaCCustomRuleSeverity("critical");
  public static final SecurityIaCCustomRuleSeverity HIGH =
      new SecurityIaCCustomRuleSeverity("high");
  public static final SecurityIaCCustomRuleSeverity MEDIUM =
      new SecurityIaCCustomRuleSeverity("medium");
  public static final SecurityIaCCustomRuleSeverity LOW = new SecurityIaCCustomRuleSeverity("low");
  public static final SecurityIaCCustomRuleSeverity INFO =
      new SecurityIaCCustomRuleSeverity("info");

  SecurityIaCCustomRuleSeverity(String value) {
    super(value, allowedValues);
  }

  public static class SecurityIaCCustomRuleSeveritySerializer
      extends StdSerializer<SecurityIaCCustomRuleSeverity> {
    public SecurityIaCCustomRuleSeveritySerializer(Class<SecurityIaCCustomRuleSeverity> t) {
      super(t);
    }

    public SecurityIaCCustomRuleSeveritySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityIaCCustomRuleSeverity value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityIaCCustomRuleSeverity fromValue(String value) {
    return new SecurityIaCCustomRuleSeverity(value);
  }
}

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

/** The rule health resource type. The value is always <code>rule_health</code>. */
@JsonSerialize(
    using = SecurityMonitoringRuleHealthType.SecurityMonitoringRuleHealthTypeSerializer.class)
public class SecurityMonitoringRuleHealthType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("rule_health"));

  public static final SecurityMonitoringRuleHealthType RULE_HEALTH =
      new SecurityMonitoringRuleHealthType("rule_health");

  SecurityMonitoringRuleHealthType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityMonitoringRuleHealthTypeSerializer
      extends StdSerializer<SecurityMonitoringRuleHealthType> {
    public SecurityMonitoringRuleHealthTypeSerializer(Class<SecurityMonitoringRuleHealthType> t) {
      super(t);
    }

    public SecurityMonitoringRuleHealthTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityMonitoringRuleHealthType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityMonitoringRuleHealthType fromValue(String value) {
    return new SecurityMonitoringRuleHealthType(value);
  }
}

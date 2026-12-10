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

/** The rule hygiene action resource type. The value is always <code>rule_hygiene_action</code>. */
@JsonSerialize(
    using =
        SecurityMonitoringRuleHygieneActionResourceType
            .SecurityMonitoringRuleHygieneActionResourceTypeSerializer.class)
public class SecurityMonitoringRuleHygieneActionResourceType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("rule_hygiene_action"));

  public static final SecurityMonitoringRuleHygieneActionResourceType RULE_HYGIENE_ACTION =
      new SecurityMonitoringRuleHygieneActionResourceType("rule_hygiene_action");

  SecurityMonitoringRuleHygieneActionResourceType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityMonitoringRuleHygieneActionResourceTypeSerializer
      extends StdSerializer<SecurityMonitoringRuleHygieneActionResourceType> {
    public SecurityMonitoringRuleHygieneActionResourceTypeSerializer(
        Class<SecurityMonitoringRuleHygieneActionResourceType> t) {
      super(t);
    }

    public SecurityMonitoringRuleHygieneActionResourceTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityMonitoringRuleHygieneActionResourceType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityMonitoringRuleHygieneActionResourceType fromValue(String value) {
    return new SecurityMonitoringRuleHygieneActionResourceType(value);
  }
}

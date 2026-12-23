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

/** The type of the resource. Always <code>security_agent_detection_rule</code>. */
@JsonSerialize(
    using = SecurityAgentDetectionRuleType.SecurityAgentDetectionRuleTypeSerializer.class)
public class SecurityAgentDetectionRuleType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("security_agent_detection_rule"));

  public static final SecurityAgentDetectionRuleType SECURITY_AGENT_DETECTION_RULE =
      new SecurityAgentDetectionRuleType("security_agent_detection_rule");

  SecurityAgentDetectionRuleType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentDetectionRuleTypeSerializer
      extends StdSerializer<SecurityAgentDetectionRuleType> {
    public SecurityAgentDetectionRuleTypeSerializer(Class<SecurityAgentDetectionRuleType> t) {
      super(t);
    }

    public SecurityAgentDetectionRuleTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentDetectionRuleType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentDetectionRuleType fromValue(String value) {
    return new SecurityAgentDetectionRuleType(value);
  }
}

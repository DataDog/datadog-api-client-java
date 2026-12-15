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

/** The type of the resource. The value is always <code>iac_custom_rules</code>. */
@JsonSerialize(using = SecurityIaCCustomRuleType.SecurityIaCCustomRuleTypeSerializer.class)
public class SecurityIaCCustomRuleType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("iac_custom_rules"));

  public static final SecurityIaCCustomRuleType IAC_CUSTOM_RULES =
      new SecurityIaCCustomRuleType("iac_custom_rules");

  SecurityIaCCustomRuleType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityIaCCustomRuleTypeSerializer
      extends StdSerializer<SecurityIaCCustomRuleType> {
    public SecurityIaCCustomRuleTypeSerializer(Class<SecurityIaCCustomRuleType> t) {
      super(t);
    }

    public SecurityIaCCustomRuleTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityIaCCustomRuleType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityIaCCustomRuleType fromValue(String value) {
    return new SecurityIaCCustomRuleType(value);
  }
}

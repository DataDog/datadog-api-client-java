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

/** The type of the result. The value is always <code>iac_custom_rule_validation_result</code>. */
@JsonSerialize(
    using =
        SecurityIaCCustomRuleValidationResultType
            .SecurityIaCCustomRuleValidationResultTypeSerializer.class)
public class SecurityIaCCustomRuleValidationResultType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("iac_custom_rule_validation_result"));

  public static final SecurityIaCCustomRuleValidationResultType IAC_CUSTOM_RULE_VALIDATION_RESULT =
      new SecurityIaCCustomRuleValidationResultType("iac_custom_rule_validation_result");

  SecurityIaCCustomRuleValidationResultType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityIaCCustomRuleValidationResultTypeSerializer
      extends StdSerializer<SecurityIaCCustomRuleValidationResultType> {
    public SecurityIaCCustomRuleValidationResultTypeSerializer(
        Class<SecurityIaCCustomRuleValidationResultType> t) {
      super(t);
    }

    public SecurityIaCCustomRuleValidationResultTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityIaCCustomRuleValidationResultType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityIaCCustomRuleValidationResultType fromValue(String value) {
    return new SecurityIaCCustomRuleValidationResultType(value);
  }
}

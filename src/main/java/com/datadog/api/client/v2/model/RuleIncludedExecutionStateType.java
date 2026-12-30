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

/** The JSON:API type for a rule execution state. */
@JsonSerialize(
    using = RuleIncludedExecutionStateType.RuleIncludedExecutionStateTypeSerializer.class)
public class RuleIncludedExecutionStateType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("execution_state"));

  public static final RuleIncludedExecutionStateType EXECUTION_STATE =
      new RuleIncludedExecutionStateType("execution_state");

  RuleIncludedExecutionStateType(String value) {
    super(value, allowedValues);
  }

  public static class RuleIncludedExecutionStateTypeSerializer
      extends StdSerializer<RuleIncludedExecutionStateType> {
    public RuleIncludedExecutionStateTypeSerializer(Class<RuleIncludedExecutionStateType> t) {
      super(t);
    }

    public RuleIncludedExecutionStateTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RuleIncludedExecutionStateType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RuleIncludedExecutionStateType fromValue(String value) {
    return new RuleIncludedExecutionStateType(value);
  }
}

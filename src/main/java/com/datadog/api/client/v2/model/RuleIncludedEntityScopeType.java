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

/** The JSON:API type for a legacy rule scope. */
@JsonSerialize(using = RuleIncludedEntityScopeType.RuleIncludedEntityScopeTypeSerializer.class)
public class RuleIncludedEntityScopeType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("entity-scope"));

  public static final RuleIncludedEntityScopeType ENTITY_SCOPE =
      new RuleIncludedEntityScopeType("entity-scope");

  RuleIncludedEntityScopeType(String value) {
    super(value, allowedValues);
  }

  public static class RuleIncludedEntityScopeTypeSerializer
      extends StdSerializer<RuleIncludedEntityScopeType> {
    public RuleIncludedEntityScopeTypeSerializer(Class<RuleIncludedEntityScopeType> t) {
      super(t);
    }

    public RuleIncludedEntityScopeTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RuleIncludedEntityScopeType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RuleIncludedEntityScopeType fromValue(String value) {
    return new RuleIncludedEntityScopeType(value);
  }
}

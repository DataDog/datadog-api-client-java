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
 * How the rule is evaluated. <code>ddsql</code> evaluates the DDSQL query in <code>
 * policy_definition</code>. <code>manual</code> takes its outcomes from a linked workflow or from
 * the outcomes API, and must be sent without <code>policy_definition</code>. <code>policy_type
 * </code> and <code>policy_definition</code> go together: send both for a <code>ddsql</code> rule,
 * and an invalid query returns 400. On create, only <code>ddsql</code> is accepted. To create a
 * manual rule, omit <code>policy_type</code> and <code>policy_definition</code>. On update,
 * omitting both keeps the stored policy, and <code>manual</code> removes the DDSQL query.
 */
@JsonSerialize(using = RulePolicyType.RulePolicyTypeSerializer.class)
public class RulePolicyType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("ddsql", "manual"));

  public static final RulePolicyType DDSQL = new RulePolicyType("ddsql");
  public static final RulePolicyType MANUAL = new RulePolicyType("manual");

  RulePolicyType(String value) {
    super(value, allowedValues);
  }

  public static class RulePolicyTypeSerializer extends StdSerializer<RulePolicyType> {
    public RulePolicyTypeSerializer(Class<RulePolicyType> t) {
      super(t);
    }

    public RulePolicyTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(RulePolicyType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RulePolicyType fromValue(String value) {
    return new RulePolicyType(value);
  }
}

/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.incidentresponse.v2.model;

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
 * Indicates that the action pages an escalation policy. This action can be set once per routing
 * rule item, and is mutually exclusive with the top-level <code>policy_id</code> field on the
 * routing rule.
 */
@JsonSerialize(
    using =
        RoutingRuleEscalationPolicyActionType.RoutingRuleEscalationPolicyActionTypeSerializer.class)
public class RoutingRuleEscalationPolicyActionType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("escalation_policy"));

  public static final RoutingRuleEscalationPolicyActionType ESCALATION_POLICY =
      new RoutingRuleEscalationPolicyActionType("escalation_policy");

  RoutingRuleEscalationPolicyActionType(String value) {
    super(value, allowedValues);
  }

  public static class RoutingRuleEscalationPolicyActionTypeSerializer
      extends StdSerializer<RoutingRuleEscalationPolicyActionType> {
    public RoutingRuleEscalationPolicyActionTypeSerializer(
        Class<RoutingRuleEscalationPolicyActionType> t) {
      super(t);
    }

    public RoutingRuleEscalationPolicyActionTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RoutingRuleEscalationPolicyActionType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RoutingRuleEscalationPolicyActionType fromValue(String value) {
    return new RoutingRuleEscalationPolicyActionType(value);
  }
}

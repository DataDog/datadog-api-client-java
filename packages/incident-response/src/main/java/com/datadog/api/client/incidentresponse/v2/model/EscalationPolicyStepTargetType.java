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
 * Specifies the type of escalation target: <code>users</code>, <code>schedules</code>, <code>teams
 * </code>, or <code>agent</code>. The <code>agent</code> target is in preview and is subject to
 * change. Contact <a href="https://docs.datadoghq.com/help/">Datadog Support</a> for access. An
 * agent must be the only target in the first step and must be followed by a human escalation step.
 */
@JsonSerialize(
    using = EscalationPolicyStepTargetType.EscalationPolicyStepTargetTypeSerializer.class)
public class EscalationPolicyStepTargetType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("users", "schedules", "teams", "agent"));

  public static final EscalationPolicyStepTargetType USERS =
      new EscalationPolicyStepTargetType("users");
  public static final EscalationPolicyStepTargetType SCHEDULES =
      new EscalationPolicyStepTargetType("schedules");
  public static final EscalationPolicyStepTargetType TEAMS =
      new EscalationPolicyStepTargetType("teams");
  public static final EscalationPolicyStepTargetType AGENT =
      new EscalationPolicyStepTargetType("agent");

  EscalationPolicyStepTargetType(String value) {
    super(value, allowedValues);
  }

  public static class EscalationPolicyStepTargetTypeSerializer
      extends StdSerializer<EscalationPolicyStepTargetType> {
    public EscalationPolicyStepTargetTypeSerializer(Class<EscalationPolicyStepTargetType> t) {
      super(t);
    }

    public EscalationPolicyStepTargetTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        EscalationPolicyStepTargetType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static EscalationPolicyStepTargetType fromValue(String value) {
    return new EscalationPolicyStepTargetType(value);
  }
}

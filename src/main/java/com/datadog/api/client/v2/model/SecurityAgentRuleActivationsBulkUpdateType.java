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

/** Resource type for bulk updating Bits Security Analyst detection rule activations. */
@JsonSerialize(
    using =
        SecurityAgentRuleActivationsBulkUpdateType
            .SecurityAgentRuleActivationsBulkUpdateTypeSerializer.class)
public class SecurityAgentRuleActivationsBulkUpdateType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("rule_activations_bulk_update"));

  public static final SecurityAgentRuleActivationsBulkUpdateType RULE_ACTIVATIONS_BULK_UPDATE =
      new SecurityAgentRuleActivationsBulkUpdateType("rule_activations_bulk_update");

  SecurityAgentRuleActivationsBulkUpdateType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentRuleActivationsBulkUpdateTypeSerializer
      extends StdSerializer<SecurityAgentRuleActivationsBulkUpdateType> {
    public SecurityAgentRuleActivationsBulkUpdateTypeSerializer(
        Class<SecurityAgentRuleActivationsBulkUpdateType> t) {
      super(t);
    }

    public SecurityAgentRuleActivationsBulkUpdateTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentRuleActivationsBulkUpdateType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentRuleActivationsBulkUpdateType fromValue(String value) {
    return new SecurityAgentRuleActivationsBulkUpdateType(value);
  }
}

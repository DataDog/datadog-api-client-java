/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.deploymentgates.v2.model;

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

/** JSON:API type for a deployment gate rule evaluation. */
@JsonSerialize(
    using =
        DeploymentGateRuleEvaluationDataType.DeploymentGateRuleEvaluationDataTypeSerializer.class)
public class DeploymentGateRuleEvaluationDataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("deployment_gate_rule_evaluation"));

  public static final DeploymentGateRuleEvaluationDataType DEPLOYMENT_GATE_RULE_EVALUATION =
      new DeploymentGateRuleEvaluationDataType("deployment_gate_rule_evaluation");

  DeploymentGateRuleEvaluationDataType(String value) {
    super(value, allowedValues);
  }

  public static class DeploymentGateRuleEvaluationDataTypeSerializer
      extends StdSerializer<DeploymentGateRuleEvaluationDataType> {
    public DeploymentGateRuleEvaluationDataTypeSerializer(
        Class<DeploymentGateRuleEvaluationDataType> t) {
      super(t);
    }

    public DeploymentGateRuleEvaluationDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        DeploymentGateRuleEvaluationDataType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static DeploymentGateRuleEvaluationDataType fromValue(String value) {
    return new DeploymentGateRuleEvaluationDataType(value);
  }
}

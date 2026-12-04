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

/** JSON:API type for a deployment gate evaluation request. */
@JsonSerialize(
    using =
        DeploymentGatesEvaluationRequestDataType.DeploymentGatesEvaluationRequestDataTypeSerializer
            .class)
public class DeploymentGatesEvaluationRequestDataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("deployment_gates_evaluation_request"));

  public static final DeploymentGatesEvaluationRequestDataType DEPLOYMENT_GATES_EVALUATION_REQUEST =
      new DeploymentGatesEvaluationRequestDataType("deployment_gates_evaluation_request");

  DeploymentGatesEvaluationRequestDataType(String value) {
    super(value, allowedValues);
  }

  public static class DeploymentGatesEvaluationRequestDataTypeSerializer
      extends StdSerializer<DeploymentGatesEvaluationRequestDataType> {
    public DeploymentGatesEvaluationRequestDataTypeSerializer(
        Class<DeploymentGatesEvaluationRequestDataType> t) {
      super(t);
    }

    public DeploymentGatesEvaluationRequestDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        DeploymentGatesEvaluationRequestDataType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static DeploymentGatesEvaluationRequestDataType fromValue(String value) {
    return new DeploymentGatesEvaluationRequestDataType(value);
  }
}

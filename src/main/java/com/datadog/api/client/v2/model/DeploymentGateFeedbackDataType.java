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

/** JSON:API type for deployment gate evaluation feedback. */
@JsonSerialize(
    using = DeploymentGateFeedbackDataType.DeploymentGateFeedbackDataTypeSerializer.class)
public class DeploymentGateFeedbackDataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("deployment_gate_feedback"));

  public static final DeploymentGateFeedbackDataType DEPLOYMENT_GATE_FEEDBACK =
      new DeploymentGateFeedbackDataType("deployment_gate_feedback");

  DeploymentGateFeedbackDataType(String value) {
    super(value, allowedValues);
  }

  public static class DeploymentGateFeedbackDataTypeSerializer
      extends StdSerializer<DeploymentGateFeedbackDataType> {
    public DeploymentGateFeedbackDataTypeSerializer(Class<DeploymentGateFeedbackDataType> t) {
      super(t);
    }

    public DeploymentGateFeedbackDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        DeploymentGateFeedbackDataType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static DeploymentGateFeedbackDataType fromValue(String value) {
    return new DeploymentGateFeedbackDataType(value);
  }
}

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
 * User verdict on whether the gate or rule evaluation outcome was correct. - <code>correct</code>:
 * The evaluation outcome was accurate. - <code>incorrect</code>: The evaluation outcome was wrong
 * (for example, a false positive or false negative).
 */
@JsonSerialize(using = DeploymentGateFeedbackVerdict.DeploymentGateFeedbackVerdictSerializer.class)
public class DeploymentGateFeedbackVerdict extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("correct", "incorrect"));

  public static final DeploymentGateFeedbackVerdict CORRECT =
      new DeploymentGateFeedbackVerdict("correct");
  public static final DeploymentGateFeedbackVerdict INCORRECT =
      new DeploymentGateFeedbackVerdict("incorrect");

  DeploymentGateFeedbackVerdict(String value) {
    super(value, allowedValues);
  }

  public static class DeploymentGateFeedbackVerdictSerializer
      extends StdSerializer<DeploymentGateFeedbackVerdict> {
    public DeploymentGateFeedbackVerdictSerializer(Class<DeploymentGateFeedbackVerdict> t) {
      super(t);
    }

    public DeploymentGateFeedbackVerdictSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        DeploymentGateFeedbackVerdict value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static DeploymentGateFeedbackVerdict fromValue(String value) {
    return new DeploymentGateFeedbackVerdict(value);
  }
}

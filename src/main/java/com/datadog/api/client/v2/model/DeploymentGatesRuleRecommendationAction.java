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
 * The suggested follow-up action. - <code>rollback</code>: Roll the deployment back. - <code>
 * roll_forward</code>: Keep the deployment and ship a fix forward. - <code>none</code>: No
 * appropriate follow-up could be identified.
 */
@JsonSerialize(
    using =
        DeploymentGatesRuleRecommendationAction.DeploymentGatesRuleRecommendationActionSerializer
            .class)
public class DeploymentGatesRuleRecommendationAction extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("rollback", "roll_forward", "none"));

  public static final DeploymentGatesRuleRecommendationAction ROLLBACK =
      new DeploymentGatesRuleRecommendationAction("rollback");
  public static final DeploymentGatesRuleRecommendationAction ROLL_FORWARD =
      new DeploymentGatesRuleRecommendationAction("roll_forward");
  public static final DeploymentGatesRuleRecommendationAction NONE =
      new DeploymentGatesRuleRecommendationAction("none");

  DeploymentGatesRuleRecommendationAction(String value) {
    super(value, allowedValues);
  }

  public static class DeploymentGatesRuleRecommendationActionSerializer
      extends StdSerializer<DeploymentGatesRuleRecommendationAction> {
    public DeploymentGatesRuleRecommendationActionSerializer(
        Class<DeploymentGatesRuleRecommendationAction> t) {
      super(t);
    }

    public DeploymentGatesRuleRecommendationActionSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        DeploymentGatesRuleRecommendationAction value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static DeploymentGatesRuleRecommendationAction fromValue(String value) {
    return new DeploymentGatesRuleRecommendationAction(value);
  }
}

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
 * Notification context associated with the feedback. - <code>blocking</code>: A blocking gate
 * evaluation failure. - <code>dry_run</code>: A gate evaluated in dry-run mode. - <code>shadow
 * </code>: A shadow rule evaluation. - <code>dry_run_rule_failure</code>: A dry-run rule failure on
 * an evaluation where the gate itself did not fail.
 */
@JsonSerialize(
    using =
        DeploymentGateFeedbackNotificationKind.DeploymentGateFeedbackNotificationKindSerializer
            .class)
public class DeploymentGateFeedbackNotificationKind extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("blocking", "dry_run", "shadow", "dry_run_rule_failure"));

  public static final DeploymentGateFeedbackNotificationKind BLOCKING =
      new DeploymentGateFeedbackNotificationKind("blocking");
  public static final DeploymentGateFeedbackNotificationKind DRY_RUN =
      new DeploymentGateFeedbackNotificationKind("dry_run");
  public static final DeploymentGateFeedbackNotificationKind SHADOW =
      new DeploymentGateFeedbackNotificationKind("shadow");
  public static final DeploymentGateFeedbackNotificationKind DRY_RUN_RULE_FAILURE =
      new DeploymentGateFeedbackNotificationKind("dry_run_rule_failure");

  DeploymentGateFeedbackNotificationKind(String value) {
    super(value, allowedValues);
  }

  public static class DeploymentGateFeedbackNotificationKindSerializer
      extends StdSerializer<DeploymentGateFeedbackNotificationKind> {
    public DeploymentGateFeedbackNotificationKindSerializer(
        Class<DeploymentGateFeedbackNotificationKind> t) {
      super(t);
    }

    public DeploymentGateFeedbackNotificationKindSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        DeploymentGateFeedbackNotificationKind value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static DeploymentGateFeedbackNotificationKind fromValue(String value) {
    return new DeploymentGateFeedbackNotificationKind(value);
  }
}

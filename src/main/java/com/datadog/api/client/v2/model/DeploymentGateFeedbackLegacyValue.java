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
 * Legacy feedback alias accepted when <code>verdict</code> is omitted. - <code>accurate</code>:
 * Maps to <code>correct</code>. - <code>false_positive</code>: Maps to <code>incorrect</code>.
 */
@JsonSerialize(
    using = DeploymentGateFeedbackLegacyValue.DeploymentGateFeedbackLegacyValueSerializer.class)
public class DeploymentGateFeedbackLegacyValue extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("accurate", "false_positive"));

  public static final DeploymentGateFeedbackLegacyValue ACCURATE =
      new DeploymentGateFeedbackLegacyValue("accurate");
  public static final DeploymentGateFeedbackLegacyValue FALSE_POSITIVE =
      new DeploymentGateFeedbackLegacyValue("false_positive");

  DeploymentGateFeedbackLegacyValue(String value) {
    super(value, allowedValues);
  }

  public static class DeploymentGateFeedbackLegacyValueSerializer
      extends StdSerializer<DeploymentGateFeedbackLegacyValue> {
    public DeploymentGateFeedbackLegacyValueSerializer(Class<DeploymentGateFeedbackLegacyValue> t) {
      super(t);
    }

    public DeploymentGateFeedbackLegacyValueSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        DeploymentGateFeedbackLegacyValue value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static DeploymentGateFeedbackLegacyValue fromValue(String value) {
    return new DeploymentGateFeedbackLegacyValue(value);
  }
}

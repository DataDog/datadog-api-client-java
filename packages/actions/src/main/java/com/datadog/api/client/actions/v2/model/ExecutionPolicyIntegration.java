/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.actions.v2.model;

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

/** The integration the action pattern applies to. */
@JsonSerialize(using = ExecutionPolicyIntegration.ExecutionPolicyIntegrationSerializer.class)
public class ExecutionPolicyIntegration extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "INTEGRATION_KUBERNETES",
              "INTEGRATION_SCRIPT",
              "INTEGRATION_REMOTE_ACTION",
              "INTEGRATION_SLACK",
              "INTEGRATION_AWS",
              "INTEGRATION_AZURE"));

  public static final ExecutionPolicyIntegration INTEGRATION_KUBERNETES =
      new ExecutionPolicyIntegration("INTEGRATION_KUBERNETES");
  public static final ExecutionPolicyIntegration INTEGRATION_SCRIPT =
      new ExecutionPolicyIntegration("INTEGRATION_SCRIPT");
  public static final ExecutionPolicyIntegration INTEGRATION_REMOTE_ACTION =
      new ExecutionPolicyIntegration("INTEGRATION_REMOTE_ACTION");
  public static final ExecutionPolicyIntegration INTEGRATION_SLACK =
      new ExecutionPolicyIntegration("INTEGRATION_SLACK");
  public static final ExecutionPolicyIntegration INTEGRATION_AWS =
      new ExecutionPolicyIntegration("INTEGRATION_AWS");
  public static final ExecutionPolicyIntegration INTEGRATION_AZURE =
      new ExecutionPolicyIntegration("INTEGRATION_AZURE");

  ExecutionPolicyIntegration(String value) {
    super(value, allowedValues);
  }

  public static class ExecutionPolicyIntegrationSerializer
      extends StdSerializer<ExecutionPolicyIntegration> {
    public ExecutionPolicyIntegrationSerializer(Class<ExecutionPolicyIntegration> t) {
      super(t);
    }

    public ExecutionPolicyIntegrationSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ExecutionPolicyIntegration value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ExecutionPolicyIntegration fromValue(String value) {
    return new ExecutionPolicyIntegration(value);
  }
}

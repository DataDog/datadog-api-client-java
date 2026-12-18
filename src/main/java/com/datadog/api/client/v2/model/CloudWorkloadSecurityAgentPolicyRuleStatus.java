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
 * The status of the rule in the policy. Setting <code>blocking</code>, or enabling a rule that has
 * a <code>kill</code> or <code>network_filter</code> action, requires the <code>
 * security_monitoring_cws_agent_rules_actions</code> permission.
 */
@JsonSerialize(
    using =
        CloudWorkloadSecurityAgentPolicyRuleStatus
            .CloudWorkloadSecurityAgentPolicyRuleStatusSerializer.class)
public class CloudWorkloadSecurityAgentPolicyRuleStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("monitoring", "disabled", "blocking"));

  public static final CloudWorkloadSecurityAgentPolicyRuleStatus MONITORING =
      new CloudWorkloadSecurityAgentPolicyRuleStatus("monitoring");
  public static final CloudWorkloadSecurityAgentPolicyRuleStatus DISABLED =
      new CloudWorkloadSecurityAgentPolicyRuleStatus("disabled");
  public static final CloudWorkloadSecurityAgentPolicyRuleStatus BLOCKING =
      new CloudWorkloadSecurityAgentPolicyRuleStatus("blocking");

  CloudWorkloadSecurityAgentPolicyRuleStatus(String value) {
    super(value, allowedValues);
  }

  public static class CloudWorkloadSecurityAgentPolicyRuleStatusSerializer
      extends StdSerializer<CloudWorkloadSecurityAgentPolicyRuleStatus> {
    public CloudWorkloadSecurityAgentPolicyRuleStatusSerializer(
        Class<CloudWorkloadSecurityAgentPolicyRuleStatus> t) {
      super(t);
    }

    public CloudWorkloadSecurityAgentPolicyRuleStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CloudWorkloadSecurityAgentPolicyRuleStatus value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CloudWorkloadSecurityAgentPolicyRuleStatus fromValue(String value) {
    return new CloudWorkloadSecurityAgentPolicyRuleStatus(value);
  }
}

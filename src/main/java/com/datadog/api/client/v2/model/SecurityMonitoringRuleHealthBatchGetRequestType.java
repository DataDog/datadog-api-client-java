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
 * The batch rule health request resource type. The value is always <code>
 * batch_get_rule_health_request</code>.
 */
@JsonSerialize(
    using =
        SecurityMonitoringRuleHealthBatchGetRequestType
            .SecurityMonitoringRuleHealthBatchGetRequestTypeSerializer.class)
public class SecurityMonitoringRuleHealthBatchGetRequestType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("batch_get_rule_health_request"));

  public static final SecurityMonitoringRuleHealthBatchGetRequestType
      BATCH_GET_RULE_HEALTH_REQUEST =
          new SecurityMonitoringRuleHealthBatchGetRequestType("batch_get_rule_health_request");

  SecurityMonitoringRuleHealthBatchGetRequestType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityMonitoringRuleHealthBatchGetRequestTypeSerializer
      extends StdSerializer<SecurityMonitoringRuleHealthBatchGetRequestType> {
    public SecurityMonitoringRuleHealthBatchGetRequestTypeSerializer(
        Class<SecurityMonitoringRuleHealthBatchGetRequestType> t) {
      super(t);
    }

    public SecurityMonitoringRuleHealthBatchGetRequestTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityMonitoringRuleHealthBatchGetRequestType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityMonitoringRuleHealthBatchGetRequestType fromValue(String value) {
    return new SecurityMonitoringRuleHealthBatchGetRequestType(value);
  }
}

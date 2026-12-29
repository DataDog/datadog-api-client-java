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
 * Result of the last attempt to sync the Datadog monitor with this rule. <code>rejected</code>
 * means Datadog refused the change, for example because of the organization's monitor tag policy,
 * so the monitor doesn't reflect the latest saved rule. Saving the rule again retries the sync.
 * Absent until the first attempt is recorded.
 */
@JsonSerialize(using = AiGatewayMonitorStatus.AiGatewayMonitorStatusSerializer.class)
public class AiGatewayMonitorStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("ok", "rejected"));

  public static final AiGatewayMonitorStatus OK = new AiGatewayMonitorStatus("ok");
  public static final AiGatewayMonitorStatus REJECTED = new AiGatewayMonitorStatus("rejected");

  AiGatewayMonitorStatus(String value) {
    super(value, allowedValues);
  }

  public static class AiGatewayMonitorStatusSerializer
      extends StdSerializer<AiGatewayMonitorStatus> {
    public AiGatewayMonitorStatusSerializer(Class<AiGatewayMonitorStatus> t) {
      super(t);
    }

    public AiGatewayMonitorStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        AiGatewayMonitorStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static AiGatewayMonitorStatus fromValue(String value) {
    return new AiGatewayMonitorStatus(value);
  }
}

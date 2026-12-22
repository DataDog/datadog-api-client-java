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
 * A route paused with <code>decision_provider_removed</code> needs a replacement decision provider.
 * A route paused with <code>unsupported_ordering</code> needs a supported routing order. Saving a
 * valid routing configuration resumes the route.
 */
@JsonSerialize(using = AiGatewayRoutingRepairReason.AiGatewayRoutingRepairReasonSerializer.class)
public class AiGatewayRoutingRepairReason extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("decision_provider_removed", "unsupported_ordering"));

  public static final AiGatewayRoutingRepairReason DECISION_PROVIDER_REMOVED =
      new AiGatewayRoutingRepairReason("decision_provider_removed");
  public static final AiGatewayRoutingRepairReason UNSUPPORTED_ORDERING =
      new AiGatewayRoutingRepairReason("unsupported_ordering");

  AiGatewayRoutingRepairReason(String value) {
    super(value, allowedValues);
  }

  public static class AiGatewayRoutingRepairReasonSerializer
      extends StdSerializer<AiGatewayRoutingRepairReason> {
    public AiGatewayRoutingRepairReasonSerializer(Class<AiGatewayRoutingRepairReason> t) {
      super(t);
    }

    public AiGatewayRoutingRepairReasonSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        AiGatewayRoutingRepairReason value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static AiGatewayRoutingRepairReason fromValue(String value) {
    return new AiGatewayRoutingRepairReason(value);
  }
}

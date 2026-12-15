/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.aigateway.v2.model;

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

/**
 * Provider HTTP status that the routing rule falls back on, in addition to the statuses the gateway
 * already retries. Only statuses the gateway otherwise returns to the caller can be listed.
 */
@JsonSerialize(
    using =
        AiGatewayRoutingRuleFallbackStatusCode.AiGatewayRoutingRuleFallbackStatusCodeSerializer
            .class)
public class AiGatewayRoutingRuleFallbackStatusCode extends ModelEnum<Integer> {

  private static final Set<Integer> allowedValues =
      new HashSet<Integer>(Arrays.asList(400, 404, 409, 413, 422));

  public static final AiGatewayRoutingRuleFallbackStatusCode BAD_REQUEST =
      new AiGatewayRoutingRuleFallbackStatusCode(400);
  public static final AiGatewayRoutingRuleFallbackStatusCode NOT_FOUND =
      new AiGatewayRoutingRuleFallbackStatusCode(404);
  public static final AiGatewayRoutingRuleFallbackStatusCode CONFLICT =
      new AiGatewayRoutingRuleFallbackStatusCode(409);
  public static final AiGatewayRoutingRuleFallbackStatusCode PAYLOAD_TOO_LARGE =
      new AiGatewayRoutingRuleFallbackStatusCode(413);
  public static final AiGatewayRoutingRuleFallbackStatusCode UNPROCESSABLE_ENTITY =
      new AiGatewayRoutingRuleFallbackStatusCode(422);

  AiGatewayRoutingRuleFallbackStatusCode(Integer value) {
    super(value, allowedValues);
  }

  public static class AiGatewayRoutingRuleFallbackStatusCodeSerializer
      extends StdSerializer<AiGatewayRoutingRuleFallbackStatusCode> {
    public AiGatewayRoutingRuleFallbackStatusCodeSerializer(
        Class<AiGatewayRoutingRuleFallbackStatusCode> t) {
      super(t);
    }

    public AiGatewayRoutingRuleFallbackStatusCodeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        AiGatewayRoutingRuleFallbackStatusCode value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static AiGatewayRoutingRuleFallbackStatusCode fromValue(Integer value) {
    return new AiGatewayRoutingRuleFallbackStatusCode(value);
  }
}

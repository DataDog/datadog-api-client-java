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

/** Custom pricing source type. */
@JsonSerialize(
    using =
        AiGatewayModelPricingCustomRequestSourceType
            .AiGatewayModelPricingCustomRequestSourceTypeSerializer.class)
public class AiGatewayModelPricingCustomRequestSourceType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("custom"));

  public static final AiGatewayModelPricingCustomRequestSourceType CUSTOM =
      new AiGatewayModelPricingCustomRequestSourceType("custom");

  AiGatewayModelPricingCustomRequestSourceType(String value) {
    super(value, allowedValues);
  }

  public static class AiGatewayModelPricingCustomRequestSourceTypeSerializer
      extends StdSerializer<AiGatewayModelPricingCustomRequestSourceType> {
    public AiGatewayModelPricingCustomRequestSourceTypeSerializer(
        Class<AiGatewayModelPricingCustomRequestSourceType> t) {
      super(t);
    }

    public AiGatewayModelPricingCustomRequestSourceTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        AiGatewayModelPricingCustomRequestSourceType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static AiGatewayModelPricingCustomRequestSourceType fromValue(String value) {
    return new AiGatewayModelPricingCustomRequestSourceType(value);
  }
}

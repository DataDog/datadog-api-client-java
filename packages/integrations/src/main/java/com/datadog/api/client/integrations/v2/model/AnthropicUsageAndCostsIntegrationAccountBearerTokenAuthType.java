/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.integrations.v2.model;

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

/** The authentication method type. */
@JsonSerialize(
    using =
        AnthropicUsageAndCostsIntegrationAccountBearerTokenAuthType
            .AnthropicUsageAndCostsIntegrationAccountBearerTokenAuthTypeSerializer.class)
public class AnthropicUsageAndCostsIntegrationAccountBearerTokenAuthType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("bearer_token"));

  public static final AnthropicUsageAndCostsIntegrationAccountBearerTokenAuthType BEARER_TOKEN =
      new AnthropicUsageAndCostsIntegrationAccountBearerTokenAuthType("bearer_token");

  AnthropicUsageAndCostsIntegrationAccountBearerTokenAuthType(String value) {
    super(value, allowedValues);
  }

  public static class AnthropicUsageAndCostsIntegrationAccountBearerTokenAuthTypeSerializer
      extends StdSerializer<AnthropicUsageAndCostsIntegrationAccountBearerTokenAuthType> {
    public AnthropicUsageAndCostsIntegrationAccountBearerTokenAuthTypeSerializer(
        Class<AnthropicUsageAndCostsIntegrationAccountBearerTokenAuthType> t) {
      super(t);
    }

    public AnthropicUsageAndCostsIntegrationAccountBearerTokenAuthTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        AnthropicUsageAndCostsIntegrationAccountBearerTokenAuthType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static AnthropicUsageAndCostsIntegrationAccountBearerTokenAuthType fromValue(
      String value) {
    return new AnthropicUsageAndCostsIntegrationAccountBearerTokenAuthType(value);
  }
}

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
        OpenAIAuditLogsIntegrationAccountBearerTokenAuthType
            .OpenAIAuditLogsIntegrationAccountBearerTokenAuthTypeSerializer.class)
public class OpenAIAuditLogsIntegrationAccountBearerTokenAuthType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("bearer_token"));

  public static final OpenAIAuditLogsIntegrationAccountBearerTokenAuthType BEARER_TOKEN =
      new OpenAIAuditLogsIntegrationAccountBearerTokenAuthType("bearer_token");

  OpenAIAuditLogsIntegrationAccountBearerTokenAuthType(String value) {
    super(value, allowedValues);
  }

  public static class OpenAIAuditLogsIntegrationAccountBearerTokenAuthTypeSerializer
      extends StdSerializer<OpenAIAuditLogsIntegrationAccountBearerTokenAuthType> {
    public OpenAIAuditLogsIntegrationAccountBearerTokenAuthTypeSerializer(
        Class<OpenAIAuditLogsIntegrationAccountBearerTokenAuthType> t) {
      super(t);
    }

    public OpenAIAuditLogsIntegrationAccountBearerTokenAuthTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        OpenAIAuditLogsIntegrationAccountBearerTokenAuthType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static OpenAIAuditLogsIntegrationAccountBearerTokenAuthType fromValue(String value) {
    return new OpenAIAuditLogsIntegrationAccountBearerTokenAuthType(value);
  }
}

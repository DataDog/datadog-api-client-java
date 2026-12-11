/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securitydetection.v2.model;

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

/** The type of external source that provides entities to Cloud SIEM. */
@JsonSerialize(
    using = SecurityMonitoringIntegrationType.SecurityMonitoringIntegrationTypeSerializer.class)
public class SecurityMonitoringIntegrationType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "GOOGLE_WORKSPACE",
              "OKTA",
              "ENTRA_ID",
              "AWS_IDENTITY_CENTER",
              "CROWDSTRIKE",
              "SENTINELONE"));

  public static final SecurityMonitoringIntegrationType GOOGLE_WORKSPACE =
      new SecurityMonitoringIntegrationType("GOOGLE_WORKSPACE");
  public static final SecurityMonitoringIntegrationType OKTA =
      new SecurityMonitoringIntegrationType("OKTA");
  public static final SecurityMonitoringIntegrationType ENTRA_ID =
      new SecurityMonitoringIntegrationType("ENTRA_ID");
  public static final SecurityMonitoringIntegrationType AWS_IDENTITY_CENTER =
      new SecurityMonitoringIntegrationType("AWS_IDENTITY_CENTER");
  public static final SecurityMonitoringIntegrationType CROWDSTRIKE =
      new SecurityMonitoringIntegrationType("CROWDSTRIKE");
  public static final SecurityMonitoringIntegrationType SENTINELONE =
      new SecurityMonitoringIntegrationType("SENTINELONE");

  SecurityMonitoringIntegrationType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityMonitoringIntegrationTypeSerializer
      extends StdSerializer<SecurityMonitoringIntegrationType> {
    public SecurityMonitoringIntegrationTypeSerializer(Class<SecurityMonitoringIntegrationType> t) {
      super(t);
    }

    public SecurityMonitoringIntegrationTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityMonitoringIntegrationType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityMonitoringIntegrationType fromValue(String value) {
    return new SecurityMonitoringIntegrationType(value);
  }
}

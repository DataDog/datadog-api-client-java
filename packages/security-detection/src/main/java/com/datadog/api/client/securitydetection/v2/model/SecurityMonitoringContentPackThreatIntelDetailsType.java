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

/** Type for threat intelligence content pack details. */
@JsonSerialize(
    using =
        SecurityMonitoringContentPackThreatIntelDetailsType
            .SecurityMonitoringContentPackThreatIntelDetailsTypeSerializer.class)
public class SecurityMonitoringContentPackThreatIntelDetailsType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("threat_intel"));

  public static final SecurityMonitoringContentPackThreatIntelDetailsType THREAT_INTEL =
      new SecurityMonitoringContentPackThreatIntelDetailsType("threat_intel");

  SecurityMonitoringContentPackThreatIntelDetailsType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityMonitoringContentPackThreatIntelDetailsTypeSerializer
      extends StdSerializer<SecurityMonitoringContentPackThreatIntelDetailsType> {
    public SecurityMonitoringContentPackThreatIntelDetailsTypeSerializer(
        Class<SecurityMonitoringContentPackThreatIntelDetailsType> t) {
      super(t);
    }

    public SecurityMonitoringContentPackThreatIntelDetailsTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityMonitoringContentPackThreatIntelDetailsType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityMonitoringContentPackThreatIntelDetailsType fromValue(String value) {
    return new SecurityMonitoringContentPackThreatIntelDetailsType(value);
  }
}

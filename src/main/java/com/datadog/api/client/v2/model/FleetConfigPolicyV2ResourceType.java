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

/** The type of the configuration policy resource. */
@JsonSerialize(
    using = FleetConfigPolicyV2ResourceType.FleetConfigPolicyV2ResourceTypeSerializer.class)
public class FleetConfigPolicyV2ResourceType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("config_policy"));

  public static final FleetConfigPolicyV2ResourceType CONFIG_POLICY =
      new FleetConfigPolicyV2ResourceType("config_policy");

  FleetConfigPolicyV2ResourceType(String value) {
    super(value, allowedValues);
  }

  public static class FleetConfigPolicyV2ResourceTypeSerializer
      extends StdSerializer<FleetConfigPolicyV2ResourceType> {
    public FleetConfigPolicyV2ResourceTypeSerializer(Class<FleetConfigPolicyV2ResourceType> t) {
      super(t);
    }

    public FleetConfigPolicyV2ResourceTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        FleetConfigPolicyV2ResourceType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static FleetConfigPolicyV2ResourceType fromValue(String value) {
    return new FleetConfigPolicyV2ResourceType(value);
  }
}

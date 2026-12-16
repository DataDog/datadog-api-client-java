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

/** Lifecycle status of a configuration policy. */
@JsonSerialize(using = FleetConfigPolicyV2Status.FleetConfigPolicyV2StatusSerializer.class)
public class FleetConfigPolicyV2Status extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("active", "inactive"));

  public static final FleetConfigPolicyV2Status ACTIVE = new FleetConfigPolicyV2Status("active");
  public static final FleetConfigPolicyV2Status INACTIVE =
      new FleetConfigPolicyV2Status("inactive");

  FleetConfigPolicyV2Status(String value) {
    super(value, allowedValues);
  }

  public static class FleetConfigPolicyV2StatusSerializer
      extends StdSerializer<FleetConfigPolicyV2Status> {
    public FleetConfigPolicyV2StatusSerializer(Class<FleetConfigPolicyV2Status> t) {
      super(t);
    }

    public FleetConfigPolicyV2StatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        FleetConfigPolicyV2Status value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static FleetConfigPolicyV2Status fromValue(String value) {
    return new FleetConfigPolicyV2Status(value);
  }
}

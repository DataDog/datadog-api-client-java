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

/** Indicates that the transformation prepends text to a Page field. */
@JsonSerialize(
    using =
        RoutingRulePrependTransformationType.RoutingRulePrependTransformationTypeSerializer.class)
public class RoutingRulePrependTransformationType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("prepend"));

  public static final RoutingRulePrependTransformationType PREPEND =
      new RoutingRulePrependTransformationType("prepend");

  RoutingRulePrependTransformationType(String value) {
    super(value, allowedValues);
  }

  public static class RoutingRulePrependTransformationTypeSerializer
      extends StdSerializer<RoutingRulePrependTransformationType> {
    public RoutingRulePrependTransformationTypeSerializer(
        Class<RoutingRulePrependTransformationType> t) {
      super(t);
    }

    public RoutingRulePrependTransformationTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RoutingRulePrependTransformationType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RoutingRulePrependTransformationType fromValue(String value) {
    return new RoutingRulePrependTransformationType(value);
  }
}

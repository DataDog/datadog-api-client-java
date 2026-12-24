/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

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

/** String column kind discriminator for custom topology map columns. */
@JsonSerialize(
    using =
        CustomTopologyMapInlineStringColumnKind.CustomTopologyMapInlineStringColumnKindSerializer
            .class)
public class CustomTopologyMapInlineStringColumnKind extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("string"));

  public static final CustomTopologyMapInlineStringColumnKind STRING =
      new CustomTopologyMapInlineStringColumnKind("string");

  CustomTopologyMapInlineStringColumnKind(String value) {
    super(value, allowedValues);
  }

  public static class CustomTopologyMapInlineStringColumnKindSerializer
      extends StdSerializer<CustomTopologyMapInlineStringColumnKind> {
    public CustomTopologyMapInlineStringColumnKindSerializer(
        Class<CustomTopologyMapInlineStringColumnKind> t) {
      super(t);
    }

    public CustomTopologyMapInlineStringColumnKindSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CustomTopologyMapInlineStringColumnKind value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CustomTopologyMapInlineStringColumnKind fromValue(String value) {
    return new CustomTopologyMapInlineStringColumnKind(value);
  }
}

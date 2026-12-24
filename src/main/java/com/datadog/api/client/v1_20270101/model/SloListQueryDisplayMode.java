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

/** Slo List Query Display Mode. */
@JsonSerialize(using = SloListQueryDisplayMode.SloListQueryDisplayModeSerializer.class)
public class SloListQueryDisplayMode extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("numeric", "icons"));

  public static final SloListQueryDisplayMode NUMERIC = new SloListQueryDisplayMode("numeric");
  public static final SloListQueryDisplayMode ICONS = new SloListQueryDisplayMode("icons");

  SloListQueryDisplayMode(String value) {
    super(value, allowedValues);
  }

  public static class SloListQueryDisplayModeSerializer
      extends StdSerializer<SloListQueryDisplayMode> {
    public SloListQueryDisplayModeSerializer(Class<SloListQueryDisplayMode> t) {
      super(t);
    }

    public SloListQueryDisplayModeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SloListQueryDisplayMode value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SloListQueryDisplayMode fromValue(String value) {
    return new SloListQueryDisplayMode(value);
  }
}

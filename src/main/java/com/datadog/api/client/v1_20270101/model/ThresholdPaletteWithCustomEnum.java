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

/** Threshold Palette With Custom Enum. */
@JsonSerialize(
    using = ThresholdPaletteWithCustomEnum.ThresholdPaletteWithCustomEnumSerializer.class)
public class ThresholdPaletteWithCustomEnum extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("custom_bg", "custom_text", "custom_image"));

  public static final ThresholdPaletteWithCustomEnum CUSTOM_BG =
      new ThresholdPaletteWithCustomEnum("custom_bg");
  public static final ThresholdPaletteWithCustomEnum CUSTOM_TEXT =
      new ThresholdPaletteWithCustomEnum("custom_text");
  public static final ThresholdPaletteWithCustomEnum CUSTOM_IMAGE =
      new ThresholdPaletteWithCustomEnum("custom_image");

  ThresholdPaletteWithCustomEnum(String value) {
    super(value, allowedValues);
  }

  public static class ThresholdPaletteWithCustomEnumSerializer
      extends StdSerializer<ThresholdPaletteWithCustomEnum> {
    public ThresholdPaletteWithCustomEnumSerializer(Class<ThresholdPaletteWithCustomEnum> t) {
      super(t);
    }

    public ThresholdPaletteWithCustomEnumSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ThresholdPaletteWithCustomEnum value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ThresholdPaletteWithCustomEnum fromValue(String value) {
    return new ThresholdPaletteWithCustomEnum(value);
  }
}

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

/** Range Palette. */
@JsonSerialize(using = RangePalette.RangePaletteSerializer.class)
public class RangePalette extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "transparent_to_green",
              "transparent_to_orange",
              "transparent_to_red",
              "transparent_to_blue",
              "red_transparent_green",
              "red_transparent_blue",
              "vivid_transparent_to_green",
              "vivid_transparent_to_orange",
              "vivid_transparent_to_red",
              "vivid_transparent_to_blue",
              "vivid_red_transparent_green",
              "vivid_red_transparent_blue"));

  public static final RangePalette TRANSPARENT_TO_GREEN = new RangePalette("transparent_to_green");
  public static final RangePalette TRANSPARENT_TO_ORANGE =
      new RangePalette("transparent_to_orange");
  public static final RangePalette TRANSPARENT_TO_RED = new RangePalette("transparent_to_red");
  public static final RangePalette TRANSPARENT_TO_BLUE = new RangePalette("transparent_to_blue");
  public static final RangePalette RED_TRANSPARENT_GREEN =
      new RangePalette("red_transparent_green");
  public static final RangePalette RED_TRANSPARENT_BLUE = new RangePalette("red_transparent_blue");
  public static final RangePalette VIVID_TRANSPARENT_TO_GREEN =
      new RangePalette("vivid_transparent_to_green");
  public static final RangePalette VIVID_TRANSPARENT_TO_ORANGE =
      new RangePalette("vivid_transparent_to_orange");
  public static final RangePalette VIVID_TRANSPARENT_TO_RED =
      new RangePalette("vivid_transparent_to_red");
  public static final RangePalette VIVID_TRANSPARENT_TO_BLUE =
      new RangePalette("vivid_transparent_to_blue");
  public static final RangePalette VIVID_RED_TRANSPARENT_GREEN =
      new RangePalette("vivid_red_transparent_green");
  public static final RangePalette VIVID_RED_TRANSPARENT_BLUE =
      new RangePalette("vivid_red_transparent_blue");

  RangePalette(String value) {
    super(value, allowedValues);
  }

  public static class RangePaletteSerializer extends StdSerializer<RangePalette> {
    public RangePaletteSerializer(Class<RangePalette> t) {
      super(t);
    }

    public RangePaletteSerializer() {
      this(null);
    }

    @Override
    public void serialize(RangePalette value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RangePalette fromValue(String value) {
    return new RangePalette(value);
  }
}

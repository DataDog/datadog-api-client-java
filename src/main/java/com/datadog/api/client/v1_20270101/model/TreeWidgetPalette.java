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

/** Color palette for treemap and sunburst widgets. */
@JsonSerialize(using = TreeWidgetPalette.TreeWidgetPaletteSerializer.class)
public class TreeWidgetPalette extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "success",
              "red",
              "green",
              "orange",
              "gray",
              "dog_classic",
              "dog_classic_area",
              "dog_classic_line",
              "dog_classic_bars",
              "dog_highlight",
              "monitor_state",
              "yellow_to_green",
              "green_to_orange",
              "hostmap_blues",
              "hostmap_green_red",
              "hostmap_green_orange_red",
              "hostmap_blue_red",
              "dark_grey",
              "pride",
              "GnBu",
              "YlOrRd",
              "Purples",
              "Blues",
              "Oranges",
              "Reds",
              "Greens",
              "Greys",
              "status_errors",
              "status_warnings",
              "status_successes",
              "Plasma",
              "Viridis",
              "dogcat",
              "datadog16",
              "pa_classic_line",
              "pa_classic_area",
              "pa_classic_bars",
              "pa_datadog16",
              "classic",
              "Cool_hm",
              "Warm_hm",
              "Yellow / Green",
              "Green / Orange",
              "Green / Red",
              "Green / Orange / Red",
              "Blue / Red",
              "Good - bad",
              "cool",
              "ocean",
              "warm",
              "fire",
              "warn",
              "purple",
              "grey",
              "blue",
              "dd20",
              "semantic"));

  public static final TreeWidgetPalette SUCCESS = new TreeWidgetPalette("success");
  public static final TreeWidgetPalette RED = new TreeWidgetPalette("red");
  public static final TreeWidgetPalette GREEN = new TreeWidgetPalette("green");
  public static final TreeWidgetPalette ORANGE = new TreeWidgetPalette("orange");
  public static final TreeWidgetPalette GRAY = new TreeWidgetPalette("gray");
  public static final TreeWidgetPalette DOG_CLASSIC = new TreeWidgetPalette("dog_classic");
  public static final TreeWidgetPalette DOG_CLASSIC_AREA =
      new TreeWidgetPalette("dog_classic_area");
  public static final TreeWidgetPalette DOG_CLASSIC_LINE =
      new TreeWidgetPalette("dog_classic_line");
  public static final TreeWidgetPalette DOG_CLASSIC_BARS =
      new TreeWidgetPalette("dog_classic_bars");
  public static final TreeWidgetPalette DOG_HIGHLIGHT = new TreeWidgetPalette("dog_highlight");
  public static final TreeWidgetPalette MONITOR_STATE = new TreeWidgetPalette("monitor_state");
  public static final TreeWidgetPalette YELLOW_TO_GREEN = new TreeWidgetPalette("yellow_to_green");
  public static final TreeWidgetPalette GREEN_TO_ORANGE = new TreeWidgetPalette("green_to_orange");
  public static final TreeWidgetPalette HOSTMAP_BLUES = new TreeWidgetPalette("hostmap_blues");
  public static final TreeWidgetPalette HOSTMAP_GREEN_RED =
      new TreeWidgetPalette("hostmap_green_red");
  public static final TreeWidgetPalette HOSTMAP_GREEN_ORANGE_RED =
      new TreeWidgetPalette("hostmap_green_orange_red");
  public static final TreeWidgetPalette HOSTMAP_BLUE_RED =
      new TreeWidgetPalette("hostmap_blue_red");
  public static final TreeWidgetPalette DARK_GREY = new TreeWidgetPalette("dark_grey");
  public static final TreeWidgetPalette PRIDE = new TreeWidgetPalette("pride");
  public static final TreeWidgetPalette GNBU = new TreeWidgetPalette("GnBu");
  public static final TreeWidgetPalette YLORRD = new TreeWidgetPalette("YlOrRd");
  public static final TreeWidgetPalette PURPLES = new TreeWidgetPalette("Purples");
  public static final TreeWidgetPalette BLUES = new TreeWidgetPalette("Blues");
  public static final TreeWidgetPalette ORANGES = new TreeWidgetPalette("Oranges");
  public static final TreeWidgetPalette REDS = new TreeWidgetPalette("Reds");
  public static final TreeWidgetPalette GREENS = new TreeWidgetPalette("Greens");
  public static final TreeWidgetPalette GREYS = new TreeWidgetPalette("Greys");
  public static final TreeWidgetPalette STATUS_ERRORS = new TreeWidgetPalette("status_errors");
  public static final TreeWidgetPalette STATUS_WARNINGS = new TreeWidgetPalette("status_warnings");
  public static final TreeWidgetPalette STATUS_SUCCESSES =
      new TreeWidgetPalette("status_successes");
  public static final TreeWidgetPalette PLASMA = new TreeWidgetPalette("Plasma");
  public static final TreeWidgetPalette VIRIDIS = new TreeWidgetPalette("Viridis");
  public static final TreeWidgetPalette DOGCAT = new TreeWidgetPalette("dogcat");
  public static final TreeWidgetPalette DATADOG16 = new TreeWidgetPalette("datadog16");
  public static final TreeWidgetPalette PA_CLASSIC_LINE = new TreeWidgetPalette("pa_classic_line");
  public static final TreeWidgetPalette PA_CLASSIC_AREA = new TreeWidgetPalette("pa_classic_area");
  public static final TreeWidgetPalette PA_CLASSIC_BARS = new TreeWidgetPalette("pa_classic_bars");
  public static final TreeWidgetPalette PA_DATADOG16 = new TreeWidgetPalette("pa_datadog16");
  public static final TreeWidgetPalette CLASSIC = new TreeWidgetPalette("classic");
  public static final TreeWidgetPalette COOL_HM = new TreeWidgetPalette("Cool_hm");
  public static final TreeWidgetPalette WARM_HM = new TreeWidgetPalette("Warm_hm");
  public static final TreeWidgetPalette YELLOW___GREEN = new TreeWidgetPalette("Yellow / Green");
  public static final TreeWidgetPalette GREEN___ORANGE = new TreeWidgetPalette("Green / Orange");
  public static final TreeWidgetPalette GREEN___RED = new TreeWidgetPalette("Green / Red");
  public static final TreeWidgetPalette GREEN___ORANGE___RED =
      new TreeWidgetPalette("Green / Orange / Red");
  public static final TreeWidgetPalette BLUE___RED = new TreeWidgetPalette("Blue / Red");
  public static final TreeWidgetPalette GOOD___BAD = new TreeWidgetPalette("Good - bad");
  public static final TreeWidgetPalette COOL = new TreeWidgetPalette("cool");
  public static final TreeWidgetPalette OCEAN = new TreeWidgetPalette("ocean");
  public static final TreeWidgetPalette WARM = new TreeWidgetPalette("warm");
  public static final TreeWidgetPalette FIRE = new TreeWidgetPalette("fire");
  public static final TreeWidgetPalette WARN = new TreeWidgetPalette("warn");
  public static final TreeWidgetPalette PURPLE = new TreeWidgetPalette("purple");
  public static final TreeWidgetPalette GREY = new TreeWidgetPalette("grey");
  public static final TreeWidgetPalette BLUE = new TreeWidgetPalette("blue");
  public static final TreeWidgetPalette DD20 = new TreeWidgetPalette("dd20");
  public static final TreeWidgetPalette SEMANTIC = new TreeWidgetPalette("semantic");

  TreeWidgetPalette(String value) {
    super(value, allowedValues);
  }

  public static class TreeWidgetPaletteSerializer extends StdSerializer<TreeWidgetPalette> {
    public TreeWidgetPaletteSerializer(Class<TreeWidgetPalette> t) {
      super(t);
    }

    public TreeWidgetPaletteSerializer() {
      this(null);
    }

    @Override
    public void serialize(TreeWidgetPalette value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TreeWidgetPalette fromValue(String value) {
    return new TreeWidgetPalette(value);
  }
}

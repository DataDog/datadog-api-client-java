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

/** Layout of the widget legend. */
@JsonSerialize(using = WidgetLegendLayout.WidgetLegendLayoutSerializer.class)
public class WidgetLegendLayout extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("auto", "vertical", "horizontal"));

  public static final WidgetLegendLayout AUTO = new WidgetLegendLayout("auto");
  public static final WidgetLegendLayout VERTICAL = new WidgetLegendLayout("vertical");
  public static final WidgetLegendLayout HORIZONTAL = new WidgetLegendLayout("horizontal");

  WidgetLegendLayout(String value) {
    super(value, allowedValues);
  }

  public static class WidgetLegendLayoutSerializer extends StdSerializer<WidgetLegendLayout> {
    public WidgetLegendLayoutSerializer(Class<WidgetLegendLayout> t) {
      super(t);
    }

    public WidgetLegendLayoutSerializer() {
      this(null);
    }

    @Override
    public void serialize(WidgetLegendLayout value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static WidgetLegendLayout fromValue(String value) {
    return new WidgetLegendLayout(value);
  }
}

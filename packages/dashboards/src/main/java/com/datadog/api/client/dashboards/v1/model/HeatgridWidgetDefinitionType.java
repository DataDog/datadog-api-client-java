/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.dashboards.v1.model;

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

/** Type of the heatgrid widget. */
@JsonSerialize(using = HeatgridWidgetDefinitionType.HeatgridWidgetDefinitionTypeSerializer.class)
public class HeatgridWidgetDefinitionType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("heatgrid"));

  public static final HeatgridWidgetDefinitionType HEATGRID =
      new HeatgridWidgetDefinitionType("heatgrid");

  HeatgridWidgetDefinitionType(String value) {
    super(value, allowedValues);
  }

  public static class HeatgridWidgetDefinitionTypeSerializer
      extends StdSerializer<HeatgridWidgetDefinitionType> {
    public HeatgridWidgetDefinitionTypeSerializer(Class<HeatgridWidgetDefinitionType> t) {
      super(t);
    }

    public HeatgridWidgetDefinitionTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        HeatgridWidgetDefinitionType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static HeatgridWidgetDefinitionType fromValue(String value) {
    return new HeatgridWidgetDefinitionType(value);
  }
}

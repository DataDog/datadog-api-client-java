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

/** Response format for heatgrid queries. */
@JsonSerialize(using = HeatgridWidgetResponseFormat.HeatgridWidgetResponseFormatSerializer.class)
public class HeatgridWidgetResponseFormat extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("timeseries"));

  public static final HeatgridWidgetResponseFormat TIMESERIES =
      new HeatgridWidgetResponseFormat("timeseries");

  HeatgridWidgetResponseFormat(String value) {
    super(value, allowedValues);
  }

  public static class HeatgridWidgetResponseFormatSerializer
      extends StdSerializer<HeatgridWidgetResponseFormat> {
    public HeatgridWidgetResponseFormatSerializer(Class<HeatgridWidgetResponseFormat> t) {
      super(t);
    }

    public HeatgridWidgetResponseFormatSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        HeatgridWidgetResponseFormat value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static HeatgridWidgetResponseFormat fromValue(String value) {
    return new HeatgridWidgetResponseFormat(value);
  }
}

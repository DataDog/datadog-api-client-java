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

/** Monitor Summary Widget Definition Last Triggered Format. */
@JsonSerialize(
    using =
        MonitorSummaryWidgetDefinitionLastTriggeredFormat
            .MonitorSummaryWidgetDefinitionLastTriggeredFormatSerializer.class)
public class MonitorSummaryWidgetDefinitionLastTriggeredFormat extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("both", "relative", "absolute"));

  public static final MonitorSummaryWidgetDefinitionLastTriggeredFormat BOTH =
      new MonitorSummaryWidgetDefinitionLastTriggeredFormat("both");
  public static final MonitorSummaryWidgetDefinitionLastTriggeredFormat RELATIVE =
      new MonitorSummaryWidgetDefinitionLastTriggeredFormat("relative");
  public static final MonitorSummaryWidgetDefinitionLastTriggeredFormat ABSOLUTE =
      new MonitorSummaryWidgetDefinitionLastTriggeredFormat("absolute");

  MonitorSummaryWidgetDefinitionLastTriggeredFormat(String value) {
    super(value, allowedValues);
  }

  public static class MonitorSummaryWidgetDefinitionLastTriggeredFormatSerializer
      extends StdSerializer<MonitorSummaryWidgetDefinitionLastTriggeredFormat> {
    public MonitorSummaryWidgetDefinitionLastTriggeredFormatSerializer(
        Class<MonitorSummaryWidgetDefinitionLastTriggeredFormat> t) {
      super(t);
    }

    public MonitorSummaryWidgetDefinitionLastTriggeredFormatSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MonitorSummaryWidgetDefinitionLastTriggeredFormat value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MonitorSummaryWidgetDefinitionLastTriggeredFormat fromValue(String value) {
    return new MonitorSummaryWidgetDefinitionLastTriggeredFormat(value);
  }
}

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

/** Type of the embedded app widget. */
@JsonSerialize(
    using = EmbeddedAppWidgetDefinitionType.EmbeddedAppWidgetDefinitionTypeSerializer.class)
public class EmbeddedAppWidgetDefinitionType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("embedded_app"));

  public static final EmbeddedAppWidgetDefinitionType EMBEDDED_APP =
      new EmbeddedAppWidgetDefinitionType("embedded_app");

  EmbeddedAppWidgetDefinitionType(String value) {
    super(value, allowedValues);
  }

  public static class EmbeddedAppWidgetDefinitionTypeSerializer
      extends StdSerializer<EmbeddedAppWidgetDefinitionType> {
    public EmbeddedAppWidgetDefinitionTypeSerializer(Class<EmbeddedAppWidgetDefinitionType> t) {
      super(t);
    }

    public EmbeddedAppWidgetDefinitionTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        EmbeddedAppWidgetDefinitionType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static EmbeddedAppWidgetDefinitionType fromValue(String value) {
    return new EmbeddedAppWidgetDefinitionType(value);
  }
}

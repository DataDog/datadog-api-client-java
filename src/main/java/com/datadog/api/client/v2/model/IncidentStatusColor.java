/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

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

/** The color used to display the status. */
@JsonSerialize(using = IncidentStatusColor.IncidentStatusColorSerializer.class)
public class IncidentStatusColor extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("red", "amber", "orange", "yellow", "green", "purple", "grey"));

  public static final IncidentStatusColor RED = new IncidentStatusColor("red");
  public static final IncidentStatusColor AMBER = new IncidentStatusColor("amber");
  public static final IncidentStatusColor ORANGE = new IncidentStatusColor("orange");
  public static final IncidentStatusColor YELLOW = new IncidentStatusColor("yellow");
  public static final IncidentStatusColor GREEN = new IncidentStatusColor("green");
  public static final IncidentStatusColor PURPLE = new IncidentStatusColor("purple");
  public static final IncidentStatusColor GREY = new IncidentStatusColor("grey");

  IncidentStatusColor(String value) {
    super(value, allowedValues);
  }

  public static class IncidentStatusColorSerializer extends StdSerializer<IncidentStatusColor> {
    public IncidentStatusColorSerializer(Class<IncidentStatusColor> t) {
      super(t);
    }

    public IncidentStatusColorSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IncidentStatusColor value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IncidentStatusColor fromValue(String value) {
    return new IncidentStatusColor(value);
  }
}

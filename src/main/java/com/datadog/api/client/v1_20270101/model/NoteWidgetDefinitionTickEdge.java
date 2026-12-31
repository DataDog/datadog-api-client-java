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

/** Note Widget Definition Tick Edge. */
@JsonSerialize(using = NoteWidgetDefinitionTickEdge.NoteWidgetDefinitionTickEdgeSerializer.class)
public class NoteWidgetDefinitionTickEdge extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("left", "right", "top", "bottom"));

  public static final NoteWidgetDefinitionTickEdge LEFT = new NoteWidgetDefinitionTickEdge("left");
  public static final NoteWidgetDefinitionTickEdge RIGHT =
      new NoteWidgetDefinitionTickEdge("right");
  public static final NoteWidgetDefinitionTickEdge TOP = new NoteWidgetDefinitionTickEdge("top");
  public static final NoteWidgetDefinitionTickEdge BOTTOM =
      new NoteWidgetDefinitionTickEdge("bottom");

  NoteWidgetDefinitionTickEdge(String value) {
    super(value, allowedValues);
  }

  public static class NoteWidgetDefinitionTickEdgeSerializer
      extends StdSerializer<NoteWidgetDefinitionTickEdge> {
    public NoteWidgetDefinitionTickEdgeSerializer(Class<NoteWidgetDefinitionTickEdge> t) {
      super(t);
    }

    public NoteWidgetDefinitionTickEdgeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        NoteWidgetDefinitionTickEdge value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static NoteWidgetDefinitionTickEdge fromValue(String value) {
    return new NoteWidgetDefinitionTickEdge(value);
  }
}

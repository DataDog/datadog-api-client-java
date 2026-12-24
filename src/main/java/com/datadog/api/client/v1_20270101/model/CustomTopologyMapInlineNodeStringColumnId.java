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

/**
 * Column ID. Must be unique across the whole data table.
 *
 * <ul>
 *   <li>'title': bolded text at the top of the node.
 *   <li>'subtitle': smaller text directly below the title.
 * </ul>
 */
@JsonSerialize(
    using =
        CustomTopologyMapInlineNodeStringColumnId
            .CustomTopologyMapInlineNodeStringColumnIdSerializer.class)
public class CustomTopologyMapInlineNodeStringColumnId extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("title", "subtitle"));

  public static final CustomTopologyMapInlineNodeStringColumnId TITLE =
      new CustomTopologyMapInlineNodeStringColumnId("title");
  public static final CustomTopologyMapInlineNodeStringColumnId SUBTITLE =
      new CustomTopologyMapInlineNodeStringColumnId("subtitle");

  CustomTopologyMapInlineNodeStringColumnId(String value) {
    super(value, allowedValues);
  }

  public static class CustomTopologyMapInlineNodeStringColumnIdSerializer
      extends StdSerializer<CustomTopologyMapInlineNodeStringColumnId> {
    public CustomTopologyMapInlineNodeStringColumnIdSerializer(
        Class<CustomTopologyMapInlineNodeStringColumnId> t) {
      super(t);
    }

    public CustomTopologyMapInlineNodeStringColumnIdSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CustomTopologyMapInlineNodeStringColumnId value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CustomTopologyMapInlineNodeStringColumnId fromValue(String value) {
    return new CustomTopologyMapInlineNodeStringColumnId(value);
  }
}

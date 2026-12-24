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

/** Scatterplot Projection Dimensions Item Dimension Group. */
@JsonSerialize(
    using =
        ScatterplotProjectionDimensionsItemDimensionGroup
            .ScatterplotProjectionDimensionsItemDimensionGroupSerializer.class)
public class ScatterplotProjectionDimensionsItemDimensionGroup extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("group"));

  public static final ScatterplotProjectionDimensionsItemDimensionGroup GROUP =
      new ScatterplotProjectionDimensionsItemDimensionGroup("group");

  ScatterplotProjectionDimensionsItemDimensionGroup(String value) {
    super(value, allowedValues);
  }

  public static class ScatterplotProjectionDimensionsItemDimensionGroupSerializer
      extends StdSerializer<ScatterplotProjectionDimensionsItemDimensionGroup> {
    public ScatterplotProjectionDimensionsItemDimensionGroupSerializer(
        Class<ScatterplotProjectionDimensionsItemDimensionGroup> t) {
      super(t);
    }

    public ScatterplotProjectionDimensionsItemDimensionGroupSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ScatterplotProjectionDimensionsItemDimensionGroup value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ScatterplotProjectionDimensionsItemDimensionGroup fromValue(String value) {
    return new ScatterplotProjectionDimensionsItemDimensionGroup(value);
  }
}

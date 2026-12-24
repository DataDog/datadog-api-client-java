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

/** Custom Topology Map Node Dimension Enum. */
@JsonSerialize(
    using = CustomTopologyMapNodeDimensionEnum.CustomTopologyMapNodeDimensionEnumSerializer.class)
public class CustomTopologyMapNodeDimensionEnum extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("id", "title", "subtitle"));

  public static final CustomTopologyMapNodeDimensionEnum ID =
      new CustomTopologyMapNodeDimensionEnum("id");
  public static final CustomTopologyMapNodeDimensionEnum TITLE =
      new CustomTopologyMapNodeDimensionEnum("title");
  public static final CustomTopologyMapNodeDimensionEnum SUBTITLE =
      new CustomTopologyMapNodeDimensionEnum("subtitle");

  CustomTopologyMapNodeDimensionEnum(String value) {
    super(value, allowedValues);
  }

  public static class CustomTopologyMapNodeDimensionEnumSerializer
      extends StdSerializer<CustomTopologyMapNodeDimensionEnum> {
    public CustomTopologyMapNodeDimensionEnumSerializer(
        Class<CustomTopologyMapNodeDimensionEnum> t) {
      super(t);
    }

    public CustomTopologyMapNodeDimensionEnumSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CustomTopologyMapNodeDimensionEnum value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CustomTopologyMapNodeDimensionEnum fromValue(String value) {
    return new CustomTopologyMapNodeDimensionEnum(value);
  }
}

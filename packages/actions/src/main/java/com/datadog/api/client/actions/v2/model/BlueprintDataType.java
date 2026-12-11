/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.actions.v2.model;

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

/** The resource type for a blueprint. */
@JsonSerialize(using = BlueprintDataType.BlueprintDataTypeSerializer.class)
public class BlueprintDataType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("blueprint"));

  public static final BlueprintDataType BLUEPRINT = new BlueprintDataType("blueprint");

  BlueprintDataType(String value) {
    super(value, allowedValues);
  }

  public static class BlueprintDataTypeSerializer extends StdSerializer<BlueprintDataType> {
    public BlueprintDataTypeSerializer(Class<BlueprintDataType> t) {
      super(t);
    }

    public BlueprintDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(BlueprintDataType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static BlueprintDataType fromValue(String value) {
    return new BlueprintDataType(value);
  }
}

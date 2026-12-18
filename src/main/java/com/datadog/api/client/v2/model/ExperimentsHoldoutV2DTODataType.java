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

/** Holdouts resource type. */
@JsonSerialize(
    using = ExperimentsHoldoutV2DTODataType.ExperimentsHoldoutV2DTODataTypeSerializer.class)
public class ExperimentsHoldoutV2DTODataType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("holdouts"));

  public static final ExperimentsHoldoutV2DTODataType HOLDOUTS =
      new ExperimentsHoldoutV2DTODataType("holdouts");

  ExperimentsHoldoutV2DTODataType(String value) {
    super(value, allowedValues);
  }

  public static class ExperimentsHoldoutV2DTODataTypeSerializer
      extends StdSerializer<ExperimentsHoldoutV2DTODataType> {
    public ExperimentsHoldoutV2DTODataTypeSerializer(Class<ExperimentsHoldoutV2DTODataType> t) {
      super(t);
    }

    public ExperimentsHoldoutV2DTODataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ExperimentsHoldoutV2DTODataType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ExperimentsHoldoutV2DTODataType fromValue(String value) {
    return new ExperimentsHoldoutV2DTODataType(value);
  }
}

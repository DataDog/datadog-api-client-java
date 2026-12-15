/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.featureflags.v2.model;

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

/** The resource type. */
@JsonSerialize(using = CreateFeatureFlagDataType.CreateFeatureFlagDataTypeSerializer.class)
public class CreateFeatureFlagDataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("feature-flags"));

  public static final CreateFeatureFlagDataType FEATURE_FLAGS =
      new CreateFeatureFlagDataType("feature-flags");

  CreateFeatureFlagDataType(String value) {
    super(value, allowedValues);
  }

  public static class CreateFeatureFlagDataTypeSerializer
      extends StdSerializer<CreateFeatureFlagDataType> {
    public CreateFeatureFlagDataTypeSerializer(Class<CreateFeatureFlagDataType> t) {
      super(t);
    }

    public CreateFeatureFlagDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CreateFeatureFlagDataType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CreateFeatureFlagDataType fromValue(String value) {
    return new CreateFeatureFlagDataType(value);
  }
}

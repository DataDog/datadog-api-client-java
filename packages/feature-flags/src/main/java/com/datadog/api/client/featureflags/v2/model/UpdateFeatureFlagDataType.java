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
@JsonSerialize(using = UpdateFeatureFlagDataType.UpdateFeatureFlagDataTypeSerializer.class)
public class UpdateFeatureFlagDataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("feature-flags"));

  public static final UpdateFeatureFlagDataType FEATURE_FLAGS =
      new UpdateFeatureFlagDataType("feature-flags");

  UpdateFeatureFlagDataType(String value) {
    super(value, allowedValues);
  }

  public static class UpdateFeatureFlagDataTypeSerializer
      extends StdSerializer<UpdateFeatureFlagDataType> {
    public UpdateFeatureFlagDataTypeSerializer(Class<UpdateFeatureFlagDataType> t) {
      super(t);
    }

    public UpdateFeatureFlagDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        UpdateFeatureFlagDataType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static UpdateFeatureFlagDataType fromValue(String value) {
    return new UpdateFeatureFlagDataType(value);
  }
}

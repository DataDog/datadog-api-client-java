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

/** The resource type for feature flag suggestions. */
@JsonSerialize(using = FeatureFlagSuggestionDataType.FeatureFlagSuggestionDataTypeSerializer.class)
public class FeatureFlagSuggestionDataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("flag-suggestions"));

  public static final FeatureFlagSuggestionDataType FLAG_SUGGESTIONS =
      new FeatureFlagSuggestionDataType("flag-suggestions");

  FeatureFlagSuggestionDataType(String value) {
    super(value, allowedValues);
  }

  public static class FeatureFlagSuggestionDataTypeSerializer
      extends StdSerializer<FeatureFlagSuggestionDataType> {
    public FeatureFlagSuggestionDataTypeSerializer(Class<FeatureFlagSuggestionDataType> t) {
      super(t);
    }

    public FeatureFlagSuggestionDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        FeatureFlagSuggestionDataType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static FeatureFlagSuggestionDataType fromValue(String value) {
    return new FeatureFlagSuggestionDataType(value);
  }
}

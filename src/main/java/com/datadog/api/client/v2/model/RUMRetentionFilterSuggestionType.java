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

/** The resource type for a RUM retention filter suggestion. */
@JsonSerialize(
    using = RUMRetentionFilterSuggestionType.RUMRetentionFilterSuggestionTypeSerializer.class)
public class RUMRetentionFilterSuggestionType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("retention_filter_suggestions"));

  public static final RUMRetentionFilterSuggestionType RETENTION_FILTER_SUGGESTIONS =
      new RUMRetentionFilterSuggestionType("retention_filter_suggestions");

  RUMRetentionFilterSuggestionType(String value) {
    super(value, allowedValues);
  }

  public static class RUMRetentionFilterSuggestionTypeSerializer
      extends StdSerializer<RUMRetentionFilterSuggestionType> {
    public RUMRetentionFilterSuggestionTypeSerializer(Class<RUMRetentionFilterSuggestionType> t) {
      super(t);
    }

    public RUMRetentionFilterSuggestionTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RUMRetentionFilterSuggestionType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RUMRetentionFilterSuggestionType fromValue(String value) {
    return new RUMRetentionFilterSuggestionType(value);
  }
}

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

/**
 * How the suggestion was generated. A <code>static</code> suggestion comes from a predefined set. A
 * <code>dynamic</code> suggestion is based on the application's RUM data. An <code>edit</code>
 * suggestion recommends changing the retention rate of an existing filter when one is available.
 */
@JsonSerialize(
    using = RUMRetentionFilterSuggestionSource.RUMRetentionFilterSuggestionSourceSerializer.class)
public class RUMRetentionFilterSuggestionSource extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("static", "dynamic", "edit"));

  public static final RUMRetentionFilterSuggestionSource STATIC =
      new RUMRetentionFilterSuggestionSource("static");
  public static final RUMRetentionFilterSuggestionSource DYNAMIC =
      new RUMRetentionFilterSuggestionSource("dynamic");
  public static final RUMRetentionFilterSuggestionSource EDIT =
      new RUMRetentionFilterSuggestionSource("edit");

  RUMRetentionFilterSuggestionSource(String value) {
    super(value, allowedValues);
  }

  public static class RUMRetentionFilterSuggestionSourceSerializer
      extends StdSerializer<RUMRetentionFilterSuggestionSource> {
    public RUMRetentionFilterSuggestionSourceSerializer(
        Class<RUMRetentionFilterSuggestionSource> t) {
      super(t);
    }

    public RUMRetentionFilterSuggestionSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RUMRetentionFilterSuggestionSource value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RUMRetentionFilterSuggestionSource fromValue(String value) {
    return new RUMRetentionFilterSuggestionSource(value);
  }
}

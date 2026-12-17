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

/** The RUM event type that the suggested filter applies to. */
@JsonSerialize(
    using =
        RUMRetentionFilterSuggestionEventType.RUMRetentionFilterSuggestionEventTypeSerializer.class)
public class RUMRetentionFilterSuggestionEventType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "session", "view", "action", "error", "resource", "long_task", "vital", "operation"));

  public static final RUMRetentionFilterSuggestionEventType SESSION =
      new RUMRetentionFilterSuggestionEventType("session");
  public static final RUMRetentionFilterSuggestionEventType VIEW =
      new RUMRetentionFilterSuggestionEventType("view");
  public static final RUMRetentionFilterSuggestionEventType ACTION =
      new RUMRetentionFilterSuggestionEventType("action");
  public static final RUMRetentionFilterSuggestionEventType ERROR =
      new RUMRetentionFilterSuggestionEventType("error");
  public static final RUMRetentionFilterSuggestionEventType RESOURCE =
      new RUMRetentionFilterSuggestionEventType("resource");
  public static final RUMRetentionFilterSuggestionEventType LONG_TASK =
      new RUMRetentionFilterSuggestionEventType("long_task");
  public static final RUMRetentionFilterSuggestionEventType VITAL =
      new RUMRetentionFilterSuggestionEventType("vital");
  public static final RUMRetentionFilterSuggestionEventType OPERATION =
      new RUMRetentionFilterSuggestionEventType("operation");

  RUMRetentionFilterSuggestionEventType(String value) {
    super(value, allowedValues);
  }

  public static class RUMRetentionFilterSuggestionEventTypeSerializer
      extends StdSerializer<RUMRetentionFilterSuggestionEventType> {
    public RUMRetentionFilterSuggestionEventTypeSerializer(
        Class<RUMRetentionFilterSuggestionEventType> t) {
      super(t);
    }

    public RUMRetentionFilterSuggestionEventTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RUMRetentionFilterSuggestionEventType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RUMRetentionFilterSuggestionEventType fromValue(String value) {
    return new RUMRetentionFilterSuggestionEventType(value);
  }
}

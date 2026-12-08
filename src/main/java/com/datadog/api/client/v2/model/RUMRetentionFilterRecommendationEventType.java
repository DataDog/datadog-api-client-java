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
        RUMRetentionFilterRecommendationEventType
            .RUMRetentionFilterRecommendationEventTypeSerializer.class)
public class RUMRetentionFilterRecommendationEventType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "session", "view", "action", "error", "resource", "long_task", "vital", "operation"));

  public static final RUMRetentionFilterRecommendationEventType SESSION =
      new RUMRetentionFilterRecommendationEventType("session");
  public static final RUMRetentionFilterRecommendationEventType VIEW =
      new RUMRetentionFilterRecommendationEventType("view");
  public static final RUMRetentionFilterRecommendationEventType ACTION =
      new RUMRetentionFilterRecommendationEventType("action");
  public static final RUMRetentionFilterRecommendationEventType ERROR =
      new RUMRetentionFilterRecommendationEventType("error");
  public static final RUMRetentionFilterRecommendationEventType RESOURCE =
      new RUMRetentionFilterRecommendationEventType("resource");
  public static final RUMRetentionFilterRecommendationEventType LONG_TASK =
      new RUMRetentionFilterRecommendationEventType("long_task");
  public static final RUMRetentionFilterRecommendationEventType VITAL =
      new RUMRetentionFilterRecommendationEventType("vital");
  public static final RUMRetentionFilterRecommendationEventType OPERATION =
      new RUMRetentionFilterRecommendationEventType("operation");

  RUMRetentionFilterRecommendationEventType(String value) {
    super(value, allowedValues);
  }

  public static class RUMRetentionFilterRecommendationEventTypeSerializer
      extends StdSerializer<RUMRetentionFilterRecommendationEventType> {
    public RUMRetentionFilterRecommendationEventTypeSerializer(
        Class<RUMRetentionFilterRecommendationEventType> t) {
      super(t);
    }

    public RUMRetentionFilterRecommendationEventTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RUMRetentionFilterRecommendationEventType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RUMRetentionFilterRecommendationEventType fromValue(String value) {
    return new RUMRetentionFilterRecommendationEventType(value);
  }
}

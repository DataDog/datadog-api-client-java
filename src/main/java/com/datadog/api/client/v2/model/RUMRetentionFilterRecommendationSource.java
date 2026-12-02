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

/** Whether the recommendation is static or based on the application's RUM data. */
@JsonSerialize(
    using =
        RUMRetentionFilterRecommendationSource.RUMRetentionFilterRecommendationSourceSerializer
            .class)
public class RUMRetentionFilterRecommendationSource extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("static", "dynamic"));

  public static final RUMRetentionFilterRecommendationSource STATIC =
      new RUMRetentionFilterRecommendationSource("static");
  public static final RUMRetentionFilterRecommendationSource DYNAMIC =
      new RUMRetentionFilterRecommendationSource("dynamic");

  RUMRetentionFilterRecommendationSource(String value) {
    super(value, allowedValues);
  }

  public static class RUMRetentionFilterRecommendationSourceSerializer
      extends StdSerializer<RUMRetentionFilterRecommendationSource> {
    public RUMRetentionFilterRecommendationSourceSerializer(
        Class<RUMRetentionFilterRecommendationSource> t) {
      super(t);
    }

    public RUMRetentionFilterRecommendationSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RUMRetentionFilterRecommendationSource value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RUMRetentionFilterRecommendationSource fromValue(String value) {
    return new RUMRetentionFilterRecommendationSource(value);
  }
}

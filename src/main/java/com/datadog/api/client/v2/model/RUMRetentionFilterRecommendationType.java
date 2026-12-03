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

/** The resource type for a RUM retention filter recommendation. */
@JsonSerialize(
    using =
        RUMRetentionFilterRecommendationType.RUMRetentionFilterRecommendationTypeSerializer.class)
public class RUMRetentionFilterRecommendationType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("rum_retention_filter_recommendation"));

  public static final RUMRetentionFilterRecommendationType RUM_RETENTION_FILTER_RECOMMENDATION =
      new RUMRetentionFilterRecommendationType("rum_retention_filter_recommendation");

  RUMRetentionFilterRecommendationType(String value) {
    super(value, allowedValues);
  }

  public static class RUMRetentionFilterRecommendationTypeSerializer
      extends StdSerializer<RUMRetentionFilterRecommendationType> {
    public RUMRetentionFilterRecommendationTypeSerializer(
        Class<RUMRetentionFilterRecommendationType> t) {
      super(t);
    }

    public RUMRetentionFilterRecommendationTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RUMRetentionFilterRecommendationType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RUMRetentionFilterRecommendationType fromValue(String value) {
    return new RUMRetentionFilterRecommendationType(value);
  }
}

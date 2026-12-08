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

/** The category in which the recommendation is displayed. */
@JsonSerialize(
    using =
        RUMRetentionFilterRecommendationCategory.RUMRetentionFilterRecommendationCategorySerializer
            .class)
public class RUMRetentionFilterRecommendationCategory extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "dynamic-session-sampling",
              "errors",
              "slow-performance",
              "user-activity",
              "added-on-products",
              "specific-versions"));

  public static final RUMRetentionFilterRecommendationCategory DYNAMIC_SESSION_SAMPLING =
      new RUMRetentionFilterRecommendationCategory("dynamic-session-sampling");
  public static final RUMRetentionFilterRecommendationCategory ERRORS =
      new RUMRetentionFilterRecommendationCategory("errors");
  public static final RUMRetentionFilterRecommendationCategory SLOW_PERFORMANCE =
      new RUMRetentionFilterRecommendationCategory("slow-performance");
  public static final RUMRetentionFilterRecommendationCategory USER_ACTIVITY =
      new RUMRetentionFilterRecommendationCategory("user-activity");
  public static final RUMRetentionFilterRecommendationCategory ADDED_ON_PRODUCTS =
      new RUMRetentionFilterRecommendationCategory("added-on-products");
  public static final RUMRetentionFilterRecommendationCategory SPECIFIC_VERSIONS =
      new RUMRetentionFilterRecommendationCategory("specific-versions");

  RUMRetentionFilterRecommendationCategory(String value) {
    super(value, allowedValues);
  }

  public static class RUMRetentionFilterRecommendationCategorySerializer
      extends StdSerializer<RUMRetentionFilterRecommendationCategory> {
    public RUMRetentionFilterRecommendationCategorySerializer(
        Class<RUMRetentionFilterRecommendationCategory> t) {
      super(t);
    }

    public RUMRetentionFilterRecommendationCategorySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RUMRetentionFilterRecommendationCategory value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RUMRetentionFilterRecommendationCategory fromValue(String value) {
    return new RUMRetentionFilterRecommendationCategory(value);
  }
}

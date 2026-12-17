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

/** The category that the suggestion appears under. */
@JsonSerialize(
    using =
        RUMRetentionFilterSuggestionCategory.RUMRetentionFilterSuggestionCategorySerializer.class)
public class RUMRetentionFilterSuggestionCategory extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "dynamic-session-sampling",
              "errors",
              "slow-performance",
              "user-activity",
              "added-on-products",
              "specific-versions"));

  public static final RUMRetentionFilterSuggestionCategory DYNAMIC_SESSION_SAMPLING =
      new RUMRetentionFilterSuggestionCategory("dynamic-session-sampling");
  public static final RUMRetentionFilterSuggestionCategory ERRORS =
      new RUMRetentionFilterSuggestionCategory("errors");
  public static final RUMRetentionFilterSuggestionCategory SLOW_PERFORMANCE =
      new RUMRetentionFilterSuggestionCategory("slow-performance");
  public static final RUMRetentionFilterSuggestionCategory USER_ACTIVITY =
      new RUMRetentionFilterSuggestionCategory("user-activity");
  public static final RUMRetentionFilterSuggestionCategory ADDED_ON_PRODUCTS =
      new RUMRetentionFilterSuggestionCategory("added-on-products");
  public static final RUMRetentionFilterSuggestionCategory SPECIFIC_VERSIONS =
      new RUMRetentionFilterSuggestionCategory("specific-versions");

  RUMRetentionFilterSuggestionCategory(String value) {
    super(value, allowedValues);
  }

  public static class RUMRetentionFilterSuggestionCategorySerializer
      extends StdSerializer<RUMRetentionFilterSuggestionCategory> {
    public RUMRetentionFilterSuggestionCategorySerializer(
        Class<RUMRetentionFilterSuggestionCategory> t) {
      super(t);
    }

    public RUMRetentionFilterSuggestionCategorySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RUMRetentionFilterSuggestionCategory value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RUMRetentionFilterSuggestionCategory fromValue(String value) {
    return new RUMRetentionFilterSuggestionCategory(value);
  }
}

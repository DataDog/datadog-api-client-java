/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.codesecurity.v2.model;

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

/** Rule category */
@JsonSerialize(
    using =
        CustomRuleRevisionAttributesCategory.CustomRuleRevisionAttributesCategorySerializer.class)
public class CustomRuleRevisionAttributesCategory extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("SECURITY", "BEST_PRACTICES", "CODE_STYLE", "ERROR_PRONE", "PERFORMANCE"));

  public static final CustomRuleRevisionAttributesCategory SECURITY =
      new CustomRuleRevisionAttributesCategory("SECURITY");
  public static final CustomRuleRevisionAttributesCategory BEST_PRACTICES =
      new CustomRuleRevisionAttributesCategory("BEST_PRACTICES");
  public static final CustomRuleRevisionAttributesCategory CODE_STYLE =
      new CustomRuleRevisionAttributesCategory("CODE_STYLE");
  public static final CustomRuleRevisionAttributesCategory ERROR_PRONE =
      new CustomRuleRevisionAttributesCategory("ERROR_PRONE");
  public static final CustomRuleRevisionAttributesCategory PERFORMANCE =
      new CustomRuleRevisionAttributesCategory("PERFORMANCE");

  CustomRuleRevisionAttributesCategory(String value) {
    super(value, allowedValues);
  }

  public static class CustomRuleRevisionAttributesCategorySerializer
      extends StdSerializer<CustomRuleRevisionAttributesCategory> {
    public CustomRuleRevisionAttributesCategorySerializer(
        Class<CustomRuleRevisionAttributesCategory> t) {
      super(t);
    }

    public CustomRuleRevisionAttributesCategorySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CustomRuleRevisionAttributesCategory value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CustomRuleRevisionAttributesCategory fromValue(String value) {
    return new CustomRuleRevisionAttributesCategory(value);
  }
}

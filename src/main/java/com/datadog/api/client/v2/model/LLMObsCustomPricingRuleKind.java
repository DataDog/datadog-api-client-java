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
 * How the rule prices spans. <code>multiplier_for_model</code> scales the public rates of one
 * catalog model. <code>multiplier_for_provider</code> scales the public rates of every catalog
 * model from a provider. <code>custom_catalog_rates</code> overrides some or all public rates of a
 * catalog model. <code>custom_model</code> prices a model that is not in the public catalog.
 */
@JsonSerialize(using = LLMObsCustomPricingRuleKind.LLMObsCustomPricingRuleKindSerializer.class)
public class LLMObsCustomPricingRuleKind extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "multiplier_for_model",
              "multiplier_for_provider",
              "custom_catalog_rates",
              "custom_model"));

  public static final LLMObsCustomPricingRuleKind MULTIPLIER_FOR_MODEL =
      new LLMObsCustomPricingRuleKind("multiplier_for_model");
  public static final LLMObsCustomPricingRuleKind MULTIPLIER_FOR_PROVIDER =
      new LLMObsCustomPricingRuleKind("multiplier_for_provider");
  public static final LLMObsCustomPricingRuleKind CUSTOM_CATALOG_RATES =
      new LLMObsCustomPricingRuleKind("custom_catalog_rates");
  public static final LLMObsCustomPricingRuleKind CUSTOM_MODEL =
      new LLMObsCustomPricingRuleKind("custom_model");

  LLMObsCustomPricingRuleKind(String value) {
    super(value, allowedValues);
  }

  public static class LLMObsCustomPricingRuleKindSerializer
      extends StdSerializer<LLMObsCustomPricingRuleKind> {
    public LLMObsCustomPricingRuleKindSerializer(Class<LLMObsCustomPricingRuleKind> t) {
      super(t);
    }

    public LLMObsCustomPricingRuleKindSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        LLMObsCustomPricingRuleKind value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static LLMObsCustomPricingRuleKind fromValue(String value) {
    return new LLMObsCustomPricingRuleKind(value);
  }
}

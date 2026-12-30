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

/** Resource type of a custom pricing catalog model. */
@JsonSerialize(
    using = LLMObsCustomPricingCatalogModelType.LLMObsCustomPricingCatalogModelTypeSerializer.class)
public class LLMObsCustomPricingCatalogModelType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("custom_pricing_catalog_models"));

  public static final LLMObsCustomPricingCatalogModelType CUSTOM_PRICING_CATALOG_MODELS =
      new LLMObsCustomPricingCatalogModelType("custom_pricing_catalog_models");

  LLMObsCustomPricingCatalogModelType(String value) {
    super(value, allowedValues);
  }

  public static class LLMObsCustomPricingCatalogModelTypeSerializer
      extends StdSerializer<LLMObsCustomPricingCatalogModelType> {
    public LLMObsCustomPricingCatalogModelTypeSerializer(
        Class<LLMObsCustomPricingCatalogModelType> t) {
      super(t);
    }

    public LLMObsCustomPricingCatalogModelTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        LLMObsCustomPricingCatalogModelType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static LLMObsCustomPricingCatalogModelType fromValue(String value) {
    return new LLMObsCustomPricingCatalogModelType(value);
  }
}

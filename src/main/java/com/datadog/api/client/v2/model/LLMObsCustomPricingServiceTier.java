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

/** The provider service tier the rule applies to. Only <code>standard</code> is supported. */
@JsonSerialize(
    using = LLMObsCustomPricingServiceTier.LLMObsCustomPricingServiceTierSerializer.class)
public class LLMObsCustomPricingServiceTier extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("standard"));

  public static final LLMObsCustomPricingServiceTier STANDARD =
      new LLMObsCustomPricingServiceTier("standard");

  LLMObsCustomPricingServiceTier(String value) {
    super(value, allowedValues);
  }

  public static class LLMObsCustomPricingServiceTierSerializer
      extends StdSerializer<LLMObsCustomPricingServiceTier> {
    public LLMObsCustomPricingServiceTierSerializer(Class<LLMObsCustomPricingServiceTier> t) {
      super(t);
    }

    public LLMObsCustomPricingServiceTierSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        LLMObsCustomPricingServiceTier value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static LLMObsCustomPricingServiceTier fromValue(String value) {
    return new LLMObsCustomPricingServiceTier(value);
  }
}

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
 * Whether the rule still lines up with the public pricing catalog. <code>active</code> rules price
 * matching spans. <code>unmatched</code> rules name a provider or model that is no longer in the
 * catalog. The rule is kept, but no span resolves to it. <code>custom_model</code> rules don't
 * depend on the catalog, so they are always <code>active</code>.
 */
@JsonSerialize(using = LLMObsCustomPricingRuleStatus.LLMObsCustomPricingRuleStatusSerializer.class)
public class LLMObsCustomPricingRuleStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("active", "unmatched"));

  public static final LLMObsCustomPricingRuleStatus ACTIVE =
      new LLMObsCustomPricingRuleStatus("active");
  public static final LLMObsCustomPricingRuleStatus UNMATCHED =
      new LLMObsCustomPricingRuleStatus("unmatched");

  LLMObsCustomPricingRuleStatus(String value) {
    super(value, allowedValues);
  }

  public static class LLMObsCustomPricingRuleStatusSerializer
      extends StdSerializer<LLMObsCustomPricingRuleStatus> {
    public LLMObsCustomPricingRuleStatusSerializer(Class<LLMObsCustomPricingRuleStatus> t) {
      super(t);
    }

    public LLMObsCustomPricingRuleStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        LLMObsCustomPricingRuleStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static LLMObsCustomPricingRuleStatus fromValue(String value) {
    return new LLMObsCustomPricingRuleStatus(value);
  }
}

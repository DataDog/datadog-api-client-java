/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** A public catalog model's rates, with the organization's rules that apply to it. */
@JsonPropertyOrder({
  LLMObsCustomPricingCatalogModelAttributes.JSON_PROPERTY_MODEL_ID,
  LLMObsCustomPricingCatalogModelAttributes.JSON_PROPERTY_MODEL_RULE,
  LLMObsCustomPricingCatalogModelAttributes.JSON_PROPERTY_PROVIDER_ID,
  LLMObsCustomPricingCatalogModelAttributes.JSON_PROPERTY_PROVIDER_NAME,
  LLMObsCustomPricingCatalogModelAttributes.JSON_PROPERTY_PROVIDER_RULE,
  LLMObsCustomPricingCatalogModelAttributes.JSON_PROPERTY_TIERS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class LLMObsCustomPricingCatalogModelAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_MODEL_ID = "model_id";
  private String modelId;

  public static final String JSON_PROPERTY_MODEL_RULE = "model_rule";
  private LLMObsCustomPricingCatalogRule modelRule;

  public static final String JSON_PROPERTY_PROVIDER_ID = "provider_id";
  private String providerId;

  public static final String JSON_PROPERTY_PROVIDER_NAME = "provider_name";
  private String providerName;

  public static final String JSON_PROPERTY_PROVIDER_RULE = "provider_rule";
  private LLMObsCustomPricingCatalogRule providerRule;

  public static final String JSON_PROPERTY_TIERS = "tiers";
  private List<LLMObsCustomPricingCatalogTier> tiers = new ArrayList<>();

  public LLMObsCustomPricingCatalogModelAttributes() {}

  @JsonCreator
  public LLMObsCustomPricingCatalogModelAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_MODEL_ID) String modelId,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODEL_RULE)
          LLMObsCustomPricingCatalogRule modelRule,
      @JsonProperty(required = true, value = JSON_PROPERTY_PROVIDER_ID) String providerId,
      @JsonProperty(required = true, value = JSON_PROPERTY_PROVIDER_NAME) String providerName,
      @JsonProperty(required = true, value = JSON_PROPERTY_PROVIDER_RULE)
          LLMObsCustomPricingCatalogRule providerRule,
      @JsonProperty(required = true, value = JSON_PROPERTY_TIERS)
          List<LLMObsCustomPricingCatalogTier> tiers) {
    this.modelId = modelId;
    this.modelRule = modelRule;
    if (modelRule != null) {
      this.unparsed |= modelRule.unparsed;
    }
    this.providerId = providerId;
    this.providerName = providerName;
    this.providerRule = providerRule;
    if (providerRule != null) {
      this.unparsed |= providerRule.unparsed;
    }
    this.tiers = tiers;
    for (LLMObsCustomPricingCatalogTier item : tiers) {
      this.unparsed |= item.unparsed;
    }
  }

  public LLMObsCustomPricingCatalogModelAttributes modelId(String modelId) {
    this.modelId = modelId;
    return this;
  }

  /**
   * The catalog model ID, in the catalog's casing.
   *
   * @return modelId
   */
  @JsonProperty(JSON_PROPERTY_MODEL_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getModelId() {
    return modelId;
  }

  public void setModelId(String modelId) {
    this.modelId = modelId;
  }

  public LLMObsCustomPricingCatalogModelAttributes modelRule(
      LLMObsCustomPricingCatalogRule modelRule) {
    this.modelRule = modelRule;
    if (modelRule != null) {
      this.unparsed |= modelRule.unparsed;
    }
    return this;
  }

  /**
   * An organization rule that applies to a catalog model, or <code>null</code> if there is none.
   *
   * @return modelRule
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MODEL_RULE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public LLMObsCustomPricingCatalogRule getModelRule() {
    return modelRule;
  }

  public void setModelRule(LLMObsCustomPricingCatalogRule modelRule) {
    this.modelRule = modelRule;
    if (modelRule != null) {
      this.unparsed |= modelRule.unparsed;
    }
  }

  public LLMObsCustomPricingCatalogModelAttributes providerId(String providerId) {
    this.providerId = providerId;
    return this;
  }

  /**
   * The catalog provider ID.
   *
   * @return providerId
   */
  @JsonProperty(JSON_PROPERTY_PROVIDER_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getProviderId() {
    return providerId;
  }

  public void setProviderId(String providerId) {
    this.providerId = providerId;
  }

  public LLMObsCustomPricingCatalogModelAttributes providerName(String providerName) {
    this.providerName = providerName;
    return this;
  }

  /**
   * The provider's display name.
   *
   * @return providerName
   */
  @JsonProperty(JSON_PROPERTY_PROVIDER_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getProviderName() {
    return providerName;
  }

  public void setProviderName(String providerName) {
    this.providerName = providerName;
  }

  public LLMObsCustomPricingCatalogModelAttributes providerRule(
      LLMObsCustomPricingCatalogRule providerRule) {
    this.providerRule = providerRule;
    if (providerRule != null) {
      this.unparsed |= providerRule.unparsed;
    }
    return this;
  }

  /**
   * An organization rule that applies to a catalog model, or <code>null</code> if there is none.
   *
   * @return providerRule
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PROVIDER_RULE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public LLMObsCustomPricingCatalogRule getProviderRule() {
    return providerRule;
  }

  public void setProviderRule(LLMObsCustomPricingCatalogRule providerRule) {
    this.providerRule = providerRule;
    if (providerRule != null) {
      this.unparsed |= providerRule.unparsed;
    }
  }

  public LLMObsCustomPricingCatalogModelAttributes tiers(
      List<LLMObsCustomPricingCatalogTier> tiers) {
    this.tiers = tiers;
    for (LLMObsCustomPricingCatalogTier item : tiers) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public LLMObsCustomPricingCatalogModelAttributes addTiersItem(
      LLMObsCustomPricingCatalogTier tiersItem) {
    this.tiers.add(tiersItem);
    this.unparsed |= tiersItem.unparsed;
    return this;
  }

  /**
   * The model's public pricing tiers, in increasing <code>min_input_tokens</code> order.
   *
   * @return tiers
   */
  @JsonProperty(JSON_PROPERTY_TIERS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<LLMObsCustomPricingCatalogTier> getTiers() {
    return tiers;
  }

  public void setTiers(List<LLMObsCustomPricingCatalogTier> tiers) {
    this.tiers = tiers;
    if (tiers != null) {
      for (LLMObsCustomPricingCatalogTier item : tiers) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  /**
   * A container for additional, undeclared properties. This is a holder for any undeclared
   * properties as specified with the 'additionalProperties' keyword in the OAS document.
   */
  private Map<String, Object> additionalProperties;

  /**
   * Set the additional (undeclared) property with the specified name and value. If the property
   * does not already exist, create it otherwise replace it.
   *
   * @param key The arbitrary key to set
   * @param value The associated value
   * @return LLMObsCustomPricingCatalogModelAttributes
   */
  @JsonAnySetter
  public LLMObsCustomPricingCatalogModelAttributes putAdditionalProperty(String key, Object value) {
    if (this.additionalProperties == null) {
      this.additionalProperties = new HashMap<String, Object>();
    }
    this.additionalProperties.put(key, value);
    return this;
  }

  /**
   * Return the additional (undeclared) property.
   *
   * @return The additional properties
   */
  @JsonAnyGetter
  public Map<String, Object> getAdditionalProperties() {
    return additionalProperties;
  }

  /**
   * Return the additional (undeclared) property with the specified name.
   *
   * @param key The arbitrary key to get
   * @return The specific additional property for the given key
   */
  public Object getAdditionalProperty(String key) {
    if (this.additionalProperties == null) {
      return null;
    }
    return this.additionalProperties.get(key);
  }

  /** Return true if this LLMObsCustomPricingCatalogModelAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LLMObsCustomPricingCatalogModelAttributes llmObsCustomPricingCatalogModelAttributes =
        (LLMObsCustomPricingCatalogModelAttributes) o;
    return Objects.equals(this.modelId, llmObsCustomPricingCatalogModelAttributes.modelId)
        && Objects.equals(this.modelRule, llmObsCustomPricingCatalogModelAttributes.modelRule)
        && Objects.equals(this.providerId, llmObsCustomPricingCatalogModelAttributes.providerId)
        && Objects.equals(this.providerName, llmObsCustomPricingCatalogModelAttributes.providerName)
        && Objects.equals(this.providerRule, llmObsCustomPricingCatalogModelAttributes.providerRule)
        && Objects.equals(this.tiers, llmObsCustomPricingCatalogModelAttributes.tiers)
        && Objects.equals(
            this.additionalProperties,
            llmObsCustomPricingCatalogModelAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        modelId, modelRule, providerId, providerName, providerRule, tiers, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LLMObsCustomPricingCatalogModelAttributes {\n");
    sb.append("    modelId: ").append(toIndentedString(modelId)).append("\n");
    sb.append("    modelRule: ").append(toIndentedString(modelRule)).append("\n");
    sb.append("    providerId: ").append(toIndentedString(providerId)).append("\n");
    sb.append("    providerName: ").append(toIndentedString(providerName)).append("\n");
    sb.append("    providerRule: ").append(toIndentedString(providerRule)).append("\n");
    sb.append("    tiers: ").append(toIndentedString(tiers)).append("\n");
    sb.append("    additionalProperties: ")
        .append(toIndentedString(additionalProperties))
        .append("\n");
    sb.append('}');
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

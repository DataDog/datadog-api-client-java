/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.openapitools.jackson.nullable.JsonNullable;

/**
 * Fields to change on a custom pricing rule, applied as a JSON merge patch: a field left out keeps
 * its value, and <code>null</code> clears it. <code>rule_type</code>, <code>provider_id</code>,
 * <code>model_id</code>, and <code>service_tier</code> can't change; if sent, they must match the
 * stored rule. A provider-wide rule has no <code>model_id</code>, so only an omitted <code>model_id
 * </code> or <code>null</code> matches it.
 */
@JsonPropertyOrder({
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_APPLIES_TO_TOOLS,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_CACHE_AUDIO_READ_MTOK,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_CACHE_IMAGE_READ_MTOK,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_CACHE_READ_INPUT_MTOK,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_CACHE_WRITE_MTOK,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_EXTRA_TIERS,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_INPUT_AUDIO_MTOK,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_INPUT_IMAGE_MTOK,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_MODEL_ID,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_MODEL_MATCH,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_MULTIPLIER,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_NON_CACHED_INPUT_MTOK,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_OUTPUT_AUDIO_MTOK,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_OUTPUT_IMAGE_MTOK,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_OUTPUT_MTOK,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_PROVIDER_ID,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_RULE_TYPE,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_SERVICE_TIER,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_STORAGE_SEARCH_KCALL,
  LLMObsCustomPricingRuleUpdateAttributes.JSON_PROPERTY_WEB_SEARCH_KCALL
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class LLMObsCustomPricingRuleUpdateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_APPLIES_TO_TOOLS = "applies_to_tools";
  private JsonNullable<Boolean> appliesToTools = JsonNullable.<Boolean>undefined();

  public static final String JSON_PROPERTY_CACHE_AUDIO_READ_MTOK = "cache_audio_read_mtok";
  private JsonNullable<Double> cacheAudioReadMtok = JsonNullable.<Double>undefined();

  public static final String JSON_PROPERTY_CACHE_IMAGE_READ_MTOK = "cache_image_read_mtok";
  private JsonNullable<Double> cacheImageReadMtok = JsonNullable.<Double>undefined();

  public static final String JSON_PROPERTY_CACHE_READ_INPUT_MTOK = "cache_read_input_mtok";
  private JsonNullable<Double> cacheReadInputMtok = JsonNullable.<Double>undefined();

  public static final String JSON_PROPERTY_CACHE_WRITE_MTOK = "cache_write_mtok";
  private JsonNullable<Double> cacheWriteMtok = JsonNullable.<Double>undefined();

  public static final String JSON_PROPERTY_EXTRA_TIERS = "extra_tiers";
  private JsonNullable<List<LLMObsCustomPricingTier>> extraTiers =
      JsonNullable.<List<LLMObsCustomPricingTier>>undefined();

  public static final String JSON_PROPERTY_INPUT_AUDIO_MTOK = "input_audio_mtok";
  private JsonNullable<Double> inputAudioMtok = JsonNullable.<Double>undefined();

  public static final String JSON_PROPERTY_INPUT_IMAGE_MTOK = "input_image_mtok";
  private JsonNullable<Double> inputImageMtok = JsonNullable.<Double>undefined();

  public static final String JSON_PROPERTY_MODEL_ID = "model_id";
  private JsonNullable<String> modelId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_MODEL_MATCH = "model_match";
  private JsonNullable<LLMObsCustomPricingModelMatch> modelMatch =
      JsonNullable.<LLMObsCustomPricingModelMatch>undefined();

  public static final String JSON_PROPERTY_MULTIPLIER = "multiplier";
  private JsonNullable<Double> multiplier = JsonNullable.<Double>undefined();

  public static final String JSON_PROPERTY_NON_CACHED_INPUT_MTOK = "non_cached_input_mtok";
  private JsonNullable<Double> nonCachedInputMtok = JsonNullable.<Double>undefined();

  public static final String JSON_PROPERTY_OUTPUT_AUDIO_MTOK = "output_audio_mtok";
  private JsonNullable<Double> outputAudioMtok = JsonNullable.<Double>undefined();

  public static final String JSON_PROPERTY_OUTPUT_IMAGE_MTOK = "output_image_mtok";
  private JsonNullable<Double> outputImageMtok = JsonNullable.<Double>undefined();

  public static final String JSON_PROPERTY_OUTPUT_MTOK = "output_mtok";
  private JsonNullable<Double> outputMtok = JsonNullable.<Double>undefined();

  public static final String JSON_PROPERTY_PROVIDER_ID = "provider_id";
  private JsonNullable<String> providerId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_RULE_TYPE = "rule_type";
  private LLMObsCustomPricingRuleKind ruleType;

  public static final String JSON_PROPERTY_SERVICE_TIER = "service_tier";
  private LLMObsCustomPricingServiceTier serviceTier = LLMObsCustomPricingServiceTier.STANDARD;

  public static final String JSON_PROPERTY_STORAGE_SEARCH_KCALL = "storage_search_kcall";
  private JsonNullable<Double> storageSearchKcall = JsonNullable.<Double>undefined();

  public static final String JSON_PROPERTY_WEB_SEARCH_KCALL = "web_search_kcall";
  private JsonNullable<Double> webSearchKcall = JsonNullable.<Double>undefined();

  public LLMObsCustomPricingRuleUpdateAttributes appliesToTools(Boolean appliesToTools) {
    this.appliesToTools = JsonNullable.<Boolean>of(appliesToTools);
    return this;
  }

  /**
   * Whether the multiplier also applies to tool call rates. <code>null</code> sets it to <code>
   * false</code>.
   *
   * @return appliesToTools
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Boolean getAppliesToTools() {
    return appliesToTools.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_APPLIES_TO_TOOLS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Boolean> getAppliesToTools_JsonNullable() {
    return appliesToTools;
  }

  @JsonProperty(JSON_PROPERTY_APPLIES_TO_TOOLS)
  public void setAppliesToTools_JsonNullable(JsonNullable<Boolean> appliesToTools) {
    this.appliesToTools = appliesToTools;
  }

  public void setAppliesToTools(Boolean appliesToTools) {
    this.appliesToTools = JsonNullable.<Boolean>of(appliesToTools);
  }

  public LLMObsCustomPricingRuleUpdateAttributes cacheAudioReadMtok(Double cacheAudioReadMtok) {
    this.cacheAudioReadMtok = JsonNullable.<Double>of(cacheAudioReadMtok);
    return this;
  }

  /**
   * Cached audio input rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return cacheAudioReadMtok
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Double getCacheAudioReadMtok() {
    return cacheAudioReadMtok.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CACHE_AUDIO_READ_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Double> getCacheAudioReadMtok_JsonNullable() {
    return cacheAudioReadMtok;
  }

  @JsonProperty(JSON_PROPERTY_CACHE_AUDIO_READ_MTOK)
  public void setCacheAudioReadMtok_JsonNullable(JsonNullable<Double> cacheAudioReadMtok) {
    this.cacheAudioReadMtok = cacheAudioReadMtok;
  }

  public void setCacheAudioReadMtok(Double cacheAudioReadMtok) {
    this.cacheAudioReadMtok = JsonNullable.<Double>of(cacheAudioReadMtok);
  }

  public LLMObsCustomPricingRuleUpdateAttributes cacheImageReadMtok(Double cacheImageReadMtok) {
    this.cacheImageReadMtok = JsonNullable.<Double>of(cacheImageReadMtok);
    return this;
  }

  /**
   * Cached image input rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return cacheImageReadMtok
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Double getCacheImageReadMtok() {
    return cacheImageReadMtok.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CACHE_IMAGE_READ_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Double> getCacheImageReadMtok_JsonNullable() {
    return cacheImageReadMtok;
  }

  @JsonProperty(JSON_PROPERTY_CACHE_IMAGE_READ_MTOK)
  public void setCacheImageReadMtok_JsonNullable(JsonNullable<Double> cacheImageReadMtok) {
    this.cacheImageReadMtok = cacheImageReadMtok;
  }

  public void setCacheImageReadMtok(Double cacheImageReadMtok) {
    this.cacheImageReadMtok = JsonNullable.<Double>of(cacheImageReadMtok);
  }

  public LLMObsCustomPricingRuleUpdateAttributes cacheReadInputMtok(Double cacheReadInputMtok) {
    this.cacheReadInputMtok = JsonNullable.<Double>of(cacheReadInputMtok);
    return this;
  }

  /**
   * Cache-read input rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return cacheReadInputMtok
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Double getCacheReadInputMtok() {
    return cacheReadInputMtok.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CACHE_READ_INPUT_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Double> getCacheReadInputMtok_JsonNullable() {
    return cacheReadInputMtok;
  }

  @JsonProperty(JSON_PROPERTY_CACHE_READ_INPUT_MTOK)
  public void setCacheReadInputMtok_JsonNullable(JsonNullable<Double> cacheReadInputMtok) {
    this.cacheReadInputMtok = cacheReadInputMtok;
  }

  public void setCacheReadInputMtok(Double cacheReadInputMtok) {
    this.cacheReadInputMtok = JsonNullable.<Double>of(cacheReadInputMtok);
  }

  public LLMObsCustomPricingRuleUpdateAttributes cacheWriteMtok(Double cacheWriteMtok) {
    this.cacheWriteMtok = JsonNullable.<Double>of(cacheWriteMtok);
    return this;
  }

  /**
   * Cache-write input rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return cacheWriteMtok
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Double getCacheWriteMtok() {
    return cacheWriteMtok.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CACHE_WRITE_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Double> getCacheWriteMtok_JsonNullable() {
    return cacheWriteMtok;
  }

  @JsonProperty(JSON_PROPERTY_CACHE_WRITE_MTOK)
  public void setCacheWriteMtok_JsonNullable(JsonNullable<Double> cacheWriteMtok) {
    this.cacheWriteMtok = cacheWriteMtok;
  }

  public void setCacheWriteMtok(Double cacheWriteMtok) {
    this.cacheWriteMtok = JsonNullable.<Double>of(cacheWriteMtok);
  }

  public LLMObsCustomPricingRuleUpdateAttributes extraTiers(
      List<LLMObsCustomPricingTier> extraTiers) {
    this.extraTiers = JsonNullable.<List<LLMObsCustomPricingTier>>of(extraTiers);
    return this;
  }

  public LLMObsCustomPricingRuleUpdateAttributes addExtraTiersItem(
      LLMObsCustomPricingTier extraTiersItem) {
    if (this.extraTiers == null || !this.extraTiers.isPresent()) {
      this.extraTiers = JsonNullable.<List<LLMObsCustomPricingTier>>of(new ArrayList<>());
    }
    try {
      this.extraTiers.get().add(extraTiersItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * Long-context tiers, in strictly increasing <code>min_input_tokens</code> order. At most 10
   * tiers. Replaces the rule's tiers; <code>null</code> removes them. Only allowed on <code>
   * custom_catalog_rates</code> and <code>custom_model</code> rules.
   *
   * @return extraTiers
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public List<LLMObsCustomPricingTier> getExtraTiers() {
    return extraTiers.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_EXTRA_TIERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<List<LLMObsCustomPricingTier>> getExtraTiers_JsonNullable() {
    return extraTiers;
  }

  @JsonProperty(JSON_PROPERTY_EXTRA_TIERS)
  public void setExtraTiers_JsonNullable(JsonNullable<List<LLMObsCustomPricingTier>> extraTiers) {
    this.extraTiers = extraTiers;
  }

  public void setExtraTiers(List<LLMObsCustomPricingTier> extraTiers) {
    this.extraTiers = JsonNullable.<List<LLMObsCustomPricingTier>>of(extraTiers);
  }

  public LLMObsCustomPricingRuleUpdateAttributes inputAudioMtok(Double inputAudioMtok) {
    this.inputAudioMtok = JsonNullable.<Double>of(inputAudioMtok);
    return this;
  }

  /**
   * Audio input rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return inputAudioMtok
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Double getInputAudioMtok() {
    return inputAudioMtok.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_INPUT_AUDIO_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Double> getInputAudioMtok_JsonNullable() {
    return inputAudioMtok;
  }

  @JsonProperty(JSON_PROPERTY_INPUT_AUDIO_MTOK)
  public void setInputAudioMtok_JsonNullable(JsonNullable<Double> inputAudioMtok) {
    this.inputAudioMtok = inputAudioMtok;
  }

  public void setInputAudioMtok(Double inputAudioMtok) {
    this.inputAudioMtok = JsonNullable.<Double>of(inputAudioMtok);
  }

  public LLMObsCustomPricingRuleUpdateAttributes inputImageMtok(Double inputImageMtok) {
    this.inputImageMtok = JsonNullable.<Double>of(inputImageMtok);
    return this;
  }

  /**
   * Image input rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return inputImageMtok
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Double getInputImageMtok() {
    return inputImageMtok.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_INPUT_IMAGE_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Double> getInputImageMtok_JsonNullable() {
    return inputImageMtok;
  }

  @JsonProperty(JSON_PROPERTY_INPUT_IMAGE_MTOK)
  public void setInputImageMtok_JsonNullable(JsonNullable<Double> inputImageMtok) {
    this.inputImageMtok = inputImageMtok;
  }

  public void setInputImageMtok(Double inputImageMtok) {
    this.inputImageMtok = JsonNullable.<Double>of(inputImageMtok);
  }

  public LLMObsCustomPricingRuleUpdateAttributes modelId(String modelId) {
    this.modelId = JsonNullable.<String>of(modelId);
    return this;
  }

  /**
   * The rule's model ID. Can't change.
   *
   * @return modelId
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getModelId() {
    return modelId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_MODEL_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getModelId_JsonNullable() {
    return modelId;
  }

  @JsonProperty(JSON_PROPERTY_MODEL_ID)
  public void setModelId_JsonNullable(JsonNullable<String> modelId) {
    this.modelId = modelId;
  }

  public void setModelId(String modelId) {
    this.modelId = JsonNullable.<String>of(modelId);
  }

  public LLMObsCustomPricingRuleUpdateAttributes modelMatch(
      LLMObsCustomPricingModelMatch modelMatch) {
    this.modelMatch = JsonNullable.<LLMObsCustomPricingModelMatch>of(modelMatch);
    return this;
  }

  /**
   * Additional model names that a <code>custom_model</code> rule applies to. Set exactly one key:
   * <code>equals</code>, <code>starts_with</code>, <code>ends_with</code>, or <code>contains</code>
   * with a non-empty string, or <code>or</code> with a flat list of those conditions. Regular
   * expressions, <code>and</code>, and nested <code>or</code> are not supported. The compact JSON
   * must be at most 1 KiB. Only allowed on <code>custom_model</code> rules.
   *
   * @return modelMatch
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public LLMObsCustomPricingModelMatch getModelMatch() {
    return modelMatch.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_MODEL_MATCH)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<LLMObsCustomPricingModelMatch> getModelMatch_JsonNullable() {
    return modelMatch;
  }

  @JsonProperty(JSON_PROPERTY_MODEL_MATCH)
  public void setModelMatch_JsonNullable(JsonNullable<LLMObsCustomPricingModelMatch> modelMatch) {
    this.modelMatch = modelMatch;
  }

  public void setModelMatch(LLMObsCustomPricingModelMatch modelMatch) {
    this.modelMatch = JsonNullable.<LLMObsCustomPricingModelMatch>of(modelMatch);
  }

  public LLMObsCustomPricingRuleUpdateAttributes multiplier(Double multiplier) {
    this.multiplier = JsonNullable.<Double>of(multiplier);
    return this;
  }

  /**
   * Factor applied to the public rates, greater than 0 and at most 50. minimum: 0 maximum: 50
   *
   * @return multiplier
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Double getMultiplier() {
    return multiplier.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_MULTIPLIER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Double> getMultiplier_JsonNullable() {
    return multiplier;
  }

  @JsonProperty(JSON_PROPERTY_MULTIPLIER)
  public void setMultiplier_JsonNullable(JsonNullable<Double> multiplier) {
    this.multiplier = multiplier;
  }

  public void setMultiplier(Double multiplier) {
    this.multiplier = JsonNullable.<Double>of(multiplier);
  }

  public LLMObsCustomPricingRuleUpdateAttributes nonCachedInputMtok(Double nonCachedInputMtok) {
    this.nonCachedInputMtok = JsonNullable.<Double>of(nonCachedInputMtok);
    return this;
  }

  /**
   * Non-cached input rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return nonCachedInputMtok
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Double getNonCachedInputMtok() {
    return nonCachedInputMtok.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_NON_CACHED_INPUT_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Double> getNonCachedInputMtok_JsonNullable() {
    return nonCachedInputMtok;
  }

  @JsonProperty(JSON_PROPERTY_NON_CACHED_INPUT_MTOK)
  public void setNonCachedInputMtok_JsonNullable(JsonNullable<Double> nonCachedInputMtok) {
    this.nonCachedInputMtok = nonCachedInputMtok;
  }

  public void setNonCachedInputMtok(Double nonCachedInputMtok) {
    this.nonCachedInputMtok = JsonNullable.<Double>of(nonCachedInputMtok);
  }

  public LLMObsCustomPricingRuleUpdateAttributes outputAudioMtok(Double outputAudioMtok) {
    this.outputAudioMtok = JsonNullable.<Double>of(outputAudioMtok);
    return this;
  }

  /**
   * Audio output rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return outputAudioMtok
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Double getOutputAudioMtok() {
    return outputAudioMtok.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_OUTPUT_AUDIO_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Double> getOutputAudioMtok_JsonNullable() {
    return outputAudioMtok;
  }

  @JsonProperty(JSON_PROPERTY_OUTPUT_AUDIO_MTOK)
  public void setOutputAudioMtok_JsonNullable(JsonNullable<Double> outputAudioMtok) {
    this.outputAudioMtok = outputAudioMtok;
  }

  public void setOutputAudioMtok(Double outputAudioMtok) {
    this.outputAudioMtok = JsonNullable.<Double>of(outputAudioMtok);
  }

  public LLMObsCustomPricingRuleUpdateAttributes outputImageMtok(Double outputImageMtok) {
    this.outputImageMtok = JsonNullable.<Double>of(outputImageMtok);
    return this;
  }

  /**
   * Image output rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return outputImageMtok
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Double getOutputImageMtok() {
    return outputImageMtok.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_OUTPUT_IMAGE_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Double> getOutputImageMtok_JsonNullable() {
    return outputImageMtok;
  }

  @JsonProperty(JSON_PROPERTY_OUTPUT_IMAGE_MTOK)
  public void setOutputImageMtok_JsonNullable(JsonNullable<Double> outputImageMtok) {
    this.outputImageMtok = outputImageMtok;
  }

  public void setOutputImageMtok(Double outputImageMtok) {
    this.outputImageMtok = JsonNullable.<Double>of(outputImageMtok);
  }

  public LLMObsCustomPricingRuleUpdateAttributes outputMtok(Double outputMtok) {
    this.outputMtok = JsonNullable.<Double>of(outputMtok);
    return this;
  }

  /**
   * Output rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return outputMtok
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Double getOutputMtok() {
    return outputMtok.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_OUTPUT_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Double> getOutputMtok_JsonNullable() {
    return outputMtok;
  }

  @JsonProperty(JSON_PROPERTY_OUTPUT_MTOK)
  public void setOutputMtok_JsonNullable(JsonNullable<Double> outputMtok) {
    this.outputMtok = outputMtok;
  }

  public void setOutputMtok(Double outputMtok) {
    this.outputMtok = JsonNullable.<Double>of(outputMtok);
  }

  public LLMObsCustomPricingRuleUpdateAttributes providerId(String providerId) {
    this.providerId = JsonNullable.<String>of(providerId);
    return this;
  }

  /**
   * The rule's provider ID. Can't change.
   *
   * @return providerId
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getProviderId() {
    return providerId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_PROVIDER_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getProviderId_JsonNullable() {
    return providerId;
  }

  @JsonProperty(JSON_PROPERTY_PROVIDER_ID)
  public void setProviderId_JsonNullable(JsonNullable<String> providerId) {
    this.providerId = providerId;
  }

  public void setProviderId(String providerId) {
    this.providerId = JsonNullable.<String>of(providerId);
  }

  public LLMObsCustomPricingRuleUpdateAttributes ruleType(LLMObsCustomPricingRuleKind ruleType) {
    this.ruleType = ruleType;
    this.unparsed |= !ruleType.isValid();
    return this;
  }

  /**
   * How the rule prices spans. <code>multiplier_for_model</code> scales the public rates of one
   * catalog model. <code>multiplier_for_provider</code> scales the public rates of every catalog
   * model from a provider. <code>custom_catalog_rates</code> overrides some or all public rates of
   * a catalog model. <code>custom_model</code> prices a model that is not in the public catalog.
   *
   * @return ruleType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RULE_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public LLMObsCustomPricingRuleKind getRuleType() {
    return ruleType;
  }

  public void setRuleType(LLMObsCustomPricingRuleKind ruleType) {
    if (!ruleType.isValid()) {
      this.unparsed = true;
    }
    this.ruleType = ruleType;
  }

  public LLMObsCustomPricingRuleUpdateAttributes serviceTier(
      LLMObsCustomPricingServiceTier serviceTier) {
    this.serviceTier = serviceTier;
    this.unparsed |= !serviceTier.isValid();
    return this;
  }

  /**
   * The provider service tier the rule applies to. Only <code>standard</code> is supported.
   *
   * @return serviceTier
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SERVICE_TIER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public LLMObsCustomPricingServiceTier getServiceTier() {
    return serviceTier;
  }

  public void setServiceTier(LLMObsCustomPricingServiceTier serviceTier) {
    if (!serviceTier.isValid()) {
      this.unparsed = true;
    }
    this.serviceTier = serviceTier;
  }

  public LLMObsCustomPricingRuleUpdateAttributes storageSearchKcall(Double storageSearchKcall) {
    this.storageSearchKcall = JsonNullable.<Double>of(storageSearchKcall);
    return this;
  }

  /**
   * Storage search rate, in USD per 1,000 calls. minimum: 0 maximum: 5000
   *
   * @return storageSearchKcall
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Double getStorageSearchKcall() {
    return storageSearchKcall.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_STORAGE_SEARCH_KCALL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Double> getStorageSearchKcall_JsonNullable() {
    return storageSearchKcall;
  }

  @JsonProperty(JSON_PROPERTY_STORAGE_SEARCH_KCALL)
  public void setStorageSearchKcall_JsonNullable(JsonNullable<Double> storageSearchKcall) {
    this.storageSearchKcall = storageSearchKcall;
  }

  public void setStorageSearchKcall(Double storageSearchKcall) {
    this.storageSearchKcall = JsonNullable.<Double>of(storageSearchKcall);
  }

  public LLMObsCustomPricingRuleUpdateAttributes webSearchKcall(Double webSearchKcall) {
    this.webSearchKcall = JsonNullable.<Double>of(webSearchKcall);
    return this;
  }

  /**
   * Web search rate, in USD per 1,000 calls. minimum: 0 maximum: 5000
   *
   * @return webSearchKcall
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Double getWebSearchKcall() {
    return webSearchKcall.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_WEB_SEARCH_KCALL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Double> getWebSearchKcall_JsonNullable() {
    return webSearchKcall;
  }

  @JsonProperty(JSON_PROPERTY_WEB_SEARCH_KCALL)
  public void setWebSearchKcall_JsonNullable(JsonNullable<Double> webSearchKcall) {
    this.webSearchKcall = webSearchKcall;
  }

  public void setWebSearchKcall(Double webSearchKcall) {
    this.webSearchKcall = JsonNullable.<Double>of(webSearchKcall);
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
   * @return LLMObsCustomPricingRuleUpdateAttributes
   */
  @JsonAnySetter
  public LLMObsCustomPricingRuleUpdateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this LLMObsCustomPricingRuleUpdateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LLMObsCustomPricingRuleUpdateAttributes llmObsCustomPricingRuleUpdateAttributes =
        (LLMObsCustomPricingRuleUpdateAttributes) o;
    return Objects.equals(
            this.appliesToTools, llmObsCustomPricingRuleUpdateAttributes.appliesToTools)
        && Objects.equals(
            this.cacheAudioReadMtok, llmObsCustomPricingRuleUpdateAttributes.cacheAudioReadMtok)
        && Objects.equals(
            this.cacheImageReadMtok, llmObsCustomPricingRuleUpdateAttributes.cacheImageReadMtok)
        && Objects.equals(
            this.cacheReadInputMtok, llmObsCustomPricingRuleUpdateAttributes.cacheReadInputMtok)
        && Objects.equals(
            this.cacheWriteMtok, llmObsCustomPricingRuleUpdateAttributes.cacheWriteMtok)
        && Objects.equals(this.extraTiers, llmObsCustomPricingRuleUpdateAttributes.extraTiers)
        && Objects.equals(
            this.inputAudioMtok, llmObsCustomPricingRuleUpdateAttributes.inputAudioMtok)
        && Objects.equals(
            this.inputImageMtok, llmObsCustomPricingRuleUpdateAttributes.inputImageMtok)
        && Objects.equals(this.modelId, llmObsCustomPricingRuleUpdateAttributes.modelId)
        && Objects.equals(this.modelMatch, llmObsCustomPricingRuleUpdateAttributes.modelMatch)
        && Objects.equals(this.multiplier, llmObsCustomPricingRuleUpdateAttributes.multiplier)
        && Objects.equals(
            this.nonCachedInputMtok, llmObsCustomPricingRuleUpdateAttributes.nonCachedInputMtok)
        && Objects.equals(
            this.outputAudioMtok, llmObsCustomPricingRuleUpdateAttributes.outputAudioMtok)
        && Objects.equals(
            this.outputImageMtok, llmObsCustomPricingRuleUpdateAttributes.outputImageMtok)
        && Objects.equals(this.outputMtok, llmObsCustomPricingRuleUpdateAttributes.outputMtok)
        && Objects.equals(this.providerId, llmObsCustomPricingRuleUpdateAttributes.providerId)
        && Objects.equals(this.ruleType, llmObsCustomPricingRuleUpdateAttributes.ruleType)
        && Objects.equals(this.serviceTier, llmObsCustomPricingRuleUpdateAttributes.serviceTier)
        && Objects.equals(
            this.storageSearchKcall, llmObsCustomPricingRuleUpdateAttributes.storageSearchKcall)
        && Objects.equals(
            this.webSearchKcall, llmObsCustomPricingRuleUpdateAttributes.webSearchKcall)
        && Objects.equals(
            this.additionalProperties,
            llmObsCustomPricingRuleUpdateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        appliesToTools,
        cacheAudioReadMtok,
        cacheImageReadMtok,
        cacheReadInputMtok,
        cacheWriteMtok,
        extraTiers,
        inputAudioMtok,
        inputImageMtok,
        modelId,
        modelMatch,
        multiplier,
        nonCachedInputMtok,
        outputAudioMtok,
        outputImageMtok,
        outputMtok,
        providerId,
        ruleType,
        serviceTier,
        storageSearchKcall,
        webSearchKcall,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LLMObsCustomPricingRuleUpdateAttributes {\n");
    sb.append("    appliesToTools: ").append(toIndentedString(appliesToTools)).append("\n");
    sb.append("    cacheAudioReadMtok: ").append(toIndentedString(cacheAudioReadMtok)).append("\n");
    sb.append("    cacheImageReadMtok: ").append(toIndentedString(cacheImageReadMtok)).append("\n");
    sb.append("    cacheReadInputMtok: ").append(toIndentedString(cacheReadInputMtok)).append("\n");
    sb.append("    cacheWriteMtok: ").append(toIndentedString(cacheWriteMtok)).append("\n");
    sb.append("    extraTiers: ").append(toIndentedString(extraTiers)).append("\n");
    sb.append("    inputAudioMtok: ").append(toIndentedString(inputAudioMtok)).append("\n");
    sb.append("    inputImageMtok: ").append(toIndentedString(inputImageMtok)).append("\n");
    sb.append("    modelId: ").append(toIndentedString(modelId)).append("\n");
    sb.append("    modelMatch: ").append(toIndentedString(modelMatch)).append("\n");
    sb.append("    multiplier: ").append(toIndentedString(multiplier)).append("\n");
    sb.append("    nonCachedInputMtok: ").append(toIndentedString(nonCachedInputMtok)).append("\n");
    sb.append("    outputAudioMtok: ").append(toIndentedString(outputAudioMtok)).append("\n");
    sb.append("    outputImageMtok: ").append(toIndentedString(outputImageMtok)).append("\n");
    sb.append("    outputMtok: ").append(toIndentedString(outputMtok)).append("\n");
    sb.append("    providerId: ").append(toIndentedString(providerId)).append("\n");
    sb.append("    ruleType: ").append(toIndentedString(ruleType)).append("\n");
    sb.append("    serviceTier: ").append(toIndentedString(serviceTier)).append("\n");
    sb.append("    storageSearchKcall: ").append(toIndentedString(storageSearchKcall)).append("\n");
    sb.append("    webSearchKcall: ").append(toIndentedString(webSearchKcall)).append("\n");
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

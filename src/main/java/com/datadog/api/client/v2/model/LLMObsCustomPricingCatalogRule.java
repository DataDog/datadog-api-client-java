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
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** An organization rule that applies to a catalog model, or <code>null</code> if there is none. */
@JsonPropertyOrder({
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_APPLIES_TO_TOOLS,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_CACHE_AUDIO_READ_MTOK,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_CACHE_IMAGE_READ_MTOK,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_CACHE_READ_INPUT_MTOK,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_CACHE_WRITE_MTOK,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_CREATED_AT,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_CREATED_BY,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_EXTRA_TIERS,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_INPUT_AUDIO_MTOK,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_INPUT_IMAGE_MTOK,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_MODEL_ID,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_MODEL_MATCH,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_MULTIPLIER,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_NON_CACHED_INPUT_MTOK,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_OUTPUT_AUDIO_MTOK,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_OUTPUT_IMAGE_MTOK,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_OUTPUT_MTOK,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_PROVIDER_ID,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_RULE_ID,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_RULE_TYPE,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_SERVICE_TIER,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_STORAGE_SEARCH_KCALL,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_UPDATED_AT,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_UPDATED_BY,
  LLMObsCustomPricingCatalogRule.JSON_PROPERTY_WEB_SEARCH_KCALL
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class LLMObsCustomPricingCatalogRule {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_APPLIES_TO_TOOLS = "applies_to_tools";
  private Boolean appliesToTools;

  public static final String JSON_PROPERTY_CACHE_AUDIO_READ_MTOK = "cache_audio_read_mtok";
  private Double cacheAudioReadMtok;

  public static final String JSON_PROPERTY_CACHE_IMAGE_READ_MTOK = "cache_image_read_mtok";
  private Double cacheImageReadMtok;

  public static final String JSON_PROPERTY_CACHE_READ_INPUT_MTOK = "cache_read_input_mtok";
  private Double cacheReadInputMtok;

  public static final String JSON_PROPERTY_CACHE_WRITE_MTOK = "cache_write_mtok";
  private Double cacheWriteMtok;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_CREATED_BY = "created_by";
  private UUID createdBy;

  public static final String JSON_PROPERTY_EXTRA_TIERS = "extra_tiers";
  private List<LLMObsCustomPricingTier> extraTiers = new ArrayList<>();

  public static final String JSON_PROPERTY_INPUT_AUDIO_MTOK = "input_audio_mtok";
  private Double inputAudioMtok;

  public static final String JSON_PROPERTY_INPUT_IMAGE_MTOK = "input_image_mtok";
  private Double inputImageMtok;

  public static final String JSON_PROPERTY_MODEL_ID = "model_id";
  private String modelId;

  public static final String JSON_PROPERTY_MODEL_MATCH = "model_match";
  private LLMObsCustomPricingModelMatch modelMatch;

  public static final String JSON_PROPERTY_MULTIPLIER = "multiplier";
  private Double multiplier;

  public static final String JSON_PROPERTY_NON_CACHED_INPUT_MTOK = "non_cached_input_mtok";
  private Double nonCachedInputMtok;

  public static final String JSON_PROPERTY_OUTPUT_AUDIO_MTOK = "output_audio_mtok";
  private Double outputAudioMtok;

  public static final String JSON_PROPERTY_OUTPUT_IMAGE_MTOK = "output_image_mtok";
  private Double outputImageMtok;

  public static final String JSON_PROPERTY_OUTPUT_MTOK = "output_mtok";
  private Double outputMtok;

  public static final String JSON_PROPERTY_PROVIDER_ID = "provider_id";
  private String providerId;

  public static final String JSON_PROPERTY_RULE_ID = "rule_id";
  private UUID ruleId;

  public static final String JSON_PROPERTY_RULE_TYPE = "rule_type";
  private LLMObsCustomPricingRuleKind ruleType;

  public static final String JSON_PROPERTY_SERVICE_TIER = "service_tier";
  private LLMObsCustomPricingServiceTier serviceTier = LLMObsCustomPricingServiceTier.STANDARD;

  public static final String JSON_PROPERTY_STORAGE_SEARCH_KCALL = "storage_search_kcall";
  private Double storageSearchKcall;

  public static final String JSON_PROPERTY_UPDATED_AT = "updated_at";
  private OffsetDateTime updatedAt;

  public static final String JSON_PROPERTY_UPDATED_BY = "updated_by";
  private UUID updatedBy;

  public static final String JSON_PROPERTY_WEB_SEARCH_KCALL = "web_search_kcall";
  private Double webSearchKcall;

  public LLMObsCustomPricingCatalogRule() {}

  @JsonCreator
  public LLMObsCustomPricingCatalogRule(
      @JsonProperty(required = true, value = JSON_PROPERTY_APPLIES_TO_TOOLS) Boolean appliesToTools,
      @JsonProperty(required = true, value = JSON_PROPERTY_CACHE_AUDIO_READ_MTOK)
          Double cacheAudioReadMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_CACHE_IMAGE_READ_MTOK)
          Double cacheImageReadMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_CACHE_READ_INPUT_MTOK)
          Double cacheReadInputMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_CACHE_WRITE_MTOK) Double cacheWriteMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_BY) UUID createdBy,
      @JsonProperty(required = true, value = JSON_PROPERTY_EXTRA_TIERS)
          List<LLMObsCustomPricingTier> extraTiers,
      @JsonProperty(required = true, value = JSON_PROPERTY_INPUT_AUDIO_MTOK) Double inputAudioMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_INPUT_IMAGE_MTOK) Double inputImageMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODEL_ID) String modelId,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODEL_MATCH)
          LLMObsCustomPricingModelMatch modelMatch,
      @JsonProperty(required = true, value = JSON_PROPERTY_MULTIPLIER) Double multiplier,
      @JsonProperty(required = true, value = JSON_PROPERTY_NON_CACHED_INPUT_MTOK)
          Double nonCachedInputMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_OUTPUT_AUDIO_MTOK)
          Double outputAudioMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_OUTPUT_IMAGE_MTOK)
          Double outputImageMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_OUTPUT_MTOK) Double outputMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_PROVIDER_ID) String providerId,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE_ID) UUID ruleId,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE_TYPE)
          LLMObsCustomPricingRuleKind ruleType,
      @JsonProperty(required = true, value = JSON_PROPERTY_SERVICE_TIER)
          LLMObsCustomPricingServiceTier serviceTier,
      @JsonProperty(required = true, value = JSON_PROPERTY_STORAGE_SEARCH_KCALL)
          Double storageSearchKcall,
      @JsonProperty(required = true, value = JSON_PROPERTY_UPDATED_AT) OffsetDateTime updatedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_UPDATED_BY) UUID updatedBy,
      @JsonProperty(required = true, value = JSON_PROPERTY_WEB_SEARCH_KCALL)
          Double webSearchKcall) {
    this.appliesToTools = appliesToTools;
    this.cacheAudioReadMtok = cacheAudioReadMtok;
    if (cacheAudioReadMtok != null) {}
    this.cacheImageReadMtok = cacheImageReadMtok;
    if (cacheImageReadMtok != null) {}
    this.cacheReadInputMtok = cacheReadInputMtok;
    if (cacheReadInputMtok != null) {}
    this.cacheWriteMtok = cacheWriteMtok;
    if (cacheWriteMtok != null) {}
    this.createdAt = createdAt;
    this.createdBy = createdBy;
    this.extraTiers = extraTiers;
    for (LLMObsCustomPricingTier item : extraTiers) {
      this.unparsed |= item.unparsed;
    }
    this.inputAudioMtok = inputAudioMtok;
    if (inputAudioMtok != null) {}
    this.inputImageMtok = inputImageMtok;
    if (inputImageMtok != null) {}
    this.modelId = modelId;
    if (modelId != null) {}
    this.modelMatch = modelMatch;
    if (modelMatch != null) {
      this.unparsed |= modelMatch.unparsed;
    }
    this.multiplier = multiplier;
    if (multiplier != null) {}
    this.nonCachedInputMtok = nonCachedInputMtok;
    if (nonCachedInputMtok != null) {}
    this.outputAudioMtok = outputAudioMtok;
    if (outputAudioMtok != null) {}
    this.outputImageMtok = outputImageMtok;
    if (outputImageMtok != null) {}
    this.outputMtok = outputMtok;
    if (outputMtok != null) {}
    this.providerId = providerId;
    this.ruleId = ruleId;
    this.ruleType = ruleType;
    this.unparsed |= !ruleType.isValid();
    this.serviceTier = serviceTier;
    this.unparsed |= !serviceTier.isValid();
    this.storageSearchKcall = storageSearchKcall;
    if (storageSearchKcall != null) {}
    this.updatedAt = updatedAt;
    this.updatedBy = updatedBy;
    this.webSearchKcall = webSearchKcall;
    if (webSearchKcall != null) {}
  }

  public LLMObsCustomPricingCatalogRule appliesToTools(Boolean appliesToTools) {
    this.appliesToTools = appliesToTools;
    return this;
  }

  /**
   * Whether the multiplier also applies to tool call rates.
   *
   * @return appliesToTools
   */
  @JsonProperty(JSON_PROPERTY_APPLIES_TO_TOOLS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getAppliesToTools() {
    return appliesToTools;
  }

  public void setAppliesToTools(Boolean appliesToTools) {
    this.appliesToTools = appliesToTools;
  }

  public LLMObsCustomPricingCatalogRule cacheAudioReadMtok(Double cacheAudioReadMtok) {
    this.cacheAudioReadMtok = cacheAudioReadMtok;
    if (cacheAudioReadMtok != null) {}
    return this;
  }

  /**
   * Cached audio input rate, in USD per 1M tokens.
   *
   * @return cacheAudioReadMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CACHE_AUDIO_READ_MTOK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getCacheAudioReadMtok() {
    return cacheAudioReadMtok;
  }

  public void setCacheAudioReadMtok(Double cacheAudioReadMtok) {
    this.cacheAudioReadMtok = cacheAudioReadMtok;
  }

  public LLMObsCustomPricingCatalogRule cacheImageReadMtok(Double cacheImageReadMtok) {
    this.cacheImageReadMtok = cacheImageReadMtok;
    if (cacheImageReadMtok != null) {}
    return this;
  }

  /**
   * Cached image input rate, in USD per 1M tokens.
   *
   * @return cacheImageReadMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CACHE_IMAGE_READ_MTOK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getCacheImageReadMtok() {
    return cacheImageReadMtok;
  }

  public void setCacheImageReadMtok(Double cacheImageReadMtok) {
    this.cacheImageReadMtok = cacheImageReadMtok;
  }

  public LLMObsCustomPricingCatalogRule cacheReadInputMtok(Double cacheReadInputMtok) {
    this.cacheReadInputMtok = cacheReadInputMtok;
    if (cacheReadInputMtok != null) {}
    return this;
  }

  /**
   * Cache-read input rate, in USD per 1M tokens.
   *
   * @return cacheReadInputMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CACHE_READ_INPUT_MTOK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getCacheReadInputMtok() {
    return cacheReadInputMtok;
  }

  public void setCacheReadInputMtok(Double cacheReadInputMtok) {
    this.cacheReadInputMtok = cacheReadInputMtok;
  }

  public LLMObsCustomPricingCatalogRule cacheWriteMtok(Double cacheWriteMtok) {
    this.cacheWriteMtok = cacheWriteMtok;
    if (cacheWriteMtok != null) {}
    return this;
  }

  /**
   * Cache-write input rate, in USD per 1M tokens.
   *
   * @return cacheWriteMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CACHE_WRITE_MTOK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getCacheWriteMtok() {
    return cacheWriteMtok;
  }

  public void setCacheWriteMtok(Double cacheWriteMtok) {
    this.cacheWriteMtok = cacheWriteMtok;
  }

  public LLMObsCustomPricingCatalogRule createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * When the rule was created.
   *
   * @return createdAt
   */
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public LLMObsCustomPricingCatalogRule createdBy(UUID createdBy) {
    this.createdBy = createdBy;
    return this;
  }

  /**
   * UUID of the user who created the rule.
   *
   * @return createdBy
   */
  @JsonProperty(JSON_PROPERTY_CREATED_BY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(UUID createdBy) {
    this.createdBy = createdBy;
  }

  public LLMObsCustomPricingCatalogRule extraTiers(List<LLMObsCustomPricingTier> extraTiers) {
    this.extraTiers = extraTiers;
    for (LLMObsCustomPricingTier item : extraTiers) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public LLMObsCustomPricingCatalogRule addExtraTiersItem(LLMObsCustomPricingTier extraTiersItem) {
    this.extraTiers.add(extraTiersItem);
    this.unparsed |= extraTiersItem.unparsed;
    return this;
  }

  /**
   * Long-context tiers, in strictly increasing <code>min_input_tokens</code> order. At most 10
   * tiers. Only allowed on <code>custom_catalog_rates</code> and <code>custom_model</code> rules.
   *
   * @return extraTiers
   */
  @JsonProperty(JSON_PROPERTY_EXTRA_TIERS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<LLMObsCustomPricingTier> getExtraTiers() {
    return extraTiers;
  }

  public void setExtraTiers(List<LLMObsCustomPricingTier> extraTiers) {
    this.extraTiers = extraTiers;
    if (extraTiers != null) {
      for (LLMObsCustomPricingTier item : extraTiers) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public LLMObsCustomPricingCatalogRule inputAudioMtok(Double inputAudioMtok) {
    this.inputAudioMtok = inputAudioMtok;
    if (inputAudioMtok != null) {}
    return this;
  }

  /**
   * Audio input rate, in USD per 1M tokens.
   *
   * @return inputAudioMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INPUT_AUDIO_MTOK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getInputAudioMtok() {
    return inputAudioMtok;
  }

  public void setInputAudioMtok(Double inputAudioMtok) {
    this.inputAudioMtok = inputAudioMtok;
  }

  public LLMObsCustomPricingCatalogRule inputImageMtok(Double inputImageMtok) {
    this.inputImageMtok = inputImageMtok;
    if (inputImageMtok != null) {}
    return this;
  }

  /**
   * Image input rate, in USD per 1M tokens.
   *
   * @return inputImageMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INPUT_IMAGE_MTOK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getInputImageMtok() {
    return inputImageMtok;
  }

  public void setInputImageMtok(Double inputImageMtok) {
    this.inputImageMtok = inputImageMtok;
  }

  public LLMObsCustomPricingCatalogRule modelId(String modelId) {
    this.modelId = modelId;
    if (modelId != null) {}
    return this;
  }

  /**
   * The lowercase model ID. <code>null</code> on <code>multiplier_for_provider</code> rules.
   *
   * @return modelId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MODEL_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getModelId() {
    return modelId;
  }

  public void setModelId(String modelId) {
    this.modelId = modelId;
  }

  public LLMObsCustomPricingCatalogRule modelMatch(LLMObsCustomPricingModelMatch modelMatch) {
    this.modelMatch = modelMatch;
    if (modelMatch != null) {
      this.unparsed |= modelMatch.unparsed;
    }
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
  @JsonProperty(JSON_PROPERTY_MODEL_MATCH)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public LLMObsCustomPricingModelMatch getModelMatch() {
    return modelMatch;
  }

  public void setModelMatch(LLMObsCustomPricingModelMatch modelMatch) {
    this.modelMatch = modelMatch;
    if (modelMatch != null) {
      this.unparsed |= modelMatch.unparsed;
    }
  }

  public LLMObsCustomPricingCatalogRule multiplier(Double multiplier) {
    this.multiplier = multiplier;
    if (multiplier != null) {}
    return this;
  }

  /**
   * Factor applied to the public rates. Set on multiplier rules only.
   *
   * @return multiplier
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MULTIPLIER)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getMultiplier() {
    return multiplier;
  }

  public void setMultiplier(Double multiplier) {
    this.multiplier = multiplier;
  }

  public LLMObsCustomPricingCatalogRule nonCachedInputMtok(Double nonCachedInputMtok) {
    this.nonCachedInputMtok = nonCachedInputMtok;
    if (nonCachedInputMtok != null) {}
    return this;
  }

  /**
   * Non-cached input rate, in USD per 1M tokens.
   *
   * @return nonCachedInputMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NON_CACHED_INPUT_MTOK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getNonCachedInputMtok() {
    return nonCachedInputMtok;
  }

  public void setNonCachedInputMtok(Double nonCachedInputMtok) {
    this.nonCachedInputMtok = nonCachedInputMtok;
  }

  public LLMObsCustomPricingCatalogRule outputAudioMtok(Double outputAudioMtok) {
    this.outputAudioMtok = outputAudioMtok;
    if (outputAudioMtok != null) {}
    return this;
  }

  /**
   * Audio output rate, in USD per 1M tokens.
   *
   * @return outputAudioMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OUTPUT_AUDIO_MTOK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getOutputAudioMtok() {
    return outputAudioMtok;
  }

  public void setOutputAudioMtok(Double outputAudioMtok) {
    this.outputAudioMtok = outputAudioMtok;
  }

  public LLMObsCustomPricingCatalogRule outputImageMtok(Double outputImageMtok) {
    this.outputImageMtok = outputImageMtok;
    if (outputImageMtok != null) {}
    return this;
  }

  /**
   * Image output rate, in USD per 1M tokens.
   *
   * @return outputImageMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OUTPUT_IMAGE_MTOK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getOutputImageMtok() {
    return outputImageMtok;
  }

  public void setOutputImageMtok(Double outputImageMtok) {
    this.outputImageMtok = outputImageMtok;
  }

  public LLMObsCustomPricingCatalogRule outputMtok(Double outputMtok) {
    this.outputMtok = outputMtok;
    if (outputMtok != null) {}
    return this;
  }

  /**
   * Output rate, in USD per 1M tokens.
   *
   * @return outputMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OUTPUT_MTOK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getOutputMtok() {
    return outputMtok;
  }

  public void setOutputMtok(Double outputMtok) {
    this.outputMtok = outputMtok;
  }

  public LLMObsCustomPricingCatalogRule providerId(String providerId) {
    this.providerId = providerId;
    return this;
  }

  /**
   * The lowercase provider ID.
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

  public LLMObsCustomPricingCatalogRule ruleId(UUID ruleId) {
    this.ruleId = ruleId;
    return this;
  }

  /**
   * The rule ID.
   *
   * @return ruleId
   */
  @JsonProperty(JSON_PROPERTY_RULE_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getRuleId() {
    return ruleId;
  }

  public void setRuleId(UUID ruleId) {
    this.ruleId = ruleId;
  }

  public LLMObsCustomPricingCatalogRule ruleType(LLMObsCustomPricingRuleKind ruleType) {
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
  @JsonProperty(JSON_PROPERTY_RULE_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public LLMObsCustomPricingRuleKind getRuleType() {
    return ruleType;
  }

  public void setRuleType(LLMObsCustomPricingRuleKind ruleType) {
    if (!ruleType.isValid()) {
      this.unparsed = true;
    }
    this.ruleType = ruleType;
  }

  public LLMObsCustomPricingCatalogRule serviceTier(LLMObsCustomPricingServiceTier serviceTier) {
    this.serviceTier = serviceTier;
    this.unparsed |= !serviceTier.isValid();
    return this;
  }

  /**
   * The provider service tier the rule applies to. Only <code>standard</code> is supported.
   *
   * @return serviceTier
   */
  @JsonProperty(JSON_PROPERTY_SERVICE_TIER)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public LLMObsCustomPricingServiceTier getServiceTier() {
    return serviceTier;
  }

  public void setServiceTier(LLMObsCustomPricingServiceTier serviceTier) {
    if (!serviceTier.isValid()) {
      this.unparsed = true;
    }
    this.serviceTier = serviceTier;
  }

  public LLMObsCustomPricingCatalogRule storageSearchKcall(Double storageSearchKcall) {
    this.storageSearchKcall = storageSearchKcall;
    if (storageSearchKcall != null) {}
    return this;
  }

  /**
   * Storage search rate, in USD per 1,000 calls.
   *
   * @return storageSearchKcall
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STORAGE_SEARCH_KCALL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getStorageSearchKcall() {
    return storageSearchKcall;
  }

  public void setStorageSearchKcall(Double storageSearchKcall) {
    this.storageSearchKcall = storageSearchKcall;
  }

  public LLMObsCustomPricingCatalogRule updatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * When the rule was last updated.
   *
   * @return updatedAt
   */
  @JsonProperty(JSON_PROPERTY_UPDATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }

  public LLMObsCustomPricingCatalogRule updatedBy(UUID updatedBy) {
    this.updatedBy = updatedBy;
    return this;
  }

  /**
   * UUID of the user who last updated the rule.
   *
   * @return updatedBy
   */
  @JsonProperty(JSON_PROPERTY_UPDATED_BY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getUpdatedBy() {
    return updatedBy;
  }

  public void setUpdatedBy(UUID updatedBy) {
    this.updatedBy = updatedBy;
  }

  public LLMObsCustomPricingCatalogRule webSearchKcall(Double webSearchKcall) {
    this.webSearchKcall = webSearchKcall;
    if (webSearchKcall != null) {}
    return this;
  }

  /**
   * Web search rate, in USD per 1,000 calls.
   *
   * @return webSearchKcall
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_WEB_SEARCH_KCALL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getWebSearchKcall() {
    return webSearchKcall;
  }

  public void setWebSearchKcall(Double webSearchKcall) {
    this.webSearchKcall = webSearchKcall;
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
   * @return LLMObsCustomPricingCatalogRule
   */
  @JsonAnySetter
  public LLMObsCustomPricingCatalogRule putAdditionalProperty(String key, Object value) {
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

  /** Return true if this LLMObsCustomPricingCatalogRule object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LLMObsCustomPricingCatalogRule llmObsCustomPricingCatalogRule =
        (LLMObsCustomPricingCatalogRule) o;
    return Objects.equals(this.appliesToTools, llmObsCustomPricingCatalogRule.appliesToTools)
        && Objects.equals(
            this.cacheAudioReadMtok, llmObsCustomPricingCatalogRule.cacheAudioReadMtok)
        && Objects.equals(
            this.cacheImageReadMtok, llmObsCustomPricingCatalogRule.cacheImageReadMtok)
        && Objects.equals(
            this.cacheReadInputMtok, llmObsCustomPricingCatalogRule.cacheReadInputMtok)
        && Objects.equals(this.cacheWriteMtok, llmObsCustomPricingCatalogRule.cacheWriteMtok)
        && Objects.equals(this.createdAt, llmObsCustomPricingCatalogRule.createdAt)
        && Objects.equals(this.createdBy, llmObsCustomPricingCatalogRule.createdBy)
        && Objects.equals(this.extraTiers, llmObsCustomPricingCatalogRule.extraTiers)
        && Objects.equals(this.inputAudioMtok, llmObsCustomPricingCatalogRule.inputAudioMtok)
        && Objects.equals(this.inputImageMtok, llmObsCustomPricingCatalogRule.inputImageMtok)
        && Objects.equals(this.modelId, llmObsCustomPricingCatalogRule.modelId)
        && Objects.equals(this.modelMatch, llmObsCustomPricingCatalogRule.modelMatch)
        && Objects.equals(this.multiplier, llmObsCustomPricingCatalogRule.multiplier)
        && Objects.equals(
            this.nonCachedInputMtok, llmObsCustomPricingCatalogRule.nonCachedInputMtok)
        && Objects.equals(this.outputAudioMtok, llmObsCustomPricingCatalogRule.outputAudioMtok)
        && Objects.equals(this.outputImageMtok, llmObsCustomPricingCatalogRule.outputImageMtok)
        && Objects.equals(this.outputMtok, llmObsCustomPricingCatalogRule.outputMtok)
        && Objects.equals(this.providerId, llmObsCustomPricingCatalogRule.providerId)
        && Objects.equals(this.ruleId, llmObsCustomPricingCatalogRule.ruleId)
        && Objects.equals(this.ruleType, llmObsCustomPricingCatalogRule.ruleType)
        && Objects.equals(this.serviceTier, llmObsCustomPricingCatalogRule.serviceTier)
        && Objects.equals(
            this.storageSearchKcall, llmObsCustomPricingCatalogRule.storageSearchKcall)
        && Objects.equals(this.updatedAt, llmObsCustomPricingCatalogRule.updatedAt)
        && Objects.equals(this.updatedBy, llmObsCustomPricingCatalogRule.updatedBy)
        && Objects.equals(this.webSearchKcall, llmObsCustomPricingCatalogRule.webSearchKcall)
        && Objects.equals(
            this.additionalProperties, llmObsCustomPricingCatalogRule.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        appliesToTools,
        cacheAudioReadMtok,
        cacheImageReadMtok,
        cacheReadInputMtok,
        cacheWriteMtok,
        createdAt,
        createdBy,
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
        ruleId,
        ruleType,
        serviceTier,
        storageSearchKcall,
        updatedAt,
        updatedBy,
        webSearchKcall,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LLMObsCustomPricingCatalogRule {\n");
    sb.append("    appliesToTools: ").append(toIndentedString(appliesToTools)).append("\n");
    sb.append("    cacheAudioReadMtok: ").append(toIndentedString(cacheAudioReadMtok)).append("\n");
    sb.append("    cacheImageReadMtok: ").append(toIndentedString(cacheImageReadMtok)).append("\n");
    sb.append("    cacheReadInputMtok: ").append(toIndentedString(cacheReadInputMtok)).append("\n");
    sb.append("    cacheWriteMtok: ").append(toIndentedString(cacheWriteMtok)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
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
    sb.append("    ruleId: ").append(toIndentedString(ruleId)).append("\n");
    sb.append("    ruleType: ").append(toIndentedString(ruleType)).append("\n");
    sb.append("    serviceTier: ").append(toIndentedString(serviceTier)).append("\n");
    sb.append("    storageSearchKcall: ").append(toIndentedString(storageSearchKcall)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    updatedBy: ").append(toIndentedString(updatedBy)).append("\n");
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

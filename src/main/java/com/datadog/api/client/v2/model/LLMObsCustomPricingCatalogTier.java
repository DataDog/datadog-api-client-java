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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Public rates of a catalog model for an input token range. A rate that is <code>null</code> isn't
 * defined in the catalog.
 */
@JsonPropertyOrder({
  LLMObsCustomPricingCatalogTier.JSON_PROPERTY_CACHE_AUDIO_READ_MTOK,
  LLMObsCustomPricingCatalogTier.JSON_PROPERTY_CACHE_IMAGE_READ_MTOK,
  LLMObsCustomPricingCatalogTier.JSON_PROPERTY_CACHE_READ_INPUT_MTOK,
  LLMObsCustomPricingCatalogTier.JSON_PROPERTY_CACHE_WRITE_MTOK,
  LLMObsCustomPricingCatalogTier.JSON_PROPERTY_INPUT_AUDIO_MTOK,
  LLMObsCustomPricingCatalogTier.JSON_PROPERTY_INPUT_IMAGE_MTOK,
  LLMObsCustomPricingCatalogTier.JSON_PROPERTY_MAX_INPUT_TOKENS,
  LLMObsCustomPricingCatalogTier.JSON_PROPERTY_MIN_INPUT_TOKENS,
  LLMObsCustomPricingCatalogTier.JSON_PROPERTY_NON_CACHED_INPUT_MTOK,
  LLMObsCustomPricingCatalogTier.JSON_PROPERTY_OUTPUT_AUDIO_MTOK,
  LLMObsCustomPricingCatalogTier.JSON_PROPERTY_OUTPUT_IMAGE_MTOK,
  LLMObsCustomPricingCatalogTier.JSON_PROPERTY_OUTPUT_MTOK,
  LLMObsCustomPricingCatalogTier.JSON_PROPERTY_STORAGE_SEARCH_KCALL,
  LLMObsCustomPricingCatalogTier.JSON_PROPERTY_WEB_SEARCH_KCALL
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class LLMObsCustomPricingCatalogTier {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CACHE_AUDIO_READ_MTOK = "cache_audio_read_mtok";
  private Double cacheAudioReadMtok;

  public static final String JSON_PROPERTY_CACHE_IMAGE_READ_MTOK = "cache_image_read_mtok";
  private Double cacheImageReadMtok;

  public static final String JSON_PROPERTY_CACHE_READ_INPUT_MTOK = "cache_read_input_mtok";
  private Double cacheReadInputMtok;

  public static final String JSON_PROPERTY_CACHE_WRITE_MTOK = "cache_write_mtok";
  private Double cacheWriteMtok;

  public static final String JSON_PROPERTY_INPUT_AUDIO_MTOK = "input_audio_mtok";
  private Double inputAudioMtok;

  public static final String JSON_PROPERTY_INPUT_IMAGE_MTOK = "input_image_mtok";
  private Double inputImageMtok;

  public static final String JSON_PROPERTY_MAX_INPUT_TOKENS = "max_input_tokens";
  private Long maxInputTokens;

  public static final String JSON_PROPERTY_MIN_INPUT_TOKENS = "min_input_tokens";
  private Long minInputTokens;

  public static final String JSON_PROPERTY_NON_CACHED_INPUT_MTOK = "non_cached_input_mtok";
  private Double nonCachedInputMtok;

  public static final String JSON_PROPERTY_OUTPUT_AUDIO_MTOK = "output_audio_mtok";
  private Double outputAudioMtok;

  public static final String JSON_PROPERTY_OUTPUT_IMAGE_MTOK = "output_image_mtok";
  private Double outputImageMtok;

  public static final String JSON_PROPERTY_OUTPUT_MTOK = "output_mtok";
  private Double outputMtok;

  public static final String JSON_PROPERTY_STORAGE_SEARCH_KCALL = "storage_search_kcall";
  private Double storageSearchKcall;

  public static final String JSON_PROPERTY_WEB_SEARCH_KCALL = "web_search_kcall";
  private Double webSearchKcall;

  public LLMObsCustomPricingCatalogTier() {}

  @JsonCreator
  public LLMObsCustomPricingCatalogTier(
      @JsonProperty(required = true, value = JSON_PROPERTY_CACHE_AUDIO_READ_MTOK)
          Double cacheAudioReadMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_CACHE_IMAGE_READ_MTOK)
          Double cacheImageReadMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_CACHE_READ_INPUT_MTOK)
          Double cacheReadInputMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_CACHE_WRITE_MTOK) Double cacheWriteMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_INPUT_AUDIO_MTOK) Double inputAudioMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_INPUT_IMAGE_MTOK) Double inputImageMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_MAX_INPUT_TOKENS) Long maxInputTokens,
      @JsonProperty(required = true, value = JSON_PROPERTY_MIN_INPUT_TOKENS) Long minInputTokens,
      @JsonProperty(required = true, value = JSON_PROPERTY_NON_CACHED_INPUT_MTOK)
          Double nonCachedInputMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_OUTPUT_AUDIO_MTOK)
          Double outputAudioMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_OUTPUT_IMAGE_MTOK)
          Double outputImageMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_OUTPUT_MTOK) Double outputMtok,
      @JsonProperty(required = true, value = JSON_PROPERTY_STORAGE_SEARCH_KCALL)
          Double storageSearchKcall,
      @JsonProperty(required = true, value = JSON_PROPERTY_WEB_SEARCH_KCALL)
          Double webSearchKcall) {
    this.cacheAudioReadMtok = cacheAudioReadMtok;
    if (cacheAudioReadMtok != null) {}
    this.cacheImageReadMtok = cacheImageReadMtok;
    if (cacheImageReadMtok != null) {}
    this.cacheReadInputMtok = cacheReadInputMtok;
    if (cacheReadInputMtok != null) {}
    this.cacheWriteMtok = cacheWriteMtok;
    if (cacheWriteMtok != null) {}
    this.inputAudioMtok = inputAudioMtok;
    if (inputAudioMtok != null) {}
    this.inputImageMtok = inputImageMtok;
    if (inputImageMtok != null) {}
    this.maxInputTokens = maxInputTokens;
    if (maxInputTokens != null) {}
    this.minInputTokens = minInputTokens;
    this.nonCachedInputMtok = nonCachedInputMtok;
    this.outputAudioMtok = outputAudioMtok;
    if (outputAudioMtok != null) {}
    this.outputImageMtok = outputImageMtok;
    if (outputImageMtok != null) {}
    this.outputMtok = outputMtok;
    this.storageSearchKcall = storageSearchKcall;
    if (storageSearchKcall != null) {}
    this.webSearchKcall = webSearchKcall;
    if (webSearchKcall != null) {}
  }

  public LLMObsCustomPricingCatalogTier cacheAudioReadMtok(Double cacheAudioReadMtok) {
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

  public LLMObsCustomPricingCatalogTier cacheImageReadMtok(Double cacheImageReadMtok) {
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

  public LLMObsCustomPricingCatalogTier cacheReadInputMtok(Double cacheReadInputMtok) {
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

  public LLMObsCustomPricingCatalogTier cacheWriteMtok(Double cacheWriteMtok) {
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

  public LLMObsCustomPricingCatalogTier inputAudioMtok(Double inputAudioMtok) {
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

  public LLMObsCustomPricingCatalogTier inputImageMtok(Double inputImageMtok) {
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

  public LLMObsCustomPricingCatalogTier maxInputTokens(Long maxInputTokens) {
    this.maxInputTokens = maxInputTokens;
    if (maxInputTokens != null) {}
    return this;
  }

  /**
   * The input token count up to which the tier applies. <code>null</code> for the last tier.
   *
   * @return maxInputTokens
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MAX_INPUT_TOKENS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getMaxInputTokens() {
    return maxInputTokens;
  }

  public void setMaxInputTokens(Long maxInputTokens) {
    this.maxInputTokens = maxInputTokens;
  }

  public LLMObsCustomPricingCatalogTier minInputTokens(Long minInputTokens) {
    this.minInputTokens = minInputTokens;
    return this;
  }

  /**
   * The input token count from which the tier applies.
   *
   * @return minInputTokens
   */
  @JsonProperty(JSON_PROPERTY_MIN_INPUT_TOKENS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getMinInputTokens() {
    return minInputTokens;
  }

  public void setMinInputTokens(Long minInputTokens) {
    this.minInputTokens = minInputTokens;
  }

  public LLMObsCustomPricingCatalogTier nonCachedInputMtok(Double nonCachedInputMtok) {
    this.nonCachedInputMtok = nonCachedInputMtok;
    return this;
  }

  /**
   * Non-cached input rate, in USD per 1M tokens.
   *
   * @return nonCachedInputMtok
   */
  @JsonProperty(JSON_PROPERTY_NON_CACHED_INPUT_MTOK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getNonCachedInputMtok() {
    return nonCachedInputMtok;
  }

  public void setNonCachedInputMtok(Double nonCachedInputMtok) {
    this.nonCachedInputMtok = nonCachedInputMtok;
  }

  public LLMObsCustomPricingCatalogTier outputAudioMtok(Double outputAudioMtok) {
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

  public LLMObsCustomPricingCatalogTier outputImageMtok(Double outputImageMtok) {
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

  public LLMObsCustomPricingCatalogTier outputMtok(Double outputMtok) {
    this.outputMtok = outputMtok;
    return this;
  }

  /**
   * Output rate, in USD per 1M tokens.
   *
   * @return outputMtok
   */
  @JsonProperty(JSON_PROPERTY_OUTPUT_MTOK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getOutputMtok() {
    return outputMtok;
  }

  public void setOutputMtok(Double outputMtok) {
    this.outputMtok = outputMtok;
  }

  public LLMObsCustomPricingCatalogTier storageSearchKcall(Double storageSearchKcall) {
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

  public LLMObsCustomPricingCatalogTier webSearchKcall(Double webSearchKcall) {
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
   * @return LLMObsCustomPricingCatalogTier
   */
  @JsonAnySetter
  public LLMObsCustomPricingCatalogTier putAdditionalProperty(String key, Object value) {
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

  /** Return true if this LLMObsCustomPricingCatalogTier object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LLMObsCustomPricingCatalogTier llmObsCustomPricingCatalogTier =
        (LLMObsCustomPricingCatalogTier) o;
    return Objects.equals(
            this.cacheAudioReadMtok, llmObsCustomPricingCatalogTier.cacheAudioReadMtok)
        && Objects.equals(
            this.cacheImageReadMtok, llmObsCustomPricingCatalogTier.cacheImageReadMtok)
        && Objects.equals(
            this.cacheReadInputMtok, llmObsCustomPricingCatalogTier.cacheReadInputMtok)
        && Objects.equals(this.cacheWriteMtok, llmObsCustomPricingCatalogTier.cacheWriteMtok)
        && Objects.equals(this.inputAudioMtok, llmObsCustomPricingCatalogTier.inputAudioMtok)
        && Objects.equals(this.inputImageMtok, llmObsCustomPricingCatalogTier.inputImageMtok)
        && Objects.equals(this.maxInputTokens, llmObsCustomPricingCatalogTier.maxInputTokens)
        && Objects.equals(this.minInputTokens, llmObsCustomPricingCatalogTier.minInputTokens)
        && Objects.equals(
            this.nonCachedInputMtok, llmObsCustomPricingCatalogTier.nonCachedInputMtok)
        && Objects.equals(this.outputAudioMtok, llmObsCustomPricingCatalogTier.outputAudioMtok)
        && Objects.equals(this.outputImageMtok, llmObsCustomPricingCatalogTier.outputImageMtok)
        && Objects.equals(this.outputMtok, llmObsCustomPricingCatalogTier.outputMtok)
        && Objects.equals(
            this.storageSearchKcall, llmObsCustomPricingCatalogTier.storageSearchKcall)
        && Objects.equals(this.webSearchKcall, llmObsCustomPricingCatalogTier.webSearchKcall)
        && Objects.equals(
            this.additionalProperties, llmObsCustomPricingCatalogTier.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        cacheAudioReadMtok,
        cacheImageReadMtok,
        cacheReadInputMtok,
        cacheWriteMtok,
        inputAudioMtok,
        inputImageMtok,
        maxInputTokens,
        minInputTokens,
        nonCachedInputMtok,
        outputAudioMtok,
        outputImageMtok,
        outputMtok,
        storageSearchKcall,
        webSearchKcall,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LLMObsCustomPricingCatalogTier {\n");
    sb.append("    cacheAudioReadMtok: ").append(toIndentedString(cacheAudioReadMtok)).append("\n");
    sb.append("    cacheImageReadMtok: ").append(toIndentedString(cacheImageReadMtok)).append("\n");
    sb.append("    cacheReadInputMtok: ").append(toIndentedString(cacheReadInputMtok)).append("\n");
    sb.append("    cacheWriteMtok: ").append(toIndentedString(cacheWriteMtok)).append("\n");
    sb.append("    inputAudioMtok: ").append(toIndentedString(inputAudioMtok)).append("\n");
    sb.append("    inputImageMtok: ").append(toIndentedString(inputImageMtok)).append("\n");
    sb.append("    maxInputTokens: ").append(toIndentedString(maxInputTokens)).append("\n");
    sb.append("    minInputTokens: ").append(toIndentedString(minInputTokens)).append("\n");
    sb.append("    nonCachedInputMtok: ").append(toIndentedString(nonCachedInputMtok)).append("\n");
    sb.append("    outputAudioMtok: ").append(toIndentedString(outputAudioMtok)).append("\n");
    sb.append("    outputImageMtok: ").append(toIndentedString(outputImageMtok)).append("\n");
    sb.append("    outputMtok: ").append(toIndentedString(outputMtok)).append("\n");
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

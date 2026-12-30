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
 * Rates that apply from <code>min_input_tokens</code> input tokens up to the next tier. A rate left
 * out is not set by the tier. Set at least one rate.
 */
@JsonPropertyOrder({
  LLMObsCustomPricingTier.JSON_PROPERTY_CACHE_AUDIO_READ_MTOK,
  LLMObsCustomPricingTier.JSON_PROPERTY_CACHE_IMAGE_READ_MTOK,
  LLMObsCustomPricingTier.JSON_PROPERTY_CACHE_READ_INPUT_MTOK,
  LLMObsCustomPricingTier.JSON_PROPERTY_CACHE_WRITE_MTOK,
  LLMObsCustomPricingTier.JSON_PROPERTY_INPUT_AUDIO_MTOK,
  LLMObsCustomPricingTier.JSON_PROPERTY_INPUT_IMAGE_MTOK,
  LLMObsCustomPricingTier.JSON_PROPERTY_MIN_INPUT_TOKENS,
  LLMObsCustomPricingTier.JSON_PROPERTY_NON_CACHED_INPUT_MTOK,
  LLMObsCustomPricingTier.JSON_PROPERTY_OUTPUT_AUDIO_MTOK,
  LLMObsCustomPricingTier.JSON_PROPERTY_OUTPUT_IMAGE_MTOK,
  LLMObsCustomPricingTier.JSON_PROPERTY_OUTPUT_MTOK,
  LLMObsCustomPricingTier.JSON_PROPERTY_STORAGE_SEARCH_KCALL,
  LLMObsCustomPricingTier.JSON_PROPERTY_WEB_SEARCH_KCALL
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class LLMObsCustomPricingTier {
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

  public LLMObsCustomPricingTier() {}

  @JsonCreator
  public LLMObsCustomPricingTier(
      @JsonProperty(required = true, value = JSON_PROPERTY_MIN_INPUT_TOKENS) Long minInputTokens) {
    this.minInputTokens = minInputTokens;
  }

  public LLMObsCustomPricingTier cacheAudioReadMtok(Double cacheAudioReadMtok) {
    this.cacheAudioReadMtok = cacheAudioReadMtok;
    return this;
  }

  /**
   * Cached audio input rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return cacheAudioReadMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CACHE_AUDIO_READ_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getCacheAudioReadMtok() {
    return cacheAudioReadMtok;
  }

  public void setCacheAudioReadMtok(Double cacheAudioReadMtok) {
    this.cacheAudioReadMtok = cacheAudioReadMtok;
  }

  public LLMObsCustomPricingTier cacheImageReadMtok(Double cacheImageReadMtok) {
    this.cacheImageReadMtok = cacheImageReadMtok;
    return this;
  }

  /**
   * Cached image input rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return cacheImageReadMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CACHE_IMAGE_READ_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getCacheImageReadMtok() {
    return cacheImageReadMtok;
  }

  public void setCacheImageReadMtok(Double cacheImageReadMtok) {
    this.cacheImageReadMtok = cacheImageReadMtok;
  }

  public LLMObsCustomPricingTier cacheReadInputMtok(Double cacheReadInputMtok) {
    this.cacheReadInputMtok = cacheReadInputMtok;
    return this;
  }

  /**
   * Cache-read input rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return cacheReadInputMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CACHE_READ_INPUT_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getCacheReadInputMtok() {
    return cacheReadInputMtok;
  }

  public void setCacheReadInputMtok(Double cacheReadInputMtok) {
    this.cacheReadInputMtok = cacheReadInputMtok;
  }

  public LLMObsCustomPricingTier cacheWriteMtok(Double cacheWriteMtok) {
    this.cacheWriteMtok = cacheWriteMtok;
    return this;
  }

  /**
   * Cache-write input rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return cacheWriteMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CACHE_WRITE_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getCacheWriteMtok() {
    return cacheWriteMtok;
  }

  public void setCacheWriteMtok(Double cacheWriteMtok) {
    this.cacheWriteMtok = cacheWriteMtok;
  }

  public LLMObsCustomPricingTier inputAudioMtok(Double inputAudioMtok) {
    this.inputAudioMtok = inputAudioMtok;
    return this;
  }

  /**
   * Audio input rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return inputAudioMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INPUT_AUDIO_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getInputAudioMtok() {
    return inputAudioMtok;
  }

  public void setInputAudioMtok(Double inputAudioMtok) {
    this.inputAudioMtok = inputAudioMtok;
  }

  public LLMObsCustomPricingTier inputImageMtok(Double inputImageMtok) {
    this.inputImageMtok = inputImageMtok;
    return this;
  }

  /**
   * Image input rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return inputImageMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INPUT_IMAGE_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getInputImageMtok() {
    return inputImageMtok;
  }

  public void setInputImageMtok(Double inputImageMtok) {
    this.inputImageMtok = inputImageMtok;
  }

  public LLMObsCustomPricingTier minInputTokens(Long minInputTokens) {
    this.minInputTokens = minInputTokens;
    return this;
  }

  /**
   * The input token count from which the tier applies. Must be greater than 0 and greater than the
   * previous tier's <code>min_input_tokens</code>.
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

  public LLMObsCustomPricingTier nonCachedInputMtok(Double nonCachedInputMtok) {
    this.nonCachedInputMtok = nonCachedInputMtok;
    return this;
  }

  /**
   * Non-cached input rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return nonCachedInputMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NON_CACHED_INPUT_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getNonCachedInputMtok() {
    return nonCachedInputMtok;
  }

  public void setNonCachedInputMtok(Double nonCachedInputMtok) {
    this.nonCachedInputMtok = nonCachedInputMtok;
  }

  public LLMObsCustomPricingTier outputAudioMtok(Double outputAudioMtok) {
    this.outputAudioMtok = outputAudioMtok;
    return this;
  }

  /**
   * Audio output rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return outputAudioMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OUTPUT_AUDIO_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getOutputAudioMtok() {
    return outputAudioMtok;
  }

  public void setOutputAudioMtok(Double outputAudioMtok) {
    this.outputAudioMtok = outputAudioMtok;
  }

  public LLMObsCustomPricingTier outputImageMtok(Double outputImageMtok) {
    this.outputImageMtok = outputImageMtok;
    return this;
  }

  /**
   * Image output rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return outputImageMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OUTPUT_IMAGE_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getOutputImageMtok() {
    return outputImageMtok;
  }

  public void setOutputImageMtok(Double outputImageMtok) {
    this.outputImageMtok = outputImageMtok;
  }

  public LLMObsCustomPricingTier outputMtok(Double outputMtok) {
    this.outputMtok = outputMtok;
    return this;
  }

  /**
   * Output rate, in USD per 1M tokens. minimum: 0 maximum: 5000
   *
   * @return outputMtok
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OUTPUT_MTOK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getOutputMtok() {
    return outputMtok;
  }

  public void setOutputMtok(Double outputMtok) {
    this.outputMtok = outputMtok;
  }

  public LLMObsCustomPricingTier storageSearchKcall(Double storageSearchKcall) {
    this.storageSearchKcall = storageSearchKcall;
    return this;
  }

  /**
   * Storage search rate, in USD per 1,000 calls. minimum: 0 maximum: 5000
   *
   * @return storageSearchKcall
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STORAGE_SEARCH_KCALL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getStorageSearchKcall() {
    return storageSearchKcall;
  }

  public void setStorageSearchKcall(Double storageSearchKcall) {
    this.storageSearchKcall = storageSearchKcall;
  }

  public LLMObsCustomPricingTier webSearchKcall(Double webSearchKcall) {
    this.webSearchKcall = webSearchKcall;
    return this;
  }

  /**
   * Web search rate, in USD per 1,000 calls. minimum: 0 maximum: 5000
   *
   * @return webSearchKcall
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_WEB_SEARCH_KCALL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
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
   * @return LLMObsCustomPricingTier
   */
  @JsonAnySetter
  public LLMObsCustomPricingTier putAdditionalProperty(String key, Object value) {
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

  /** Return true if this LLMObsCustomPricingTier object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LLMObsCustomPricingTier llmObsCustomPricingTier = (LLMObsCustomPricingTier) o;
    return Objects.equals(this.cacheAudioReadMtok, llmObsCustomPricingTier.cacheAudioReadMtok)
        && Objects.equals(this.cacheImageReadMtok, llmObsCustomPricingTier.cacheImageReadMtok)
        && Objects.equals(this.cacheReadInputMtok, llmObsCustomPricingTier.cacheReadInputMtok)
        && Objects.equals(this.cacheWriteMtok, llmObsCustomPricingTier.cacheWriteMtok)
        && Objects.equals(this.inputAudioMtok, llmObsCustomPricingTier.inputAudioMtok)
        && Objects.equals(this.inputImageMtok, llmObsCustomPricingTier.inputImageMtok)
        && Objects.equals(this.minInputTokens, llmObsCustomPricingTier.minInputTokens)
        && Objects.equals(this.nonCachedInputMtok, llmObsCustomPricingTier.nonCachedInputMtok)
        && Objects.equals(this.outputAudioMtok, llmObsCustomPricingTier.outputAudioMtok)
        && Objects.equals(this.outputImageMtok, llmObsCustomPricingTier.outputImageMtok)
        && Objects.equals(this.outputMtok, llmObsCustomPricingTier.outputMtok)
        && Objects.equals(this.storageSearchKcall, llmObsCustomPricingTier.storageSearchKcall)
        && Objects.equals(this.webSearchKcall, llmObsCustomPricingTier.webSearchKcall)
        && Objects.equals(this.additionalProperties, llmObsCustomPricingTier.additionalProperties);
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
    sb.append("class LLMObsCustomPricingTier {\n");
    sb.append("    cacheAudioReadMtok: ").append(toIndentedString(cacheAudioReadMtok)).append("\n");
    sb.append("    cacheImageReadMtok: ").append(toIndentedString(cacheImageReadMtok)).append("\n");
    sb.append("    cacheReadInputMtok: ").append(toIndentedString(cacheReadInputMtok)).append("\n");
    sb.append("    cacheWriteMtok: ").append(toIndentedString(cacheWriteMtok)).append("\n");
    sb.append("    inputAudioMtok: ").append(toIndentedString(inputAudioMtok)).append("\n");
    sb.append("    inputImageMtok: ").append(toIndentedString(inputImageMtok)).append("\n");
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

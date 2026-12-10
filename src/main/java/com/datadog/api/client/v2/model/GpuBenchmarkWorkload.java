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
 * The traffic of a run: synthetic prompts, a scenario, or the organization's own dataset. Part of
 * the run definition. On update, it replaces the stored workload as a whole.
 */
@JsonPropertyOrder({
  GpuBenchmarkWorkload.JSON_PROPERTY_CONCURRENCY,
  GpuBenchmarkWorkload.JSON_PROPERTY_DATASET,
  GpuBenchmarkWorkload.JSON_PROPERTY_DATASET_ENTRIES,
  GpuBenchmarkWorkload.JSON_PROPERTY_FORCE_MIN_TOKENS,
  GpuBenchmarkWorkload.JSON_PROPERTY_INPUT_TOKENS,
  GpuBenchmarkWorkload.JSON_PROPERTY_OUTPUT_TOKENS,
  GpuBenchmarkWorkload.JSON_PROPERTY_RANDOM_SEED,
  GpuBenchmarkWorkload.JSON_PROPERTY_REQUEST_COUNT,
  GpuBenchmarkWorkload.JSON_PROPERTY_SCENARIO,
  GpuBenchmarkWorkload.JSON_PROPERTY_TURNS,
  GpuBenchmarkWorkload.JSON_PROPERTY_WARMUP_CONCURRENCY,
  GpuBenchmarkWorkload.JSON_PROPERTY_WARMUP_REQUEST_COUNT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkWorkload {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONCURRENCY = "concurrency";
  private Long concurrency;

  public static final String JSON_PROPERTY_DATASET = "dataset";
  private GpuBenchmarkWorkloadDataset dataset;

  public static final String JSON_PROPERTY_DATASET_ENTRIES = "dataset_entries";
  private Long datasetEntries = 1000l;

  public static final String JSON_PROPERTY_FORCE_MIN_TOKENS = "force_min_tokens";
  private Boolean forceMinTokens = false;

  public static final String JSON_PROPERTY_INPUT_TOKENS = "input_tokens";
  private GpuBenchmarkDistribution inputTokens;

  public static final String JSON_PROPERTY_OUTPUT_TOKENS = "output_tokens";
  private GpuBenchmarkDistribution outputTokens;

  public static final String JSON_PROPERTY_RANDOM_SEED = "random_seed";
  private Long randomSeed;

  public static final String JSON_PROPERTY_REQUEST_COUNT = "request_count";
  private Long requestCount;

  public static final String JSON_PROPERTY_SCENARIO = "scenario";
  private GpuBenchmarkScenario scenario;

  public static final String JSON_PROPERTY_TURNS = "turns";
  private GpuBenchmarkDistribution turns;

  public static final String JSON_PROPERTY_WARMUP_CONCURRENCY = "warmup_concurrency";
  private Long warmupConcurrency;

  public static final String JSON_PROPERTY_WARMUP_REQUEST_COUNT = "warmup_request_count";
  private Long warmupRequestCount;

  public GpuBenchmarkWorkload() {}

  @JsonCreator
  public GpuBenchmarkWorkload(
      @JsonProperty(required = true, value = JSON_PROPERTY_CONCURRENCY) Long concurrency,
      @JsonProperty(required = true, value = JSON_PROPERTY_INPUT_TOKENS)
          GpuBenchmarkDistribution inputTokens,
      @JsonProperty(required = true, value = JSON_PROPERTY_OUTPUT_TOKENS)
          GpuBenchmarkDistribution outputTokens,
      @JsonProperty(required = true, value = JSON_PROPERTY_REQUEST_COUNT) Long requestCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_WARMUP_REQUEST_COUNT)
          Long warmupRequestCount) {
    this.concurrency = concurrency;
    this.inputTokens = inputTokens;
    this.unparsed |= inputTokens.unparsed;
    this.outputTokens = outputTokens;
    this.unparsed |= outputTokens.unparsed;
    this.requestCount = requestCount;
    this.warmupRequestCount = warmupRequestCount;
  }

  public GpuBenchmarkWorkload concurrency(Long concurrency) {
    this.concurrency = concurrency;
    return this;
  }

  /**
   * Number of requests in flight at once: 1 to 1024, or with a scenario, the number of sessions
   * replayed at once, 1 to 128. minimum: 1 maximum: 1024
   *
   * @return concurrency
   */
  @JsonProperty(JSON_PROPERTY_CONCURRENCY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getConcurrency() {
    return concurrency;
  }

  public void setConcurrency(Long concurrency) {
    this.concurrency = concurrency;
  }

  public GpuBenchmarkWorkload dataset(GpuBenchmarkWorkloadDataset dataset) {
    this.dataset = dataset;
    this.unparsed |= dataset.unparsed;
    return this;
  }

  /**
   * A dataset of the organization, replayed instead of synthetic prompts: <code>input_tokens</code>
   * , <code>output_tokens</code>, <code>turns</code> and <code>dataset_entries</code> keep their
   * values but are ignored. Not allowed with a scenario. The dataset must be ready, and where the
   * benchmark runs: an uploaded dataset for runs from Datadog, a dataset in the same cluster for
   * runs in a cluster.
   *
   * @return dataset
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DATASET)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkWorkloadDataset getDataset() {
    return dataset;
  }

  public void setDataset(GpuBenchmarkWorkloadDataset dataset) {
    this.dataset = dataset;
    if (dataset != null) {
      this.unparsed |= dataset.unparsed;
    }
  }

  public GpuBenchmarkWorkload datasetEntries(Long datasetEntries) {
    this.datasetEntries = datasetEntries;
    return this;
  }

  /**
   * Number of synthetic conversations generated and cycled through. minimum: 1 maximum: 10000
   *
   * @return datasetEntries
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DATASET_ENTRIES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getDatasetEntries() {
    return datasetEntries;
  }

  public void setDatasetEntries(Long datasetEntries) {
    this.datasetEntries = datasetEntries;
  }

  public GpuBenchmarkWorkload forceMinTokens(Boolean forceMinTokens) {
    this.forceMinTokens = forceMinTokens;
    return this;
  }

  /**
   * Pins each replayed request's <code>min_tokens</code> to its recorded output length, so that a
   * server that ends responses early, for example after a tool call despite <code>ignore_eos</code>
   * , still generates the recorded tokens. Only with <code>scenario</code> or <code>dataset</code>.
   *
   * @return forceMinTokens
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FORCE_MIN_TOKENS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getForceMinTokens() {
    return forceMinTokens;
  }

  public void setForceMinTokens(Boolean forceMinTokens) {
    this.forceMinTokens = forceMinTokens;
  }

  public GpuBenchmarkWorkload inputTokens(GpuBenchmarkDistribution inputTokens) {
    this.inputTokens = inputTokens;
    this.unparsed |= inputTokens.unparsed;
    return this;
  }

  /**
   * A normal distribution of a count, such as tokens or turns.
   *
   * @return inputTokens
   */
  @JsonProperty(JSON_PROPERTY_INPUT_TOKENS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkDistribution getInputTokens() {
    return inputTokens;
  }

  public void setInputTokens(GpuBenchmarkDistribution inputTokens) {
    this.inputTokens = inputTokens;
    if (inputTokens != null) {
      this.unparsed |= inputTokens.unparsed;
    }
  }

  public GpuBenchmarkWorkload outputTokens(GpuBenchmarkDistribution outputTokens) {
    this.outputTokens = outputTokens;
    this.unparsed |= outputTokens.unparsed;
    return this;
  }

  /**
   * A normal distribution of a count, such as tokens or turns.
   *
   * @return outputTokens
   */
  @JsonProperty(JSON_PROPERTY_OUTPUT_TOKENS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkDistribution getOutputTokens() {
    return outputTokens;
  }

  public void setOutputTokens(GpuBenchmarkDistribution outputTokens) {
    this.outputTokens = outputTokens;
    if (outputTokens != null) {
      this.unparsed |= outputTokens.unparsed;
    }
  }

  public GpuBenchmarkWorkload randomSeed(Long randomSeed) {
    this.randomSeed = randomSeed;
    return this;
  }

  /**
   * Seed of prompt generation, so that runs send the same prompts. Unset leaves runs unseeded,
   * except a scenario's, which default to 42. minimum: 0 maximum: 2147483647
   *
   * @return randomSeed
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RANDOM_SEED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getRandomSeed() {
    return randomSeed;
  }

  public void setRandomSeed(Long randomSeed) {
    this.randomSeed = randomSeed;
  }

  public GpuBenchmarkWorkload requestCount(Long requestCount) {
    this.requestCount = requestCount;
    return this;
  }

  /**
   * Number of requests measured. Every turn of a conversation counts. minimum: 1 maximum: 10000
   *
   * @return requestCount
   */
  @JsonProperty(JSON_PROPERTY_REQUEST_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getRequestCount() {
    return requestCount;
  }

  public void setRequestCount(Long requestCount) {
    this.requestCount = requestCount;
  }

  public GpuBenchmarkWorkload scenario(GpuBenchmarkScenario scenario) {
    this.scenario = scenario;
    this.unparsed |= scenario.unparsed;
    return this;
  }

  /**
   * A named AIPerf scenario, which fixes everything but the load.
   *
   * @return scenario
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCENARIO)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkScenario getScenario() {
    return scenario;
  }

  public void setScenario(GpuBenchmarkScenario scenario) {
    this.scenario = scenario;
    if (scenario != null) {
      this.unparsed |= scenario.unparsed;
    }
  }

  public GpuBenchmarkWorkload turns(GpuBenchmarkDistribution turns) {
    this.turns = turns;
    this.unparsed |= turns.unparsed;
    return this;
  }

  /**
   * A normal distribution of a count, such as tokens or turns.
   *
   * @return turns
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TURNS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkDistribution getTurns() {
    return turns;
  }

  public void setTurns(GpuBenchmarkDistribution turns) {
    this.turns = turns;
    if (turns != null) {
      this.unparsed |= turns.unparsed;
    }
  }

  public GpuBenchmarkWorkload warmupConcurrency(Long warmupConcurrency) {
    this.warmupConcurrency = warmupConcurrency;
    return this;
  }

  /**
   * Concurrency of the warm-up phase. Defaults to <code>concurrency</code>. minimum: 1 maximum:
   * 1024
   *
   * @return warmupConcurrency
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_WARMUP_CONCURRENCY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getWarmupConcurrency() {
    return warmupConcurrency;
  }

  public void setWarmupConcurrency(Long warmupConcurrency) {
    this.warmupConcurrency = warmupConcurrency;
  }

  public GpuBenchmarkWorkload warmupRequestCount(Long warmupRequestCount) {
    this.warmupRequestCount = warmupRequestCount;
    return this;
  }

  /**
   * Number of requests sent before measuring. minimum: 0 maximum: 1000
   *
   * @return warmupRequestCount
   */
  @JsonProperty(JSON_PROPERTY_WARMUP_REQUEST_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getWarmupRequestCount() {
    return warmupRequestCount;
  }

  public void setWarmupRequestCount(Long warmupRequestCount) {
    this.warmupRequestCount = warmupRequestCount;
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
   * @return GpuBenchmarkWorkload
   */
  @JsonAnySetter
  public GpuBenchmarkWorkload putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkWorkload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkWorkload gpuBenchmarkWorkload = (GpuBenchmarkWorkload) o;
    return Objects.equals(this.concurrency, gpuBenchmarkWorkload.concurrency)
        && Objects.equals(this.dataset, gpuBenchmarkWorkload.dataset)
        && Objects.equals(this.datasetEntries, gpuBenchmarkWorkload.datasetEntries)
        && Objects.equals(this.forceMinTokens, gpuBenchmarkWorkload.forceMinTokens)
        && Objects.equals(this.inputTokens, gpuBenchmarkWorkload.inputTokens)
        && Objects.equals(this.outputTokens, gpuBenchmarkWorkload.outputTokens)
        && Objects.equals(this.randomSeed, gpuBenchmarkWorkload.randomSeed)
        && Objects.equals(this.requestCount, gpuBenchmarkWorkload.requestCount)
        && Objects.equals(this.scenario, gpuBenchmarkWorkload.scenario)
        && Objects.equals(this.turns, gpuBenchmarkWorkload.turns)
        && Objects.equals(this.warmupConcurrency, gpuBenchmarkWorkload.warmupConcurrency)
        && Objects.equals(this.warmupRequestCount, gpuBenchmarkWorkload.warmupRequestCount)
        && Objects.equals(this.additionalProperties, gpuBenchmarkWorkload.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        concurrency,
        dataset,
        datasetEntries,
        forceMinTokens,
        inputTokens,
        outputTokens,
        randomSeed,
        requestCount,
        scenario,
        turns,
        warmupConcurrency,
        warmupRequestCount,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkWorkload {\n");
    sb.append("    concurrency: ").append(toIndentedString(concurrency)).append("\n");
    sb.append("    dataset: ").append(toIndentedString(dataset)).append("\n");
    sb.append("    datasetEntries: ").append(toIndentedString(datasetEntries)).append("\n");
    sb.append("    forceMinTokens: ").append(toIndentedString(forceMinTokens)).append("\n");
    sb.append("    inputTokens: ").append(toIndentedString(inputTokens)).append("\n");
    sb.append("    outputTokens: ").append(toIndentedString(outputTokens)).append("\n");
    sb.append("    randomSeed: ").append(toIndentedString(randomSeed)).append("\n");
    sb.append("    requestCount: ").append(toIndentedString(requestCount)).append("\n");
    sb.append("    scenario: ").append(toIndentedString(scenario)).append("\n");
    sb.append("    turns: ").append(toIndentedString(turns)).append("\n");
    sb.append("    warmupConcurrency: ").append(toIndentedString(warmupConcurrency)).append("\n");
    sb.append("    warmupRequestCount: ").append(toIndentedString(warmupRequestCount)).append("\n");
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

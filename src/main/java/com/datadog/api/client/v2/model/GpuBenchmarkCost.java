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

/**
 * Estimated cost of the GPUs serving the run, at the run's load: every GPU of the deployment as the
 * run started (or else the benchmark's declared GPUs) counts for the whole time, and input tokens,
 * CPU, networking, storage and idle time are left out. Set only when every GPU has a price: the
 * benchmark's <code>gpu.hour_price_usd</code>, a Cloud Cost Management catalog price, or a list
 * price. Computed when the run is read, so price updates apply to past runs.
 */
@JsonPropertyOrder({
  GpuBenchmarkCost.JSON_PROPERTY_GPUS,
  GpuBenchmarkCost.JSON_PROPERTY_SOURCE,
  GpuBenchmarkCost.JSON_PROPERTY_USD_PER_HOUR,
  GpuBenchmarkCost.JSON_PROPERTY_USD_PER_MILLION_OUTPUT_TOKENS,
  GpuBenchmarkCost.JSON_PROPERTY_USD_PER_MILLION_TOTAL_TOKENS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkCost {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_GPUS = "gpus";
  private List<GpuBenchmarkCostGpus> gpus = new ArrayList<>();

  public static final String JSON_PROPERTY_SOURCE = "source";
  private GpuBenchmarkCostSource source;

  public static final String JSON_PROPERTY_USD_PER_HOUR = "usd_per_hour";
  private Double usdPerHour;

  public static final String JSON_PROPERTY_USD_PER_MILLION_OUTPUT_TOKENS =
      "usd_per_million_output_tokens";
  private Double usdPerMillionOutputTokens;

  public static final String JSON_PROPERTY_USD_PER_MILLION_TOTAL_TOKENS =
      "usd_per_million_total_tokens";
  private Double usdPerMillionTotalTokens;

  public GpuBenchmarkCost() {}

  @JsonCreator
  public GpuBenchmarkCost(
      @JsonProperty(required = true, value = JSON_PROPERTY_GPUS) List<GpuBenchmarkCostGpus> gpus,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE) GpuBenchmarkCostSource source,
      @JsonProperty(required = true, value = JSON_PROPERTY_USD_PER_HOUR) Double usdPerHour) {
    this.gpus = gpus;
    for (GpuBenchmarkCostGpus item : gpus) {
      this.unparsed |= item.unparsed;
    }
    this.source = source;
    this.unparsed |= !source.isValid();
    this.usdPerHour = usdPerHour;
  }

  public GpuBenchmarkCost gpus(List<GpuBenchmarkCostGpus> gpus) {
    this.gpus = gpus;
    for (GpuBenchmarkCostGpus item : gpus) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public GpuBenchmarkCost addGpusItem(GpuBenchmarkCostGpus gpusItem) {
    this.gpus.add(gpusItem);
    this.unparsed |= gpusItem.unparsed;
    return this;
  }

  /**
   * The priced GPUs, by role.
   *
   * @return gpus
   */
  @JsonProperty(JSON_PROPERTY_GPUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<GpuBenchmarkCostGpus> getGpus() {
    return gpus;
  }

  public void setGpus(List<GpuBenchmarkCostGpus> gpus) {
    this.gpus = gpus;
    if (gpus != null) {
      for (GpuBenchmarkCostGpus item : gpus) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public GpuBenchmarkCost source(GpuBenchmarkCostSource source) {
    this.source = source;
    this.unparsed |= !source.isValid();
    return this;
  }

  /**
   * Where the price comes from. <code>benchmark</code> is the benchmark's <code>gpu.hour_price_usd
   * </code>; <code>cloud_cost_management</code> is Cloud Cost Management's on-demand catalog price
   * of each GPU's instance; <code>list_price</code> is an on-demand cloud list price for the GPU
   * model, used for at least one GPU.
   *
   * @return source
   */
  @JsonProperty(JSON_PROPERTY_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkCostSource getSource() {
    return source;
  }

  public void setSource(GpuBenchmarkCostSource source) {
    if (!source.isValid()) {
      this.unparsed = true;
    }
    this.source = source;
  }

  public GpuBenchmarkCost usdPerHour(Double usdPerHour) {
    this.usdPerHour = usdPerHour;
    return this;
  }

  /**
   * Price of all the deployment's GPUs for an hour, in US dollars.
   *
   * @return usdPerHour
   */
  @JsonProperty(JSON_PROPERTY_USD_PER_HOUR)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getUsdPerHour() {
    return usdPerHour;
  }

  public void setUsdPerHour(Double usdPerHour) {
    this.usdPerHour = usdPerHour;
  }

  public GpuBenchmarkCost usdPerMillionOutputTokens(Double usdPerMillionOutputTokens) {
    this.usdPerMillionOutputTokens = usdPerMillionOutputTokens;
    return this;
  }

  /**
   * Cost of one million output tokens at the run's output throughput, in US dollars. Set once the
   * run's results are recorded.
   *
   * @return usdPerMillionOutputTokens
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_USD_PER_MILLION_OUTPUT_TOKENS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getUsdPerMillionOutputTokens() {
    return usdPerMillionOutputTokens;
  }

  public void setUsdPerMillionOutputTokens(Double usdPerMillionOutputTokens) {
    this.usdPerMillionOutputTokens = usdPerMillionOutputTokens;
  }

  public GpuBenchmarkCost usdPerMillionTotalTokens(Double usdPerMillionTotalTokens) {
    this.usdPerMillionTotalTokens = usdPerMillionTotalTokens;
    return this;
  }

  /**
   * Cost of one million input and output tokens at the run's total throughput, in US dollars. Set
   * once the run's results are recorded.
   *
   * @return usdPerMillionTotalTokens
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_USD_PER_MILLION_TOTAL_TOKENS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getUsdPerMillionTotalTokens() {
    return usdPerMillionTotalTokens;
  }

  public void setUsdPerMillionTotalTokens(Double usdPerMillionTotalTokens) {
    this.usdPerMillionTotalTokens = usdPerMillionTotalTokens;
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
   * @return GpuBenchmarkCost
   */
  @JsonAnySetter
  public GpuBenchmarkCost putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkCost object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkCost gpuBenchmarkCost = (GpuBenchmarkCost) o;
    return Objects.equals(this.gpus, gpuBenchmarkCost.gpus)
        && Objects.equals(this.source, gpuBenchmarkCost.source)
        && Objects.equals(this.usdPerHour, gpuBenchmarkCost.usdPerHour)
        && Objects.equals(
            this.usdPerMillionOutputTokens, gpuBenchmarkCost.usdPerMillionOutputTokens)
        && Objects.equals(this.usdPerMillionTotalTokens, gpuBenchmarkCost.usdPerMillionTotalTokens)
        && Objects.equals(this.additionalProperties, gpuBenchmarkCost.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        gpus,
        source,
        usdPerHour,
        usdPerMillionOutputTokens,
        usdPerMillionTotalTokens,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkCost {\n");
    sb.append("    gpus: ").append(toIndentedString(gpus)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
    sb.append("    usdPerHour: ").append(toIndentedString(usdPerHour)).append("\n");
    sb.append("    usdPerMillionOutputTokens: ")
        .append(toIndentedString(usdPerMillionOutputTokens))
        .append("\n");
    sb.append("    usdPerMillionTotalTokens: ")
        .append(toIndentedString(usdPerMillionTotalTokens))
        .append("\n");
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

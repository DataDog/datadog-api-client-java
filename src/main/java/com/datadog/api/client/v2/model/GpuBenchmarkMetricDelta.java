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

/** One headline number of both runs. <code>base</code> is the run compared with. */
@JsonPropertyOrder({
  GpuBenchmarkMetricDelta.JSON_PROPERTY_BASE,
  GpuBenchmarkMetricDelta.JSON_PROPERTY_BETTER,
  GpuBenchmarkMetricDelta.JSON_PROPERTY_DELTA_PCT,
  GpuBenchmarkMetricDelta.JSON_PROPERTY_HIGHER_IS_BETTER,
  GpuBenchmarkMetricDelta.JSON_PROPERTY_METRIC,
  GpuBenchmarkMetricDelta.JSON_PROPERTY_P_VALUE,
  GpuBenchmarkMetricDelta.JSON_PROPERTY_SIGNIFICANCE,
  GpuBenchmarkMetricDelta.JSON_PROPERTY_VALUE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkMetricDelta {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_BASE = "base";
  private Double base;

  public static final String JSON_PROPERTY_BETTER = "better";
  private Boolean better;

  public static final String JSON_PROPERTY_DELTA_PCT = "delta_pct";
  private Double deltaPct;

  public static final String JSON_PROPERTY_HIGHER_IS_BETTER = "higher_is_better";
  private Boolean higherIsBetter;

  public static final String JSON_PROPERTY_METRIC = "metric";
  private String metric;

  public static final String JSON_PROPERTY_P_VALUE = "p_value";
  private Double pValue;

  public static final String JSON_PROPERTY_SIGNIFICANCE = "significance";
  private GpuBenchmarkMetricSignificance significance;

  public static final String JSON_PROPERTY_VALUE = "value";
  private Double value;

  public GpuBenchmarkMetricDelta() {}

  @JsonCreator
  public GpuBenchmarkMetricDelta(
      @JsonProperty(required = true, value = JSON_PROPERTY_HIGHER_IS_BETTER) Boolean higherIsBetter,
      @JsonProperty(required = true, value = JSON_PROPERTY_METRIC) String metric) {
    this.higherIsBetter = higherIsBetter;
    this.metric = metric;
  }

  public GpuBenchmarkMetricDelta base(Double base) {
    this.base = base;
    return this;
  }

  /**
   * The value of the run compared with.
   *
   * @return base
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_BASE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getBase() {
    return base;
  }

  public void setBase(Double base) {
    this.base = base;
  }

  public GpuBenchmarkMetricDelta better(Boolean better) {
    this.better = better;
    return this;
  }

  /**
   * Whether the change is an improvement. Omitted when it is within noise.
   *
   * @return better
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_BETTER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getBetter() {
    return better;
  }

  public void setBetter(Boolean better) {
    this.better = better;
  }

  public GpuBenchmarkMetricDelta deltaPct(Double deltaPct) {
    this.deltaPct = deltaPct;
    return this;
  }

  /**
   * (value − base) ÷ base, in percent.
   *
   * @return deltaPct
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DELTA_PCT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getDeltaPct() {
    return deltaPct;
  }

  public void setDeltaPct(Double deltaPct) {
    this.deltaPct = deltaPct;
  }

  public GpuBenchmarkMetricDelta higherIsBetter(Boolean higherIsBetter) {
    this.higherIsBetter = higherIsBetter;
    return this;
  }

  /**
   * Whether a higher value is better, as for throughput, or worse, as for latency.
   *
   * @return higherIsBetter
   */
  @JsonProperty(JSON_PROPERTY_HIGHER_IS_BETTER)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getHigherIsBetter() {
    return higherIsBetter;
  }

  public void setHigherIsBetter(Boolean higherIsBetter) {
    this.higherIsBetter = higherIsBetter;
  }

  public GpuBenchmarkMetricDelta metric(String metric) {
    this.metric = metric;
    return this;
  }

  /**
   * The metric: <code>ttft_p50_ms</code>, <code>itl_p90_ms</code>, <code>interactivity_p50</code>
   * (1000 ÷ time per output token), <code>output_token_throughput</code>, <code>session_e2e_p50_s
   * </code>, <code>cost_per_million_output_tokens_usd</code> and others.
   *
   * @return metric
   */
  @JsonProperty(JSON_PROPERTY_METRIC)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getMetric() {
    return metric;
  }

  public void setMetric(String metric) {
    this.metric = metric;
  }

  public GpuBenchmarkMetricDelta pValue(Double pValue) {
    this.pValue = pValue;
    return this;
  }

  /**
   * The p-value of the Welch t-test, for means.
   *
   * @return pValue
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_P_VALUE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getPValue() {
    return pValue;
  }

  public void setPValue(Double pValue) {
    this.pValue = pValue;
  }

  public GpuBenchmarkMetricDelta significance(GpuBenchmarkMetricSignificance significance) {
    this.significance = significance;
    this.unparsed |= !significance.isValid();
    return this;
  }

  /**
   * Whether a delta is beyond noise: the Welch t-test (p &lt; 0.05) for means, a 2% band otherwise.
   *
   * @return significance
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SIGNIFICANCE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkMetricSignificance getSignificance() {
    return significance;
  }

  public void setSignificance(GpuBenchmarkMetricSignificance significance) {
    if (!significance.isValid()) {
      this.unparsed = true;
    }
    this.significance = significance;
  }

  public GpuBenchmarkMetricDelta value(Double value) {
    this.value = value;
    return this;
  }

  /**
   * The value of the run.
   *
   * @return value
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VALUE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getValue() {
    return value;
  }

  public void setValue(Double value) {
    this.value = value;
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
   * @return GpuBenchmarkMetricDelta
   */
  @JsonAnySetter
  public GpuBenchmarkMetricDelta putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkMetricDelta object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkMetricDelta gpuBenchmarkMetricDelta = (GpuBenchmarkMetricDelta) o;
    return Objects.equals(this.base, gpuBenchmarkMetricDelta.base)
        && Objects.equals(this.better, gpuBenchmarkMetricDelta.better)
        && Objects.equals(this.deltaPct, gpuBenchmarkMetricDelta.deltaPct)
        && Objects.equals(this.higherIsBetter, gpuBenchmarkMetricDelta.higherIsBetter)
        && Objects.equals(this.metric, gpuBenchmarkMetricDelta.metric)
        && Objects.equals(this.pValue, gpuBenchmarkMetricDelta.pValue)
        && Objects.equals(this.significance, gpuBenchmarkMetricDelta.significance)
        && Objects.equals(this.value, gpuBenchmarkMetricDelta.value)
        && Objects.equals(this.additionalProperties, gpuBenchmarkMetricDelta.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        base,
        better,
        deltaPct,
        higherIsBetter,
        metric,
        pValue,
        significance,
        value,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkMetricDelta {\n");
    sb.append("    base: ").append(toIndentedString(base)).append("\n");
    sb.append("    better: ").append(toIndentedString(better)).append("\n");
    sb.append("    deltaPct: ").append(toIndentedString(deltaPct)).append("\n");
    sb.append("    higherIsBetter: ").append(toIndentedString(higherIsBetter)).append("\n");
    sb.append("    metric: ").append(toIndentedString(metric)).append("\n");
    sb.append("    pValue: ").append(toIndentedString(pValue)).append("\n");
    sb.append("    significance: ").append(toIndentedString(significance)).append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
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

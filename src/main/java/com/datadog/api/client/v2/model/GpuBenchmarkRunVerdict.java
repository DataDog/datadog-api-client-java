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
import java.util.UUID;

/**
 * The run compared with its benchmark's baseline or previous run. Only returned with a single run
 * that has results.
 */
@JsonPropertyOrder({
  GpuBenchmarkRunVerdict.JSON_PROPERTY_COMPARABILITY,
  GpuBenchmarkRunVerdict.JSON_PROPERTY_COMPARED_WITH_RUN_ID,
  GpuBenchmarkRunVerdict.JSON_PROPERTY_CROSS_BENCHMARK,
  GpuBenchmarkRunVerdict.JSON_PROPERTY_METRICS,
  GpuBenchmarkRunVerdict.JSON_PROPERTY_REASON,
  GpuBenchmarkRunVerdict.JSON_PROPERTY_SOURCE,
  GpuBenchmarkRunVerdict.JSON_PROPERTY_VERDICT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkRunVerdict {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMPARABILITY = "comparability";
  private GpuBenchmarkComparability comparability;

  public static final String JSON_PROPERTY_COMPARED_WITH_RUN_ID = "compared_with_run_id";
  private UUID comparedWithRunId;

  public static final String JSON_PROPERTY_CROSS_BENCHMARK = "cross_benchmark";
  private Boolean crossBenchmark;

  public static final String JSON_PROPERTY_METRICS = "metrics";
  private List<GpuBenchmarkMetricDelta> metrics = new ArrayList<>();

  public static final String JSON_PROPERTY_REASON = "reason";
  private String reason;

  public static final String JSON_PROPERTY_SOURCE = "source";
  private GpuBenchmarkComparisonSource source;

  public static final String JSON_PROPERTY_VERDICT = "verdict";
  private GpuBenchmarkVerdict verdict;

  public GpuBenchmarkRunVerdict() {}

  @JsonCreator
  public GpuBenchmarkRunVerdict(
      @JsonProperty(required = true, value = JSON_PROPERTY_COMPARABILITY)
          GpuBenchmarkComparability comparability,
      @JsonProperty(required = true, value = JSON_PROPERTY_COMPARED_WITH_RUN_ID)
          UUID comparedWithRunId,
      @JsonProperty(required = true, value = JSON_PROPERTY_CROSS_BENCHMARK) Boolean crossBenchmark,
      @JsonProperty(required = true, value = JSON_PROPERTY_METRICS)
          List<GpuBenchmarkMetricDelta> metrics,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE)
          GpuBenchmarkComparisonSource source,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERDICT) GpuBenchmarkVerdict verdict) {
    this.comparability = comparability;
    this.unparsed |= !comparability.isValid();
    this.comparedWithRunId = comparedWithRunId;
    this.crossBenchmark = crossBenchmark;
    this.metrics = metrics;
    for (GpuBenchmarkMetricDelta item : metrics) {
      this.unparsed |= item.unparsed;
    }
    this.source = source;
    this.unparsed |= !source.isValid();
    this.verdict = verdict;
    this.unparsed |= !verdict.isValid();
  }

  public GpuBenchmarkRunVerdict comparability(GpuBenchmarkComparability comparability) {
    this.comparability = comparability;
    this.unparsed |= !comparability.isValid();
    return this;
  }

  /**
   * Whether two runs measure the same thing. <code>settings_changed</code>: a field of the run
   * definition differs; across benchmarks, only the workload and the request body count. <code>
   * source_changed</code>: the settings match, but only one of the runs was imported, so they were
   * measured from different networks.
   *
   * @return comparability
   */
  @JsonProperty(JSON_PROPERTY_COMPARABILITY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkComparability getComparability() {
    return comparability;
  }

  public void setComparability(GpuBenchmarkComparability comparability) {
    if (!comparability.isValid()) {
      this.unparsed = true;
    }
    this.comparability = comparability;
  }

  public GpuBenchmarkRunVerdict comparedWithRunId(UUID comparedWithRunId) {
    this.comparedWithRunId = comparedWithRunId;
    return this;
  }

  /**
   * The run compared with.
   *
   * @return comparedWithRunId
   */
  @JsonProperty(JSON_PROPERTY_COMPARED_WITH_RUN_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getComparedWithRunId() {
    return comparedWithRunId;
  }

  public void setComparedWithRunId(UUID comparedWithRunId) {
    this.comparedWithRunId = comparedWithRunId;
  }

  public GpuBenchmarkRunVerdict crossBenchmark(Boolean crossBenchmark) {
    this.crossBenchmark = crossBenchmark;
    return this;
  }

  /**
   * Whether the run compared with belongs to another benchmark.
   *
   * @return crossBenchmark
   */
  @JsonProperty(JSON_PROPERTY_CROSS_BENCHMARK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getCrossBenchmark() {
    return crossBenchmark;
  }

  public void setCrossBenchmark(Boolean crossBenchmark) {
    this.crossBenchmark = crossBenchmark;
  }

  public GpuBenchmarkRunVerdict metrics(List<GpuBenchmarkMetricDelta> metrics) {
    this.metrics = metrics;
    for (GpuBenchmarkMetricDelta item : metrics) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public GpuBenchmarkRunVerdict addMetricsItem(GpuBenchmarkMetricDelta metricsItem) {
    this.metrics.add(metricsItem);
    this.unparsed |= metricsItem.unparsed;
    return this;
  }

  /**
   * Deltas of the headline numbers.
   *
   * @return metrics
   */
  @JsonProperty(JSON_PROPERTY_METRICS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<GpuBenchmarkMetricDelta> getMetrics() {
    return metrics;
  }

  public void setMetrics(List<GpuBenchmarkMetricDelta> metrics) {
    this.metrics = metrics;
    if (metrics != null) {
      for (GpuBenchmarkMetricDelta item : metrics) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public GpuBenchmarkRunVerdict reason(String reason) {
    this.reason = reason;
    return this;
  }

  /**
   * Why the verdict is not_comparable, or the metrics behind it.
   *
   * @return reason
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REASON)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getReason() {
    return reason;
  }

  public void setReason(String reason) {
    this.reason = reason;
  }

  public GpuBenchmarkRunVerdict source(GpuBenchmarkComparisonSource source) {
    this.source = source;
    this.unparsed |= !source.isValid();
    return this;
  }

  /**
   * How the run compared with was picked: <code>requested</code> with <code>with</code>, the
   * benchmark's pinned <code>baseline</code>, or the <code>previous</code> completed run with the
   * same definition.
   *
   * @return source
   */
  @JsonProperty(JSON_PROPERTY_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkComparisonSource getSource() {
    return source;
  }

  public void setSource(GpuBenchmarkComparisonSource source) {
    if (!source.isValid()) {
      this.unparsed = true;
    }
    this.source = source;
  }

  public GpuBenchmarkRunVerdict verdict(GpuBenchmarkVerdict verdict) {
    this.verdict = verdict;
    this.unparsed |= !verdict.isValid();
    return this;
  }

  /**
   * A run against the run it is compared with: a <code>regression</code> if a headline number got
   * significantly worse, an <code>improvement</code> if at least one got better and none worse,
   * <code>neutral</code> if all are within noise, <code>not_comparable</code> if a run has no
   * results or the settings differ.
   *
   * @return verdict
   */
  @JsonProperty(JSON_PROPERTY_VERDICT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkVerdict getVerdict() {
    return verdict;
  }

  public void setVerdict(GpuBenchmarkVerdict verdict) {
    if (!verdict.isValid()) {
      this.unparsed = true;
    }
    this.verdict = verdict;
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
   * @return GpuBenchmarkRunVerdict
   */
  @JsonAnySetter
  public GpuBenchmarkRunVerdict putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkRunVerdict object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkRunVerdict gpuBenchmarkRunVerdict = (GpuBenchmarkRunVerdict) o;
    return Objects.equals(this.comparability, gpuBenchmarkRunVerdict.comparability)
        && Objects.equals(this.comparedWithRunId, gpuBenchmarkRunVerdict.comparedWithRunId)
        && Objects.equals(this.crossBenchmark, gpuBenchmarkRunVerdict.crossBenchmark)
        && Objects.equals(this.metrics, gpuBenchmarkRunVerdict.metrics)
        && Objects.equals(this.reason, gpuBenchmarkRunVerdict.reason)
        && Objects.equals(this.source, gpuBenchmarkRunVerdict.source)
        && Objects.equals(this.verdict, gpuBenchmarkRunVerdict.verdict)
        && Objects.equals(this.additionalProperties, gpuBenchmarkRunVerdict.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        comparability,
        comparedWithRunId,
        crossBenchmark,
        metrics,
        reason,
        source,
        verdict,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkRunVerdict {\n");
    sb.append("    comparability: ").append(toIndentedString(comparability)).append("\n");
    sb.append("    comparedWithRunId: ").append(toIndentedString(comparedWithRunId)).append("\n");
    sb.append("    crossBenchmark: ").append(toIndentedString(crossBenchmark)).append("\n");
    sb.append("    metrics: ").append(toIndentedString(metrics)).append("\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
    sb.append("    verdict: ").append(toIndentedString(verdict)).append("\n");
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

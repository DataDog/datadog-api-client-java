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
import org.openapitools.jackson.nullable.JsonNullable;

/** A run compared with another run. */
@JsonPropertyOrder({
  GpuBenchmarkRunComparisonAttributes.JSON_PROPERTY_COMPARABILITY,
  GpuBenchmarkRunComparisonAttributes.JSON_PROPERTY_CROSS_BENCHMARK,
  GpuBenchmarkRunComparisonAttributes.JSON_PROPERTY_DEPLOYMENT_SETTINGS,
  GpuBenchmarkRunComparisonAttributes.JSON_PROPERTY_METRICS,
  GpuBenchmarkRunComparisonAttributes.JSON_PROPERTY_SETTINGS,
  GpuBenchmarkRunComparisonAttributes.JSON_PROPERTY_SOURCE,
  GpuBenchmarkRunComparisonAttributes.JSON_PROPERTY_VERDICT,
  GpuBenchmarkRunComparisonAttributes.JSON_PROPERTY_VERDICT_REASON,
  GpuBenchmarkRunComparisonAttributes.JSON_PROPERTY_WITH_RUN_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkRunComparisonAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMPARABILITY = "comparability";
  private GpuBenchmarkComparability comparability;

  public static final String JSON_PROPERTY_CROSS_BENCHMARK = "cross_benchmark";
  private Boolean crossBenchmark;

  public static final String JSON_PROPERTY_DEPLOYMENT_SETTINGS = "deployment_settings";
  private JsonNullable<List<GpuBenchmarkDeploymentSettingDiff>> deploymentSettings =
      JsonNullable.<List<GpuBenchmarkDeploymentSettingDiff>>undefined();

  public static final String JSON_PROPERTY_METRICS = "metrics";
  private List<GpuBenchmarkMetricDelta> metrics = new ArrayList<>();

  public static final String JSON_PROPERTY_SETTINGS = "settings";
  private List<GpuBenchmarkSettingDiff> settings = new ArrayList<>();

  public static final String JSON_PROPERTY_SOURCE = "source";
  private GpuBenchmarkComparisonSource source;

  public static final String JSON_PROPERTY_VERDICT = "verdict";
  private GpuBenchmarkVerdict verdict;

  public static final String JSON_PROPERTY_VERDICT_REASON = "verdict_reason";
  private String verdictReason;

  public static final String JSON_PROPERTY_WITH_RUN_ID = "with_run_id";
  private UUID withRunId;

  public GpuBenchmarkRunComparisonAttributes() {}

  @JsonCreator
  public GpuBenchmarkRunComparisonAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_COMPARABILITY)
          GpuBenchmarkComparability comparability,
      @JsonProperty(required = true, value = JSON_PROPERTY_CROSS_BENCHMARK) Boolean crossBenchmark,
      @JsonProperty(required = true, value = JSON_PROPERTY_METRICS)
          List<GpuBenchmarkMetricDelta> metrics,
      @JsonProperty(required = true, value = JSON_PROPERTY_SETTINGS)
          List<GpuBenchmarkSettingDiff> settings,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE)
          GpuBenchmarkComparisonSource source,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERDICT) GpuBenchmarkVerdict verdict,
      @JsonProperty(required = true, value = JSON_PROPERTY_WITH_RUN_ID) UUID withRunId) {
    this.comparability = comparability;
    this.unparsed |= !comparability.isValid();
    this.crossBenchmark = crossBenchmark;
    this.metrics = metrics;
    for (GpuBenchmarkMetricDelta item : metrics) {
      this.unparsed |= item.unparsed;
    }
    this.settings = settings;
    for (GpuBenchmarkSettingDiff item : settings) {
      this.unparsed |= item.unparsed;
    }
    this.source = source;
    this.unparsed |= !source.isValid();
    this.verdict = verdict;
    this.unparsed |= !verdict.isValid();
    this.withRunId = withRunId;
  }

  public GpuBenchmarkRunComparisonAttributes comparability(
      GpuBenchmarkComparability comparability) {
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

  public GpuBenchmarkRunComparisonAttributes crossBenchmark(Boolean crossBenchmark) {
    this.crossBenchmark = crossBenchmark;
    return this;
  }

  /**
   * Whether the runs belong to different benchmarks, for example a self-hosted deployment and a
   * hosted API.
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

  public GpuBenchmarkRunComparisonAttributes deploymentSettings(
      List<GpuBenchmarkDeploymentSettingDiff> deploymentSettings) {
    this.deploymentSettings =
        JsonNullable.<List<GpuBenchmarkDeploymentSettingDiff>>of(deploymentSettings);
    return this;
  }

  public GpuBenchmarkRunComparisonAttributes addDeploymentSettingsItem(
      GpuBenchmarkDeploymentSettingDiff deploymentSettingsItem) {
    if (this.deploymentSettings == null || !this.deploymentSettings.isPresent()) {
      this.deploymentSettings =
          JsonNullable.<List<GpuBenchmarkDeploymentSettingDiff>>of(new ArrayList<>());
    }
    try {
      this.deploymentSettings.get().add(deploymentSettingsItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * The settings of the deployments' start captures that differ, matching groups by role. Null when
   * either run has no capture. They never make the runs not comparable.
   *
   * @return deploymentSettings
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public List<GpuBenchmarkDeploymentSettingDiff> getDeploymentSettings() {
    return deploymentSettings.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_DEPLOYMENT_SETTINGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<List<GpuBenchmarkDeploymentSettingDiff>>
      getDeploymentSettings_JsonNullable() {
    return deploymentSettings;
  }

  @JsonProperty(JSON_PROPERTY_DEPLOYMENT_SETTINGS)
  public void setDeploymentSettings_JsonNullable(
      JsonNullable<List<GpuBenchmarkDeploymentSettingDiff>> deploymentSettings) {
    this.deploymentSettings = deploymentSettings;
  }

  public void setDeploymentSettings(List<GpuBenchmarkDeploymentSettingDiff> deploymentSettings) {
    this.deploymentSettings =
        JsonNullable.<List<GpuBenchmarkDeploymentSettingDiff>>of(deploymentSettings);
  }

  public GpuBenchmarkRunComparisonAttributes metrics(List<GpuBenchmarkMetricDelta> metrics) {
    this.metrics = metrics;
    for (GpuBenchmarkMetricDelta item : metrics) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public GpuBenchmarkRunComparisonAttributes addMetricsItem(GpuBenchmarkMetricDelta metricsItem) {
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

  public GpuBenchmarkRunComparisonAttributes settings(List<GpuBenchmarkSettingDiff> settings) {
    this.settings = settings;
    for (GpuBenchmarkSettingDiff item : settings) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public GpuBenchmarkRunComparisonAttributes addSettingsItem(GpuBenchmarkSettingDiff settingsItem) {
    this.settings.add(settingsItem);
    this.unparsed |= settingsItem.unparsed;
    return this;
  }

  /**
   * The fields of the run definition that differ.
   *
   * @return settings
   */
  @JsonProperty(JSON_PROPERTY_SETTINGS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<GpuBenchmarkSettingDiff> getSettings() {
    return settings;
  }

  public void setSettings(List<GpuBenchmarkSettingDiff> settings) {
    this.settings = settings;
    if (settings != null) {
      for (GpuBenchmarkSettingDiff item : settings) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public GpuBenchmarkRunComparisonAttributes source(GpuBenchmarkComparisonSource source) {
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

  public GpuBenchmarkRunComparisonAttributes verdict(GpuBenchmarkVerdict verdict) {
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

  public GpuBenchmarkRunComparisonAttributes verdictReason(String verdictReason) {
    this.verdictReason = verdictReason;
    return this;
  }

  /**
   * Why the verdict is not_comparable, or the metrics behind it.
   *
   * @return verdictReason
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VERDICT_REASON)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getVerdictReason() {
    return verdictReason;
  }

  public void setVerdictReason(String verdictReason) {
    this.verdictReason = verdictReason;
  }

  public GpuBenchmarkRunComparisonAttributes withRunId(UUID withRunId) {
    this.withRunId = withRunId;
    return this;
  }

  /**
   * The run compared with.
   *
   * @return withRunId
   */
  @JsonProperty(JSON_PROPERTY_WITH_RUN_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getWithRunId() {
    return withRunId;
  }

  public void setWithRunId(UUID withRunId) {
    this.withRunId = withRunId;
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
   * @return GpuBenchmarkRunComparisonAttributes
   */
  @JsonAnySetter
  public GpuBenchmarkRunComparisonAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkRunComparisonAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkRunComparisonAttributes gpuBenchmarkRunComparisonAttributes =
        (GpuBenchmarkRunComparisonAttributes) o;
    return Objects.equals(this.comparability, gpuBenchmarkRunComparisonAttributes.comparability)
        && Objects.equals(this.crossBenchmark, gpuBenchmarkRunComparisonAttributes.crossBenchmark)
        && Objects.equals(
            this.deploymentSettings, gpuBenchmarkRunComparisonAttributes.deploymentSettings)
        && Objects.equals(this.metrics, gpuBenchmarkRunComparisonAttributes.metrics)
        && Objects.equals(this.settings, gpuBenchmarkRunComparisonAttributes.settings)
        && Objects.equals(this.source, gpuBenchmarkRunComparisonAttributes.source)
        && Objects.equals(this.verdict, gpuBenchmarkRunComparisonAttributes.verdict)
        && Objects.equals(this.verdictReason, gpuBenchmarkRunComparisonAttributes.verdictReason)
        && Objects.equals(this.withRunId, gpuBenchmarkRunComparisonAttributes.withRunId)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkRunComparisonAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        comparability,
        crossBenchmark,
        deploymentSettings,
        metrics,
        settings,
        source,
        verdict,
        verdictReason,
        withRunId,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkRunComparisonAttributes {\n");
    sb.append("    comparability: ").append(toIndentedString(comparability)).append("\n");
    sb.append("    crossBenchmark: ").append(toIndentedString(crossBenchmark)).append("\n");
    sb.append("    deploymentSettings: ").append(toIndentedString(deploymentSettings)).append("\n");
    sb.append("    metrics: ").append(toIndentedString(metrics)).append("\n");
    sb.append("    settings: ").append(toIndentedString(settings)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
    sb.append("    verdict: ").append(toIndentedString(verdict)).append("\n");
    sb.append("    verdictReason: ").append(toIndentedString(verdictReason)).append("\n");
    sb.append("    withRunId: ").append(toIndentedString(withRunId)).append("\n");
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

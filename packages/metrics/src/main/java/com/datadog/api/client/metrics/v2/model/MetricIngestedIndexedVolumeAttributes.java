/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.metrics.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.openapitools.jackson.nullable.JsonNullable;

/** Object containing the definition of a metric's ingested and indexed volume. */
@JsonPropertyOrder({
  MetricIngestedIndexedVolumeAttributes.JSON_PROPERTY_INDEXED_VOLUME,
  MetricIngestedIndexedVolumeAttributes.JSON_PROPERTY_INDEXED_VOLUME_DELTA,
  MetricIngestedIndexedVolumeAttributes.JSON_PROPERTY_INGESTED_VOLUME,
  MetricIngestedIndexedVolumeAttributes.JSON_PROPERTY_INGESTED_VOLUME_DELTA
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MetricIngestedIndexedVolumeAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_INDEXED_VOLUME = "indexed_volume";
  private JsonNullable<Long> indexedVolume = JsonNullable.<Long>undefined();

  public static final String JSON_PROPERTY_INDEXED_VOLUME_DELTA = "indexed_volume_delta";
  private Long indexedVolumeDelta;

  public static final String JSON_PROPERTY_INGESTED_VOLUME = "ingested_volume";
  private JsonNullable<Long> ingestedVolume = JsonNullable.<Long>undefined();

  public static final String JSON_PROPERTY_INGESTED_VOLUME_DELTA = "ingested_volume_delta";
  private Long ingestedVolumeDelta;

  public MetricIngestedIndexedVolumeAttributes indexedVolume(Long indexedVolume) {
    this.indexedVolume = JsonNullable.<Long>of(indexedVolume);
    return this;
  }

  /**
   * Estimated average hourly number of indexed time series for the given metric over the last hour.
   * For organizations on Metric Name Pricing, this represents the estimated sum of indexed data
   * points over the last hour. This value is <code>null</code> when no estimated usage data is
   * available for the metric.
   *
   * @return indexedVolume
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Long getIndexedVolume() {
    return indexedVolume.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_INDEXED_VOLUME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Long> getIndexedVolume_JsonNullable() {
    return indexedVolume;
  }

  @JsonProperty(JSON_PROPERTY_INDEXED_VOLUME)
  public void setIndexedVolume_JsonNullable(JsonNullable<Long> indexedVolume) {
    this.indexedVolume = indexedVolume;
  }

  public void setIndexedVolume(Long indexedVolume) {
    this.indexedVolume = JsonNullable.<Long>of(indexedVolume);
  }

  public MetricIngestedIndexedVolumeAttributes indexedVolumeDelta(Long indexedVolumeDelta) {
    this.indexedVolumeDelta = indexedVolumeDelta;
    return this;
  }

  /**
   * Change in <code>indexed_volume</code> compared with the previous hour: the last hour's value
   * minus the value for the hour before. Negative when volume decreased.
   *
   * @return indexedVolumeDelta
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INDEXED_VOLUME_DELTA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getIndexedVolumeDelta() {
    return indexedVolumeDelta;
  }

  public void setIndexedVolumeDelta(Long indexedVolumeDelta) {
    this.indexedVolumeDelta = indexedVolumeDelta;
  }

  public MetricIngestedIndexedVolumeAttributes ingestedVolume(Long ingestedVolume) {
    this.ingestedVolume = JsonNullable.<Long>of(ingestedVolume);
    return this;
  }

  /**
   * Estimated average hourly number of ingested time series for the given metric over the last
   * hour. This value is <code>0</code> for metrics not configured with Metrics Without Limits. For
   * organizations on Metric Name Pricing, this represents the estimated sum of ingested data points
   * over the last hour. This value can be <code>null</code> when ingested volume is not available
   * for the metric.
   *
   * @return ingestedVolume
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Long getIngestedVolume() {
    return ingestedVolume.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_INGESTED_VOLUME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Long> getIngestedVolume_JsonNullable() {
    return ingestedVolume;
  }

  @JsonProperty(JSON_PROPERTY_INGESTED_VOLUME)
  public void setIngestedVolume_JsonNullable(JsonNullable<Long> ingestedVolume) {
    this.ingestedVolume = ingestedVolume;
  }

  public void setIngestedVolume(Long ingestedVolume) {
    this.ingestedVolume = JsonNullable.<Long>of(ingestedVolume);
  }

  public MetricIngestedIndexedVolumeAttributes ingestedVolumeDelta(Long ingestedVolumeDelta) {
    this.ingestedVolumeDelta = ingestedVolumeDelta;
    return this;
  }

  /**
   * Change in <code>ingested_volume</code> compared with the previous hour: the last hour's value
   * minus the value for the hour before. Negative when volume decreased.
   *
   * @return ingestedVolumeDelta
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INGESTED_VOLUME_DELTA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getIngestedVolumeDelta() {
    return ingestedVolumeDelta;
  }

  public void setIngestedVolumeDelta(Long ingestedVolumeDelta) {
    this.ingestedVolumeDelta = ingestedVolumeDelta;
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
   * @return MetricIngestedIndexedVolumeAttributes
   */
  @JsonAnySetter
  public MetricIngestedIndexedVolumeAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this MetricIngestedIndexedVolumeAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MetricIngestedIndexedVolumeAttributes metricIngestedIndexedVolumeAttributes =
        (MetricIngestedIndexedVolumeAttributes) o;
    return Objects.equals(this.indexedVolume, metricIngestedIndexedVolumeAttributes.indexedVolume)
        && Objects.equals(
            this.indexedVolumeDelta, metricIngestedIndexedVolumeAttributes.indexedVolumeDelta)
        && Objects.equals(this.ingestedVolume, metricIngestedIndexedVolumeAttributes.ingestedVolume)
        && Objects.equals(
            this.ingestedVolumeDelta, metricIngestedIndexedVolumeAttributes.ingestedVolumeDelta)
        && Objects.equals(
            this.additionalProperties, metricIngestedIndexedVolumeAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        indexedVolume,
        indexedVolumeDelta,
        ingestedVolume,
        ingestedVolumeDelta,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MetricIngestedIndexedVolumeAttributes {\n");
    sb.append("    indexedVolume: ").append(toIndentedString(indexedVolume)).append("\n");
    sb.append("    indexedVolumeDelta: ").append(toIndentedString(indexedVolumeDelta)).append("\n");
    sb.append("    ingestedVolume: ").append(toIndentedString(ingestedVolume)).append("\n");
    sb.append("    ingestedVolumeDelta: ")
        .append(toIndentedString(ingestedVolumeDelta))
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

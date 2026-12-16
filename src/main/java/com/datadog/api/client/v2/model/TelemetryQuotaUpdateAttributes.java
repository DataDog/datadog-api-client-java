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

/**
 * The attributes of a telemetry quota to update. Omitted attributes keep their current values.
 * <code>origin</code> and <code>granularity</code> can't be changed.
 */
@JsonPropertyOrder({
  TelemetryQuotaUpdateAttributes.JSON_PROPERTY_DROPPING_THRESHOLD,
  TelemetryQuotaUpdateAttributes.JSON_PROPERTY_ENABLED,
  TelemetryQuotaUpdateAttributes.JSON_PROPERTY_LIMIT,
  TelemetryQuotaUpdateAttributes.JSON_PROPERTY_NAME,
  TelemetryQuotaUpdateAttributes.JSON_PROPERTY_NOTIFICATION_THRESHOLDS,
  TelemetryQuotaUpdateAttributes.JSON_PROPERTY_SAMPLING_RATE,
  TelemetryQuotaUpdateAttributes.JSON_PROPERTY_SAMPLING_THRESHOLD
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class TelemetryQuotaUpdateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DROPPING_THRESHOLD = "dropping_threshold";
  private Integer droppingThreshold;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_LIMIT = "limit";
  private Long limit;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_NOTIFICATION_THRESHOLDS = "notification_thresholds";
  private List<TelemetryQuotaNotificationThreshold> notificationThresholds = null;

  public static final String JSON_PROPERTY_SAMPLING_RATE = "sampling_rate";
  private Integer samplingRate;

  public static final String JSON_PROPERTY_SAMPLING_THRESHOLD = "sampling_threshold";
  private Integer samplingThreshold;

  public TelemetryQuotaUpdateAttributes droppingThreshold(Integer droppingThreshold) {
    this.droppingThreshold = droppingThreshold;
    return this;
  }

  /**
   * The percentage of the limit above which all events are dropped, from 1 to 150. Must be greater
   * than <code>sampling_threshold</code> when both are set. Send <code>0</code> to turn off
   * dropping. minimum: 0 maximum: 150
   *
   * @return droppingThreshold
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DROPPING_THRESHOLD)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getDroppingThreshold() {
    return droppingThreshold;
  }

  public void setDroppingThreshold(Integer droppingThreshold) {
    this.droppingThreshold = droppingThreshold;
  }

  public TelemetryQuotaUpdateAttributes enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether the quota is enforced.
   *
   * @return enabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getEnabled() {
    return enabled;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  public TelemetryQuotaUpdateAttributes limit(Long limit) {
    this.limit = limit;
    return this;
  }

  /**
   * The maximum number of events allowed in each quota window, from 1 to 1,000,000,000,000.
   * minimum: 1 maximum: 1000000000000
   *
   * @return limit
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LIMIT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getLimit() {
    return limit;
  }

  public void setLimit(Long limit) {
    this.limit = limit;
  }

  public TelemetryQuotaUpdateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the quota. At most 200 characters.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public TelemetryQuotaUpdateAttributes notificationThresholds(
      List<TelemetryQuotaNotificationThreshold> notificationThresholds) {
    this.notificationThresholds = notificationThresholds;
    if (notificationThresholds != null) {
      for (TelemetryQuotaNotificationThreshold item : notificationThresholds) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public TelemetryQuotaUpdateAttributes addNotificationThresholdsItem(
      TelemetryQuotaNotificationThreshold notificationThresholdsItem) {
    if (this.notificationThresholds == null) {
      this.notificationThresholds = new ArrayList<>();
    }
    this.notificationThresholds.add(notificationThresholdsItem);
    this.unparsed |= notificationThresholdsItem.unparsed;
    return this;
  }

  /**
   * The notification thresholds of the quota. At most 10.
   *
   * @return notificationThresholds
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NOTIFICATION_THRESHOLDS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<TelemetryQuotaNotificationThreshold> getNotificationThresholds() {
    return notificationThresholds;
  }

  public void setNotificationThresholds(
      List<TelemetryQuotaNotificationThreshold> notificationThresholds) {
    this.notificationThresholds = notificationThresholds;
    if (notificationThresholds != null) {
      for (TelemetryQuotaNotificationThreshold item : notificationThresholds) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public TelemetryQuotaUpdateAttributes samplingRate(Integer samplingRate) {
    this.samplingRate = samplingRate;
    return this;
  }

  /**
   * The percentage of events to keep while the quota is sampling, from 1 to 99. Send <code>0</code>
   * with <code>sampling_threshold</code> set to <code>0</code> to turn off sampling. Not supported
   * for <code>metrics</code> quotas. minimum: 0 maximum: 99
   *
   * @return samplingRate
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SAMPLING_RATE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getSamplingRate() {
    return samplingRate;
  }

  public void setSamplingRate(Integer samplingRate) {
    this.samplingRate = samplingRate;
  }

  public TelemetryQuotaUpdateAttributes samplingThreshold(Integer samplingThreshold) {
    this.samplingThreshold = samplingThreshold;
    return this;
  }

  /**
   * The percentage of the limit above which events are sampled, from 1 to 149. Send <code>0</code>
   * with <code>sampling_rate</code> set to <code>0</code> to turn off sampling. Not supported for
   * <code>metrics</code> quotas. minimum: 0 maximum: 149
   *
   * @return samplingThreshold
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SAMPLING_THRESHOLD)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getSamplingThreshold() {
    return samplingThreshold;
  }

  public void setSamplingThreshold(Integer samplingThreshold) {
    this.samplingThreshold = samplingThreshold;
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
   * @return TelemetryQuotaUpdateAttributes
   */
  @JsonAnySetter
  public TelemetryQuotaUpdateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this TelemetryQuotaUpdateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TelemetryQuotaUpdateAttributes telemetryQuotaUpdateAttributes =
        (TelemetryQuotaUpdateAttributes) o;
    return Objects.equals(this.droppingThreshold, telemetryQuotaUpdateAttributes.droppingThreshold)
        && Objects.equals(this.enabled, telemetryQuotaUpdateAttributes.enabled)
        && Objects.equals(this.limit, telemetryQuotaUpdateAttributes.limit)
        && Objects.equals(this.name, telemetryQuotaUpdateAttributes.name)
        && Objects.equals(
            this.notificationThresholds, telemetryQuotaUpdateAttributes.notificationThresholds)
        && Objects.equals(this.samplingRate, telemetryQuotaUpdateAttributes.samplingRate)
        && Objects.equals(this.samplingThreshold, telemetryQuotaUpdateAttributes.samplingThreshold)
        && Objects.equals(
            this.additionalProperties, telemetryQuotaUpdateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        droppingThreshold,
        enabled,
        limit,
        name,
        notificationThresholds,
        samplingRate,
        samplingThreshold,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TelemetryQuotaUpdateAttributes {\n");
    sb.append("    droppingThreshold: ").append(toIndentedString(droppingThreshold)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    notificationThresholds: ")
        .append(toIndentedString(notificationThresholds))
        .append("\n");
    sb.append("    samplingRate: ").append(toIndentedString(samplingRate)).append("\n");
    sb.append("    samplingThreshold: ").append(toIndentedString(samplingThreshold)).append("\n");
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

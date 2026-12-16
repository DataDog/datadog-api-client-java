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

/** The attributes of a telemetry quota. */
@JsonPropertyOrder({
  TelemetryQuotaAttributes.JSON_PROPERTY_CREATED_AT,
  TelemetryQuotaAttributes.JSON_PROPERTY_CREATED_BY,
  TelemetryQuotaAttributes.JSON_PROPERTY_DROPPING_THRESHOLD,
  TelemetryQuotaAttributes.JSON_PROPERTY_ENABLED,
  TelemetryQuotaAttributes.JSON_PROPERTY_GRANULARITY,
  TelemetryQuotaAttributes.JSON_PROPERTY_LIMIT,
  TelemetryQuotaAttributes.JSON_PROPERTY_NAME,
  TelemetryQuotaAttributes.JSON_PROPERTY_NOTIFICATION_THRESHOLDS,
  TelemetryQuotaAttributes.JSON_PROPERTY_ORIGIN,
  TelemetryQuotaAttributes.JSON_PROPERTY_SAMPLING_RATE,
  TelemetryQuotaAttributes.JSON_PROPERTY_SAMPLING_THRESHOLD,
  TelemetryQuotaAttributes.JSON_PROPERTY_STATUS,
  TelemetryQuotaAttributes.JSON_PROPERTY_UPDATED_AT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class TelemetryQuotaAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_CREATED_BY = "created_by";
  private UUID createdBy;

  public static final String JSON_PROPERTY_DROPPING_THRESHOLD = "dropping_threshold";
  private Integer droppingThreshold;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_GRANULARITY = "granularity";
  private TelemetryQuotaGranularity granularity;

  public static final String JSON_PROPERTY_LIMIT = "limit";
  private Long limit;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_NOTIFICATION_THRESHOLDS = "notification_thresholds";
  private List<TelemetryQuotaNotificationThreshold> notificationThresholds = new ArrayList<>();

  public static final String JSON_PROPERTY_ORIGIN = "origin";
  private TelemetryQuotaOrigin origin;

  public static final String JSON_PROPERTY_SAMPLING_RATE = "sampling_rate";
  private Integer samplingRate;

  public static final String JSON_PROPERTY_SAMPLING_THRESHOLD = "sampling_threshold";
  private Integer samplingThreshold;

  public static final String JSON_PROPERTY_STATUS = "status";
  private TelemetryQuotaStatus status;

  public static final String JSON_PROPERTY_UPDATED_AT = "updated_at";
  private OffsetDateTime updatedAt;

  public TelemetryQuotaAttributes() {}

  @JsonCreator
  public TelemetryQuotaAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENABLED) Boolean enabled,
      @JsonProperty(required = true, value = JSON_PROPERTY_GRANULARITY)
          TelemetryQuotaGranularity granularity,
      @JsonProperty(required = true, value = JSON_PROPERTY_LIMIT) Long limit,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_NOTIFICATION_THRESHOLDS)
          List<TelemetryQuotaNotificationThreshold> notificationThresholds,
      @JsonProperty(required = true, value = JSON_PROPERTY_ORIGIN) TelemetryQuotaOrigin origin,
      @JsonProperty(required = true, value = JSON_PROPERTY_UPDATED_AT) OffsetDateTime updatedAt) {
    this.createdAt = createdAt;
    this.enabled = enabled;
    this.granularity = granularity;
    this.unparsed |= !granularity.isValid();
    this.limit = limit;
    this.name = name;
    this.notificationThresholds = notificationThresholds;
    for (TelemetryQuotaNotificationThreshold item : notificationThresholds) {
      this.unparsed |= item.unparsed;
    }
    this.origin = origin;
    this.unparsed |= !origin.isValid();
    this.updatedAt = updatedAt;
  }

  public TelemetryQuotaAttributes createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * The time the quota was created.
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

  public TelemetryQuotaAttributes createdBy(UUID createdBy) {
    this.createdBy = createdBy;
    return this;
  }

  /**
   * The UUID of the user who created the quota.
   *
   * @return createdBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(UUID createdBy) {
    this.createdBy = createdBy;
  }

  public TelemetryQuotaAttributes droppingThreshold(Integer droppingThreshold) {
    this.droppingThreshold = droppingThreshold;
    return this;
  }

  /**
   * The percentage of the limit above which all events are dropped. Omitted when dropping is turned
   * off. minimum: 1 maximum: 150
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

  public TelemetryQuotaAttributes enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether the quota is enforced.
   *
   * @return enabled
   */
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getEnabled() {
    return enabled;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  public TelemetryQuotaAttributes granularity(TelemetryQuotaGranularity granularity) {
    this.granularity = granularity;
    this.unparsed |= !granularity.isValid();
    return this;
  }

  /**
   * The length of the quota window: <code>daily</code> or <code>monthly</code>. Set when the quota
   * is created; it can't be changed.
   *
   * @return granularity
   */
  @JsonProperty(JSON_PROPERTY_GRANULARITY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TelemetryQuotaGranularity getGranularity() {
    return granularity;
  }

  public void setGranularity(TelemetryQuotaGranularity granularity) {
    if (!granularity.isValid()) {
      this.unparsed = true;
    }
    this.granularity = granularity;
  }

  public TelemetryQuotaAttributes limit(Long limit) {
    this.limit = limit;
    return this;
  }

  /**
   * The maximum number of events allowed in each quota window.
   *
   * @return limit
   */
  @JsonProperty(JSON_PROPERTY_LIMIT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getLimit() {
    return limit;
  }

  public void setLimit(Long limit) {
    this.limit = limit;
  }

  public TelemetryQuotaAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the quota.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public TelemetryQuotaAttributes notificationThresholds(
      List<TelemetryQuotaNotificationThreshold> notificationThresholds) {
    this.notificationThresholds = notificationThresholds;
    for (TelemetryQuotaNotificationThreshold item : notificationThresholds) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public TelemetryQuotaAttributes addNotificationThresholdsItem(
      TelemetryQuotaNotificationThreshold notificationThresholdsItem) {
    this.notificationThresholds.add(notificationThresholdsItem);
    this.unparsed |= notificationThresholdsItem.unparsed;
    return this;
  }

  /**
   * The notification thresholds of the quota. At most 10.
   *
   * @return notificationThresholds
   */
  @JsonProperty(JSON_PROPERTY_NOTIFICATION_THRESHOLDS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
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

  public TelemetryQuotaAttributes origin(TelemetryQuotaOrigin origin) {
    this.origin = origin;
    this.unparsed |= !origin.isValid();
    return this;
  }

  /**
   * The telemetry source the quota applies to. Set when the quota is created; it can't be changed.
   *
   * @return origin
   */
  @JsonProperty(JSON_PROPERTY_ORIGIN)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TelemetryQuotaOrigin getOrigin() {
    return origin;
  }

  public void setOrigin(TelemetryQuotaOrigin origin) {
    if (!origin.isValid()) {
      this.unparsed = true;
    }
    this.origin = origin;
  }

  public TelemetryQuotaAttributes samplingRate(Integer samplingRate) {
    this.samplingRate = samplingRate;
    return this;
  }

  /**
   * The percentage of events kept while the quota is sampling. Omitted when sampling is turned off.
   * minimum: 1 maximum: 99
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

  public TelemetryQuotaAttributes samplingThreshold(Integer samplingThreshold) {
    this.samplingThreshold = samplingThreshold;
    return this;
  }

  /**
   * The percentage of the limit above which events are sampled. Omitted when sampling is turned
   * off. minimum: 1 maximum: 149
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

  public TelemetryQuotaAttributes status(TelemetryQuotaStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * The current enforcement status of the quota. - <code>ok</code>: no notification threshold has
   * been crossed. - <code>notified</code>: a notification threshold has been crossed, but events
   * aren't being limited. - <code>quota_met</code>: usage has reached the limit, but no sampling or
   * dropping applies yet. - <code>sampling</code>: the quota is sampling events. - <code>dropping
   * </code>: the quota is dropping events. - <code>disabled</code>: the quota isn't enabled.
   *
   * @return status
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public TelemetryQuotaStatus getStatus() {
    return status;
  }

  public void setStatus(TelemetryQuotaStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public TelemetryQuotaAttributes updatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * The time the quota was last updated.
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
   * @return TelemetryQuotaAttributes
   */
  @JsonAnySetter
  public TelemetryQuotaAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this TelemetryQuotaAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TelemetryQuotaAttributes telemetryQuotaAttributes = (TelemetryQuotaAttributes) o;
    return Objects.equals(this.createdAt, telemetryQuotaAttributes.createdAt)
        && Objects.equals(this.createdBy, telemetryQuotaAttributes.createdBy)
        && Objects.equals(this.droppingThreshold, telemetryQuotaAttributes.droppingThreshold)
        && Objects.equals(this.enabled, telemetryQuotaAttributes.enabled)
        && Objects.equals(this.granularity, telemetryQuotaAttributes.granularity)
        && Objects.equals(this.limit, telemetryQuotaAttributes.limit)
        && Objects.equals(this.name, telemetryQuotaAttributes.name)
        && Objects.equals(
            this.notificationThresholds, telemetryQuotaAttributes.notificationThresholds)
        && Objects.equals(this.origin, telemetryQuotaAttributes.origin)
        && Objects.equals(this.samplingRate, telemetryQuotaAttributes.samplingRate)
        && Objects.equals(this.samplingThreshold, telemetryQuotaAttributes.samplingThreshold)
        && Objects.equals(this.status, telemetryQuotaAttributes.status)
        && Objects.equals(this.updatedAt, telemetryQuotaAttributes.updatedAt)
        && Objects.equals(this.additionalProperties, telemetryQuotaAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        createdAt,
        createdBy,
        droppingThreshold,
        enabled,
        granularity,
        limit,
        name,
        notificationThresholds,
        origin,
        samplingRate,
        samplingThreshold,
        status,
        updatedAt,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TelemetryQuotaAttributes {\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
    sb.append("    droppingThreshold: ").append(toIndentedString(droppingThreshold)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    granularity: ").append(toIndentedString(granularity)).append("\n");
    sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    notificationThresholds: ")
        .append(toIndentedString(notificationThresholds))
        .append("\n");
    sb.append("    origin: ").append(toIndentedString(origin)).append("\n");
    sb.append("    samplingRate: ").append(toIndentedString(samplingRate)).append("\n");
    sb.append("    samplingThreshold: ").append(toIndentedString(samplingThreshold)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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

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

/** A usage percentage at which notifications are sent, and the targets that receive them. */
@JsonPropertyOrder({
  TelemetryQuotaNotificationThreshold.JSON_PROPERTY_TARGETS,
  TelemetryQuotaNotificationThreshold.JSON_PROPERTY_THRESHOLD
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class TelemetryQuotaNotificationThreshold {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_TARGETS = "targets";
  private List<String> targets = new ArrayList<>();

  public static final String JSON_PROPERTY_THRESHOLD = "threshold";
  private Integer threshold;

  public TelemetryQuotaNotificationThreshold() {}

  @JsonCreator
  public TelemetryQuotaNotificationThreshold(
      @JsonProperty(required = true, value = JSON_PROPERTY_TARGETS) List<String> targets,
      @JsonProperty(required = true, value = JSON_PROPERTY_THRESHOLD) Integer threshold) {
    this.targets = targets;
    this.threshold = threshold;
  }

  public TelemetryQuotaNotificationThreshold targets(List<String> targets) {
    this.targets = targets;
    return this;
  }

  public TelemetryQuotaNotificationThreshold addTargetsItem(String targetsItem) {
    this.targets.add(targetsItem);
    return this;
  }

  /**
   * The notification targets, such as <code>@user@example.com</code> or <code>@slack-channel</code>
   * . Between 1 and 10 targets, each at most 200 characters.
   *
   * @return targets
   */
  @JsonProperty(JSON_PROPERTY_TARGETS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getTargets() {
    return targets;
  }

  public void setTargets(List<String> targets) {
    this.targets = targets;
  }

  public TelemetryQuotaNotificationThreshold threshold(Integer threshold) {
    this.threshold = threshold;
    return this;
  }

  /**
   * The percentage of the quota limit at which notifications are sent, from 0 to 150. Each
   * threshold of a quota must be unique. minimum: 0 maximum: 150
   *
   * @return threshold
   */
  @JsonProperty(JSON_PROPERTY_THRESHOLD)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Integer getThreshold() {
    return threshold;
  }

  public void setThreshold(Integer threshold) {
    this.threshold = threshold;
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
   * @return TelemetryQuotaNotificationThreshold
   */
  @JsonAnySetter
  public TelemetryQuotaNotificationThreshold putAdditionalProperty(String key, Object value) {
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

  /** Return true if this TelemetryQuotaNotificationThreshold object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TelemetryQuotaNotificationThreshold telemetryQuotaNotificationThreshold =
        (TelemetryQuotaNotificationThreshold) o;
    return Objects.equals(this.targets, telemetryQuotaNotificationThreshold.targets)
        && Objects.equals(this.threshold, telemetryQuotaNotificationThreshold.threshold)
        && Objects.equals(
            this.additionalProperties, telemetryQuotaNotificationThreshold.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(targets, threshold, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TelemetryQuotaNotificationThreshold {\n");
    sb.append("    targets: ").append(toIndentedString(targets)).append("\n");
    sb.append("    threshold: ").append(toIndentedString(threshold)).append("\n");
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

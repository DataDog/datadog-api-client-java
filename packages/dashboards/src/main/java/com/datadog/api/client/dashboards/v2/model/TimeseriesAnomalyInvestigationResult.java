/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.dashboards.v2.model;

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
 * Completed result for one timeseries request. The anomalies array is empty when no qualifying
 * anomaly is found.
 */
@JsonPropertyOrder({
  TimeseriesAnomalyInvestigationResult.JSON_PROPERTY_ANOMALIES,
  TimeseriesAnomalyInvestigationResult.JSON_PROPERTY_STATUS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class TimeseriesAnomalyInvestigationResult {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ANOMALIES = "anomalies";
  private List<TimeseriesAnomalyInvestigationAnomaly> anomalies = new ArrayList<>();

  public static final String JSON_PROPERTY_STATUS = "status";
  private TimeseriesAnomalyInvestigationCompleteStatus status;

  public TimeseriesAnomalyInvestigationResult() {}

  @JsonCreator
  public TimeseriesAnomalyInvestigationResult(
      @JsonProperty(required = true, value = JSON_PROPERTY_ANOMALIES)
          List<TimeseriesAnomalyInvestigationAnomaly> anomalies,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS)
          TimeseriesAnomalyInvestigationCompleteStatus status) {
    this.anomalies = anomalies;
    for (TimeseriesAnomalyInvestigationAnomaly item : anomalies) {
      this.unparsed |= item.unparsed;
    }
    this.status = status;
    this.unparsed |= !status.isValid();
  }

  public TimeseriesAnomalyInvestigationResult anomalies(
      List<TimeseriesAnomalyInvestigationAnomaly> anomalies) {
    this.anomalies = anomalies;
    for (TimeseriesAnomalyInvestigationAnomaly item : anomalies) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public TimeseriesAnomalyInvestigationResult addAnomaliesItem(
      TimeseriesAnomalyInvestigationAnomaly anomaliesItem) {
    this.anomalies.add(anomaliesItem);
    this.unparsed |= anomaliesItem.unparsed;
    return this;
  }

  /**
   * Detected anomalies, ordered by significance. This API version returns at most three anomalies
   * across the submitted request.
   *
   * @return anomalies
   */
  @JsonProperty(JSON_PROPERTY_ANOMALIES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<TimeseriesAnomalyInvestigationAnomaly> getAnomalies() {
    return anomalies;
  }

  public void setAnomalies(List<TimeseriesAnomalyInvestigationAnomaly> anomalies) {
    this.anomalies = anomalies;
    if (anomalies != null) {
      for (TimeseriesAnomalyInvestigationAnomaly item : anomalies) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public TimeseriesAnomalyInvestigationResult status(
      TimeseriesAnomalyInvestigationCompleteStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * Status value indicating successful completion.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TimeseriesAnomalyInvestigationCompleteStatus getStatus() {
    return status;
  }

  public void setStatus(TimeseriesAnomalyInvestigationCompleteStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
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
   * @return TimeseriesAnomalyInvestigationResult
   */
  @JsonAnySetter
  public TimeseriesAnomalyInvestigationResult putAdditionalProperty(String key, Object value) {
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

  /** Return true if this TimeseriesAnomalyInvestigationResult object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TimeseriesAnomalyInvestigationResult timeseriesAnomalyInvestigationResult =
        (TimeseriesAnomalyInvestigationResult) o;
    return Objects.equals(this.anomalies, timeseriesAnomalyInvestigationResult.anomalies)
        && Objects.equals(this.status, timeseriesAnomalyInvestigationResult.status)
        && Objects.equals(
            this.additionalProperties, timeseriesAnomalyInvestigationResult.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(anomalies, status, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TimeseriesAnomalyInvestigationResult {\n");
    sb.append("    anomalies: ").append(toIndentedString(anomalies)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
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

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
 * Starts a run of the benchmark on a cron, evaluated in UTC, at most once an hour. Runs start
 * within a few minutes of each firing, as the user who last set the schedule, and a firing is
 * skipped while the benchmark already has an active run or sweep. Not part of the run definition.
 */
@JsonPropertyOrder({
  GpuBenchmarkSchedule.JSON_PROPERTY_CRON,
  GpuBenchmarkSchedule.JSON_PROPERTY_PAUSED,
  GpuBenchmarkSchedule.JSON_PROPERTY_SET_BY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkSchedule {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CRON = "cron";
  private String cron;

  public static final String JSON_PROPERTY_PAUSED = "paused";
  private Boolean paused;

  public static final String JSON_PROPERTY_SET_BY = "set_by";
  private String setBy;

  public GpuBenchmarkSchedule() {}

  @JsonCreator
  public GpuBenchmarkSchedule(
      @JsonProperty(required = true, value = JSON_PROPERTY_CRON) String cron,
      @JsonProperty(required = true, value = JSON_PROPERTY_PAUSED) Boolean paused) {
    this.cron = cron;
    this.paused = paused;
  }

  public GpuBenchmarkSchedule cron(String cron) {
    this.cron = cron;
    return this;
  }

  /**
   * A 5-field cron expression (minute, hour, day of month, month, day of week).
   *
   * @return cron
   */
  @JsonProperty(JSON_PROPERTY_CRON)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCron() {
    return cron;
  }

  public void setCron(String cron) {
    this.cron = cron;
  }

  public GpuBenchmarkSchedule paused(Boolean paused) {
    this.paused = paused;
    return this;
  }

  /**
   * Keeps the cron without starting runs.
   *
   * @return paused
   */
  @JsonProperty(JSON_PROPERTY_PAUSED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getPaused() {
    return paused;
  }

  public void setPaused(Boolean paused) {
    this.paused = paused;
  }

  /**
   * UUID of the user who last set the schedule. Scheduled runs are created as theirs.
   *
   * @return setBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SET_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSetBy() {
    return setBy;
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
   * @return GpuBenchmarkSchedule
   */
  @JsonAnySetter
  public GpuBenchmarkSchedule putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkSchedule object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkSchedule gpuBenchmarkSchedule = (GpuBenchmarkSchedule) o;
    return Objects.equals(this.cron, gpuBenchmarkSchedule.cron)
        && Objects.equals(this.paused, gpuBenchmarkSchedule.paused)
        && Objects.equals(this.setBy, gpuBenchmarkSchedule.setBy)
        && Objects.equals(this.additionalProperties, gpuBenchmarkSchedule.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(cron, paused, setBy, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkSchedule {\n");
    sb.append("    cron: ").append(toIndentedString(cron)).append("\n");
    sb.append("    paused: ").append(toIndentedString(paused)).append("\n");
    sb.append("    setBy: ").append(toIndentedString(setBy)).append("\n");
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

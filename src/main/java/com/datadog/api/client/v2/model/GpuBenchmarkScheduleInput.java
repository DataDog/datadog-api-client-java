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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Sets the benchmark's schedule, as the caller. On update, it replaces the schedule as a whole, and
 * <code>{}</code> removes it.
 */
@JsonPropertyOrder({
  GpuBenchmarkScheduleInput.JSON_PROPERTY_CRON,
  GpuBenchmarkScheduleInput.JSON_PROPERTY_PAUSED
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkScheduleInput {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CRON = "cron";
  private String cron;

  public static final String JSON_PROPERTY_PAUSED = "paused";
  private Boolean paused = false;

  public GpuBenchmarkScheduleInput cron(String cron) {
    this.cron = cron;
    return this;
  }

  /**
   * A 5-field cron expression, evaluated in UTC, that fires at most once an hour. Empty removes the
   * schedule.
   *
   * @return cron
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CRON)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCron() {
    return cron;
  }

  public void setCron(String cron) {
    this.cron = cron;
  }

  public GpuBenchmarkScheduleInput paused(Boolean paused) {
    this.paused = paused;
    return this;
  }

  /**
   * Keeps the cron without starting runs.
   *
   * @return paused
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PAUSED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getPaused() {
    return paused;
  }

  public void setPaused(Boolean paused) {
    this.paused = paused;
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
   * @return GpuBenchmarkScheduleInput
   */
  @JsonAnySetter
  public GpuBenchmarkScheduleInput putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkScheduleInput object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkScheduleInput gpuBenchmarkScheduleInput = (GpuBenchmarkScheduleInput) o;
    return Objects.equals(this.cron, gpuBenchmarkScheduleInput.cron)
        && Objects.equals(this.paused, gpuBenchmarkScheduleInput.paused)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkScheduleInput.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(cron, paused, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkScheduleInput {\n");
    sb.append("    cron: ").append(toIndentedString(cron)).append("\n");
    sb.append("    paused: ").append(toIndentedString(paused)).append("\n");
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

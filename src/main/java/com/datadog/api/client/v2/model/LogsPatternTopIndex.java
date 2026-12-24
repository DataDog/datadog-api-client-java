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

/** Index that holds the most sampled logs of the pattern. */
@JsonPropertyOrder({
  LogsPatternTopIndex.JSON_PROPERTY_NAME,
  LogsPatternTopIndex.JSON_PROPERTY_SAMPLED_COUNT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class LogsPatternTopIndex {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SAMPLED_COUNT = "sampled_count";
  private Long sampledCount;

  public LogsPatternTopIndex() {}

  @JsonCreator
  public LogsPatternTopIndex(
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_SAMPLED_COUNT) Long sampledCount) {
    this.name = name;
    this.sampledCount = sampledCount;
  }

  public LogsPatternTopIndex name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the index.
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

  public LogsPatternTopIndex sampledCount(Long sampledCount) {
    this.sampledCount = sampledCount;
    return this;
  }

  /**
   * Number of sampled logs of the pattern in this index.
   *
   * @return sampledCount
   */
  @JsonProperty(JSON_PROPERTY_SAMPLED_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getSampledCount() {
    return sampledCount;
  }

  public void setSampledCount(Long sampledCount) {
    this.sampledCount = sampledCount;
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
   * @return LogsPatternTopIndex
   */
  @JsonAnySetter
  public LogsPatternTopIndex putAdditionalProperty(String key, Object value) {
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

  /** Return true if this LogsPatternTopIndex object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LogsPatternTopIndex logsPatternTopIndex = (LogsPatternTopIndex) o;
    return Objects.equals(this.name, logsPatternTopIndex.name)
        && Objects.equals(this.sampledCount, logsPatternTopIndex.sampledCount)
        && Objects.equals(this.additionalProperties, logsPatternTopIndex.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, sampledCount, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LogsPatternTopIndex {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    sampledCount: ").append(toIndentedString(sampledCount)).append("\n");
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

/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.errortracking.v2.model;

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

/** Object describing an issue snooze request. */
@JsonPropertyOrder({IssueSnoozeRequestDataAttributes.JSON_PROPERTY_CONDITION})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IssueSnoozeRequestDataAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONDITION = "condition";
  private IssueWatchCondition condition;

  public IssueSnoozeRequestDataAttributes() {}

  @JsonCreator
  public IssueSnoozeRequestDataAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CONDITION)
          IssueWatchCondition condition) {
    this.condition = condition;
    this.unparsed |= condition.unparsed;
  }

  public IssueSnoozeRequestDataAttributes condition(IssueWatchCondition condition) {
    this.condition = condition;
    this.unparsed |= condition.unparsed;
    return this;
  }

  /**
   * Condition that triggers the watch action. The fields that are set depend on <code>kind</code>:
   * <code>OCCURRENCES</code> uses <code>threshold</code>, <code>CARDINALITY</code> uses <code>
   * threshold</code> and <code>projection</code>, <code>ELAPSED_TIME</code> uses <code>duration
   * </code>, and <code>ANY</code> and <code>ALL</code> use <code>operands</code>.
   *
   * @return condition
   */
  @JsonProperty(JSON_PROPERTY_CONDITION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public IssueWatchCondition getCondition() {
    return condition;
  }

  public void setCondition(IssueWatchCondition condition) {
    this.condition = condition;
    if (condition != null) {
      this.unparsed |= condition.unparsed;
    }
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
   * @return IssueSnoozeRequestDataAttributes
   */
  @JsonAnySetter
  public IssueSnoozeRequestDataAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IssueSnoozeRequestDataAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IssueSnoozeRequestDataAttributes issueSnoozeRequestDataAttributes =
        (IssueSnoozeRequestDataAttributes) o;
    return Objects.equals(this.condition, issueSnoozeRequestDataAttributes.condition)
        && Objects.equals(
            this.additionalProperties, issueSnoozeRequestDataAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(condition, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IssueSnoozeRequestDataAttributes {\n");
    sb.append("    condition: ").append(toIndentedString(condition)).append("\n");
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

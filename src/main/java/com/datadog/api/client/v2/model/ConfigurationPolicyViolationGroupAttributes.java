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

/** A group of violations of a configuration policy. */
@JsonPropertyOrder({
  ConfigurationPolicyViolationGroupAttributes.JSON_PROPERTY_EVALUATED_AT,
  ConfigurationPolicyViolationGroupAttributes.JSON_PROPERTY_GROUP_KEY,
  ConfigurationPolicyViolationGroupAttributes.JSON_PROPERTY_GROUP_VALUES,
  ConfigurationPolicyViolationGroupAttributes.JSON_PROPERTY_RESOURCE_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ConfigurationPolicyViolationGroupAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_EVALUATED_AT = "evaluated_at";
  private OffsetDateTime evaluatedAt;

  public static final String JSON_PROPERTY_GROUP_KEY = "group_key";
  private String groupKey;

  public static final String JSON_PROPERTY_GROUP_VALUES = "group_values";
  private List<String> groupValues = new ArrayList<>();

  public static final String JSON_PROPERTY_RESOURCE_TYPE = "resource_type";
  private String resourceType;

  public ConfigurationPolicyViolationGroupAttributes() {}

  @JsonCreator
  public ConfigurationPolicyViolationGroupAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_GROUP_KEY) String groupKey,
      @JsonProperty(required = true, value = JSON_PROPERTY_GROUP_VALUES) List<String> groupValues,
      @JsonProperty(required = true, value = JSON_PROPERTY_RESOURCE_TYPE) String resourceType) {
    this.groupKey = groupKey;
    this.groupValues = groupValues;
    this.resourceType = resourceType;
  }

  public ConfigurationPolicyViolationGroupAttributes evaluatedAt(OffsetDateTime evaluatedAt) {
    this.evaluatedAt = evaluatedAt;
    return this;
  }

  /**
   * When the violations in this group were last evaluated.
   *
   * @return evaluatedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EVALUATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getEvaluatedAt() {
    return evaluatedAt;
  }

  public void setEvaluatedAt(OffsetDateTime evaluatedAt) {
    this.evaluatedAt = evaluatedAt;
  }

  public ConfigurationPolicyViolationGroupAttributes groupKey(String groupKey) {
    this.groupKey = groupKey;
    return this;
  }

  /**
   * The user ID or team ID the group is keyed by, depending on <code>group_by</code>.
   *
   * @return groupKey
   */
  @JsonProperty(JSON_PROPERTY_GROUP_KEY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getGroupKey() {
    return groupKey;
  }

  public void setGroupKey(String groupKey) {
    this.groupKey = groupKey;
  }

  public ConfigurationPolicyViolationGroupAttributes groupValues(List<String> groupValues) {
    this.groupValues = groupValues;
    return this;
  }

  public ConfigurationPolicyViolationGroupAttributes addGroupValuesItem(String groupValuesItem) {
    this.groupValues.add(groupValuesItem);
    return this;
  }

  /**
   * The team IDs (when grouped by user) or user IDs (when grouped by team) in violation.
   *
   * @return groupValues
   */
  @JsonProperty(JSON_PROPERTY_GROUP_VALUES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getGroupValues() {
    return groupValues;
  }

  public void setGroupValues(List<String> groupValues) {
    this.groupValues = groupValues;
  }

  public ConfigurationPolicyViolationGroupAttributes resourceType(String resourceType) {
    this.resourceType = resourceType;
    return this;
  }

  /**
   * The kind of resource in violation.
   *
   * @return resourceType
   */
  @JsonProperty(JSON_PROPERTY_RESOURCE_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getResourceType() {
    return resourceType;
  }

  public void setResourceType(String resourceType) {
    this.resourceType = resourceType;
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
   * @return ConfigurationPolicyViolationGroupAttributes
   */
  @JsonAnySetter
  public ConfigurationPolicyViolationGroupAttributes putAdditionalProperty(
      String key, Object value) {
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

  /** Return true if this ConfigurationPolicyViolationGroupAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ConfigurationPolicyViolationGroupAttributes configurationPolicyViolationGroupAttributes =
        (ConfigurationPolicyViolationGroupAttributes) o;
    return Objects.equals(this.evaluatedAt, configurationPolicyViolationGroupAttributes.evaluatedAt)
        && Objects.equals(this.groupKey, configurationPolicyViolationGroupAttributes.groupKey)
        && Objects.equals(this.groupValues, configurationPolicyViolationGroupAttributes.groupValues)
        && Objects.equals(
            this.resourceType, configurationPolicyViolationGroupAttributes.resourceType)
        && Objects.equals(
            this.additionalProperties,
            configurationPolicyViolationGroupAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(evaluatedAt, groupKey, groupValues, resourceType, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ConfigurationPolicyViolationGroupAttributes {\n");
    sb.append("    evaluatedAt: ").append(toIndentedString(evaluatedAt)).append("\n");
    sb.append("    groupKey: ").append(toIndentedString(groupKey)).append("\n");
    sb.append("    groupValues: ").append(toIndentedString(groupValues)).append("\n");
    sb.append("    resourceType: ").append(toIndentedString(resourceType)).append("\n");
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

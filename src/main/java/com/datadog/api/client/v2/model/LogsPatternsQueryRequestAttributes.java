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

/** Settings of the logs patterns query. */
@JsonPropertyOrder({
  LogsPatternsQueryRequestAttributes.JSON_PROPERTY_FILTER,
  LogsPatternsQueryRequestAttributes.JSON_PROPERTY_GROUP_BY,
  LogsPatternsQueryRequestAttributes.JSON_PROPERTY_OPTIONS,
  LogsPatternsQueryRequestAttributes.JSON_PROPERTY_PATTERN_FIELD
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class LogsPatternsQueryRequestAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FILTER = "filter";
  private LogsQueryFilter filter;

  public static final String JSON_PROPERTY_GROUP_BY = "group_by";
  private List<String> groupBy = null;

  public static final String JSON_PROPERTY_OPTIONS = "options";
  private LogsPatternsQueryOptions options;

  public static final String JSON_PROPERTY_PATTERN_FIELD = "pattern_field";
  private String patternField = "message";

  public LogsPatternsQueryRequestAttributes filter(LogsQueryFilter filter) {
    this.filter = filter;
    this.unparsed |= filter.unparsed;
    return this;
  }

  /**
   * The search and filter query settings
   *
   * @return filter
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FILTER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public LogsQueryFilter getFilter() {
    return filter;
  }

  public void setFilter(LogsQueryFilter filter) {
    this.filter = filter;
    if (filter != null) {
      this.unparsed |= filter.unparsed;
    }
  }

  public LogsPatternsQueryRequestAttributes groupBy(List<String> groupBy) {
    this.groupBy = groupBy;
    return this;
  }

  public LogsPatternsQueryRequestAttributes addGroupByItem(String groupByItem) {
    if (this.groupBy == null) {
      this.groupBy = new ArrayList<>();
    }
    this.groupBy.add(groupByItem);
    return this;
  }

  /**
   * Log attributes whose values split the patterns into separate groups. Defaults to <code>
   * ["service", "status"]</code> when omitted. With an empty array, the patterns are not grouped.
   *
   * @return groupBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_GROUP_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getGroupBy() {
    return groupBy;
  }

  public void setGroupBy(List<String> groupBy) {
    this.groupBy = groupBy;
  }

  public LogsPatternsQueryRequestAttributes options(LogsPatternsQueryOptions options) {
    this.options = options;
    this.unparsed |= options.unparsed;
    return this;
  }

  /**
   * Options that control how the patterns are computed.
   *
   * @return options
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OPTIONS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public LogsPatternsQueryOptions getOptions() {
    return options;
  }

  public void setOptions(LogsPatternsQueryOptions options) {
    this.options = options;
    if (options != null) {
      this.unparsed |= options.unparsed;
    }
  }

  public LogsPatternsQueryRequestAttributes patternField(String patternField) {
    this.patternField = patternField;
    return this;
  }

  /**
   * Log attribute whose text is grouped into patterns.
   *
   * @return patternField
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PATTERN_FIELD)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getPatternField() {
    return patternField;
  }

  public void setPatternField(String patternField) {
    this.patternField = patternField;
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
   * @return LogsPatternsQueryRequestAttributes
   */
  @JsonAnySetter
  public LogsPatternsQueryRequestAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this LogsPatternsQueryRequestAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LogsPatternsQueryRequestAttributes logsPatternsQueryRequestAttributes =
        (LogsPatternsQueryRequestAttributes) o;
    return Objects.equals(this.filter, logsPatternsQueryRequestAttributes.filter)
        && Objects.equals(this.groupBy, logsPatternsQueryRequestAttributes.groupBy)
        && Objects.equals(this.options, logsPatternsQueryRequestAttributes.options)
        && Objects.equals(this.patternField, logsPatternsQueryRequestAttributes.patternField)
        && Objects.equals(
            this.additionalProperties, logsPatternsQueryRequestAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(filter, groupBy, options, patternField, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LogsPatternsQueryRequestAttributes {\n");
    sb.append("    filter: ").append(toIndentedString(filter)).append("\n");
    sb.append("    groupBy: ").append(toIndentedString(groupBy)).append("\n");
    sb.append("    options: ").append(toIndentedString(options)).append("\n");
    sb.append("    patternField: ").append(toIndentedString(patternField)).append("\n");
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

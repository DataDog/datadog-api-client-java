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

/** Attributes of an entry of a filtering rule. */
@JsonPropertyOrder({
  MetricFilteringRuleEntryAttributes.JSON_PROPERTY_UPDATED_TIMESTAMP,
  MetricFilteringRuleEntryAttributes.JSON_PROPERTY_VALUE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MetricFilteringRuleEntryAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_UPDATED_TIMESTAMP = "updated_timestamp";
  private Long updatedTimestamp;

  public static final String JSON_PROPERTY_VALUE = "value";
  private String value;

  public MetricFilteringRuleEntryAttributes() {}

  @JsonCreator
  public MetricFilteringRuleEntryAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_VALUE) String value) {
    this.value = value;
  }

  public MetricFilteringRuleEntryAttributes updatedTimestamp(Long updatedTimestamp) {
    this.updatedTimestamp = updatedTimestamp;
    return this;
  }

  /**
   * When the entry was added to the rule in Unix seconds.
   *
   * @return updatedTimestamp
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UPDATED_TIMESTAMP)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getUpdatedTimestamp() {
    return updatedTimestamp;
  }

  public void setUpdatedTimestamp(Long updatedTimestamp) {
    this.updatedTimestamp = updatedTimestamp;
  }

  public MetricFilteringRuleEntryAttributes value(String value) {
    this.value = value;
    return this;
  }

  /**
   * Entry value. Prefix (<code>metric_&lt;agent|server&gt;_filtering_prefixes</code>) and
   * except-prefix (<code>metric_&lt;agent|server&gt;_filtering_except_prefixes</code>) entries must
   * be literal metric-name prefixes ending in <code>.</code> (for example, <code>myapp.</code> or
   * <code>a.b.</code>), starting with a letter and containing only letters, digits, periods, and
   * underscores. Wildcard <code>*</code> (including match-all <code>*</code> and glob syntax such
   * as <code>myapp.*</code>) and partial prefixes without a trailing dot (such as <code>s</code> or
   * <code>myapp</code>) are not allowed on writes. Exact metric name entries (<code>
   * metric_&lt;agent|server&gt;_filtering_metric_names</code>, <code>
   * metric_&lt;agent|server&gt;_filtering_except_metric_names</code>) remain exact metric names
   * with no trailing dot required.
   *
   * @return value
   */
  @JsonProperty(JSON_PROPERTY_VALUE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getValue() {
    return value;
  }

  public void setValue(String value) {
    this.value = value;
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
   * @return MetricFilteringRuleEntryAttributes
   */
  @JsonAnySetter
  public MetricFilteringRuleEntryAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this MetricFilteringRuleEntryAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MetricFilteringRuleEntryAttributes metricFilteringRuleEntryAttributes =
        (MetricFilteringRuleEntryAttributes) o;
    return Objects.equals(
            this.updatedTimestamp, metricFilteringRuleEntryAttributes.updatedTimestamp)
        && Objects.equals(this.value, metricFilteringRuleEntryAttributes.value)
        && Objects.equals(
            this.additionalProperties, metricFilteringRuleEntryAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(updatedTimestamp, value, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MetricFilteringRuleEntryAttributes {\n");
    sb.append("    updatedTimestamp: ").append(toIndentedString(updatedTimestamp)).append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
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

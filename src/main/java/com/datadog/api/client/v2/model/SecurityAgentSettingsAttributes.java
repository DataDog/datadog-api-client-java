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

/** The Bits Security Analyst settings of the organization. */
@JsonPropertyOrder({
  SecurityAgentSettingsAttributes.JSON_PROPERTY_MINIMUM_SEVERITY,
  SecurityAgentSettingsAttributes.JSON_PROPERTY_QUERY_FILTER
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentSettingsAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_MINIMUM_SEVERITY = "minimum_severity";
  private SecurityAgentMinimumSeverity minimumSeverity;

  public static final String JSON_PROPERTY_QUERY_FILTER = "query_filter";
  private String queryFilter;

  public SecurityAgentSettingsAttributes() {}

  @JsonCreator
  public SecurityAgentSettingsAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_MINIMUM_SEVERITY)
          SecurityAgentMinimumSeverity minimumSeverity) {
    this.minimumSeverity = minimumSeverity;
    this.unparsed |= !minimumSeverity.isValid();
  }

  public SecurityAgentSettingsAttributes minimumSeverity(
      SecurityAgentMinimumSeverity minimumSeverity) {
    this.minimumSeverity = minimumSeverity;
    this.unparsed |= !minimumSeverity.isValid();
    return this;
  }

  /**
   * The lowest signal severity that Bits Security Analyst investigates automatically. It is <code>
   * medium</code> until the organization changes it, and goes back to <code>medium</code> when Bits
   * Security Analyst is turned off. It does not turn on any detection rule: a lower severity adds
   * investigations only for rules that Bits Security Analyst is already turned on for. The query
   * filter and the supported sources still apply. It does not apply to investigations started by a
   * person or through the API.
   *
   * @return minimumSeverity
   */
  @JsonProperty(JSON_PROPERTY_MINIMUM_SEVERITY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityAgentMinimumSeverity getMinimumSeverity() {
    return minimumSeverity;
  }

  public void setMinimumSeverity(SecurityAgentMinimumSeverity minimumSeverity) {
    if (!minimumSeverity.isValid()) {
      this.unparsed = true;
    }
    this.minimumSeverity = minimumSeverity;
  }

  public SecurityAgentSettingsAttributes queryFilter(String queryFilter) {
    this.queryFilter = queryFilter;
    return this;
  }

  /**
   * The query that a signal must match for Bits Security Analyst to investigate it automatically.
   * It uses the signal search syntax, without the full-text search on all attributes (<code>*:
   * </code>). Values are case-sensitive, and operators such as <code>AND</code> and <code>OR</code>
   * must be uppercase. An empty string means no filter: send one to remove the filter. A query that
   * is not valid, or <code>null</code>, gets a <code>400</code> and changes nothing. A valid query
   * that matches no signal stops all automatic investigations. A signal that matches must still
   * come from an enabled detection rule and a supported source, and reach the minimum severity. The
   * filter is removed when Bits Security Analyst is turned off. It does not apply to investigations
   * that a person or an API call starts on a specific signal. It does apply when you catch up on
   * signals that were skipped because of a usage limit.
   *
   * @return queryFilter
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_QUERY_FILTER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getQueryFilter() {
    return queryFilter;
  }

  public void setQueryFilter(String queryFilter) {
    this.queryFilter = queryFilter;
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
   * @return SecurityAgentSettingsAttributes
   */
  @JsonAnySetter
  public SecurityAgentSettingsAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityAgentSettingsAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentSettingsAttributes securityAgentSettingsAttributes =
        (SecurityAgentSettingsAttributes) o;
    return Objects.equals(this.minimumSeverity, securityAgentSettingsAttributes.minimumSeverity)
        && Objects.equals(this.queryFilter, securityAgentSettingsAttributes.queryFilter)
        && Objects.equals(
            this.additionalProperties, securityAgentSettingsAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(minimumSeverity, queryFilter, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentSettingsAttributes {\n");
    sb.append("    minimumSeverity: ").append(toIndentedString(minimumSeverity)).append("\n");
    sb.append("    queryFilter: ").append(toIndentedString(queryFilter)).append("\n");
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

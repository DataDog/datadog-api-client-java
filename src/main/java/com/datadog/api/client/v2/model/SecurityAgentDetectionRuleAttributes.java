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

/** A detection rule's Bits Security Analyst setting. */
@JsonPropertyOrder({
  SecurityAgentDetectionRuleAttributes.JSON_PROPERTY_ELIGIBLE,
  SecurityAgentDetectionRuleAttributes.JSON_PROPERTY_ENABLED,
  SecurityAgentDetectionRuleAttributes.JSON_PROPERTY_NAME,
  SecurityAgentDetectionRuleAttributes.JSON_PROPERTY_SEVERITIES,
  SecurityAgentDetectionRuleAttributes.JSON_PROPERTY_SOURCES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentDetectionRuleAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ELIGIBLE = "eligible";
  private Boolean eligible;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SEVERITIES = "severities";
  private List<String> severities = new ArrayList<>();

  public static final String JSON_PROPERTY_SOURCES = "sources";
  private List<String> sources = new ArrayList<>();

  public SecurityAgentDetectionRuleAttributes() {}

  @JsonCreator
  public SecurityAgentDetectionRuleAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_ELIGIBLE) Boolean eligible,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENABLED) Boolean enabled,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_SEVERITIES) List<String> severities,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCES) List<String> sources) {
    this.eligible = eligible;
    this.enabled = enabled;
    this.name = name;
    this.severities = severities;
    this.sources = sources;
  }

  /**
   * Whether Bits Security Analyst can investigate the rule's signals. Only an eligible rule can be
   * turned on. Eligibility can change, for example when the rule is disabled.
   *
   * @return eligible
   */
  @JsonProperty(JSON_PROPERTY_ELIGIBLE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getEligible() {
    return eligible;
  }

  public SecurityAgentDetectionRuleAttributes enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether Bits Security Analyst is turned on for the rule, as its toggle in the settings shows:
   * <code>false</code> when the toggle was never set. A rule whose toggle was never set can still
   * be investigated. Send <code>false</code> to make sure it is not. Turning Bits Security Analyst
   * off for the organization turns every rule off. Turning it on turns on most eligible rules of
   * medium severity or higher; list the rules to see which ones are on.
   *
   * @return enabled
   */
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getEnabled() {
    return enabled;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  /**
   * The name of the detection rule.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  /**
   * The rule's distinct severities, highest first. Known values: <code>critical</code>, <code>high
   * </code>, <code>medium</code>, <code>low</code>, <code>info</code>.
   *
   * @return severities
   */
  @JsonProperty(JSON_PROPERTY_SEVERITIES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getSeverities() {
    return severities;
  }

  /**
   * The log sources the rule's metadata names. Empty when it names none.
   *
   * @return sources
   */
  @JsonProperty(JSON_PROPERTY_SOURCES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getSources() {
    return sources;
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
   * @return SecurityAgentDetectionRuleAttributes
   */
  @JsonAnySetter
  public SecurityAgentDetectionRuleAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityAgentDetectionRuleAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentDetectionRuleAttributes securityAgentDetectionRuleAttributes =
        (SecurityAgentDetectionRuleAttributes) o;
    return Objects.equals(this.eligible, securityAgentDetectionRuleAttributes.eligible)
        && Objects.equals(this.enabled, securityAgentDetectionRuleAttributes.enabled)
        && Objects.equals(this.name, securityAgentDetectionRuleAttributes.name)
        && Objects.equals(this.severities, securityAgentDetectionRuleAttributes.severities)
        && Objects.equals(this.sources, securityAgentDetectionRuleAttributes.sources)
        && Objects.equals(
            this.additionalProperties, securityAgentDetectionRuleAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(eligible, enabled, name, severities, sources, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentDetectionRuleAttributes {\n");
    sb.append("    eligible: ").append(toIndentedString(eligible)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    severities: ").append(toIndentedString(severities)).append("\n");
    sb.append("    sources: ").append(toIndentedString(sources)).append("\n");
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

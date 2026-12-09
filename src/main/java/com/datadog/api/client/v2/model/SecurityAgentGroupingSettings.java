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

/** Signal grouping configuration for Bits Security Analyst investigations. */
@JsonPropertyOrder({
  SecurityAgentGroupingSettings.JSON_PROPERTY_STRATEGIES,
  SecurityAgentGroupingSettings.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentGroupingSettings {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_STRATEGIES = "strategies";
  private List<SecurityAgentGroupingStrategy> strategies = new ArrayList<>();

  public static final String JSON_PROPERTY_VERSION = "version";
  private SecurityAgentGroupingSettingsVersion version;

  public SecurityAgentGroupingSettings() {}

  @JsonCreator
  public SecurityAgentGroupingSettings(
      @JsonProperty(required = true, value = JSON_PROPERTY_STRATEGIES)
          List<SecurityAgentGroupingStrategy> strategies,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERSION)
          SecurityAgentGroupingSettingsVersion version) {
    this.strategies = strategies;
    for (SecurityAgentGroupingStrategy item : strategies) {
      this.unparsed |= item.unparsed;
    }
    this.version = version;
    this.unparsed |= !version.isValid();
  }

  public SecurityAgentGroupingSettings strategies(List<SecurityAgentGroupingStrategy> strategies) {
    this.strategies = strategies;
    for (SecurityAgentGroupingStrategy item : strategies) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public SecurityAgentGroupingSettings addStrategiesItem(
      SecurityAgentGroupingStrategy strategiesItem) {
    this.strategies.add(strategiesItem);
    this.unparsed |= strategiesItem.unparsed;
    return this;
  }

  /**
   * Ordered list of selected Cloud SIEM signal grouping strategies (at most 1).
   *
   * @return strategies
   */
  @JsonProperty(JSON_PROPERTY_STRATEGIES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SecurityAgentGroupingStrategy> getStrategies() {
    return strategies;
  }

  public void setStrategies(List<SecurityAgentGroupingStrategy> strategies) {
    this.strategies = strategies;
    if (strategies != null) {
      for (SecurityAgentGroupingStrategy item : strategies) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public SecurityAgentGroupingSettings version(SecurityAgentGroupingSettingsVersion version) {
    this.version = version;
    this.unparsed |= !version.isValid();
    return this;
  }

  /**
   * Schema version for grouping settings.
   *
   * @return version
   */
  @JsonProperty(JSON_PROPERTY_VERSION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityAgentGroupingSettingsVersion getVersion() {
    return version;
  }

  public void setVersion(SecurityAgentGroupingSettingsVersion version) {
    if (!version.isValid()) {
      this.unparsed = true;
    }
    this.version = version;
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
   * @return SecurityAgentGroupingSettings
   */
  @JsonAnySetter
  public SecurityAgentGroupingSettings putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityAgentGroupingSettings object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentGroupingSettings securityAgentGroupingSettings = (SecurityAgentGroupingSettings) o;
    return Objects.equals(this.strategies, securityAgentGroupingSettings.strategies)
        && Objects.equals(this.version, securityAgentGroupingSettings.version)
        && Objects.equals(
            this.additionalProperties, securityAgentGroupingSettings.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(strategies, version, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentGroupingSettings {\n");
    sb.append("    strategies: ").append(toIndentedString(strategies)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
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

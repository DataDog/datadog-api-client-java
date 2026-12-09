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

/** Organization settings for Bits Security Analyst. */
@JsonPropertyOrder({
  SecurityAgentSettingsAttributes.JSON_PROPERTY_ACTIVATED,
  SecurityAgentSettingsAttributes.JSON_PROPERTY_BENIGN_NOISE_THRESHOLD,
  SecurityAgentSettingsAttributes.JSON_PROPERTY_FILTER_QUERY,
  SecurityAgentSettingsAttributes.JSON_PROPERTY_GROUPING_SETTINGS,
  SecurityAgentSettingsAttributes.JSON_PROPERTY_IS_STANDALONE,
  SecurityAgentSettingsAttributes.JSON_PROPERTY_MIN_FILTERED_PCT,
  SecurityAgentSettingsAttributes.JSON_PROPERTY_MIN_SEVERITY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentSettingsAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACTIVATED = "activated";
  private Boolean activated;

  public static final String JSON_PROPERTY_BENIGN_NOISE_THRESHOLD = "benign_noise_threshold";
  private Long benignNoiseThreshold;

  public static final String JSON_PROPERTY_FILTER_QUERY = "filter_query";
  private String filterQuery;

  public static final String JSON_PROPERTY_GROUPING_SETTINGS = "grouping_settings";
  private SecurityAgentGroupingSettings groupingSettings;

  public static final String JSON_PROPERTY_IS_STANDALONE = "is_standalone";
  private Boolean isStandalone;

  public static final String JSON_PROPERTY_MIN_FILTERED_PCT = "min_filtered_pct";
  private Integer minFilteredPct;

  public static final String JSON_PROPERTY_MIN_SEVERITY = "min_severity";
  private Integer minSeverity;

  public SecurityAgentSettingsAttributes() {}

  @JsonCreator
  public SecurityAgentSettingsAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_ACTIVATED) Boolean activated,
      @JsonProperty(required = true, value = JSON_PROPERTY_BENIGN_NOISE_THRESHOLD)
          Long benignNoiseThreshold,
      @JsonProperty(required = true, value = JSON_PROPERTY_FILTER_QUERY) String filterQuery,
      @JsonProperty(required = true, value = JSON_PROPERTY_GROUPING_SETTINGS)
          SecurityAgentGroupingSettings groupingSettings,
      @JsonProperty(required = true, value = JSON_PROPERTY_IS_STANDALONE) Boolean isStandalone,
      @JsonProperty(required = true, value = JSON_PROPERTY_MIN_FILTERED_PCT) Integer minFilteredPct,
      @JsonProperty(required = true, value = JSON_PROPERTY_MIN_SEVERITY) Integer minSeverity) {
    this.activated = activated;
    this.benignNoiseThreshold = benignNoiseThreshold;
    this.filterQuery = filterQuery;
    this.groupingSettings = groupingSettings;
    this.unparsed |= groupingSettings.unparsed;
    this.isStandalone = isStandalone;
    this.minFilteredPct = minFilteredPct;
    this.minSeverity = minSeverity;
  }

  public SecurityAgentSettingsAttributes activated(Boolean activated) {
    this.activated = activated;
    return this;
  }

  /**
   * Whether Bits Security Analyst investigations are enabled for the organization.
   *
   * @return activated
   */
  @JsonProperty(JSON_PROPERTY_ACTIVATED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getActivated() {
    return activated;
  }

  public void setActivated(Boolean activated) {
    this.activated = activated;
  }

  public SecurityAgentSettingsAttributes benignNoiseThreshold(Long benignNoiseThreshold) {
    this.benignNoiseThreshold = benignNoiseThreshold;
    return this;
  }

  /**
   * Minimum count of prior benign investigations before suggesting rule tuning (<code>&gt;= 1
   * </code>). minimum: 1
   *
   * @return benignNoiseThreshold
   */
  @JsonProperty(JSON_PROPERTY_BENIGN_NOISE_THRESHOLD)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getBenignNoiseThreshold() {
    return benignNoiseThreshold;
  }

  public void setBenignNoiseThreshold(Long benignNoiseThreshold) {
    this.benignNoiseThreshold = benignNoiseThreshold;
  }

  public SecurityAgentSettingsAttributes filterQuery(String filterQuery) {
    this.filterQuery = filterQuery;
    return this;
  }

  /**
   * Optional signal filter query limiting which signals Bits Security Analyst investigates.
   *
   * @return filterQuery
   */
  @JsonProperty(JSON_PROPERTY_FILTER_QUERY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getFilterQuery() {
    return filterQuery;
  }

  public void setFilterQuery(String filterQuery) {
    this.filterQuery = filterQuery;
  }

  public SecurityAgentSettingsAttributes groupingSettings(
      SecurityAgentGroupingSettings groupingSettings) {
    this.groupingSettings = groupingSettings;
    this.unparsed |= groupingSettings.unparsed;
    return this;
  }

  /**
   * Signal grouping configuration for Bits Security Analyst investigations.
   *
   * @return groupingSettings
   */
  @JsonProperty(JSON_PROPERTY_GROUPING_SETTINGS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityAgentGroupingSettings getGroupingSettings() {
    return groupingSettings;
  }

  public void setGroupingSettings(SecurityAgentGroupingSettings groupingSettings) {
    this.groupingSettings = groupingSettings;
    if (groupingSettings != null) {
      this.unparsed |= groupingSettings.unparsed;
    }
  }

  public SecurityAgentSettingsAttributes isStandalone(Boolean isStandalone) {
    this.isStandalone = isStandalone;
    return this;
  }

  /**
   * Whether Bits Security Analyst runs in standalone mode.
   *
   * @return isStandalone
   */
  @JsonProperty(JSON_PROPERTY_IS_STANDALONE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsStandalone() {
    return isStandalone;
  }

  public void setIsStandalone(Boolean isStandalone) {
    this.isStandalone = isStandalone;
  }

  public SecurityAgentSettingsAttributes minFilteredPct(Integer minFilteredPct) {
    this.minFilteredPct = minFilteredPct;
    return this;
  }

  /**
   * Minimum percentage of signals filtered before suggesting a rule tuning adjustment (<code>1
   * </code> to <code>100</code>). minimum: 1 maximum: 100
   *
   * @return minFilteredPct
   */
  @JsonProperty(JSON_PROPERTY_MIN_FILTERED_PCT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Integer getMinFilteredPct() {
    return minFilteredPct;
  }

  public void setMinFilteredPct(Integer minFilteredPct) {
    this.minFilteredPct = minFilteredPct;
  }

  public SecurityAgentSettingsAttributes minSeverity(Integer minSeverity) {
    this.minSeverity = minSeverity;
    return this;
  }

  /**
   * Minimum Cloud SIEM signal severity investigated by Bits Security Analyst (<code>0</code> =
   * info, <code>1</code> = low, <code>2</code> = medium, <code>3</code> = high, <code>4</code> =
   * critical). minimum: 0 maximum: 4
   *
   * @return minSeverity
   */
  @JsonProperty(JSON_PROPERTY_MIN_SEVERITY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Integer getMinSeverity() {
    return minSeverity;
  }

  public void setMinSeverity(Integer minSeverity) {
    this.minSeverity = minSeverity;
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
    return Objects.equals(this.activated, securityAgentSettingsAttributes.activated)
        && Objects.equals(
            this.benignNoiseThreshold, securityAgentSettingsAttributes.benignNoiseThreshold)
        && Objects.equals(this.filterQuery, securityAgentSettingsAttributes.filterQuery)
        && Objects.equals(this.groupingSettings, securityAgentSettingsAttributes.groupingSettings)
        && Objects.equals(this.isStandalone, securityAgentSettingsAttributes.isStandalone)
        && Objects.equals(this.minFilteredPct, securityAgentSettingsAttributes.minFilteredPct)
        && Objects.equals(this.minSeverity, securityAgentSettingsAttributes.minSeverity)
        && Objects.equals(
            this.additionalProperties, securityAgentSettingsAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        activated,
        benignNoiseThreshold,
        filterQuery,
        groupingSettings,
        isStandalone,
        minFilteredPct,
        minSeverity,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentSettingsAttributes {\n");
    sb.append("    activated: ").append(toIndentedString(activated)).append("\n");
    sb.append("    benignNoiseThreshold: ")
        .append(toIndentedString(benignNoiseThreshold))
        .append("\n");
    sb.append("    filterQuery: ").append(toIndentedString(filterQuery)).append("\n");
    sb.append("    groupingSettings: ").append(toIndentedString(groupingSettings)).append("\n");
    sb.append("    isStandalone: ").append(toIndentedString(isStandalone)).append("\n");
    sb.append("    minFilteredPct: ").append(toIndentedString(minFilteredPct)).append("\n");
    sb.append("    minSeverity: ").append(toIndentedString(minSeverity)).append("\n");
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

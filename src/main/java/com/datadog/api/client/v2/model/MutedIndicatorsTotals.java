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

/**
 * Number of muted indicators matching the query, broken down by scope. An indicator muted both
 * globally and by the organization counts toward <code>all</code>, <code>global</code>, and <code>
 * org</code>.
 */
@JsonPropertyOrder({
  MutedIndicatorsTotals.JSON_PROPERTY_ALL,
  MutedIndicatorsTotals.JSON_PROPERTY_GLOBAL,
  MutedIndicatorsTotals.JSON_PROPERTY_ORG
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MutedIndicatorsTotals {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ALL = "all";
  private Long all;

  public static final String JSON_PROPERTY_GLOBAL = "global";
  private Long global;

  public static final String JSON_PROPERTY_ORG = "org";
  private Long org;

  public MutedIndicatorsTotals() {}

  @JsonCreator
  public MutedIndicatorsTotals(
      @JsonProperty(required = true, value = JSON_PROPERTY_ALL) Long all,
      @JsonProperty(required = true, value = JSON_PROPERTY_GLOBAL) Long global,
      @JsonProperty(required = true, value = JSON_PROPERTY_ORG) Long org) {
    this.all = all;
    this.global = global;
    this.org = org;
  }

  public MutedIndicatorsTotals all(Long all) {
    this.all = all;
    return this;
  }

  /**
   * Number of matching indicators, regardless of scope.
   *
   * @return all
   */
  @JsonProperty(JSON_PROPERTY_ALL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getAll() {
    return all;
  }

  public void setAll(Long all) {
    this.all = all;
  }

  public MutedIndicatorsTotals global(Long global) {
    this.global = global;
    return this;
  }

  /**
   * Number of matching indicators on the global known-good list.
   *
   * @return global
   */
  @JsonProperty(JSON_PROPERTY_GLOBAL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getGlobal() {
    return global;
  }

  public void setGlobal(Long global) {
    this.global = global;
  }

  public MutedIndicatorsTotals org(Long org) {
    this.org = org;
    return this;
  }

  /**
   * Number of matching indicators muted by the organization.
   *
   * @return org
   */
  @JsonProperty(JSON_PROPERTY_ORG)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getOrg() {
    return org;
  }

  public void setOrg(Long org) {
    this.org = org;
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
   * @return MutedIndicatorsTotals
   */
  @JsonAnySetter
  public MutedIndicatorsTotals putAdditionalProperty(String key, Object value) {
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

  /** Return true if this MutedIndicatorsTotals object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MutedIndicatorsTotals mutedIndicatorsTotals = (MutedIndicatorsTotals) o;
    return Objects.equals(this.all, mutedIndicatorsTotals.all)
        && Objects.equals(this.global, mutedIndicatorsTotals.global)
        && Objects.equals(this.org, mutedIndicatorsTotals.org)
        && Objects.equals(this.additionalProperties, mutedIndicatorsTotals.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(all, global, org, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MutedIndicatorsTotals {\n");
    sb.append("    all: ").append(toIndentedString(all)).append("\n");
    sb.append("    global: ").append(toIndentedString(global)).append("\n");
    sb.append("    org: ").append(toIndentedString(org)).append("\n");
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

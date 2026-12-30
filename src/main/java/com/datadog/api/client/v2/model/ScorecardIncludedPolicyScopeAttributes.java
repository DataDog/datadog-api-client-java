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

/** Attributes of a policy scope. */
@JsonPropertyOrder({
  ScorecardIncludedPolicyScopeAttributes.JSON_PROPERTY_SCOPES,
  ScorecardIncludedPolicyScopeAttributes.JSON_PROPERTY_SUPPORTED_KINDS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ScorecardIncludedPolicyScopeAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_SCOPES = "scopes";
  private List<ScorecardPolicyScopeEntry> scopes = null;

  public static final String JSON_PROPERTY_SUPPORTED_KINDS = "supported_kinds";
  private List<String> supportedKinds = null;

  public ScorecardIncludedPolicyScopeAttributes scopes(List<ScorecardPolicyScopeEntry> scopes) {
    this.scopes = scopes;
    if (scopes != null) {
      for (ScorecardPolicyScopeEntry item : scopes) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public ScorecardIncludedPolicyScopeAttributes addScopesItem(
      ScorecardPolicyScopeEntry scopesItem) {
    if (this.scopes == null) {
      this.scopes = new ArrayList<>();
    }
    this.scopes.add(scopesItem);
    this.unparsed |= scopesItem.unparsed;
    return this;
  }

  /**
   * One entry per entity kind.
   *
   * @return scopes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCOPES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<ScorecardPolicyScopeEntry> getScopes() {
    return scopes;
  }

  public void setScopes(List<ScorecardPolicyScopeEntry> scopes) {
    this.scopes = scopes;
    if (scopes != null) {
      for (ScorecardPolicyScopeEntry item : scopes) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ScorecardIncludedPolicyScopeAttributes supportedKinds(List<String> supportedKinds) {
    this.supportedKinds = supportedKinds;
    return this;
  }

  public ScorecardIncludedPolicyScopeAttributes addSupportedKindsItem(String supportedKindsItem) {
    if (this.supportedKinds == null) {
      this.supportedKinds = new ArrayList<>();
    }
    this.supportedKinds.add(supportedKindsItem);
    return this;
  }

  /**
   * The entity kinds the scope can use. Set only on built-in rules, which cannot be scoped to other
   * kinds.
   *
   * @return supportedKinds
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SUPPORTED_KINDS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getSupportedKinds() {
    return supportedKinds;
  }

  public void setSupportedKinds(List<String> supportedKinds) {
    this.supportedKinds = supportedKinds;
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
   * @return ScorecardIncludedPolicyScopeAttributes
   */
  @JsonAnySetter
  public ScorecardIncludedPolicyScopeAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ScorecardIncludedPolicyScopeAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ScorecardIncludedPolicyScopeAttributes scorecardIncludedPolicyScopeAttributes =
        (ScorecardIncludedPolicyScopeAttributes) o;
    return Objects.equals(this.scopes, scorecardIncludedPolicyScopeAttributes.scopes)
        && Objects.equals(
            this.supportedKinds, scorecardIncludedPolicyScopeAttributes.supportedKinds)
        && Objects.equals(
            this.additionalProperties, scorecardIncludedPolicyScopeAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(scopes, supportedKinds, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ScorecardIncludedPolicyScopeAttributes {\n");
    sb.append("    scopes: ").append(toIndentedString(scopes)).append("\n");
    sb.append("    supportedKinds: ").append(toIndentedString(supportedKinds)).append("\n");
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

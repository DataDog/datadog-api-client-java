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
 * The entities a rule or campaign applies to. For a rule, it is returned on create and update when
 * the rule has a scope, and with <code>include=policy_scope</code> on list. For a campaign, it is
 * returned whenever the campaign has a scope. Its ID is the ID of the rule or campaign.
 */
@JsonPropertyOrder({
  ScorecardIncludedPolicyScope.JSON_PROPERTY_ATTRIBUTES,
  ScorecardIncludedPolicyScope.JSON_PROPERTY_ID,
  ScorecardIncludedPolicyScope.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ScorecardIncludedPolicyScope {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ATTRIBUTES = "attributes";
  private ScorecardIncludedPolicyScopeAttributes attributes;

  public static final String JSON_PROPERTY_ID = "id";
  private String id;

  public static final String JSON_PROPERTY_TYPE = "type";
  private ScorecardIncludedPolicyScopeType type = ScorecardIncludedPolicyScopeType.POLICY_SCOPE;

  public ScorecardIncludedPolicyScope() {}

  @JsonCreator
  public ScorecardIncludedPolicyScope(
      @JsonProperty(required = true, value = JSON_PROPERTY_ID) String id,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          ScorecardIncludedPolicyScopeType type) {
    this.id = id;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public ScorecardIncludedPolicyScope attributes(
      ScorecardIncludedPolicyScopeAttributes attributes) {
    this.attributes = attributes;
    this.unparsed |= attributes.unparsed;
    return this;
  }

  /**
   * Attributes of a policy scope.
   *
   * @return attributes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ATTRIBUTES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ScorecardIncludedPolicyScopeAttributes getAttributes() {
    return attributes;
  }

  public void setAttributes(ScorecardIncludedPolicyScopeAttributes attributes) {
    this.attributes = attributes;
    if (attributes != null) {
      this.unparsed |= attributes.unparsed;
    }
  }

  public ScorecardIncludedPolicyScope id(String id) {
    this.id = id;
    return this;
  }

  /**
   * The ID of the rule or campaign the scope belongs to.
   *
   * @return id
   */
  @JsonProperty(JSON_PROPERTY_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public ScorecardIncludedPolicyScope type(ScorecardIncludedPolicyScopeType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The JSON:API type for a policy scope.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ScorecardIncludedPolicyScopeType getType() {
    return type;
  }

  public void setType(ScorecardIncludedPolicyScopeType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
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
   * @return ScorecardIncludedPolicyScope
   */
  @JsonAnySetter
  public ScorecardIncludedPolicyScope putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ScorecardIncludedPolicyScope object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ScorecardIncludedPolicyScope scorecardIncludedPolicyScope = (ScorecardIncludedPolicyScope) o;
    return Objects.equals(this.attributes, scorecardIncludedPolicyScope.attributes)
        && Objects.equals(this.id, scorecardIncludedPolicyScope.id)
        && Objects.equals(this.type, scorecardIncludedPolicyScope.type)
        && Objects.equals(
            this.additionalProperties, scorecardIncludedPolicyScope.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(attributes, id, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ScorecardIncludedPolicyScope {\n");
    sb.append("    attributes: ").append(toIndentedString(attributes)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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

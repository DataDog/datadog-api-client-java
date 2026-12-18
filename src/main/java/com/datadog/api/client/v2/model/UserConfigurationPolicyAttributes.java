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

/** A configuration policy that applies to a user, with whether the user complies with it. */
@JsonPropertyOrder({
  UserConfigurationPolicyAttributes.JSON_PROPERTY_COMPLIANT,
  UserConfigurationPolicyAttributes.JSON_PROPERTY_ENABLED,
  UserConfigurationPolicyAttributes.JSON_PROPERTY_ENFORCED,
  UserConfigurationPolicyAttributes.JSON_PROPERTY_POLICY_TYPE,
  UserConfigurationPolicyAttributes.JSON_PROPERTY_SCOPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class UserConfigurationPolicyAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMPLIANT = "compliant";
  private Boolean compliant;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_ENFORCED = "enforced";
  private Boolean enforced;

  public static final String JSON_PROPERTY_POLICY_TYPE = "policy_type";
  private ConfigurationPolicyPolicyType policyType =
      ConfigurationPolicyPolicyType.NOTIFICATION_PROFILE;

  public static final String JSON_PROPERTY_SCOPE = "scope";
  private ConfigurationPolicyScope scope;

  public UserConfigurationPolicyAttributes() {}

  @JsonCreator
  public UserConfigurationPolicyAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_COMPLIANT) Boolean compliant,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENABLED) Boolean enabled,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENFORCED) Boolean enforced,
      @JsonProperty(required = true, value = JSON_PROPERTY_POLICY_TYPE)
          ConfigurationPolicyPolicyType policyType,
      @JsonProperty(required = true, value = JSON_PROPERTY_SCOPE) ConfigurationPolicyScope scope) {
    this.compliant = compliant;
    this.enabled = enabled;
    this.enforced = enforced;
    this.policyType = policyType;
    this.unparsed |= !policyType.isValid();
    this.scope = scope;
    this.unparsed |= scope.unparsed;
  }

  public UserConfigurationPolicyAttributes compliant(Boolean compliant) {
    this.compliant = compliant;
    return this;
  }

  /**
   * Whether the user's current notification rules satisfy the configuration policy.
   *
   * @return compliant
   */
  @JsonProperty(JSON_PROPERTY_COMPLIANT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getCompliant() {
    return compliant;
  }

  public void setCompliant(Boolean compliant) {
    this.compliant = compliant;
  }

  public UserConfigurationPolicyAttributes enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether the configuration policy is evaluated.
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

  public UserConfigurationPolicyAttributes enforced(Boolean enforced) {
    this.enforced = enforced;
    return this;
  }

  /**
   * Whether the configuration policy blocks notification rule changes that would break it.
   *
   * @return enforced
   */
  @JsonProperty(JSON_PROPERTY_ENFORCED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getEnforced() {
    return enforced;
  }

  public void setEnforced(Boolean enforced) {
    this.enforced = enforced;
  }

  public UserConfigurationPolicyAttributes policyType(ConfigurationPolicyPolicyType policyType) {
    this.policyType = policyType;
    this.unparsed |= !policyType.isValid();
    return this;
  }

  /**
   * The kind of requirement the configuration policy enforces. <code>notification_profile</code>
   * checks responders' notification rules.
   *
   * @return policyType
   */
  @JsonProperty(JSON_PROPERTY_POLICY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ConfigurationPolicyPolicyType getPolicyType() {
    return policyType;
  }

  public void setPolicyType(ConfigurationPolicyPolicyType policyType) {
    if (!policyType.isValid()) {
      this.unparsed = true;
    }
    this.policyType = policyType;
  }

  public UserConfigurationPolicyAttributes scope(ConfigurationPolicyScope scope) {
    this.scope = scope;
    this.unparsed |= scope.unparsed;
    return this;
  }

  /**
   * The notification requirement. A responder satisfies it with at least one notification rule for
   * <code>urgency</code> that uses <code>channel</code> and notifies within <code>max_delay_minutes
   * </code>.
   *
   * @return scope
   */
  @JsonProperty(JSON_PROPERTY_SCOPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ConfigurationPolicyScope getScope() {
    return scope;
  }

  public void setScope(ConfigurationPolicyScope scope) {
    this.scope = scope;
    if (scope != null) {
      this.unparsed |= scope.unparsed;
    }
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
   * @return UserConfigurationPolicyAttributes
   */
  @JsonAnySetter
  public UserConfigurationPolicyAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this UserConfigurationPolicyAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UserConfigurationPolicyAttributes userConfigurationPolicyAttributes =
        (UserConfigurationPolicyAttributes) o;
    return Objects.equals(this.compliant, userConfigurationPolicyAttributes.compliant)
        && Objects.equals(this.enabled, userConfigurationPolicyAttributes.enabled)
        && Objects.equals(this.enforced, userConfigurationPolicyAttributes.enforced)
        && Objects.equals(this.policyType, userConfigurationPolicyAttributes.policyType)
        && Objects.equals(this.scope, userConfigurationPolicyAttributes.scope)
        && Objects.equals(
            this.additionalProperties, userConfigurationPolicyAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(compliant, enabled, enforced, policyType, scope, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UserConfigurationPolicyAttributes {\n");
    sb.append("    compliant: ").append(toIndentedString(compliant)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    enforced: ").append(toIndentedString(enforced)).append("\n");
    sb.append("    policyType: ").append(toIndentedString(policyType)).append("\n");
    sb.append("    scope: ").append(toIndentedString(scope)).append("\n");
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

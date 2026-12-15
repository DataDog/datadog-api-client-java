/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.appapiprotection.v2.model;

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

/** The settings of the WAF custom rule in a WAF policy. */
@JsonPropertyOrder({
  ApplicationSecurityWafCustomRulePolicy.JSON_PROPERTY_BLOCKING,
  ApplicationSecurityWafCustomRulePolicy.JSON_PROPERTY_ENABLED,
  ApplicationSecurityWafCustomRulePolicy.JSON_PROPERTY_POLICY_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ApplicationSecurityWafCustomRulePolicy {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_BLOCKING = "blocking";
  private Boolean blocking;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_POLICY_ID = "policy_id";
  private String policyId;

  public ApplicationSecurityWafCustomRulePolicy() {}

  @JsonCreator
  public ApplicationSecurityWafCustomRulePolicy(
      @JsonProperty(required = true, value = JSON_PROPERTY_POLICY_ID) String policyId) {
    this.policyId = policyId;
  }

  public ApplicationSecurityWafCustomRulePolicy blocking(Boolean blocking) {
    this.blocking = blocking;
    return this;
  }

  /**
   * Indicates whether the WAF custom rule blocks requests in this policy.
   *
   * @return blocking
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_BLOCKING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getBlocking() {
    return blocking;
  }

  public void setBlocking(Boolean blocking) {
    this.blocking = blocking;
  }

  public ApplicationSecurityWafCustomRulePolicy enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Indicates whether the WAF custom rule is enabled in this policy.
   *
   * @return enabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getEnabled() {
    return enabled;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  public ApplicationSecurityWafCustomRulePolicy policyId(String policyId) {
    this.policyId = policyId;
    return this;
  }

  /**
   * The identifier of an existing WAF policy. Creating a WAF custom rule with an unknown identifier
   * returns a <code>404</code> error. Updating an existing WAF custom rule does not check the
   * identifier.
   *
   * @return policyId
   */
  @JsonProperty(JSON_PROPERTY_POLICY_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getPolicyId() {
    return policyId;
  }

  public void setPolicyId(String policyId) {
    this.policyId = policyId;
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
   * @return ApplicationSecurityWafCustomRulePolicy
   */
  @JsonAnySetter
  public ApplicationSecurityWafCustomRulePolicy putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ApplicationSecurityWafCustomRulePolicy object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ApplicationSecurityWafCustomRulePolicy applicationSecurityWafCustomRulePolicy =
        (ApplicationSecurityWafCustomRulePolicy) o;
    return Objects.equals(this.blocking, applicationSecurityWafCustomRulePolicy.blocking)
        && Objects.equals(this.enabled, applicationSecurityWafCustomRulePolicy.enabled)
        && Objects.equals(this.policyId, applicationSecurityWafCustomRulePolicy.policyId)
        && Objects.equals(
            this.additionalProperties, applicationSecurityWafCustomRulePolicy.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(blocking, enabled, policyId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ApplicationSecurityWafCustomRulePolicy {\n");
    sb.append("    blocking: ").append(toIndentedString(blocking)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    policyId: ").append(toIndentedString(policyId)).append("\n");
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

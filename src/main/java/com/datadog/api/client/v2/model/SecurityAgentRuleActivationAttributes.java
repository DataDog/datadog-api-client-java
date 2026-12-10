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
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.openapitools.jackson.nullable.JsonNullable;

/** Activation status and compatibility metadata for a Cloud SIEM detection rule. */
@JsonPropertyOrder({
  SecurityAgentRuleActivationAttributes.JSON_PROPERTY_COMPATIBLE,
  SecurityAgentRuleActivationAttributes.JSON_PROPERTY_ENABLED,
  SecurityAgentRuleActivationAttributes.JSON_PROPERTY_RULE_TYPE,
  SecurityAgentRuleActivationAttributes.JSON_PROPERTY_UPDATED_AT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentRuleActivationAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMPATIBLE = "compatible";
  private Boolean compatible;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_RULE_TYPE = "rule_type";
  private String ruleType;

  public static final String JSON_PROPERTY_UPDATED_AT = "updated_at";
  private JsonNullable<OffsetDateTime> updatedAt = JsonNullable.<OffsetDateTime>undefined();

  public SecurityAgentRuleActivationAttributes() {}

  @JsonCreator
  public SecurityAgentRuleActivationAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_COMPATIBLE) Boolean compatible,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENABLED) Boolean enabled,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE_TYPE) String ruleType) {
    this.compatible = compatible;
    this.enabled = enabled;
    this.ruleType = ruleType;
  }

  /**
   * Whether this detection rule is compatible with Bits Security Analyst.
   *
   * @return compatible
   */
  @JsonProperty(JSON_PROPERTY_COMPATIBLE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getCompatible() {
    return compatible;
  }

  public SecurityAgentRuleActivationAttributes enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether Bits Security Analyst investigations are enabled for this detection rule.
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
   * Cloud SIEM rule type (for example, <code>log_detection</code> or <code>signal_correlation
   * </code>), or an empty string when the rule type is not available.
   *
   * @return ruleType
   */
  @JsonProperty(JSON_PROPERTY_RULE_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRuleType() {
    return ruleType;
  }

  /**
   * Timestamp when the activation state was last modified, or <code>null</code> if never explicitly
   * configured.
   *
   * @return updatedAt
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public OffsetDateTime getUpdatedAt() {

    if (updatedAt == null) {
      updatedAt = JsonNullable.<OffsetDateTime>undefined();
    }
    return updatedAt.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_UPDATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<OffsetDateTime> getUpdatedAt_JsonNullable() {
    return updatedAt;
  }

  @JsonProperty(JSON_PROPERTY_UPDATED_AT)
  private void setUpdatedAt_JsonNullable(JsonNullable<OffsetDateTime> updatedAt) {
    this.updatedAt = updatedAt;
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
   * @return SecurityAgentRuleActivationAttributes
   */
  @JsonAnySetter
  public SecurityAgentRuleActivationAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityAgentRuleActivationAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentRuleActivationAttributes securityAgentRuleActivationAttributes =
        (SecurityAgentRuleActivationAttributes) o;
    return Objects.equals(this.compatible, securityAgentRuleActivationAttributes.compatible)
        && Objects.equals(this.enabled, securityAgentRuleActivationAttributes.enabled)
        && Objects.equals(this.ruleType, securityAgentRuleActivationAttributes.ruleType)
        && Objects.equals(this.updatedAt, securityAgentRuleActivationAttributes.updatedAt)
        && Objects.equals(
            this.additionalProperties, securityAgentRuleActivationAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(compatible, enabled, ruleType, updatedAt, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentRuleActivationAttributes {\n");
    sb.append("    compatible: ").append(toIndentedString(compatible)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    ruleType: ").append(toIndentedString(ruleType)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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

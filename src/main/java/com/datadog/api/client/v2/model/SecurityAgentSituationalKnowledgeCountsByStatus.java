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

/** Counts of non-deleted situational knowledge entries grouped by status. */
@JsonPropertyOrder({
  SecurityAgentSituationalKnowledgeCountsByStatus.JSON_PROPERTY_DISABLED,
  SecurityAgentSituationalKnowledgeCountsByStatus.JSON_PROPERTY_ENABLED,
  SecurityAgentSituationalKnowledgeCountsByStatus.JSON_PROPERTY_PENDING_APPROVAL
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentSituationalKnowledgeCountsByStatus {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DISABLED = "disabled";
  private Long disabled;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Long enabled;

  public static final String JSON_PROPERTY_PENDING_APPROVAL = "pending_approval";
  private Long pendingApproval;

  public SecurityAgentSituationalKnowledgeCountsByStatus() {}

  @JsonCreator
  public SecurityAgentSituationalKnowledgeCountsByStatus(
      @JsonProperty(required = true, value = JSON_PROPERTY_DISABLED) Long disabled,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENABLED) Long enabled,
      @JsonProperty(required = true, value = JSON_PROPERTY_PENDING_APPROVAL) Long pendingApproval) {
    this.disabled = disabled;
    this.enabled = enabled;
    this.pendingApproval = pendingApproval;
  }

  public SecurityAgentSituationalKnowledgeCountsByStatus disabled(Long disabled) {
    this.disabled = disabled;
    return this;
  }

  /**
   * Number of disabled situational knowledge entries.
   *
   * @return disabled
   */
  @JsonProperty(JSON_PROPERTY_DISABLED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getDisabled() {
    return disabled;
  }

  public void setDisabled(Long disabled) {
    this.disabled = disabled;
  }

  public SecurityAgentSituationalKnowledgeCountsByStatus enabled(Long enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Number of enabled situational knowledge entries.
   *
   * @return enabled
   */
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getEnabled() {
    return enabled;
  }

  public void setEnabled(Long enabled) {
    this.enabled = enabled;
  }

  public SecurityAgentSituationalKnowledgeCountsByStatus pendingApproval(Long pendingApproval) {
    this.pendingApproval = pendingApproval;
    return this;
  }

  /**
   * Number of AI-suggested entries pending approval.
   *
   * @return pendingApproval
   */
  @JsonProperty(JSON_PROPERTY_PENDING_APPROVAL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getPendingApproval() {
    return pendingApproval;
  }

  public void setPendingApproval(Long pendingApproval) {
    this.pendingApproval = pendingApproval;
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
   * @return SecurityAgentSituationalKnowledgeCountsByStatus
   */
  @JsonAnySetter
  public SecurityAgentSituationalKnowledgeCountsByStatus putAdditionalProperty(
      String key, Object value) {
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

  /** Return true if this SecurityAgentSituationalKnowledgeCountsByStatus object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentSituationalKnowledgeCountsByStatus
        securityAgentSituationalKnowledgeCountsByStatus =
            (SecurityAgentSituationalKnowledgeCountsByStatus) o;
    return Objects.equals(this.disabled, securityAgentSituationalKnowledgeCountsByStatus.disabled)
        && Objects.equals(this.enabled, securityAgentSituationalKnowledgeCountsByStatus.enabled)
        && Objects.equals(
            this.pendingApproval, securityAgentSituationalKnowledgeCountsByStatus.pendingApproval)
        && Objects.equals(
            this.additionalProperties,
            securityAgentSituationalKnowledgeCountsByStatus.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(disabled, enabled, pendingApproval, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentSituationalKnowledgeCountsByStatus {\n");
    sb.append("    disabled: ").append(toIndentedString(disabled)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    pendingApproval: ").append(toIndentedString(pendingApproval)).append("\n");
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

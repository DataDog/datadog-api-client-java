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
 * The follow-up action suggested for a failed Bits Deployment Analysis rule. Only set when a Bits
 * Deployment Analysis rule fails, including in dry-run mode. Recommendations from dry-run rules or
 * gates are informational; check both the rule-level and gate-level <code>dry_run</code> flags
 * before acting on the action.
 */
@JsonPropertyOrder({
  DeploymentGatesRuleRecommendation.JSON_PROPERTY_ACTION,
  DeploymentGatesRuleRecommendation.JSON_PROPERTY_RATIONALE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class DeploymentGatesRuleRecommendation {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACTION = "action";
  private DeploymentGatesRuleRecommendationAction action;

  public static final String JSON_PROPERTY_RATIONALE = "rationale";
  private String rationale;

  public DeploymentGatesRuleRecommendation() {}

  @JsonCreator
  public DeploymentGatesRuleRecommendation(
      @JsonProperty(required = true, value = JSON_PROPERTY_ACTION)
          DeploymentGatesRuleRecommendationAction action,
      @JsonProperty(required = true, value = JSON_PROPERTY_RATIONALE) String rationale) {
    this.action = action;
    this.unparsed |= !action.isValid();
    this.rationale = rationale;
  }

  public DeploymentGatesRuleRecommendation action(DeploymentGatesRuleRecommendationAction action) {
    this.action = action;
    this.unparsed |= !action.isValid();
    return this;
  }

  /**
   * The suggested follow-up action. - <code>rollback</code>: Roll the deployment back. - <code>
   * roll_forward</code>: Keep the deployment and ship a fix forward. - <code>none</code>: No
   * appropriate follow-up could be identified.
   *
   * @return action
   */
  @JsonProperty(JSON_PROPERTY_ACTION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public DeploymentGatesRuleRecommendationAction getAction() {
    return action;
  }

  public void setAction(DeploymentGatesRuleRecommendationAction action) {
    if (!action.isValid()) {
      this.unparsed = true;
    }
    this.action = action;
  }

  public DeploymentGatesRuleRecommendation rationale(String rationale) {
    this.rationale = rationale;
    return this;
  }

  /**
   * Why the action is recommended.
   *
   * @return rationale
   */
  @JsonProperty(JSON_PROPERTY_RATIONALE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRationale() {
    return rationale;
  }

  public void setRationale(String rationale) {
    this.rationale = rationale;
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
   * @return DeploymentGatesRuleRecommendation
   */
  @JsonAnySetter
  public DeploymentGatesRuleRecommendation putAdditionalProperty(String key, Object value) {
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

  /** Return true if this DeploymentGatesRuleRecommendation object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DeploymentGatesRuleRecommendation deploymentGatesRuleRecommendation =
        (DeploymentGatesRuleRecommendation) o;
    return Objects.equals(this.action, deploymentGatesRuleRecommendation.action)
        && Objects.equals(this.rationale, deploymentGatesRuleRecommendation.rationale)
        && Objects.equals(
            this.additionalProperties, deploymentGatesRuleRecommendation.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(action, rationale, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DeploymentGatesRuleRecommendation {\n");
    sb.append("    action: ").append(toIndentedString(action)).append("\n");
    sb.append("    rationale: ").append(toIndentedString(rationale)).append("\n");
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

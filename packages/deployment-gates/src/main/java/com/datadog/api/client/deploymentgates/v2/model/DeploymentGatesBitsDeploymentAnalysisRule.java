/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.deploymentgates.v2.model;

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

/** A Bits Deployment Analysis rule to evaluate as part of a deployment gate evaluation. */
@JsonPropertyOrder({
  DeploymentGatesBitsDeploymentAnalysisRule.JSON_PROPERTY_DRY_RUN,
  DeploymentGatesBitsDeploymentAnalysisRule.JSON_PROPERTY_NAME,
  DeploymentGatesBitsDeploymentAnalysisRule.JSON_PROPERTY_OPTIONS,
  DeploymentGatesBitsDeploymentAnalysisRule.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class DeploymentGatesBitsDeploymentAnalysisRule {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DRY_RUN = "dry_run";
  private Boolean dryRun;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_OPTIONS = "options";
  private DeploymentGatesBitsDeploymentAnalysisRuleOptions options;

  public static final String JSON_PROPERTY_TYPE = "type";
  private DeploymentGatesBitsDeploymentAnalysisRuleType type;

  public DeploymentGatesBitsDeploymentAnalysisRule() {}

  @JsonCreator
  public DeploymentGatesBitsDeploymentAnalysisRule(
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          DeploymentGatesBitsDeploymentAnalysisRuleType type) {
    this.name = name;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public DeploymentGatesBitsDeploymentAnalysisRule dryRun(Boolean dryRun) {
    this.dryRun = dryRun;
    return this;
  }

  /**
   * Rule-level dry run. When enabled, Datadog evaluates the rule normally, but the rule always
   * returns <code>pass</code>. The real result appears in the Datadog UI.
   *
   * @return dryRun
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DRY_RUN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getDryRun() {
    return dryRun;
  }

  public void setDryRun(Boolean dryRun) {
    this.dryRun = dryRun;
  }

  public DeploymentGatesBitsDeploymentAnalysisRule name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Human-readable name for this rule.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public DeploymentGatesBitsDeploymentAnalysisRule options(
      DeploymentGatesBitsDeploymentAnalysisRuleOptions options) {
    this.options = options;
    this.unparsed |= options.unparsed;
    return this;
  }

  /**
   * Options for a <code>bits_deployment_analysis</code> rule.
   *
   * @return options
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OPTIONS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public DeploymentGatesBitsDeploymentAnalysisRuleOptions getOptions() {
    return options;
  }

  public void setOptions(DeploymentGatesBitsDeploymentAnalysisRuleOptions options) {
    this.options = options;
    if (options != null) {
      this.unparsed |= options.unparsed;
    }
  }

  public DeploymentGatesBitsDeploymentAnalysisRule type(
      DeploymentGatesBitsDeploymentAnalysisRuleType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The type identifier for a Bits Deployment Analysis rule.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public DeploymentGatesBitsDeploymentAnalysisRuleType getType() {
    return type;
  }

  public void setType(DeploymentGatesBitsDeploymentAnalysisRuleType type) {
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
   * @return DeploymentGatesBitsDeploymentAnalysisRule
   */
  @JsonAnySetter
  public DeploymentGatesBitsDeploymentAnalysisRule putAdditionalProperty(String key, Object value) {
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

  /** Return true if this DeploymentGatesBitsDeploymentAnalysisRule object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DeploymentGatesBitsDeploymentAnalysisRule deploymentGatesBitsDeploymentAnalysisRule =
        (DeploymentGatesBitsDeploymentAnalysisRule) o;
    return Objects.equals(this.dryRun, deploymentGatesBitsDeploymentAnalysisRule.dryRun)
        && Objects.equals(this.name, deploymentGatesBitsDeploymentAnalysisRule.name)
        && Objects.equals(this.options, deploymentGatesBitsDeploymentAnalysisRule.options)
        && Objects.equals(this.type, deploymentGatesBitsDeploymentAnalysisRule.type)
        && Objects.equals(
            this.additionalProperties,
            deploymentGatesBitsDeploymentAnalysisRule.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dryRun, name, options, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DeploymentGatesBitsDeploymentAnalysisRule {\n");
    sb.append("    dryRun: ").append(toIndentedString(dryRun)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    options: ").append(toIndentedString(options)).append("\n");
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

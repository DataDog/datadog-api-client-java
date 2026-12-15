/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securitydetection.v2.model;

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

/**
 * Options for cloud_configuration rules. Fields <code>resourceType</code> and <code>regoRule</code>
 * are mandatory when managing custom <code>cloud_configuration</code> rules.
 */
@JsonPropertyOrder({
  CloudConfigurationComplianceRuleOptions.JSON_PROPERTY_COMPLEX_RULE,
  CloudConfigurationComplianceRuleOptions.JSON_PROPERTY_COMPLIANCE_FRAMEWORKS,
  CloudConfigurationComplianceRuleOptions.JSON_PROPERTY_REGO_RULE,
  CloudConfigurationComplianceRuleOptions.JSON_PROPERTY_RESOURCE_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CloudConfigurationComplianceRuleOptions {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMPLEX_RULE = "complexRule";
  private Boolean complexRule;

  public static final String JSON_PROPERTY_COMPLIANCE_FRAMEWORKS = "complianceFrameworks";
  private List<CloudConfigurationComplianceFramework> complianceFrameworks = null;

  public static final String JSON_PROPERTY_REGO_RULE = "regoRule";
  private CloudConfigurationRegoRule regoRule;

  public static final String JSON_PROPERTY_RESOURCE_TYPE = "resourceType";
  private String resourceType;

  public CloudConfigurationComplianceRuleOptions complexRule(Boolean complexRule) {
    this.complexRule = complexRule;
    return this;
  }

  /**
   * Whether the rule is a complex one. Must be set to true if <code>regoRule.resourceTypes</code>
   * contains more than one item. Defaults to false.
   *
   * @return complexRule
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COMPLEX_RULE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getComplexRule() {
    return complexRule;
  }

  public void setComplexRule(Boolean complexRule) {
    this.complexRule = complexRule;
  }

  public CloudConfigurationComplianceRuleOptions complianceFrameworks(
      List<CloudConfigurationComplianceFramework> complianceFrameworks) {
    this.complianceFrameworks = complianceFrameworks;
    if (complianceFrameworks != null) {
      for (CloudConfigurationComplianceFramework item : complianceFrameworks) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public CloudConfigurationComplianceRuleOptions addComplianceFrameworksItem(
      CloudConfigurationComplianceFramework complianceFrameworksItem) {
    if (this.complianceFrameworks == null) {
      this.complianceFrameworks = new ArrayList<>();
    }
    this.complianceFrameworks.add(complianceFrameworksItem);
    this.unparsed |= complianceFrameworksItem.unparsed;
    return this;
  }

  /**
   * Compliance framework requirements the rule maps to.
   *
   * @return complianceFrameworks
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COMPLIANCE_FRAMEWORKS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<CloudConfigurationComplianceFramework> getComplianceFrameworks() {
    return complianceFrameworks;
  }

  public void setComplianceFrameworks(
      List<CloudConfigurationComplianceFramework> complianceFrameworks) {
    this.complianceFrameworks = complianceFrameworks;
    if (complianceFrameworks != null) {
      for (CloudConfigurationComplianceFramework item : complianceFrameworks) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public CloudConfigurationComplianceRuleOptions regoRule(CloudConfigurationRegoRule regoRule) {
    this.regoRule = regoRule;
    this.unparsed |= regoRule.unparsed;
    return this;
  }

  /**
   * Rule details.
   *
   * @return regoRule
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REGO_RULE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CloudConfigurationRegoRule getRegoRule() {
    return regoRule;
  }

  public void setRegoRule(CloudConfigurationRegoRule regoRule) {
    this.regoRule = regoRule;
    if (regoRule != null) {
      this.unparsed |= regoRule.unparsed;
    }
  }

  public CloudConfigurationComplianceRuleOptions resourceType(String resourceType) {
    this.resourceType = resourceType;
    return this;
  }

  /**
   * Main resource type to be checked by the rule. It should be specified again in <code>
   * regoRule.resourceTypes</code>.
   *
   * @return resourceType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RESOURCE_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getResourceType() {
    return resourceType;
  }

  public void setResourceType(String resourceType) {
    this.resourceType = resourceType;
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
   * @return CloudConfigurationComplianceRuleOptions
   */
  @JsonAnySetter
  public CloudConfigurationComplianceRuleOptions putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CloudConfigurationComplianceRuleOptions object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CloudConfigurationComplianceRuleOptions cloudConfigurationComplianceRuleOptions =
        (CloudConfigurationComplianceRuleOptions) o;
    return Objects.equals(this.complexRule, cloudConfigurationComplianceRuleOptions.complexRule)
        && Objects.equals(
            this.complianceFrameworks, cloudConfigurationComplianceRuleOptions.complianceFrameworks)
        && Objects.equals(this.regoRule, cloudConfigurationComplianceRuleOptions.regoRule)
        && Objects.equals(this.resourceType, cloudConfigurationComplianceRuleOptions.resourceType)
        && Objects.equals(
            this.additionalProperties,
            cloudConfigurationComplianceRuleOptions.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        complexRule, complianceFrameworks, regoRule, resourceType, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CloudConfigurationComplianceRuleOptions {\n");
    sb.append("    complexRule: ").append(toIndentedString(complexRule)).append("\n");
    sb.append("    complianceFrameworks: ")
        .append(toIndentedString(complianceFrameworks))
        .append("\n");
    sb.append("    regoRule: ").append(toIndentedString(regoRule)).append("\n");
    sb.append("    resourceType: ").append(toIndentedString(resourceType)).append("\n");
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

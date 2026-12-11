/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.codesecurity.v2.model;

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

/** The rule to validate. */
@JsonPropertyOrder({
  SecurityIaCCustomRuleValidationRequestAttributes.JSON_PROPERTY_PLATFORM,
  SecurityIaCCustomRuleValidationRequestAttributes.JSON_PROPERTY_REGO_QUERY,
  SecurityIaCCustomRuleValidationRequestAttributes.JSON_PROPERTY_SAMPLE_FILE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityIaCCustomRuleValidationRequestAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_PLATFORM = "platform";
  private SecurityIaCCustomRulePlatform platform;

  public static final String JSON_PROPERTY_REGO_QUERY = "rego_query";
  private String regoQuery;

  public static final String JSON_PROPERTY_SAMPLE_FILE = "sample_file";
  private String sampleFile;

  public SecurityIaCCustomRuleValidationRequestAttributes() {}

  @JsonCreator
  public SecurityIaCCustomRuleValidationRequestAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_PLATFORM)
          SecurityIaCCustomRulePlatform platform,
      @JsonProperty(required = true, value = JSON_PROPERTY_REGO_QUERY) String regoQuery) {
    this.platform = platform;
    this.unparsed |= !platform.isValid();
    this.regoQuery = regoQuery;
  }

  public SecurityIaCCustomRuleValidationRequestAttributes platform(
      SecurityIaCCustomRulePlatform platform) {
    this.platform = platform;
    this.unparsed |= !platform.isValid();
    return this;
  }

  /**
   * The IaC (Infrastructure as Code) platform of the files that the rule scans. - <code>ansible
   * </code>: Ansible playbooks. - <code>cicd</code>: GitHub Actions workflows. - <code>
   * cloudformation</code>: AWS CloudFormation templates. - <code>docker_compose</code>: Docker
   * Compose files. - <code>dockerfile</code>: Dockerfiles. - <code>kubernetes</code>: Kubernetes
   * manifests. - <code>terraform</code>: Terraform configuration files.
   *
   * <p>List operations filter on it with <code>filter[platform]=terraform</code>.
   *
   * @return platform
   */
  @JsonProperty(JSON_PROPERTY_PLATFORM)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityIaCCustomRulePlatform getPlatform() {
    return platform;
  }

  public void setPlatform(SecurityIaCCustomRulePlatform platform) {
    if (!platform.isValid()) {
      this.unparsed = true;
    }
    this.platform = platform;
  }

  public SecurityIaCCustomRuleValidationRequestAttributes regoQuery(String regoQuery) {
    this.regoQuery = regoQuery;
    return this;
  }

  /**
   * The Rego source of the rule, in plain text, at most 75,000 bytes in UTF-8.
   *
   * @return regoQuery
   */
  @JsonProperty(JSON_PROPERTY_REGO_QUERY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRegoQuery() {
    return regoQuery;
  }

  public void setRegoQuery(String regoQuery) {
    this.regoQuery = regoQuery;
  }

  public SecurityIaCCustomRuleValidationRequestAttributes sampleFile(String sampleFile) {
    this.sampleFile = sampleFile;
    return this;
  }

  /**
   * An IaC file to run the rule on, in plain text, at most 75,000 bytes in UTF-8. Omit it to only
   * compile the rule.
   *
   * @return sampleFile
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SAMPLE_FILE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSampleFile() {
    return sampleFile;
  }

  public void setSampleFile(String sampleFile) {
    this.sampleFile = sampleFile;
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
   * @return SecurityIaCCustomRuleValidationRequestAttributes
   */
  @JsonAnySetter
  public SecurityIaCCustomRuleValidationRequestAttributes putAdditionalProperty(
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

  /** Return true if this SecurityIaCCustomRuleValidationRequestAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityIaCCustomRuleValidationRequestAttributes
        securityIaCCustomRuleValidationRequestAttributes =
            (SecurityIaCCustomRuleValidationRequestAttributes) o;
    return Objects.equals(this.platform, securityIaCCustomRuleValidationRequestAttributes.platform)
        && Objects.equals(
            this.regoQuery, securityIaCCustomRuleValidationRequestAttributes.regoQuery)
        && Objects.equals(
            this.sampleFile, securityIaCCustomRuleValidationRequestAttributes.sampleFile)
        && Objects.equals(
            this.additionalProperties,
            securityIaCCustomRuleValidationRequestAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(platform, regoQuery, sampleFile, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityIaCCustomRuleValidationRequestAttributes {\n");
    sb.append("    platform: ").append(toIndentedString(platform)).append("\n");
    sb.append("    regoQuery: ").append(toIndentedString(regoQuery)).append("\n");
    sb.append("    sampleFile: ").append(toIndentedString(sampleFile)).append("\n");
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

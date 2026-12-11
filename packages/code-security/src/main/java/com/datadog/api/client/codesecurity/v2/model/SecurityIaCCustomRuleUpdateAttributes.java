/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.codesecurity.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** The attributes to change. Omitted attributes keep their current values. */
@JsonPropertyOrder({
  SecurityIaCCustomRuleUpdateAttributes.JSON_PROPERTY_CATEGORY,
  SecurityIaCCustomRuleUpdateAttributes.JSON_PROPERTY_CWE_ID,
  SecurityIaCCustomRuleUpdateAttributes.JSON_PROPERTY_DESCRIPTION,
  SecurityIaCCustomRuleUpdateAttributes.JSON_PROPERTY_IS_PUBLISHED,
  SecurityIaCCustomRuleUpdateAttributes.JSON_PROPERTY_NAME,
  SecurityIaCCustomRuleUpdateAttributes.JSON_PROPERTY_PLATFORM,
  SecurityIaCCustomRuleUpdateAttributes.JSON_PROPERTY_PROVIDER,
  SecurityIaCCustomRuleUpdateAttributes.JSON_PROPERTY_REGO_QUERY,
  SecurityIaCCustomRuleUpdateAttributes.JSON_PROPERTY_SAMPLE_FILE,
  SecurityIaCCustomRuleUpdateAttributes.JSON_PROPERTY_SEVERITY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityIaCCustomRuleUpdateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CATEGORY = "category";
  private SecurityIaCCustomRuleCategory category;

  public static final String JSON_PROPERTY_CWE_ID = "cwe_id";
  private String cweId;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_IS_PUBLISHED = "is_published";
  private Boolean isPublished;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_PLATFORM = "platform";
  private SecurityIaCCustomRulePlatform platform;

  public static final String JSON_PROPERTY_PROVIDER = "provider";
  private String provider;

  public static final String JSON_PROPERTY_REGO_QUERY = "rego_query";
  private String regoQuery;

  public static final String JSON_PROPERTY_SAMPLE_FILE = "sample_file";
  private String sampleFile;

  public static final String JSON_PROPERTY_SEVERITY = "severity";
  private SecurityIaCCustomRuleSeverity severity;

  public SecurityIaCCustomRuleUpdateAttributes category(SecurityIaCCustomRuleCategory category) {
    this.category = category;
    this.unparsed |= !category.isValid();
    return this;
  }

  /**
   * The category of the misconfiguration that the rule detects. - <code>access_control</code>:
   * Access to resources. - <code>availability</code>: Resilience and uptime of resources. - <code>
   * backup</code>: Backups, snapshots, and versioning. - <code>best_practices</code>: General
   * configuration practices. - <code>bill_of_materials</code>: Inventory of the components that the
   * configuration declares. - <code>build_process</code>: Build and image instructions. - <code>
   * encryption</code>: Encryption of data at rest and in transit. - <code>insecure_configurations
   * </code>: Settings that weaken security. - <code>insecure_defaults</code>: Default values that
   * weaken security. - <code>least_privilege</code>: Permissions broader than the resource needs. -
   * <code>networking_and_firewall</code>: Network exposure and firewall rules. - <code>
   * observability</code>: Logging, monitoring, and auditing. - <code>resource_management</code>:
   * Resource limits and quotas. - <code>secret_management</code>: Secrets and credentials in the
   * configuration. - <code>structure_and_semantics</code>: Syntax and structure of the
   * configuration. - <code>supply_chain</code>: Origin and integrity of dependencies and images.
   *
   * @return category
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CATEGORY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SecurityIaCCustomRuleCategory getCategory() {
    return category;
  }

  public void setCategory(SecurityIaCCustomRuleCategory category) {
    if (!category.isValid()) {
      this.unparsed = true;
    }
    this.category = category;
  }

  public SecurityIaCCustomRuleUpdateAttributes cweId(String cweId) {
    this.cweId = cweId;
    return this;
  }

  /**
   * The CWE (Common Weakness Enumeration) ID of the weakness that the rule detects, in the <code>
   * CWE-&lt;number&gt;</code> format. An empty string removes it.
   *
   * @return cweId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CWE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCweId() {
    return cweId;
  }

  public void setCweId(String cweId) {
    this.cweId = cweId;
  }

  public SecurityIaCCustomRuleUpdateAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * What the rule detects and why it matters, at most 10,000 bytes in UTF-8.
   *
   * @return description
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public SecurityIaCCustomRuleUpdateAttributes isPublished(Boolean isPublished) {
    this.isPublished = isPublished;
    return this;
  }

  /**
   * <code>true</code> to publish the rule, so that scans run it. <code>false</code> to unpublish
   * it, so that scans skip it.
   *
   * @return isPublished
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IS_PUBLISHED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getIsPublished() {
    return isPublished;
  }

  public void setIsPublished(Boolean isPublished) {
    this.isPublished = isPublished;
  }

  public SecurityIaCCustomRuleUpdateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The display name of the rule, between 1 and 60 bytes in UTF-8.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public SecurityIaCCustomRuleUpdateAttributes platform(SecurityIaCCustomRulePlatform platform) {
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
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PLATFORM)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SecurityIaCCustomRulePlatform getPlatform() {
    return platform;
  }

  public void setPlatform(SecurityIaCCustomRulePlatform platform) {
    if (!platform.isValid()) {
      this.unparsed = true;
    }
    this.platform = platform;
  }

  public SecurityIaCCustomRuleUpdateAttributes provider(String provider) {
    this.provider = provider;
    return this;
  }

  /**
   * The cloud or service provider that the rule targets, at most 64 bytes in UTF-8, for example
   * <code>aws</code>. An empty string removes it.
   *
   * @return provider
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PROVIDER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getProvider() {
    return provider;
  }

  public void setProvider(String provider) {
    this.provider = provider;
  }

  public SecurityIaCCustomRuleUpdateAttributes regoQuery(String regoQuery) {
    this.regoQuery = regoQuery;
    return this;
  }

  /**
   * The Rego source of the rule, in plain text, at most 75,000 bytes in UTF-8.
   *
   * @return regoQuery
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REGO_QUERY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRegoQuery() {
    return regoQuery;
  }

  public void setRegoQuery(String regoQuery) {
    this.regoQuery = regoQuery;
  }

  public SecurityIaCCustomRuleUpdateAttributes sampleFile(String sampleFile) {
    this.sampleFile = sampleFile;
    return this;
  }

  /**
   * An example IaC file, in plain text, at most 75,000 bytes in UTF-8. An empty string removes it.
   * It replaces all the test files of the rule.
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

  public SecurityIaCCustomRuleUpdateAttributes severity(SecurityIaCCustomRuleSeverity severity) {
    this.severity = severity;
    this.unparsed |= !severity.isValid();
    return this;
  }

  /**
   * The severity of the findings that the rule reports. - <code>critical</code>: The highest
   * severity. - <code>high</code>: The second highest severity. - <code>medium</code>: The middle
   * severity. - <code>low</code>: The second lowest severity. - <code>info</code>: The lowest
   * severity, for informational findings.
   *
   * @return severity
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SEVERITY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SecurityIaCCustomRuleSeverity getSeverity() {
    return severity;
  }

  public void setSeverity(SecurityIaCCustomRuleSeverity severity) {
    if (!severity.isValid()) {
      this.unparsed = true;
    }
    this.severity = severity;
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
   * @return SecurityIaCCustomRuleUpdateAttributes
   */
  @JsonAnySetter
  public SecurityIaCCustomRuleUpdateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityIaCCustomRuleUpdateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityIaCCustomRuleUpdateAttributes securityIaCCustomRuleUpdateAttributes =
        (SecurityIaCCustomRuleUpdateAttributes) o;
    return Objects.equals(this.category, securityIaCCustomRuleUpdateAttributes.category)
        && Objects.equals(this.cweId, securityIaCCustomRuleUpdateAttributes.cweId)
        && Objects.equals(this.description, securityIaCCustomRuleUpdateAttributes.description)
        && Objects.equals(this.isPublished, securityIaCCustomRuleUpdateAttributes.isPublished)
        && Objects.equals(this.name, securityIaCCustomRuleUpdateAttributes.name)
        && Objects.equals(this.platform, securityIaCCustomRuleUpdateAttributes.platform)
        && Objects.equals(this.provider, securityIaCCustomRuleUpdateAttributes.provider)
        && Objects.equals(this.regoQuery, securityIaCCustomRuleUpdateAttributes.regoQuery)
        && Objects.equals(this.sampleFile, securityIaCCustomRuleUpdateAttributes.sampleFile)
        && Objects.equals(this.severity, securityIaCCustomRuleUpdateAttributes.severity)
        && Objects.equals(
            this.additionalProperties, securityIaCCustomRuleUpdateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        category,
        cweId,
        description,
        isPublished,
        name,
        platform,
        provider,
        regoQuery,
        sampleFile,
        severity,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityIaCCustomRuleUpdateAttributes {\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    cweId: ").append(toIndentedString(cweId)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    isPublished: ").append(toIndentedString(isPublished)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    platform: ").append(toIndentedString(platform)).append("\n");
    sb.append("    provider: ").append(toIndentedString(provider)).append("\n");
    sb.append("    regoQuery: ").append(toIndentedString(regoQuery)).append("\n");
    sb.append("    sampleFile: ").append(toIndentedString(sampleFile)).append("\n");
    sb.append("    severity: ").append(toIndentedString(severity)).append("\n");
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

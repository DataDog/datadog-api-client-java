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

/** The attributes of one revision of an IaC custom rule. */
@JsonPropertyOrder({
  SecurityIaCCustomRuleRevisionAttributes.JSON_PROPERTY_CATEGORY,
  SecurityIaCCustomRuleRevisionAttributes.JSON_PROPERTY_CREATED_AT,
  SecurityIaCCustomRuleRevisionAttributes.JSON_PROPERTY_CREATED_BY_ID,
  SecurityIaCCustomRuleRevisionAttributes.JSON_PROPERTY_CWE_ID,
  SecurityIaCCustomRuleRevisionAttributes.JSON_PROPERTY_DESCRIPTION,
  SecurityIaCCustomRuleRevisionAttributes.JSON_PROPERTY_IS_PUBLISHED,
  SecurityIaCCustomRuleRevisionAttributes.JSON_PROPERTY_NAME,
  SecurityIaCCustomRuleRevisionAttributes.JSON_PROPERTY_PLATFORM,
  SecurityIaCCustomRuleRevisionAttributes.JSON_PROPERTY_PROVIDER,
  SecurityIaCCustomRuleRevisionAttributes.JSON_PROPERTY_REGO_QUERY,
  SecurityIaCCustomRuleRevisionAttributes.JSON_PROPERTY_RULE_ID,
  SecurityIaCCustomRuleRevisionAttributes.JSON_PROPERTY_SAMPLE_FILE,
  SecurityIaCCustomRuleRevisionAttributes.JSON_PROPERTY_SEVERITY,
  SecurityIaCCustomRuleRevisionAttributes.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityIaCCustomRuleRevisionAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CATEGORY = "category";
  private SecurityIaCCustomRuleCategory category;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private Long createdAt;

  public static final String JSON_PROPERTY_CREATED_BY_ID = "created_by_id";
  private String createdById;

  public static final String JSON_PROPERTY_CWE_ID = "cwe_id";
  private String cweId;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_IS_PUBLISHED = "is_published";
  private Boolean isPublished;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_PLATFORM = "platform";
  private SecurityIaCCustomRuleStoredPlatform platform;

  public static final String JSON_PROPERTY_PROVIDER = "provider";
  private String provider;

  public static final String JSON_PROPERTY_REGO_QUERY = "rego_query";
  private String regoQuery;

  public static final String JSON_PROPERTY_RULE_ID = "rule_id";
  private String ruleId;

  public static final String JSON_PROPERTY_SAMPLE_FILE = "sample_file";
  private String sampleFile;

  public static final String JSON_PROPERTY_SEVERITY = "severity";
  private SecurityIaCCustomRuleSeverity severity;

  public static final String JSON_PROPERTY_VERSION = "version";
  private Long version;

  public SecurityIaCCustomRuleRevisionAttributes() {}

  @JsonCreator
  public SecurityIaCCustomRuleRevisionAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CATEGORY)
          SecurityIaCCustomRuleCategory category,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) Long createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_BY_ID) String createdById,
      @JsonProperty(required = true, value = JSON_PROPERTY_CWE_ID) String cweId,
      @JsonProperty(required = true, value = JSON_PROPERTY_DESCRIPTION) String description,
      @JsonProperty(required = true, value = JSON_PROPERTY_IS_PUBLISHED) Boolean isPublished,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_PLATFORM)
          SecurityIaCCustomRuleStoredPlatform platform,
      @JsonProperty(required = true, value = JSON_PROPERTY_PROVIDER) String provider,
      @JsonProperty(required = true, value = JSON_PROPERTY_REGO_QUERY) String regoQuery,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE_ID) String ruleId,
      @JsonProperty(required = true, value = JSON_PROPERTY_SAMPLE_FILE) String sampleFile,
      @JsonProperty(required = true, value = JSON_PROPERTY_SEVERITY)
          SecurityIaCCustomRuleSeverity severity,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERSION) Long version) {
    this.category = category;
    this.unparsed |= !category.isValid();
    this.createdAt = createdAt;
    this.createdById = createdById;
    this.cweId = cweId;
    if (cweId != null) {}
    this.description = description;
    this.isPublished = isPublished;
    this.name = name;
    this.platform = platform;
    this.unparsed |= !platform.isValid();
    this.provider = provider;
    if (provider != null) {}
    this.regoQuery = regoQuery;
    this.ruleId = ruleId;
    this.sampleFile = sampleFile;
    if (sampleFile != null) {}
    this.severity = severity;
    this.unparsed |= !severity.isValid();
    this.version = version;
  }

  public SecurityIaCCustomRuleRevisionAttributes category(SecurityIaCCustomRuleCategory category) {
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
  @JsonProperty(JSON_PROPERTY_CATEGORY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityIaCCustomRuleCategory getCategory() {
    return category;
  }

  public void setCategory(SecurityIaCCustomRuleCategory category) {
    if (!category.isValid()) {
      this.unparsed = true;
    }
    this.category = category;
  }

  public SecurityIaCCustomRuleRevisionAttributes createdAt(Long createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * The creation time of the revision, in milliseconds since the Unix epoch, in UTC.
   *
   * @return createdAt
   */
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(Long createdAt) {
    this.createdAt = createdAt;
  }

  public SecurityIaCCustomRuleRevisionAttributes createdById(String createdById) {
    this.createdById = createdById;
    return this;
  }

  /**
   * The UUID (universally unique identifier) of the user who stored the revision.
   *
   * @return createdById
   */
  @JsonProperty(JSON_PROPERTY_CREATED_BY_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCreatedById() {
    return createdById;
  }

  public void setCreatedById(String createdById) {
    this.createdById = createdById;
  }

  public SecurityIaCCustomRuleRevisionAttributes cweId(String cweId) {
    this.cweId = cweId;
    if (cweId != null) {}
    return this;
  }

  /**
   * The CWE (Common Weakness Enumeration) ID of the weakness that the rule detects, in the <code>
   * CWE-&lt;number&gt;</code> format. <code>null</code> when the revision has no CWE ID.
   *
   * @return cweId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CWE_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCweId() {
    return cweId;
  }

  public void setCweId(String cweId) {
    this.cweId = cweId;
  }

  public SecurityIaCCustomRuleRevisionAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * What the rule detects and why it matters.
   *
   * @return description
   */
  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public SecurityIaCCustomRuleRevisionAttributes isPublished(Boolean isPublished) {
    this.isPublished = isPublished;
    return this;
  }

  /**
   * <code>true</code> when this revision published the rule, so that scans ran it. <code>false
   * </code> when this revision kept the rule as a draft.
   *
   * @return isPublished
   */
  @JsonProperty(JSON_PROPERTY_IS_PUBLISHED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsPublished() {
    return isPublished;
  }

  public void setIsPublished(Boolean isPublished) {
    this.isPublished = isPublished;
  }

  public SecurityIaCCustomRuleRevisionAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The display name of the rule.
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

  public SecurityIaCCustomRuleRevisionAttributes platform(
      SecurityIaCCustomRuleStoredPlatform platform) {
    this.platform = platform;
    this.unparsed |= !platform.isValid();
    return this;
  }

  /**
   * The IaC (Infrastructure as Code) platform of the files that the rule scans, as stored. Rules
   * created outside this API can have a platform that custom rules don't support. Scans don't run
   * these rules, and create, update, and validate requests don't accept that platform. - <code>
   * ansible</code>: Ansible playbooks. - <code>azure_resource_manager</code>: Azure Resource
   * Manager templates. Custom rules don't support it. - <code>buildah</code>: Buildah files. Custom
   * rules don't support it. - <code>cicd</code>: GitHub Actions workflows. - <code>cloudformation
   * </code>: AWS CloudFormation templates. - <code>common</code>: Rules that aren't specific to one
   * platform. Custom rules don't support it. - <code>crossplane</code>: Crossplane manifests.
   * Custom rules don't support it. - <code>docker_compose</code>: Docker Compose files. - <code>
   * dockerfile</code>: Dockerfiles. - <code>google_deployment_manager</code>: Google Cloud
   * Deployment Manager templates. Custom rules don't support it. - <code>grpc</code>: gRPC Protocol
   * Buffers definitions. Custom rules don't support it. - <code>knative</code>: Knative manifests.
   * Custom rules don't support it. - <code>kubernetes</code>: Kubernetes manifests. - <code>openapi
   * </code>: OpenAPI definitions. Custom rules don't support it. - <code>pulumi</code>: Pulumi
   * programs. Custom rules don't support it. - <code>serverless_fw</code>: Serverless Framework
   * files. Custom rules don't support it. - <code>terraform</code>: Terraform configuration files.
   *
   * @return platform
   */
  @JsonProperty(JSON_PROPERTY_PLATFORM)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityIaCCustomRuleStoredPlatform getPlatform() {
    return platform;
  }

  public void setPlatform(SecurityIaCCustomRuleStoredPlatform platform) {
    if (!platform.isValid()) {
      this.unparsed = true;
    }
    this.platform = platform;
  }

  public SecurityIaCCustomRuleRevisionAttributes provider(String provider) {
    this.provider = provider;
    if (provider != null) {}
    return this;
  }

  /**
   * The cloud or service provider that the rule targets, in lowercase. <code>null</code> when the
   * revision has no provider.
   *
   * @return provider
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PROVIDER)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getProvider() {
    return provider;
  }

  public void setProvider(String provider) {
    this.provider = provider;
  }

  public SecurityIaCCustomRuleRevisionAttributes regoQuery(String regoQuery) {
    this.regoQuery = regoQuery;
    return this;
  }

  /**
   * The Rego source of the rule, in plain text.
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

  public SecurityIaCCustomRuleRevisionAttributes ruleId(String ruleId) {
    this.ruleId = ruleId;
    return this;
  }

  /**
   * The ID of the rule that the revision belongs to.
   *
   * @return ruleId
   */
  @JsonProperty(JSON_PROPERTY_RULE_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRuleId() {
    return ruleId;
  }

  public void setRuleId(String ruleId) {
    this.ruleId = ruleId;
  }

  public SecurityIaCCustomRuleRevisionAttributes sampleFile(String sampleFile) {
    this.sampleFile = sampleFile;
    if (sampleFile != null) {}
    return this;
  }

  /**
   * An example IaC file, in plain text, that contains the misconfiguration that the rule detects.
   * <code>null</code> when the revision has no sample file.
   *
   * @return sampleFile
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SAMPLE_FILE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getSampleFile() {
    return sampleFile;
  }

  public void setSampleFile(String sampleFile) {
    this.sampleFile = sampleFile;
  }

  public SecurityIaCCustomRuleRevisionAttributes severity(SecurityIaCCustomRuleSeverity severity) {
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
  @JsonProperty(JSON_PROPERTY_SEVERITY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityIaCCustomRuleSeverity getSeverity() {
    return severity;
  }

  public void setSeverity(SecurityIaCCustomRuleSeverity severity) {
    if (!severity.isValid()) {
      this.unparsed = true;
    }
    this.severity = severity;
  }

  public SecurityIaCCustomRuleRevisionAttributes version(Long version) {
    this.version = version;
    return this;
  }

  /**
   * The number of the revision, starting at <code>1</code>.
   *
   * @return version
   */
  @JsonProperty(JSON_PROPERTY_VERSION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getVersion() {
    return version;
  }

  public void setVersion(Long version) {
    this.version = version;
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
   * @return SecurityIaCCustomRuleRevisionAttributes
   */
  @JsonAnySetter
  public SecurityIaCCustomRuleRevisionAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityIaCCustomRuleRevisionAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityIaCCustomRuleRevisionAttributes securityIaCCustomRuleRevisionAttributes =
        (SecurityIaCCustomRuleRevisionAttributes) o;
    return Objects.equals(this.category, securityIaCCustomRuleRevisionAttributes.category)
        && Objects.equals(this.createdAt, securityIaCCustomRuleRevisionAttributes.createdAt)
        && Objects.equals(this.createdById, securityIaCCustomRuleRevisionAttributes.createdById)
        && Objects.equals(this.cweId, securityIaCCustomRuleRevisionAttributes.cweId)
        && Objects.equals(this.description, securityIaCCustomRuleRevisionAttributes.description)
        && Objects.equals(this.isPublished, securityIaCCustomRuleRevisionAttributes.isPublished)
        && Objects.equals(this.name, securityIaCCustomRuleRevisionAttributes.name)
        && Objects.equals(this.platform, securityIaCCustomRuleRevisionAttributes.platform)
        && Objects.equals(this.provider, securityIaCCustomRuleRevisionAttributes.provider)
        && Objects.equals(this.regoQuery, securityIaCCustomRuleRevisionAttributes.regoQuery)
        && Objects.equals(this.ruleId, securityIaCCustomRuleRevisionAttributes.ruleId)
        && Objects.equals(this.sampleFile, securityIaCCustomRuleRevisionAttributes.sampleFile)
        && Objects.equals(this.severity, securityIaCCustomRuleRevisionAttributes.severity)
        && Objects.equals(this.version, securityIaCCustomRuleRevisionAttributes.version)
        && Objects.equals(
            this.additionalProperties,
            securityIaCCustomRuleRevisionAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        category,
        createdAt,
        createdById,
        cweId,
        description,
        isPublished,
        name,
        platform,
        provider,
        regoQuery,
        ruleId,
        sampleFile,
        severity,
        version,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityIaCCustomRuleRevisionAttributes {\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdById: ").append(toIndentedString(createdById)).append("\n");
    sb.append("    cweId: ").append(toIndentedString(cweId)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    isPublished: ").append(toIndentedString(isPublished)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    platform: ").append(toIndentedString(platform)).append("\n");
    sb.append("    provider: ").append(toIndentedString(provider)).append("\n");
    sb.append("    regoQuery: ").append(toIndentedString(regoQuery)).append("\n");
    sb.append("    ruleId: ").append(toIndentedString(ruleId)).append("\n");
    sb.append("    sampleFile: ").append(toIndentedString(sampleFile)).append("\n");
    sb.append("    severity: ").append(toIndentedString(severity)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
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

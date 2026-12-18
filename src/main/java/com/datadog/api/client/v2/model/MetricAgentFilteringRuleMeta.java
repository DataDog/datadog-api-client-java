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

/** Agent filtering rule metadata. */
@JsonPropertyOrder({
  MetricAgentFilteringRuleMeta.JSON_PROPERTY_AGENT_COVERAGE_PERCENT,
  MetricAgentFilteringRuleMeta.JSON_PROPERTY_AGENTS_WITH_LATEST_RULE_COUNT,
  MetricAgentFilteringRuleMeta.JSON_PROPERTY_DEPLOYMENT_FAILURE,
  MetricAgentFilteringRuleMeta.JSON_PROPERTY_DEPLOYMENT_STATUS,
  MetricAgentFilteringRuleMeta.JSON_PROPERTY_ENFORCEMENT,
  MetricAgentFilteringRuleMeta.JSON_PROPERTY_MODIFIED_AT,
  MetricAgentFilteringRuleMeta.JSON_PROPERTY_MODIFIED_BY_HANDLE,
  MetricAgentFilteringRuleMeta.JSON_PROPERTY_NAME,
  MetricAgentFilteringRuleMeta.JSON_PROPERTY_PAGE,
  MetricAgentFilteringRuleMeta.JSON_PROPERTY_TOTAL_AGENT_COUNT,
  MetricAgentFilteringRuleMeta.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MetricAgentFilteringRuleMeta {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AGENT_COVERAGE_PERCENT = "agent_coverage_percent";
  private Long agentCoveragePercent;

  public static final String JSON_PROPERTY_AGENTS_WITH_LATEST_RULE_COUNT =
      "agents_with_latest_rule_count";
  private Long agentsWithLatestRuleCount;

  public static final String JSON_PROPERTY_DEPLOYMENT_FAILURE = "deployment_failure";
  private MetricAgentFilteringDeploymentFailure deploymentFailure;

  public static final String JSON_PROPERTY_DEPLOYMENT_STATUS = "deployment_status";
  private String deploymentStatus;

  public static final String JSON_PROPERTY_ENFORCEMENT = "enforcement";
  private String enforcement;

  public static final String JSON_PROPERTY_MODIFIED_AT = "modified_at";
  private OffsetDateTime modifiedAt;

  public static final String JSON_PROPERTY_MODIFIED_BY_HANDLE = "modified_by_handle";
  private String modifiedByHandle;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_PAGE = "page";
  private MetricFilteringPagination page;

  public static final String JSON_PROPERTY_TOTAL_AGENT_COUNT = "total_agent_count";
  private Long totalAgentCount;

  public static final String JSON_PROPERTY_VERSION = "version";
  private Long version;

  public MetricAgentFilteringRuleMeta() {}

  @JsonCreator
  public MetricAgentFilteringRuleMeta(
      @JsonProperty(required = true, value = JSON_PROPERTY_AGENT_COVERAGE_PERCENT)
          Long agentCoveragePercent,
      @JsonProperty(required = true, value = JSON_PROPERTY_AGENTS_WITH_LATEST_RULE_COUNT)
          Long agentsWithLatestRuleCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_DEPLOYMENT_FAILURE)
          MetricAgentFilteringDeploymentFailure deploymentFailure,
      @JsonProperty(required = true, value = JSON_PROPERTY_DEPLOYMENT_STATUS)
          String deploymentStatus,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENFORCEMENT) String enforcement,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODIFIED_AT) OffsetDateTime modifiedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODIFIED_BY_HANDLE)
          String modifiedByHandle,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_PAGE) MetricFilteringPagination page,
      @JsonProperty(required = true, value = JSON_PROPERTY_TOTAL_AGENT_COUNT) Long totalAgentCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERSION) Long version) {
    this.agentCoveragePercent = agentCoveragePercent;
    this.agentsWithLatestRuleCount = agentsWithLatestRuleCount;
    this.deploymentFailure = deploymentFailure;
    this.unparsed |= deploymentFailure.unparsed;
    this.deploymentStatus = deploymentStatus;
    this.enforcement = enforcement;
    this.modifiedAt = modifiedAt;
    this.modifiedByHandle = modifiedByHandle;
    if (modifiedByHandle != null) {}
    this.name = name;
    this.page = page;
    this.unparsed |= page.unparsed;
    this.totalAgentCount = totalAgentCount;
    this.version = version;
  }

  public MetricAgentFilteringRuleMeta agentCoveragePercent(Long agentCoveragePercent) {
    this.agentCoveragePercent = agentCoveragePercent;
    return this;
  }

  /**
   * Percentage of Agents with the latest rule.
   *
   * @return agentCoveragePercent
   */
  @JsonProperty(JSON_PROPERTY_AGENT_COVERAGE_PERCENT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getAgentCoveragePercent() {
    return agentCoveragePercent;
  }

  public void setAgentCoveragePercent(Long agentCoveragePercent) {
    this.agentCoveragePercent = agentCoveragePercent;
  }

  public MetricAgentFilteringRuleMeta agentsWithLatestRuleCount(Long agentsWithLatestRuleCount) {
    this.agentsWithLatestRuleCount = agentsWithLatestRuleCount;
    return this;
  }

  /**
   * Number of Agents with the latest rule.
   *
   * @return agentsWithLatestRuleCount
   */
  @JsonProperty(JSON_PROPERTY_AGENTS_WITH_LATEST_RULE_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getAgentsWithLatestRuleCount() {
    return agentsWithLatestRuleCount;
  }

  public void setAgentsWithLatestRuleCount(Long agentsWithLatestRuleCount) {
    this.agentsWithLatestRuleCount = agentsWithLatestRuleCount;
  }

  public MetricAgentFilteringRuleMeta deploymentFailure(
      MetricAgentFilteringDeploymentFailure deploymentFailure) {
    this.deploymentFailure = deploymentFailure;
    this.unparsed |= deploymentFailure.unparsed;
    return this;
  }

  /**
   * Agent deployment failure information.
   *
   * @return deploymentFailure
   */
  @JsonProperty(JSON_PROPERTY_DEPLOYMENT_FAILURE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public MetricAgentFilteringDeploymentFailure getDeploymentFailure() {
    return deploymentFailure;
  }

  public void setDeploymentFailure(MetricAgentFilteringDeploymentFailure deploymentFailure) {
    this.deploymentFailure = deploymentFailure;
    if (deploymentFailure != null) {
      this.unparsed |= deploymentFailure.unparsed;
    }
  }

  public MetricAgentFilteringRuleMeta deploymentStatus(String deploymentStatus) {
    this.deploymentStatus = deploymentStatus;
    return this;
  }

  /**
   * Deployment status of the Agent rule.
   *
   * @return deploymentStatus
   */
  @JsonProperty(JSON_PROPERTY_DEPLOYMENT_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDeploymentStatus() {
    return deploymentStatus;
  }

  public void setDeploymentStatus(String deploymentStatus) {
    this.deploymentStatus = deploymentStatus;
  }

  public MetricAgentFilteringRuleMeta enforcement(String enforcement) {
    this.enforcement = enforcement;
    return this;
  }

  /**
   * Where the rule is enforced: <code>agent</code> or <code>server</code>.
   *
   * @return enforcement
   */
  @JsonProperty(JSON_PROPERTY_ENFORCEMENT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getEnforcement() {
    return enforcement;
  }

  public void setEnforcement(String enforcement) {
    this.enforcement = enforcement;
  }

  public MetricAgentFilteringRuleMeta modifiedAt(OffsetDateTime modifiedAt) {
    this.modifiedAt = modifiedAt;
    return this;
  }

  /**
   * Time the rule was last modified.
   *
   * @return modifiedAt
   */
  @JsonProperty(JSON_PROPERTY_MODIFIED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getModifiedAt() {
    return modifiedAt;
  }

  public void setModifiedAt(OffsetDateTime modifiedAt) {
    this.modifiedAt = modifiedAt;
  }

  public MetricAgentFilteringRuleMeta modifiedByHandle(String modifiedByHandle) {
    this.modifiedByHandle = modifiedByHandle;
    if (modifiedByHandle != null) {}
    return this;
  }

  /**
   * Handle of the user who last modified the rule.
   *
   * @return modifiedByHandle
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MODIFIED_BY_HANDLE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getModifiedByHandle() {
    return modifiedByHandle;
  }

  public void setModifiedByHandle(String modifiedByHandle) {
    this.modifiedByHandle = modifiedByHandle;
  }

  public MetricAgentFilteringRuleMeta name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the filtering rule.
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

  public MetricAgentFilteringRuleMeta page(MetricFilteringPagination page) {
    this.page = page;
    this.unparsed |= page.unparsed;
    return this;
  }

  /**
   * Pagination information.
   *
   * @return page
   */
  @JsonProperty(JSON_PROPERTY_PAGE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public MetricFilteringPagination getPage() {
    return page;
  }

  public void setPage(MetricFilteringPagination page) {
    this.page = page;
    if (page != null) {
      this.unparsed |= page.unparsed;
    }
  }

  public MetricAgentFilteringRuleMeta totalAgentCount(Long totalAgentCount) {
    this.totalAgentCount = totalAgentCount;
    return this;
  }

  /**
   * Total number of Agents.
   *
   * @return totalAgentCount
   */
  @JsonProperty(JSON_PROPERTY_TOTAL_AGENT_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getTotalAgentCount() {
    return totalAgentCount;
  }

  public void setTotalAgentCount(Long totalAgentCount) {
    this.totalAgentCount = totalAgentCount;
  }

  public MetricAgentFilteringRuleMeta version(Long version) {
    this.version = version;
    return this;
  }

  /**
   * Version of the filtering rule.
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
   * @return MetricAgentFilteringRuleMeta
   */
  @JsonAnySetter
  public MetricAgentFilteringRuleMeta putAdditionalProperty(String key, Object value) {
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

  /** Return true if this MetricAgentFilteringRuleMeta object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MetricAgentFilteringRuleMeta metricAgentFilteringRuleMeta = (MetricAgentFilteringRuleMeta) o;
    return Objects.equals(
            this.agentCoveragePercent, metricAgentFilteringRuleMeta.agentCoveragePercent)
        && Objects.equals(
            this.agentsWithLatestRuleCount, metricAgentFilteringRuleMeta.agentsWithLatestRuleCount)
        && Objects.equals(this.deploymentFailure, metricAgentFilteringRuleMeta.deploymentFailure)
        && Objects.equals(this.deploymentStatus, metricAgentFilteringRuleMeta.deploymentStatus)
        && Objects.equals(this.enforcement, metricAgentFilteringRuleMeta.enforcement)
        && Objects.equals(this.modifiedAt, metricAgentFilteringRuleMeta.modifiedAt)
        && Objects.equals(this.modifiedByHandle, metricAgentFilteringRuleMeta.modifiedByHandle)
        && Objects.equals(this.name, metricAgentFilteringRuleMeta.name)
        && Objects.equals(this.page, metricAgentFilteringRuleMeta.page)
        && Objects.equals(this.totalAgentCount, metricAgentFilteringRuleMeta.totalAgentCount)
        && Objects.equals(this.version, metricAgentFilteringRuleMeta.version)
        && Objects.equals(
            this.additionalProperties, metricAgentFilteringRuleMeta.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        agentCoveragePercent,
        agentsWithLatestRuleCount,
        deploymentFailure,
        deploymentStatus,
        enforcement,
        modifiedAt,
        modifiedByHandle,
        name,
        page,
        totalAgentCount,
        version,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MetricAgentFilteringRuleMeta {\n");
    sb.append("    agentCoveragePercent: ")
        .append(toIndentedString(agentCoveragePercent))
        .append("\n");
    sb.append("    agentsWithLatestRuleCount: ")
        .append(toIndentedString(agentsWithLatestRuleCount))
        .append("\n");
    sb.append("    deploymentFailure: ").append(toIndentedString(deploymentFailure)).append("\n");
    sb.append("    deploymentStatus: ").append(toIndentedString(deploymentStatus)).append("\n");
    sb.append("    enforcement: ").append(toIndentedString(enforcement)).append("\n");
    sb.append("    modifiedAt: ").append(toIndentedString(modifiedAt)).append("\n");
    sb.append("    modifiedByHandle: ").append(toIndentedString(modifiedByHandle)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    page: ").append(toIndentedString(page)).append("\n");
    sb.append("    totalAgentCount: ").append(toIndentedString(totalAgentCount)).append("\n");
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

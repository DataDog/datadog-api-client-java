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

/** Tag aggregation rule metadata. */
@JsonPropertyOrder({
  MetricTagAggregationRuleMeta.JSON_PROPERTY_AGENT_COVERAGE_PERCENT,
  MetricTagAggregationRuleMeta.JSON_PROPERTY_AGENTS_WITH_LATEST_RULE_COUNT,
  MetricTagAggregationRuleMeta.JSON_PROPERTY_DEPLOYMENT_FAILURE,
  MetricTagAggregationRuleMeta.JSON_PROPERTY_DEPLOYMENT_STATUS,
  MetricTagAggregationRuleMeta.JSON_PROPERTY_PAGE,
  MetricTagAggregationRuleMeta.JSON_PROPERTY_RULE_NAME,
  MetricTagAggregationRuleMeta.JSON_PROPERTY_TOTAL_AGENT_COUNT,
  MetricTagAggregationRuleMeta.JSON_PROPERTY_UPDATED_BY,
  MetricTagAggregationRuleMeta.JSON_PROPERTY_UPDATED_TIMESTAMP
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MetricTagAggregationRuleMeta {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AGENT_COVERAGE_PERCENT = "agent_coverage_percent";
  private Long agentCoveragePercent;

  public static final String JSON_PROPERTY_AGENTS_WITH_LATEST_RULE_COUNT =
      "agents_with_latest_rule_count";
  private Long agentsWithLatestRuleCount;

  public static final String JSON_PROPERTY_DEPLOYMENT_FAILURE = "deployment_failure";
  private MetricTagAggregationRuleDeploymentFailure deploymentFailure;

  public static final String JSON_PROPERTY_DEPLOYMENT_STATUS = "deployment_status";
  private MetricTagAggregationRuleDeploymentStatus deploymentStatus;

  public static final String JSON_PROPERTY_PAGE = "page";
  private MetricTagAggregationRulePagination page;

  public static final String JSON_PROPERTY_RULE_NAME = "rule_name";
  private String ruleName;

  public static final String JSON_PROPERTY_TOTAL_AGENT_COUNT = "total_agent_count";
  private Long totalAgentCount;

  public static final String JSON_PROPERTY_UPDATED_BY = "updated_by";
  private String updatedBy;

  public static final String JSON_PROPERTY_UPDATED_TIMESTAMP = "updated_timestamp";
  private Long updatedTimestamp;

  public MetricTagAggregationRuleMeta() {}

  @JsonCreator
  public MetricTagAggregationRuleMeta(
      @JsonProperty(required = true, value = JSON_PROPERTY_AGENT_COVERAGE_PERCENT)
          Long agentCoveragePercent,
      @JsonProperty(required = true, value = JSON_PROPERTY_AGENTS_WITH_LATEST_RULE_COUNT)
          Long agentsWithLatestRuleCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_DEPLOYMENT_FAILURE)
          MetricTagAggregationRuleDeploymentFailure deploymentFailure,
      @JsonProperty(required = true, value = JSON_PROPERTY_DEPLOYMENT_STATUS)
          MetricTagAggregationRuleDeploymentStatus deploymentStatus,
      @JsonProperty(required = true, value = JSON_PROPERTY_PAGE)
          MetricTagAggregationRulePagination page,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE_NAME) String ruleName,
      @JsonProperty(required = true, value = JSON_PROPERTY_TOTAL_AGENT_COUNT) Long totalAgentCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_UPDATED_BY) String updatedBy,
      @JsonProperty(required = true, value = JSON_PROPERTY_UPDATED_TIMESTAMP)
          Long updatedTimestamp) {
    this.agentCoveragePercent = agentCoveragePercent;
    this.agentsWithLatestRuleCount = agentsWithLatestRuleCount;
    this.deploymentFailure = deploymentFailure;
    this.unparsed |= deploymentFailure.unparsed;
    this.deploymentStatus = deploymentStatus;
    this.unparsed |= !deploymentStatus.isValid();
    this.page = page;
    this.unparsed |= page.unparsed;
    this.ruleName = ruleName;
    this.totalAgentCount = totalAgentCount;
    this.updatedBy = updatedBy;
    this.updatedTimestamp = updatedTimestamp;
  }

  public MetricTagAggregationRuleMeta agentCoveragePercent(Long agentCoveragePercent) {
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

  public MetricTagAggregationRuleMeta agentsWithLatestRuleCount(Long agentsWithLatestRuleCount) {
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

  public MetricTagAggregationRuleMeta deploymentFailure(
      MetricTagAggregationRuleDeploymentFailure deploymentFailure) {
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
  public MetricTagAggregationRuleDeploymentFailure getDeploymentFailure() {
    return deploymentFailure;
  }

  public void setDeploymentFailure(MetricTagAggregationRuleDeploymentFailure deploymentFailure) {
    this.deploymentFailure = deploymentFailure;
    if (deploymentFailure != null) {
      this.unparsed |= deploymentFailure.unparsed;
    }
  }

  public MetricTagAggregationRuleMeta deploymentStatus(
      MetricTagAggregationRuleDeploymentStatus deploymentStatus) {
    this.deploymentStatus = deploymentStatus;
    this.unparsed |= !deploymentStatus.isValid();
    return this;
  }

  /**
   * Deployment status of the rule to the Agents. - <code>deployed</code>: every Agent applied the
   * latest version of the rule. - <code>in_progress</code>: the rule changed less than 5 minutes
   * ago and some Agents haven't applied it yet. - <code>partially_deployed</code>: some Agents
   * still hadn't applied the rule 5 minutes after it changed. - <code>unknown</code>: the
   * deployment status couldn't be retrieved.
   *
   * @return deploymentStatus
   */
  @JsonProperty(JSON_PROPERTY_DEPLOYMENT_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public MetricTagAggregationRuleDeploymentStatus getDeploymentStatus() {
    return deploymentStatus;
  }

  public void setDeploymentStatus(MetricTagAggregationRuleDeploymentStatus deploymentStatus) {
    if (!deploymentStatus.isValid()) {
      this.unparsed = true;
    }
    this.deploymentStatus = deploymentStatus;
  }

  public MetricTagAggregationRuleMeta page(MetricTagAggregationRulePagination page) {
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
  public MetricTagAggregationRulePagination getPage() {
    return page;
  }

  public void setPage(MetricTagAggregationRulePagination page) {
    this.page = page;
    if (page != null) {
      this.unparsed |= page.unparsed;
    }
  }

  public MetricTagAggregationRuleMeta ruleName(String ruleName) {
    this.ruleName = ruleName;
    return this;
  }

  /**
   * Name of the tag aggregation rule.
   *
   * @return ruleName
   */
  @JsonProperty(JSON_PROPERTY_RULE_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRuleName() {
    return ruleName;
  }

  public void setRuleName(String ruleName) {
    this.ruleName = ruleName;
  }

  public MetricTagAggregationRuleMeta totalAgentCount(Long totalAgentCount) {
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

  public MetricTagAggregationRuleMeta updatedBy(String updatedBy) {
    this.updatedBy = updatedBy;
    return this;
  }

  /**
   * Handle of the user who last updated the rule.
   *
   * @return updatedBy
   */
  @JsonProperty(JSON_PROPERTY_UPDATED_BY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getUpdatedBy() {
    return updatedBy;
  }

  public void setUpdatedBy(String updatedBy) {
    this.updatedBy = updatedBy;
  }

  public MetricTagAggregationRuleMeta updatedTimestamp(Long updatedTimestamp) {
    this.updatedTimestamp = updatedTimestamp;
    return this;
  }

  /**
   * When the rule was last updated in Unix seconds.
   *
   * @return updatedTimestamp
   */
  @JsonProperty(JSON_PROPERTY_UPDATED_TIMESTAMP)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getUpdatedTimestamp() {
    return updatedTimestamp;
  }

  public void setUpdatedTimestamp(Long updatedTimestamp) {
    this.updatedTimestamp = updatedTimestamp;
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
   * @return MetricTagAggregationRuleMeta
   */
  @JsonAnySetter
  public MetricTagAggregationRuleMeta putAdditionalProperty(String key, Object value) {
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

  /** Return true if this MetricTagAggregationRuleMeta object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MetricTagAggregationRuleMeta metricTagAggregationRuleMeta = (MetricTagAggregationRuleMeta) o;
    return Objects.equals(
            this.agentCoveragePercent, metricTagAggregationRuleMeta.agentCoveragePercent)
        && Objects.equals(
            this.agentsWithLatestRuleCount, metricTagAggregationRuleMeta.agentsWithLatestRuleCount)
        && Objects.equals(this.deploymentFailure, metricTagAggregationRuleMeta.deploymentFailure)
        && Objects.equals(this.deploymentStatus, metricTagAggregationRuleMeta.deploymentStatus)
        && Objects.equals(this.page, metricTagAggregationRuleMeta.page)
        && Objects.equals(this.ruleName, metricTagAggregationRuleMeta.ruleName)
        && Objects.equals(this.totalAgentCount, metricTagAggregationRuleMeta.totalAgentCount)
        && Objects.equals(this.updatedBy, metricTagAggregationRuleMeta.updatedBy)
        && Objects.equals(this.updatedTimestamp, metricTagAggregationRuleMeta.updatedTimestamp)
        && Objects.equals(
            this.additionalProperties, metricTagAggregationRuleMeta.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        agentCoveragePercent,
        agentsWithLatestRuleCount,
        deploymentFailure,
        deploymentStatus,
        page,
        ruleName,
        totalAgentCount,
        updatedBy,
        updatedTimestamp,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MetricTagAggregationRuleMeta {\n");
    sb.append("    agentCoveragePercent: ")
        .append(toIndentedString(agentCoveragePercent))
        .append("\n");
    sb.append("    agentsWithLatestRuleCount: ")
        .append(toIndentedString(agentsWithLatestRuleCount))
        .append("\n");
    sb.append("    deploymentFailure: ").append(toIndentedString(deploymentFailure)).append("\n");
    sb.append("    deploymentStatus: ").append(toIndentedString(deploymentStatus)).append("\n");
    sb.append("    page: ").append(toIndentedString(page)).append("\n");
    sb.append("    ruleName: ").append(toIndentedString(ruleName)).append("\n");
    sb.append("    totalAgentCount: ").append(toIndentedString(totalAgentCount)).append("\n");
    sb.append("    updatedBy: ").append(toIndentedString(updatedBy)).append("\n");
    sb.append("    updatedTimestamp: ").append(toIndentedString(updatedTimestamp)).append("\n");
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

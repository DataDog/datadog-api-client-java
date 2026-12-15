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

/** Attributes of a tag aggregation rule summary. */
@JsonPropertyOrder({
  MetricTagAggregationRuleSummaryAttributes.JSON_PROPERTY_COUNT,
  MetricTagAggregationRuleSummaryAttributes.JSON_PROPERTY_DEPLOYMENT_STATUS,
  MetricTagAggregationRuleSummaryAttributes.JSON_PROPERTY_RULE_NAME,
  MetricTagAggregationRuleSummaryAttributes.JSON_PROPERTY_UPDATED_BY,
  MetricTagAggregationRuleSummaryAttributes.JSON_PROPERTY_UPDATED_TIMESTAMP,
  MetricTagAggregationRuleSummaryAttributes.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MetricTagAggregationRuleSummaryAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COUNT = "count";
  private Long count;

  public static final String JSON_PROPERTY_DEPLOYMENT_STATUS = "deployment_status";
  private MetricTagAggregationRuleDeploymentStatus deploymentStatus;

  public static final String JSON_PROPERTY_RULE_NAME = "rule_name";
  private String ruleName;

  public static final String JSON_PROPERTY_UPDATED_BY = "updated_by";
  private String updatedBy;

  public static final String JSON_PROPERTY_UPDATED_TIMESTAMP = "updated_timestamp";
  private Long updatedTimestamp;

  public static final String JSON_PROPERTY_VERSION = "version";
  private Long version;

  public MetricTagAggregationRuleSummaryAttributes() {}

  @JsonCreator
  public MetricTagAggregationRuleSummaryAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_COUNT) Long count,
      @JsonProperty(required = true, value = JSON_PROPERTY_DEPLOYMENT_STATUS)
          MetricTagAggregationRuleDeploymentStatus deploymentStatus,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE_NAME) String ruleName,
      @JsonProperty(required = true, value = JSON_PROPERTY_UPDATED_BY) String updatedBy,
      @JsonProperty(required = true, value = JSON_PROPERTY_UPDATED_TIMESTAMP) Long updatedTimestamp,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERSION) Long version) {
    this.count = count;
    this.deploymentStatus = deploymentStatus;
    this.unparsed |= !deploymentStatus.isValid();
    this.ruleName = ruleName;
    this.updatedBy = updatedBy;
    this.updatedTimestamp = updatedTimestamp;
    this.version = version;
  }

  public MetricTagAggregationRuleSummaryAttributes count(Long count) {
    this.count = count;
    return this;
  }

  /**
   * Number of metrics in the rule. Zero when an update removed every metric.
   *
   * @return count
   */
  @JsonProperty(JSON_PROPERTY_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getCount() {
    return count;
  }

  public void setCount(Long count) {
    this.count = count;
  }

  public MetricTagAggregationRuleSummaryAttributes deploymentStatus(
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

  public MetricTagAggregationRuleSummaryAttributes ruleName(String ruleName) {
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

  public MetricTagAggregationRuleSummaryAttributes updatedBy(String updatedBy) {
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

  public MetricTagAggregationRuleSummaryAttributes updatedTimestamp(Long updatedTimestamp) {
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

  public MetricTagAggregationRuleSummaryAttributes version(Long version) {
    this.version = version;
    return this;
  }

  /**
   * Version of the tag aggregation rule.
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
   * @return MetricTagAggregationRuleSummaryAttributes
   */
  @JsonAnySetter
  public MetricTagAggregationRuleSummaryAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this MetricTagAggregationRuleSummaryAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MetricTagAggregationRuleSummaryAttributes metricTagAggregationRuleSummaryAttributes =
        (MetricTagAggregationRuleSummaryAttributes) o;
    return Objects.equals(this.count, metricTagAggregationRuleSummaryAttributes.count)
        && Objects.equals(
            this.deploymentStatus, metricTagAggregationRuleSummaryAttributes.deploymentStatus)
        && Objects.equals(this.ruleName, metricTagAggregationRuleSummaryAttributes.ruleName)
        && Objects.equals(this.updatedBy, metricTagAggregationRuleSummaryAttributes.updatedBy)
        && Objects.equals(
            this.updatedTimestamp, metricTagAggregationRuleSummaryAttributes.updatedTimestamp)
        && Objects.equals(this.version, metricTagAggregationRuleSummaryAttributes.version)
        && Objects.equals(
            this.additionalProperties,
            metricTagAggregationRuleSummaryAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        count,
        deploymentStatus,
        ruleName,
        updatedBy,
        updatedTimestamp,
        version,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MetricTagAggregationRuleSummaryAttributes {\n");
    sb.append("    count: ").append(toIndentedString(count)).append("\n");
    sb.append("    deploymentStatus: ").append(toIndentedString(deploymentStatus)).append("\n");
    sb.append("    ruleName: ").append(toIndentedString(ruleName)).append("\n");
    sb.append("    updatedBy: ").append(toIndentedString(updatedBy)).append("\n");
    sb.append("    updatedTimestamp: ").append(toIndentedString(updatedTimestamp)).append("\n");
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

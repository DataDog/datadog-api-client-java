/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securitydetection.v2.model;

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

/**
 * The log counts for one query. A successful count has <code>from</code>, <code>to</code>, <code>
 * total_count</code>, and <code>siem_count</code>. A failed count has <code>error</code> instead.
 */
@JsonPropertyOrder({
  SecurityMonitoringBatchMigrationResourceLogCoverageQuery.JSON_PROPERTY_ERROR,
  SecurityMonitoringBatchMigrationResourceLogCoverageQuery.JSON_PROPERTY_FROM,
  SecurityMonitoringBatchMigrationResourceLogCoverageQuery.JSON_PROPERTY_QUERY,
  SecurityMonitoringBatchMigrationResourceLogCoverageQuery.JSON_PROPERTY_RULE_QUERY_INDEX,
  SecurityMonitoringBatchMigrationResourceLogCoverageQuery.JSON_PROPERTY_RULE_QUERY_NAME,
  SecurityMonitoringBatchMigrationResourceLogCoverageQuery.JSON_PROPERTY_SCOPE,
  SecurityMonitoringBatchMigrationResourceLogCoverageQuery.JSON_PROPERTY_SIEM_COUNT,
  SecurityMonitoringBatchMigrationResourceLogCoverageQuery.JSON_PROPERTY_TO,
  SecurityMonitoringBatchMigrationResourceLogCoverageQuery.JSON_PROPERTY_TOTAL_COUNT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityMonitoringBatchMigrationResourceLogCoverageQuery {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ERROR = "error";
  private SecurityMonitoringBatchMigrationResourceLogCoverageError error;

  public static final String JSON_PROPERTY_FROM = "from";
  private OffsetDateTime from;

  public static final String JSON_PROPERTY_QUERY = "query";
  private String query;

  public static final String JSON_PROPERTY_RULE_QUERY_INDEX = "rule_query_index";
  private Long ruleQueryIndex;

  public static final String JSON_PROPERTY_RULE_QUERY_NAME = "rule_query_name";
  private String ruleQueryName;

  public static final String JSON_PROPERTY_SCOPE = "scope";
  private SecurityMonitoringBatchMigrationResourceLogCoverageScope scope;

  public static final String JSON_PROPERTY_SIEM_COUNT = "siem_count";
  private Long siemCount;

  public static final String JSON_PROPERTY_TO = "to";
  private OffsetDateTime to;

  public static final String JSON_PROPERTY_TOTAL_COUNT = "total_count";
  private Long totalCount;

  public SecurityMonitoringBatchMigrationResourceLogCoverageQuery() {}

  @JsonCreator
  public SecurityMonitoringBatchMigrationResourceLogCoverageQuery(
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY) String query,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE_QUERY_INDEX) Long ruleQueryIndex,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE_QUERY_NAME) String ruleQueryName,
      @JsonProperty(required = true, value = JSON_PROPERTY_SCOPE)
          SecurityMonitoringBatchMigrationResourceLogCoverageScope scope) {
    this.query = query;
    this.ruleQueryIndex = ruleQueryIndex;
    this.ruleQueryName = ruleQueryName;
    this.scope = scope;
    this.unparsed |= !scope.isValid();
  }

  public SecurityMonitoringBatchMigrationResourceLogCoverageQuery error(
      SecurityMonitoringBatchMigrationResourceLogCoverageError error) {
    this.error = error;
    this.unparsed |= !error.isValid();
    return this;
  }

  /**
   * Why the count is missing. <code>query_failed</code> means the count query failed.
   *
   * @return error
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ERROR)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SecurityMonitoringBatchMigrationResourceLogCoverageError getError() {
    return error;
  }

  public void setError(SecurityMonitoringBatchMigrationResourceLogCoverageError error) {
    if (!error.isValid()) {
      this.unparsed = true;
    }
    this.error = error;
  }

  public SecurityMonitoringBatchMigrationResourceLogCoverageQuery from(OffsetDateTime from) {
    this.from = from;
    return this;
  }

  /**
   * The start of the counted time window, in RFC 3339 format.
   *
   * @return from
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FROM)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getFrom() {
    return from;
  }

  public void setFrom(OffsetDateTime from) {
    this.from = from;
  }

  public SecurityMonitoringBatchMigrationResourceLogCoverageQuery query(String query) {
    this.query = query;
    return this;
  }

  /**
   * The log search query that was counted.
   *
   * @return query
   */
  @JsonProperty(JSON_PROPERTY_QUERY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getQuery() {
    return query;
  }

  public void setQuery(String query) {
    this.query = query;
  }

  public SecurityMonitoringBatchMigrationResourceLogCoverageQuery ruleQueryIndex(
      Long ruleQueryIndex) {
    this.ruleQueryIndex = ruleQueryIndex;
    return this;
  }

  /**
   * The index of the query in the rule's <code>queries</code>.
   *
   * @return ruleQueryIndex
   */
  @JsonProperty(JSON_PROPERTY_RULE_QUERY_INDEX)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getRuleQueryIndex() {
    return ruleQueryIndex;
  }

  public void setRuleQueryIndex(Long ruleQueryIndex) {
    this.ruleQueryIndex = ruleQueryIndex;
  }

  public SecurityMonitoringBatchMigrationResourceLogCoverageQuery ruleQueryName(
      String ruleQueryName) {
    this.ruleQueryName = ruleQueryName;
    return this;
  }

  /**
   * The name of the query in the rule, or an empty string if it has none.
   *
   * @return ruleQueryName
   */
  @JsonProperty(JSON_PROPERTY_RULE_QUERY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRuleQueryName() {
    return ruleQueryName;
  }

  public void setRuleQueryName(String ruleQueryName) {
    this.ruleQueryName = ruleQueryName;
  }

  public SecurityMonitoringBatchMigrationResourceLogCoverageQuery scope(
      SecurityMonitoringBatchMigrationResourceLogCoverageScope scope) {
    this.scope = scope;
    this.unparsed |= !scope.isValid();
    return this;
  }

  /**
   * What was counted: <code>rule_query</code> for the rule's own query, or <code>log_source</code>
   * for one source it names, counted because the rule query matched nothing.
   *
   * @return scope
   */
  @JsonProperty(JSON_PROPERTY_SCOPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityMonitoringBatchMigrationResourceLogCoverageScope getScope() {
    return scope;
  }

  public void setScope(SecurityMonitoringBatchMigrationResourceLogCoverageScope scope) {
    if (!scope.isValid()) {
      this.unparsed = true;
    }
    this.scope = scope;
  }

  public SecurityMonitoringBatchMigrationResourceLogCoverageQuery siemCount(Long siemCount) {
    this.siemCount = siemCount;
    return this;
  }

  /**
   * The number of those logs that Cloud SIEM analyzed.
   *
   * @return siemCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SIEM_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getSiemCount() {
    return siemCount;
  }

  public void setSiemCount(Long siemCount) {
    this.siemCount = siemCount;
  }

  public SecurityMonitoringBatchMigrationResourceLogCoverageQuery to(OffsetDateTime to) {
    this.to = to;
    return this;
  }

  /**
   * The end of the counted time window, in RFC 3339 format.
   *
   * @return to
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TO)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getTo() {
    return to;
  }

  public void setTo(OffsetDateTime to) {
    this.to = to;
  }

  public SecurityMonitoringBatchMigrationResourceLogCoverageQuery totalCount(Long totalCount) {
    this.totalCount = totalCount;
    return this;
  }

  /**
   * The number of logs the query matched in the window, across all indexes and Flex storage.
   *
   * @return totalCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TOTAL_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getTotalCount() {
    return totalCount;
  }

  public void setTotalCount(Long totalCount) {
    this.totalCount = totalCount;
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
   * @return SecurityMonitoringBatchMigrationResourceLogCoverageQuery
   */
  @JsonAnySetter
  public SecurityMonitoringBatchMigrationResourceLogCoverageQuery putAdditionalProperty(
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

  /**
   * Return true if this SecurityMonitoringBatchMigrationResourceLogCoverageQuery object is equal to
   * o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityMonitoringBatchMigrationResourceLogCoverageQuery
        securityMonitoringBatchMigrationResourceLogCoverageQuery =
            (SecurityMonitoringBatchMigrationResourceLogCoverageQuery) o;
    return Objects.equals(
            this.error, securityMonitoringBatchMigrationResourceLogCoverageQuery.error)
        && Objects.equals(this.from, securityMonitoringBatchMigrationResourceLogCoverageQuery.from)
        && Objects.equals(
            this.query, securityMonitoringBatchMigrationResourceLogCoverageQuery.query)
        && Objects.equals(
            this.ruleQueryIndex,
            securityMonitoringBatchMigrationResourceLogCoverageQuery.ruleQueryIndex)
        && Objects.equals(
            this.ruleQueryName,
            securityMonitoringBatchMigrationResourceLogCoverageQuery.ruleQueryName)
        && Objects.equals(
            this.scope, securityMonitoringBatchMigrationResourceLogCoverageQuery.scope)
        && Objects.equals(
            this.siemCount, securityMonitoringBatchMigrationResourceLogCoverageQuery.siemCount)
        && Objects.equals(this.to, securityMonitoringBatchMigrationResourceLogCoverageQuery.to)
        && Objects.equals(
            this.totalCount, securityMonitoringBatchMigrationResourceLogCoverageQuery.totalCount)
        && Objects.equals(
            this.additionalProperties,
            securityMonitoringBatchMigrationResourceLogCoverageQuery.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        error,
        from,
        query,
        ruleQueryIndex,
        ruleQueryName,
        scope,
        siemCount,
        to,
        totalCount,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityMonitoringBatchMigrationResourceLogCoverageQuery {\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
    sb.append("    from: ").append(toIndentedString(from)).append("\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
    sb.append("    ruleQueryIndex: ").append(toIndentedString(ruleQueryIndex)).append("\n");
    sb.append("    ruleQueryName: ").append(toIndentedString(ruleQueryName)).append("\n");
    sb.append("    scope: ").append(toIndentedString(scope)).append("\n");
    sb.append("    siemCount: ").append(toIndentedString(siemCount)).append("\n");
    sb.append("    to: ").append(toIndentedString(to)).append("\n");
    sb.append("    totalCount: ").append(toIndentedString(totalCount)).append("\n");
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

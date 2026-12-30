/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Attributes for creating or updating a rule. Server-managed fields (created_at, modified_at,
 * custom) are excluded. Set the scorecard with one of <code>scorecard_id</code> or <code>
 * scorecard_name</code>. When both are sent, <code>scorecard_id</code> is used. For a rule defined
 * in a Git repository (<code>source_repo_id</code> or <code>source_file_path</code> is set), an
 * update ignores the policy and scope fields and changes only the other attributes.
 */
@JsonPropertyOrder({
  RuleAttributesRequest.JSON_PROPERTY_CATEGORY,
  RuleAttributesRequest.JSON_PROPERTY_DESCRIPTION,
  RuleAttributesRequest.JSON_PROPERTY_ENABLED,
  RuleAttributesRequest.JSON_PROPERTY_LEVEL,
  RuleAttributesRequest.JSON_PROPERTY_NAME,
  RuleAttributesRequest.JSON_PROPERTY_OWNER,
  RuleAttributesRequest.JSON_PROPERTY_POLICY_DEFINITION,
  RuleAttributesRequest.JSON_PROPERTY_POLICY_SCOPE,
  RuleAttributesRequest.JSON_PROPERTY_POLICY_TYPE,
  RuleAttributesRequest.JSON_PROPERTY_SCOPE_QUERY,
  RuleAttributesRequest.JSON_PROPERTY_SCORECARD_ID,
  RuleAttributesRequest.JSON_PROPERTY_SCORECARD_NAME
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RuleAttributesRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CATEGORY = "category";
  private String category;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled = true;

  public static final String JSON_PROPERTY_LEVEL = "level";
  private Integer level;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_OWNER = "owner";
  private String owner;

  public static final String JSON_PROPERTY_POLICY_DEFINITION = "policy_definition";
  private String policyDefinition;

  public static final String JSON_PROPERTY_POLICY_SCOPE = "policy_scope";
  private ScorecardPolicyScope policyScope;

  public static final String JSON_PROPERTY_POLICY_TYPE = "policy_type";
  private RulePolicyType policyType;

  public static final String JSON_PROPERTY_SCOPE_QUERY = "scope_query";
  private String scopeQuery;

  public static final String JSON_PROPERTY_SCORECARD_ID = "scorecard_id";
  private String scorecardId;

  public static final String JSON_PROPERTY_SCORECARD_NAME = "scorecard_name";
  private String scorecardName;

  public RuleAttributesRequest category(String category) {
    this.category = category;
    return this;
  }

  /**
   * The scorecard name to which this rule must belong. Use <code>scorecard_name</code> instead.
   *
   * @return category
   * @deprecated
   */
  @Deprecated
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CATEGORY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCategory() {
    return category;
  }

  @Deprecated
  public void setCategory(String category) {
    this.category = category;
  }

  public RuleAttributesRequest description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Explanation of the rule.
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

  public RuleAttributesRequest enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * If enabled, the rule is calculated as part of the score.
   *
   * @return enabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getEnabled() {
    return enabled;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  public RuleAttributesRequest level(Integer level) {
    this.level = level;
    return this;
  }

  /**
   * The maturity level of the rule (1, 2, or 3). minimum: 1 maximum: 3
   *
   * @return level
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LEVEL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getLevel() {
    return level;
  }

  public void setLevel(Integer level) {
    this.level = level;
  }

  public RuleAttributesRequest name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the rule. Must be unique in the organization; a duplicate name returns 400.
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

  public RuleAttributesRequest owner(String owner) {
    this.owner = owner;
    return this;
  }

  /**
   * Handle of the team that owns the rule. Datadog does not check that the team exists.
   *
   * @return owner
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OWNER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getOwner() {
    return owner;
  }

  public void setOwner(String owner) {
    this.owner = owner;
  }

  public RuleAttributesRequest policyDefinition(String policyDefinition) {
    this.policyDefinition = policyDefinition;
    return this;
  }

  /**
   * The DDSQL query that evaluates the rule, required when <code>policy_type</code> is <code>ddsql
   * </code>. The query must be a single <code>SELECT</code> statement that returns these string
   * columns. Other columns are ignored. - <code>entity_kind</code>: the kind of the entity, for
   * example <code>service</code>. - <code>entity_key</code>: the name of the entity, for example
   * <code>my-service</code>. Together with <code>entity_kind</code>, it must form a valid entity
   * reference. - <code>state</code>: <code>pass</code>, <code>fail</code>, or <code>skip</code>.
   * The column must be able to produce both <code>pass</code> and <code>fail</code>, for example
   * with <code>CASE WHEN ... THEN 'pass' ELSE 'fail' END AS state</code>.
   *
   * <p>An entity can appear in several rows only with the same state, and the query can return at
   * most 100,000 entities. The query cannot use common table expressions (<code>WITH</code>) or set
   * operations (<code>UNION</code>, <code>INTERSECT</code>, <code>EXCEPT</code>). It can read these
   * tables: <code>dd.services</code>, <code>dd.queues</code>, <code>dd.datastores</code>, <code>
   * dd.systems</code>, <code>dd.teams</code>, <code>dd.monitors</code>, <code>dd.monitor_groups
   * </code>, <code>dd.service_level_objectives</code>, <code>dd.service_deployments</code>, <code>
   * dd.logs</code>, <code>dd.oncall_units</code>, and <code>dd.services_to_oncall_units</code>.
   * Some organizations can also read infrastructure tables. The entities the rule applies to are
   * the ones the query returns: put the entity filter in the query's <code>WHERE</code> clause
   * rather than in <code>policy_scope</code>.
   *
   * <p>Datadog runs the query when the rule is saved. A query that reads data the user cannot
   * access returns 403. An invalid query returns 400, and the error in the raw response body has
   * one of these values in its <code>code</code> field: <code>timeout</code>, <code>invalid_syntax
   * </code>, <code>result_too_large</code>, <code>cte_not_allowed</code>, <code>
   * set_operation_not_allowed</code>, <code>unsupported_table</code>, <code>
   * invalid_state_definition</code>, <code>missing_columns</code>, <code>invalid_state</code>, or
   * <code>invalid_entity</code>.
   *
   * <p>Examples: - Services with a deployment recorded in <code>dd.service_deployments</code> pass:
   * <code>
   * SELECT 'service' AS entity_kind, service.name AS entity_key, CASE WHEN service.name IN (SELECT service_name FROM dd.service_deployments) THEN 'pass' ELSE 'fail' END AS state FROM dd.services AS service WHERE service.is_archived = FALSE
   * </code> - Services with at least one contact pass: <code>
   * SELECT 'service' AS entity_kind, s.name AS entity_key, CASE WHEN BOOL_OR(contact IS NOT NULL) THEN 'pass' ELSE 'fail' END AS state FROM dd.services AS s LEFT JOIN json_array_elements(s.contacts) AS contact ON true WHERE s.is_archived = FALSE GROUP BY s.name
   * </code>
   *
   * @return policyDefinition
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_POLICY_DEFINITION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getPolicyDefinition() {
    return policyDefinition;
  }

  public void setPolicyDefinition(String policyDefinition) {
    this.policyDefinition = policyDefinition;
  }

  public RuleAttributesRequest policyScope(ScorecardPolicyScope policyScope) {
    this.policyScope = policyScope;
    this.unparsed |= policyScope.unparsed;
    return this;
  }

  /**
   * The entities a rule or campaign applies to, as one entity query per kind. Replaces <code>
   * scope_query</code> on rules and <code>entity_scope</code> on campaigns; do not send both.
   *
   * @return policyScope
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_POLICY_SCOPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ScorecardPolicyScope getPolicyScope() {
    return policyScope;
  }

  public void setPolicyScope(ScorecardPolicyScope policyScope) {
    this.policyScope = policyScope;
    if (policyScope != null) {
      this.unparsed |= policyScope.unparsed;
    }
  }

  public RuleAttributesRequest policyType(RulePolicyType policyType) {
    this.policyType = policyType;
    this.unparsed |= !policyType.isValid();
    return this;
  }

  /**
   * How the rule is evaluated. <code>ddsql</code> evaluates the DDSQL query in <code>
   * policy_definition</code>. <code>manual</code> takes its outcomes from a linked workflow or from
   * the outcomes API, and must be sent without <code>policy_definition</code>. <code>policy_type
   * </code> and <code>policy_definition</code> go together: send both for a <code>ddsql</code>
   * rule, and an invalid query returns 400. On create, only <code>ddsql</code> is accepted. To
   * create a manual rule, omit <code>policy_type</code> and <code>policy_definition</code>. On
   * update, omitting both keeps the stored policy, and <code>manual</code> removes the DDSQL query.
   *
   * @return policyType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_POLICY_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RulePolicyType getPolicyType() {
    return policyType;
  }

  public void setPolicyType(RulePolicyType policyType) {
    if (!policyType.isValid()) {
      this.unparsed = true;
    }
    this.policyType = policyType;
  }

  public RuleAttributesRequest scopeQuery(String scopeQuery) {
    this.scopeQuery = scopeQuery;
    return this;
  }

  /**
   * The legacy query that filters which entities this rule applies to. Use <code>policy_scope
   * </code> instead. Do not send both.
   *
   * @return scopeQuery
   * @deprecated
   */
  @Deprecated
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCOPE_QUERY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getScopeQuery() {
    return scopeQuery;
  }

  @Deprecated
  public void setScopeQuery(String scopeQuery) {
    this.scopeQuery = scopeQuery;
  }

  public RuleAttributesRequest scorecardId(String scorecardId) {
    this.scorecardId = scorecardId;
    return this;
  }

  /**
   * ID of an existing scorecard the rule belongs to. An unknown ID returns 400.
   *
   * @return scorecardId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCORECARD_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getScorecardId() {
    return scorecardId;
  }

  public void setScorecardId(String scorecardId) {
    this.scorecardId = scorecardId;
  }

  public RuleAttributesRequest scorecardName(String scorecardName) {
    this.scorecardName = scorecardName;
    return this;
  }

  /**
   * Name of the scorecard the rule belongs to. The scorecard is created if no scorecard has this
   * name. A scorecard is deleted when its last rule is deleted.
   *
   * @return scorecardName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCORECARD_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getScorecardName() {
    return scorecardName;
  }

  public void setScorecardName(String scorecardName) {
    this.scorecardName = scorecardName;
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
   * @return RuleAttributesRequest
   */
  @JsonAnySetter
  public RuleAttributesRequest putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RuleAttributesRequest object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RuleAttributesRequest ruleAttributesRequest = (RuleAttributesRequest) o;
    return Objects.equals(this.category, ruleAttributesRequest.category)
        && Objects.equals(this.description, ruleAttributesRequest.description)
        && Objects.equals(this.enabled, ruleAttributesRequest.enabled)
        && Objects.equals(this.level, ruleAttributesRequest.level)
        && Objects.equals(this.name, ruleAttributesRequest.name)
        && Objects.equals(this.owner, ruleAttributesRequest.owner)
        && Objects.equals(this.policyDefinition, ruleAttributesRequest.policyDefinition)
        && Objects.equals(this.policyScope, ruleAttributesRequest.policyScope)
        && Objects.equals(this.policyType, ruleAttributesRequest.policyType)
        && Objects.equals(this.scopeQuery, ruleAttributesRequest.scopeQuery)
        && Objects.equals(this.scorecardId, ruleAttributesRequest.scorecardId)
        && Objects.equals(this.scorecardName, ruleAttributesRequest.scorecardName)
        && Objects.equals(this.additionalProperties, ruleAttributesRequest.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        category,
        description,
        enabled,
        level,
        name,
        owner,
        policyDefinition,
        policyScope,
        policyType,
        scopeQuery,
        scorecardId,
        scorecardName,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RuleAttributesRequest {\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    level: ").append(toIndentedString(level)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    owner: ").append(toIndentedString(owner)).append("\n");
    sb.append("    policyDefinition: ").append(toIndentedString(policyDefinition)).append("\n");
    sb.append("    policyScope: ").append(toIndentedString(policyScope)).append("\n");
    sb.append("    policyType: ").append(toIndentedString(policyType)).append("\n");
    sb.append("    scopeQuery: ").append(toIndentedString(scopeQuery)).append("\n");
    sb.append("    scorecardId: ").append(toIndentedString(scorecardId)).append("\n");
    sb.append("    scorecardName: ").append(toIndentedString(scorecardName)).append("\n");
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

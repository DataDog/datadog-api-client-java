/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securityfindings.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** The findings the rule sends notifications for, by finding types and an optional search query. */
@JsonPropertyOrder({
  FindingNotificationRuleScope.JSON_PROPERTY_FINDING_TYPES,
  FindingNotificationRuleScope.JSON_PROPERTY_QUERY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FindingNotificationRuleScope {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FINDING_TYPES = "finding_types";
  private List<FindingNotificationRuleFindingType> findingTypes = new ArrayList<>();

  public static final String JSON_PROPERTY_QUERY = "query";
  private String query;

  public FindingNotificationRuleScope() {}

  @JsonCreator
  public FindingNotificationRuleScope(
      @JsonProperty(required = true, value = JSON_PROPERTY_FINDING_TYPES)
          List<FindingNotificationRuleFindingType> findingTypes) {
    this.findingTypes = findingTypes;
  }

  public FindingNotificationRuleScope findingTypes(
      List<FindingNotificationRuleFindingType> findingTypes) {
    this.findingTypes = findingTypes;
    return this;
  }

  public FindingNotificationRuleScope addFindingTypesItem(
      FindingNotificationRuleFindingType findingTypesItem) {
    this.findingTypes.add(findingTypesItem);
    this.unparsed |= !findingTypesItem.isValid();
    return this;
  }

  /**
   * The finding types that the notification rule applies to. The rule matches any finding whose
   * type is in the list. At least one is required, and each type may appear only once. Allowed
   * values: <code>api_security</code>, <code>attack_path</code>, <code>
   * host_and_container_vulnerability</code>, <code>iac_misconfiguration</code>, <code>identity_risk
   * </code>, <code>library_vulnerability</code>, <code>misconfiguration</code>, <code>
   * runtime_code_vulnerability</code>, <code>secret</code>, <code>sensitive_data</code>, <code>
   * static_code_vulnerability</code>, and <code>workload_activity</code>.
   *
   * @return findingTypes
   */
  @JsonProperty(JSON_PROPERTY_FINDING_TYPES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<FindingNotificationRuleFindingType> getFindingTypes() {
    return findingTypes;
  }

  public void setFindingTypes(List<FindingNotificationRuleFindingType> findingTypes) {
    this.findingTypes = findingTypes;
  }

  public FindingNotificationRuleScope query(String query) {
    this.query = query;
    return this;
  }

  /**
   * The search query following the findings search syntax. Severity can be filtered directly in the
   * query, for example <code>@severity:critical</code>. When empty, the rule matches all findings
   * of the selected finding types. The <code>@workflow.*</code> and <code>@_dd.*</code> namespaces
   * and the <code>@compliance.evaluation</code> and <code>@status</code> fields are not permitted.
   * For a reference of available fields, see the <a
   * href="https://docs.datadoghq.com/security/guide/findings-schema/">Security Findings schema
   * documentation</a>.
   *
   * @return query
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_QUERY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getQuery() {
    return query;
  }

  public void setQuery(String query) {
    this.query = query;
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
   * @return FindingNotificationRuleScope
   */
  @JsonAnySetter
  public FindingNotificationRuleScope putAdditionalProperty(String key, Object value) {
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

  /** Return true if this FindingNotificationRuleScope object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FindingNotificationRuleScope findingNotificationRuleScope = (FindingNotificationRuleScope) o;
    return Objects.equals(this.findingTypes, findingNotificationRuleScope.findingTypes)
        && Objects.equals(this.query, findingNotificationRuleScope.query)
        && Objects.equals(
            this.additionalProperties, findingNotificationRuleScope.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(findingTypes, query, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FindingNotificationRuleScope {\n");
    sb.append("    findingTypes: ").append(toIndentedString(findingTypes)).append("\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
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

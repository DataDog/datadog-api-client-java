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

/** The network filter action applied on the network traffic matching the rule. */
@JsonPropertyOrder({
  CloudWorkloadSecurityAgentRuleActionNetworkFilter.JSON_PROPERTY_FILTER,
  CloudWorkloadSecurityAgentRuleActionNetworkFilter.JSON_PROPERTY_POLICY,
  CloudWorkloadSecurityAgentRuleActionNetworkFilter.JSON_PROPERTY_SCOPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CloudWorkloadSecurityAgentRuleActionNetworkFilter {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FILTER = "filter";
  private String filter;

  public static final String JSON_PROPERTY_POLICY = "policy";
  private String policy;

  public static final String JSON_PROPERTY_SCOPE = "scope";
  private String scope;

  public CloudWorkloadSecurityAgentRuleActionNetworkFilter filter(String filter) {
    this.filter = filter;
    return this;
  }

  /**
   * The filter expression of the network filter action.
   *
   * @return filter
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FILTER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getFilter() {
    return filter;
  }

  public void setFilter(String filter) {
    this.filter = filter;
  }

  public CloudWorkloadSecurityAgentRuleActionNetworkFilter policy(String policy) {
    this.policy = policy;
    return this;
  }

  /**
   * The policy of the network filter action: <code>drop</code> or <code>allow</code>.
   *
   * @return policy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_POLICY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getPolicy() {
    return policy;
  }

  public void setPolicy(String policy) {
    this.policy = policy;
  }

  public CloudWorkloadSecurityAgentRuleActionNetworkFilter scope(String scope) {
    this.scope = scope;
    return this;
  }

  /**
   * The scope of the network filter action: <code>process</code> or <code>cgroup</code>.
   *
   * @return scope
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCOPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getScope() {
    return scope;
  }

  public void setScope(String scope) {
    this.scope = scope;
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
   * @return CloudWorkloadSecurityAgentRuleActionNetworkFilter
   */
  @JsonAnySetter
  public CloudWorkloadSecurityAgentRuleActionNetworkFilter putAdditionalProperty(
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

  /** Return true if this CloudWorkloadSecurityAgentRuleActionNetworkFilter object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CloudWorkloadSecurityAgentRuleActionNetworkFilter
        cloudWorkloadSecurityAgentRuleActionNetworkFilter =
            (CloudWorkloadSecurityAgentRuleActionNetworkFilter) o;
    return Objects.equals(this.filter, cloudWorkloadSecurityAgentRuleActionNetworkFilter.filter)
        && Objects.equals(this.policy, cloudWorkloadSecurityAgentRuleActionNetworkFilter.policy)
        && Objects.equals(this.scope, cloudWorkloadSecurityAgentRuleActionNetworkFilter.scope)
        && Objects.equals(
            this.additionalProperties,
            cloudWorkloadSecurityAgentRuleActionNetworkFilter.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(filter, policy, scope, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CloudWorkloadSecurityAgentRuleActionNetworkFilter {\n");
    sb.append("    filter: ").append(toIndentedString(filter)).append("\n");
    sb.append("    policy: ").append(toIndentedString(policy)).append("\n");
    sb.append("    scope: ").append(toIndentedString(scope)).append("\n");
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

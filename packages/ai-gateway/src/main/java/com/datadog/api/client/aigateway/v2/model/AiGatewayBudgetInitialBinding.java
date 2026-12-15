/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.aigateway.v2.model;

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

/** Initial View or Edit grants for a budget or template. */
@JsonPropertyOrder({
  AiGatewayBudgetInitialBinding.JSON_PROPERTY_PRINCIPALS,
  AiGatewayBudgetInitialBinding.JSON_PROPERTY_RELATION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AiGatewayBudgetInitialBinding {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_PRINCIPALS = "principals";
  private List<String> principals = new ArrayList<>();

  public static final String JSON_PROPERTY_RELATION = "relation";
  private AiGatewayBudgetInitialRelation relation;

  public AiGatewayBudgetInitialBinding() {}

  @JsonCreator
  public AiGatewayBudgetInitialBinding(
      @JsonProperty(required = true, value = JSON_PROPERTY_PRINCIPALS) List<String> principals,
      @JsonProperty(required = true, value = JSON_PROPERTY_RELATION)
          AiGatewayBudgetInitialRelation relation) {
    this.principals = principals;
    this.relation = relation;
    this.unparsed |= !relation.isValid();
  }

  public AiGatewayBudgetInitialBinding principals(List<String> principals) {
    this.principals = principals;
    return this;
  }

  public AiGatewayBudgetInitialBinding addPrincipalsItem(String principalsItem) {
    this.principals.add(principalsItem);
    return this;
  }

  /**
   * Restriction policy principals receiving this access, formatted as <code>type:uuid</code>.
   * Supported types are <code>user</code>, <code>team</code>, <code>role</code>, and <code>org
   * </code>; <code>user</code> also accepts service account IDs. Principals must belong to the
   * caller's organization and may appear only once across all bindings. The restriction-policy
   * service validates principals and enforces the organization's total principal limit.
   *
   * @return principals
   */
  @JsonProperty(JSON_PROPERTY_PRINCIPALS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getPrincipals() {
    return principals;
  }

  public void setPrincipals(List<String> principals) {
    this.principals = principals;
  }

  public AiGatewayBudgetInitialBinding relation(AiGatewayBudgetInitialRelation relation) {
    this.relation = relation;
    this.unparsed |= !relation.isValid();
    return this;
  }

  /**
   * View or Edit access granted to restriction policy principals.
   *
   * @return relation
   */
  @JsonProperty(JSON_PROPERTY_RELATION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public AiGatewayBudgetInitialRelation getRelation() {
    return relation;
  }

  public void setRelation(AiGatewayBudgetInitialRelation relation) {
    if (!relation.isValid()) {
      this.unparsed = true;
    }
    this.relation = relation;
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
   * @return AiGatewayBudgetInitialBinding
   */
  @JsonAnySetter
  public AiGatewayBudgetInitialBinding putAdditionalProperty(String key, Object value) {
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

  /** Return true if this AiGatewayBudgetInitialBinding object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiGatewayBudgetInitialBinding aiGatewayBudgetInitialBinding = (AiGatewayBudgetInitialBinding) o;
    return Objects.equals(this.principals, aiGatewayBudgetInitialBinding.principals)
        && Objects.equals(this.relation, aiGatewayBudgetInitialBinding.relation)
        && Objects.equals(
            this.additionalProperties, aiGatewayBudgetInitialBinding.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(principals, relation, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiGatewayBudgetInitialBinding {\n");
    sb.append("    principals: ").append(toIndentedString(principals)).append("\n");
    sb.append("    relation: ").append(toIndentedString(relation)).append("\n");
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

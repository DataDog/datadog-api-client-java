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

/** The entities of one kind the scope selects. */
@JsonPropertyOrder({
  ScorecardPolicyScopeEntry.JSON_PROPERTY_KIND,
  ScorecardPolicyScopeEntry.JSON_PROPERTY_QUERY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ScorecardPolicyScopeEntry {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_KIND = "kind";
  private String kind;

  public static final String JSON_PROPERTY_QUERY = "query";
  private String query;

  public ScorecardPolicyScopeEntry() {}

  @JsonCreator
  public ScorecardPolicyScopeEntry(
      @JsonProperty(required = true, value = JSON_PROPERTY_KIND) String kind,
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY) String query) {
    this.kind = kind;
    this.query = query;
  }

  public ScorecardPolicyScopeEntry kind(String kind) {
    this.kind = kind;
    return this;
  }

  /**
   * The entity kind.
   *
   * @return kind
   */
  @JsonProperty(JSON_PROPERTY_KIND)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getKind() {
    return kind;
  }

  public void setKind(String kind) {
    this.kind = kind;
  }

  public ScorecardPolicyScopeEntry query(String query) {
    this.query = query;
    return this;
  }

  /**
   * An entity query that selects the entities of this kind. Use <code>*:*</code> for every entity
   * of the kind.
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
   * @return ScorecardPolicyScopeEntry
   */
  @JsonAnySetter
  public ScorecardPolicyScopeEntry putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ScorecardPolicyScopeEntry object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ScorecardPolicyScopeEntry scorecardPolicyScopeEntry = (ScorecardPolicyScopeEntry) o;
    return Objects.equals(this.kind, scorecardPolicyScopeEntry.kind)
        && Objects.equals(this.query, scorecardPolicyScopeEntry.query)
        && Objects.equals(
            this.additionalProperties, scorecardPolicyScopeEntry.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(kind, query, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ScorecardPolicyScopeEntry {\n");
    sb.append("    kind: ").append(toIndentedString(kind)).append("\n");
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

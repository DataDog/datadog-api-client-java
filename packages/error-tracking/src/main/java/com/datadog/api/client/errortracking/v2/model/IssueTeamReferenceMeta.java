/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.errortracking.v2.model;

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

/** Details of the team's ownership of the issue. */
@JsonPropertyOrder({IssueTeamReferenceMeta.JSON_PROPERTY_REASON})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IssueTeamReferenceMeta {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_REASON = "reason";
  private IssueTeamOwnershipReason reason;

  public IssueTeamReferenceMeta() {}

  @JsonCreator
  public IssueTeamReferenceMeta(
      @JsonProperty(required = true, value = JSON_PROPERTY_REASON)
          IssueTeamOwnershipReason reason) {
    this.reason = reason;
    this.unparsed |= !reason.isValid();
  }

  public IssueTeamReferenceMeta reason(IssueTeamOwnershipReason reason) {
    this.reason = reason;
    this.unparsed |= !reason.isValid();
    return this;
  }

  /**
   * Why the team owns the issue: <code>manual</code> when a user added it, <code>codeowners</code>
   * from the repository's CODEOWNERS file, or <code>attribute</code> from the <code>team</code>
   * attribute of the issue's errors.
   *
   * @return reason
   */
  @JsonProperty(JSON_PROPERTY_REASON)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public IssueTeamOwnershipReason getReason() {
    return reason;
  }

  public void setReason(IssueTeamOwnershipReason reason) {
    if (!reason.isValid()) {
      this.unparsed = true;
    }
    this.reason = reason;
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
   * @return IssueTeamReferenceMeta
   */
  @JsonAnySetter
  public IssueTeamReferenceMeta putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IssueTeamReferenceMeta object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IssueTeamReferenceMeta issueTeamReferenceMeta = (IssueTeamReferenceMeta) o;
    return Objects.equals(this.reason, issueTeamReferenceMeta.reason)
        && Objects.equals(this.additionalProperties, issueTeamReferenceMeta.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(reason, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IssueTeamReferenceMeta {\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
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

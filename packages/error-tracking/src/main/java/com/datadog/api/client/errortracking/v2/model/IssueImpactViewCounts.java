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

/**
 * Distinct users, accounts, sessions, and view instances on a view. <code>affected</code> counts
 * only those with the issue's errors. <code>baseline</code> counts all users, accounts, sessions,
 * and view instances on the view in the time window. It is absent when RUM has no data for the
 * view.
 */
@JsonPropertyOrder({
  IssueImpactViewCounts.JSON_PROPERTY_ACCOUNTS,
  IssueImpactViewCounts.JSON_PROPERTY_SESSIONS,
  IssueImpactViewCounts.JSON_PROPERTY_USERS,
  IssueImpactViewCounts.JSON_PROPERTY_VIEWS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IssueImpactViewCounts {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACCOUNTS = "accounts";
  private Long accounts;

  public static final String JSON_PROPERTY_SESSIONS = "sessions";
  private Long sessions;

  public static final String JSON_PROPERTY_USERS = "users";
  private Long users;

  public static final String JSON_PROPERTY_VIEWS = "views";
  private Long views;

  public IssueImpactViewCounts() {}

  @JsonCreator
  public IssueImpactViewCounts(
      @JsonProperty(required = true, value = JSON_PROPERTY_ACCOUNTS) Long accounts,
      @JsonProperty(required = true, value = JSON_PROPERTY_SESSIONS) Long sessions,
      @JsonProperty(required = true, value = JSON_PROPERTY_USERS) Long users,
      @JsonProperty(required = true, value = JSON_PROPERTY_VIEWS) Long views) {
    this.accounts = accounts;
    this.sessions = sessions;
    this.users = users;
    this.views = views;
  }

  public IssueImpactViewCounts accounts(Long accounts) {
    this.accounts = accounts;
    return this;
  }

  /**
   * Number of distinct accounts.
   *
   * @return accounts
   */
  @JsonProperty(JSON_PROPERTY_ACCOUNTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getAccounts() {
    return accounts;
  }

  public void setAccounts(Long accounts) {
    this.accounts = accounts;
  }

  public IssueImpactViewCounts sessions(Long sessions) {
    this.sessions = sessions;
    return this;
  }

  /**
   * Number of distinct sessions.
   *
   * @return sessions
   */
  @JsonProperty(JSON_PROPERTY_SESSIONS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getSessions() {
    return sessions;
  }

  public void setSessions(Long sessions) {
    this.sessions = sessions;
  }

  public IssueImpactViewCounts users(Long users) {
    this.users = users;
    return this;
  }

  /**
   * Number of distinct users.
   *
   * @return users
   */
  @JsonProperty(JSON_PROPERTY_USERS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getUsers() {
    return users;
  }

  public void setUsers(Long users) {
    this.users = users;
  }

  public IssueImpactViewCounts views(Long views) {
    this.views = views;
    return this;
  }

  /**
   * Number of distinct view instances.
   *
   * @return views
   */
  @JsonProperty(JSON_PROPERTY_VIEWS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getViews() {
    return views;
  }

  public void setViews(Long views) {
    this.views = views;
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
   * @return IssueImpactViewCounts
   */
  @JsonAnySetter
  public IssueImpactViewCounts putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IssueImpactViewCounts object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IssueImpactViewCounts issueImpactViewCounts = (IssueImpactViewCounts) o;
    return Objects.equals(this.accounts, issueImpactViewCounts.accounts)
        && Objects.equals(this.sessions, issueImpactViewCounts.sessions)
        && Objects.equals(this.users, issueImpactViewCounts.users)
        && Objects.equals(this.views, issueImpactViewCounts.views)
        && Objects.equals(this.additionalProperties, issueImpactViewCounts.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(accounts, sessions, users, views, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IssueImpactViewCounts {\n");
    sb.append("    accounts: ").append(toIndentedString(accounts)).append("\n");
    sb.append("    sessions: ").append(toIndentedString(sessions)).append("\n");
    sb.append("    users: ").append(toIndentedString(users)).append("\n");
    sb.append("    views: ").append(toIndentedString(views)).append("\n");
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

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
 * Relationship between the issue and other resources, such as an assignee, case, teams, pull
 * requests, watches, samples, or a Bits AI investigation.
 */
@JsonPropertyOrder({
  IssueRelationships.JSON_PROPERTY_ASSIGNEE,
  IssueRelationships.JSON_PROPERTY_BITS_INVESTIGATION,
  IssueRelationships.JSON_PROPERTY_CASE,
  IssueRelationships.JSON_PROPERTY_LIFECYCLE,
  IssueRelationships.JSON_PROPERTY_PULL_REQUESTS,
  IssueRelationships.JSON_PROPERTY_SAMPLES,
  IssueRelationships.JSON_PROPERTY_TEAM_OWNERS,
  IssueRelationships.JSON_PROPERTY_WATCHES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IssueRelationships {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ASSIGNEE = "assignee";
  private IssueAssigneeRelationship assignee;

  public static final String JSON_PROPERTY_BITS_INVESTIGATION = "bits_investigation";
  private IssueBitsInvestigationRelationship bitsInvestigation;

  public static final String JSON_PROPERTY_CASE = "case";
  private IssueCaseRelationship _case;

  public static final String JSON_PROPERTY_LIFECYCLE = "lifecycle";
  private IssueLifecycleRelationship lifecycle;

  public static final String JSON_PROPERTY_PULL_REQUESTS = "pull_requests";
  private IssuePullRequestsRelationship pullRequests;

  public static final String JSON_PROPERTY_SAMPLES = "samples";
  private IssueSamplesRelationship samples;

  public static final String JSON_PROPERTY_TEAM_OWNERS = "team_owners";
  private IssueTeamOwnersRelationship teamOwners;

  public static final String JSON_PROPERTY_WATCHES = "watches";
  private IssueWatchesRelationship watches;

  public IssueRelationships assignee(IssueAssigneeRelationship assignee) {
    this.assignee = assignee;
    this.unparsed |= assignee.unparsed;
    return this;
  }

  /**
   * Relationship between the issue and assignee.
   *
   * @return assignee
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ASSIGNEE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IssueAssigneeRelationship getAssignee() {
    return assignee;
  }

  public void setAssignee(IssueAssigneeRelationship assignee) {
    this.assignee = assignee;
    if (assignee != null) {
      this.unparsed |= assignee.unparsed;
    }
  }

  public IssueRelationships bitsInvestigation(
      IssueBitsInvestigationRelationship bitsInvestigation) {
    this.bitsInvestigation = bitsInvestigation;
    this.unparsed |= bitsInvestigation.unparsed;
    return this;
  }

  /**
   * Bits AI investigation linked to the issue, returned when <code>bits_investigation</code> is
   * requested in the <code>include</code> query parameter.
   *
   * @return bitsInvestigation
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_BITS_INVESTIGATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IssueBitsInvestigationRelationship getBitsInvestigation() {
    return bitsInvestigation;
  }

  public void setBitsInvestigation(IssueBitsInvestigationRelationship bitsInvestigation) {
    this.bitsInvestigation = bitsInvestigation;
    if (bitsInvestigation != null) {
      this.unparsed |= bitsInvestigation.unparsed;
    }
  }

  public IssueRelationships _case(IssueCaseRelationship _case) {
    this._case = _case;
    this.unparsed |= _case.unparsed;
    return this;
  }

  /**
   * Relationship between the issue and case.
   *
   * @return _case
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CASE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IssueCaseRelationship getCase() {
    return _case;
  }

  public void setCase(IssueCaseRelationship _case) {
    this._case = _case;
    if (_case != null) {
      this.unparsed |= _case.unparsed;
    }
  }

  public IssueRelationships lifecycle(IssueLifecycleRelationship lifecycle) {
    this.lifecycle = lifecycle;
    this.unparsed |= lifecycle.unparsed;
    return this;
  }

  /**
   * Relationship between the issue and the events Error Tracking recorded on it. Returned when
   * <code>lifecycle</code> is included. Comments and other activity on the issue's case are in the
   * case timeline, <code>GET /api/v2/cases/{case_id}/timelines</code>, where <code>case_id</code>
   * is the ID in the <code>case</code> relationship.
   *
   * @return lifecycle
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LIFECYCLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IssueLifecycleRelationship getLifecycle() {
    return lifecycle;
  }

  public void setLifecycle(IssueLifecycleRelationship lifecycle) {
    this.lifecycle = lifecycle;
    if (lifecycle != null) {
      this.unparsed |= lifecycle.unparsed;
    }
  }

  public IssueRelationships pullRequests(IssuePullRequestsRelationship pullRequests) {
    this.pullRequests = pullRequests;
    this.unparsed |= pullRequests.unparsed;
    return this;
  }

  /**
   * Relationship between the issue and its linked pull requests. Returned when <code>pull_requests
   * </code> is included and the issue has linked pull requests.
   *
   * @return pullRequests
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PULL_REQUESTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IssuePullRequestsRelationship getPullRequests() {
    return pullRequests;
  }

  public void setPullRequests(IssuePullRequestsRelationship pullRequests) {
    this.pullRequests = pullRequests;
    if (pullRequests != null) {
      this.unparsed |= pullRequests.unparsed;
    }
  }

  public IssueRelationships samples(IssueSamplesRelationship samples) {
    this.samples = samples;
    this.unparsed |= samples.unparsed;
    return this;
  }

  /**
   * Relationship between the issue and its curated error samples.
   *
   * @return samples
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SAMPLES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IssueSamplesRelationship getSamples() {
    return samples;
  }

  public void setSamples(IssueSamplesRelationship samples) {
    this.samples = samples;
    if (samples != null) {
      this.unparsed |= samples.unparsed;
    }
  }

  public IssueRelationships teamOwners(IssueTeamOwnersRelationship teamOwners) {
    this.teamOwners = teamOwners;
    this.unparsed |= teamOwners.unparsed;
    return this;
  }

  /**
   * Relationship between the issue and teams.
   *
   * @return teamOwners
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TEAM_OWNERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IssueTeamOwnersRelationship getTeamOwners() {
    return teamOwners;
  }

  public void setTeamOwners(IssueTeamOwnersRelationship teamOwners) {
    this.teamOwners = teamOwners;
    if (teamOwners != null) {
      this.unparsed |= teamOwners.unparsed;
    }
  }

  public IssueRelationships watches(IssueWatchesRelationship watches) {
    this.watches = watches;
    this.unparsed |= watches.unparsed;
    return this;
  }

  /**
   * Relationship between the issue and its active watches. Returned when <code>watches</code> is
   * included and the issue has an active watch.
   *
   * @return watches
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_WATCHES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IssueWatchesRelationship getWatches() {
    return watches;
  }

  public void setWatches(IssueWatchesRelationship watches) {
    this.watches = watches;
    if (watches != null) {
      this.unparsed |= watches.unparsed;
    }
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
   * @return IssueRelationships
   */
  @JsonAnySetter
  public IssueRelationships putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IssueRelationships object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IssueRelationships issueRelationships = (IssueRelationships) o;
    return Objects.equals(this.assignee, issueRelationships.assignee)
        && Objects.equals(this.bitsInvestigation, issueRelationships.bitsInvestigation)
        && Objects.equals(this._case, issueRelationships._case)
        && Objects.equals(this.lifecycle, issueRelationships.lifecycle)
        && Objects.equals(this.pullRequests, issueRelationships.pullRequests)
        && Objects.equals(this.samples, issueRelationships.samples)
        && Objects.equals(this.teamOwners, issueRelationships.teamOwners)
        && Objects.equals(this.watches, issueRelationships.watches)
        && Objects.equals(this.additionalProperties, issueRelationships.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        assignee,
        bitsInvestigation,
        _case,
        lifecycle,
        pullRequests,
        samples,
        teamOwners,
        watches,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IssueRelationships {\n");
    sb.append("    assignee: ").append(toIndentedString(assignee)).append("\n");
    sb.append("    bitsInvestigation: ").append(toIndentedString(bitsInvestigation)).append("\n");
    sb.append("    _case: ").append(toIndentedString(_case)).append("\n");
    sb.append("    lifecycle: ").append(toIndentedString(lifecycle)).append("\n");
    sb.append("    pullRequests: ").append(toIndentedString(pullRequests)).append("\n");
    sb.append("    samples: ").append(toIndentedString(samples)).append("\n");
    sb.append("    teamOwners: ").append(toIndentedString(teamOwners)).append("\n");
    sb.append("    watches: ").append(toIndentedString(watches)).append("\n");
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

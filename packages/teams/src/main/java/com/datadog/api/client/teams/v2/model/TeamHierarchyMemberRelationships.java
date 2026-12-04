/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.teams.v2.model;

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

/** User and requested team linkage. */
@JsonPropertyOrder({
  TeamHierarchyMemberRelationships.JSON_PROPERTY_TEAM,
  TeamHierarchyMemberRelationships.JSON_PROPERTY_USER
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class TeamHierarchyMemberRelationships {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_TEAM = "team";
  private TeamHierarchyMemberTeamRelationship team;

  public static final String JSON_PROPERTY_USER = "user";
  private TeamHierarchyMemberUserRelationship user;

  public TeamHierarchyMemberRelationships() {}

  @JsonCreator
  public TeamHierarchyMemberRelationships(
      @JsonProperty(required = true, value = JSON_PROPERTY_TEAM)
          TeamHierarchyMemberTeamRelationship team,
      @JsonProperty(required = true, value = JSON_PROPERTY_USER)
          TeamHierarchyMemberUserRelationship user) {
    this.team = team;
    this.unparsed |= team.unparsed;
    this.user = user;
    this.unparsed |= user.unparsed;
  }

  public TeamHierarchyMemberRelationships team(TeamHierarchyMemberTeamRelationship team) {
    this.team = team;
    this.unparsed |= team.unparsed;
    return this;
  }

  /**
   * Linkage to the requested team.
   *
   * @return team
   */
  @JsonProperty(JSON_PROPERTY_TEAM)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TeamHierarchyMemberTeamRelationship getTeam() {
    return team;
  }

  public void setTeam(TeamHierarchyMemberTeamRelationship team) {
    this.team = team;
    if (team != null) {
      this.unparsed |= team.unparsed;
    }
  }

  public TeamHierarchyMemberRelationships user(TeamHierarchyMemberUserRelationship user) {
    this.user = user;
    this.unparsed |= user.unparsed;
    return this;
  }

  /**
   * Linkage to the user.
   *
   * @return user
   */
  @JsonProperty(JSON_PROPERTY_USER)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TeamHierarchyMemberUserRelationship getUser() {
    return user;
  }

  public void setUser(TeamHierarchyMemberUserRelationship user) {
    this.user = user;
    if (user != null) {
      this.unparsed |= user.unparsed;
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
   * @return TeamHierarchyMemberRelationships
   */
  @JsonAnySetter
  public TeamHierarchyMemberRelationships putAdditionalProperty(String key, Object value) {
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

  /** Return true if this TeamHierarchyMemberRelationships object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TeamHierarchyMemberRelationships teamHierarchyMemberRelationships =
        (TeamHierarchyMemberRelationships) o;
    return Objects.equals(this.team, teamHierarchyMemberRelationships.team)
        && Objects.equals(this.user, teamHierarchyMemberRelationships.user)
        && Objects.equals(
            this.additionalProperties, teamHierarchyMemberRelationships.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(team, user, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TeamHierarchyMemberRelationships {\n");
    sb.append("    team: ").append(toIndentedString(team)).append("\n");
    sb.append("    user: ").append(toIndentedString(user)).append("\n");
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

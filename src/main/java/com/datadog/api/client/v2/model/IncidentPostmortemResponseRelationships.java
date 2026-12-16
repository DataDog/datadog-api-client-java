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

/** Relationships of an incident postmortem. */
@JsonPropertyOrder({
  IncidentPostmortemResponseRelationships.JSON_PROPERTY_INCIDENT,
  IncidentPostmortemResponseRelationships.JSON_PROPERTY_LAST_MODIFIED_BY_USER,
  IncidentPostmortemResponseRelationships.JSON_PROPERTY_POSTMORTEM_OWNER_RESPONDER,
  IncidentPostmortemResponseRelationships.JSON_PROPERTY_POSTMORTEM_OWNER_USER
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IncidentPostmortemResponseRelationships {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_INCIDENT = "incident";
  private RelationshipToIncident incident;

  public static final String JSON_PROPERTY_LAST_MODIFIED_BY_USER = "last_modified_by_user";
  private RelationshipToUser lastModifiedByUser;

  public static final String JSON_PROPERTY_POSTMORTEM_OWNER_RESPONDER =
      "postmortem_owner_responder";
  private IncidentPostmortemOwnerResponderRelationship postmortemOwnerResponder;

  public static final String JSON_PROPERTY_POSTMORTEM_OWNER_USER = "postmortem_owner_user";
  private NullableRelationshipToUser postmortemOwnerUser;

  public IncidentPostmortemResponseRelationships() {}

  @JsonCreator
  public IncidentPostmortemResponseRelationships(
      @JsonProperty(required = true, value = JSON_PROPERTY_INCIDENT)
          RelationshipToIncident incident,
      @JsonProperty(required = true, value = JSON_PROPERTY_LAST_MODIFIED_BY_USER)
          RelationshipToUser lastModifiedByUser,
      @JsonProperty(required = true, value = JSON_PROPERTY_POSTMORTEM_OWNER_RESPONDER)
          IncidentPostmortemOwnerResponderRelationship postmortemOwnerResponder,
      @JsonProperty(required = true, value = JSON_PROPERTY_POSTMORTEM_OWNER_USER)
          NullableRelationshipToUser postmortemOwnerUser) {
    this.incident = incident;
    this.unparsed |= incident.unparsed;
    this.lastModifiedByUser = lastModifiedByUser;
    this.unparsed |= lastModifiedByUser.unparsed;
    this.postmortemOwnerResponder = postmortemOwnerResponder;
    this.unparsed |= postmortemOwnerResponder.unparsed;
    this.postmortemOwnerUser = postmortemOwnerUser;
    if (postmortemOwnerUser != null) {
      this.unparsed |= postmortemOwnerUser.unparsed;
    }
  }

  public IncidentPostmortemResponseRelationships incident(RelationshipToIncident incident) {
    this.incident = incident;
    this.unparsed |= incident.unparsed;
    return this;
  }

  /**
   * Relationship to incident.
   *
   * @return incident
   */
  @JsonProperty(JSON_PROPERTY_INCIDENT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public RelationshipToIncident getIncident() {
    return incident;
  }

  public void setIncident(RelationshipToIncident incident) {
    this.incident = incident;
    if (incident != null) {
      this.unparsed |= incident.unparsed;
    }
  }

  public IncidentPostmortemResponseRelationships lastModifiedByUser(
      RelationshipToUser lastModifiedByUser) {
    this.lastModifiedByUser = lastModifiedByUser;
    this.unparsed |= lastModifiedByUser.unparsed;
    return this;
  }

  /**
   * Relationship to user.
   *
   * @return lastModifiedByUser
   */
  @JsonProperty(JSON_PROPERTY_LAST_MODIFIED_BY_USER)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public RelationshipToUser getLastModifiedByUser() {
    return lastModifiedByUser;
  }

  public void setLastModifiedByUser(RelationshipToUser lastModifiedByUser) {
    this.lastModifiedByUser = lastModifiedByUser;
    if (lastModifiedByUser != null) {
      this.unparsed |= lastModifiedByUser.unparsed;
    }
  }

  public IncidentPostmortemResponseRelationships postmortemOwnerResponder(
      IncidentPostmortemOwnerResponderRelationship postmortemOwnerResponder) {
    this.postmortemOwnerResponder = postmortemOwnerResponder;
    this.unparsed |= postmortemOwnerResponder.unparsed;
    return this;
  }

  /**
   * Relationship to the incident responder who owns the postmortem.
   *
   * @return postmortemOwnerResponder
   */
  @JsonProperty(JSON_PROPERTY_POSTMORTEM_OWNER_RESPONDER)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public IncidentPostmortemOwnerResponderRelationship getPostmortemOwnerResponder() {
    return postmortemOwnerResponder;
  }

  public void setPostmortemOwnerResponder(
      IncidentPostmortemOwnerResponderRelationship postmortemOwnerResponder) {
    this.postmortemOwnerResponder = postmortemOwnerResponder;
    if (postmortemOwnerResponder != null) {
      this.unparsed |= postmortemOwnerResponder.unparsed;
    }
  }

  public IncidentPostmortemResponseRelationships postmortemOwnerUser(
      NullableRelationshipToUser postmortemOwnerUser) {
    this.postmortemOwnerUser = postmortemOwnerUser;
    if (postmortemOwnerUser != null) {
      this.unparsed |= postmortemOwnerUser.unparsed;
    }
    return this;
  }

  /**
   * Relationship to user.
   *
   * @return postmortemOwnerUser
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_POSTMORTEM_OWNER_USER)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public NullableRelationshipToUser getPostmortemOwnerUser() {
    return postmortemOwnerUser;
  }

  public void setPostmortemOwnerUser(NullableRelationshipToUser postmortemOwnerUser) {
    this.postmortemOwnerUser = postmortemOwnerUser;
    if (postmortemOwnerUser != null) {
      this.unparsed |= postmortemOwnerUser.unparsed;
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
   * @return IncidentPostmortemResponseRelationships
   */
  @JsonAnySetter
  public IncidentPostmortemResponseRelationships putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IncidentPostmortemResponseRelationships object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IncidentPostmortemResponseRelationships incidentPostmortemResponseRelationships =
        (IncidentPostmortemResponseRelationships) o;
    return Objects.equals(this.incident, incidentPostmortemResponseRelationships.incident)
        && Objects.equals(
            this.lastModifiedByUser, incidentPostmortemResponseRelationships.lastModifiedByUser)
        && Objects.equals(
            this.postmortemOwnerResponder,
            incidentPostmortemResponseRelationships.postmortemOwnerResponder)
        && Objects.equals(
            this.postmortemOwnerUser, incidentPostmortemResponseRelationships.postmortemOwnerUser)
        && Objects.equals(
            this.additionalProperties,
            incidentPostmortemResponseRelationships.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        incident,
        lastModifiedByUser,
        postmortemOwnerResponder,
        postmortemOwnerUser,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IncidentPostmortemResponseRelationships {\n");
    sb.append("    incident: ").append(toIndentedString(incident)).append("\n");
    sb.append("    lastModifiedByUser: ").append(toIndentedString(lastModifiedByUser)).append("\n");
    sb.append("    postmortemOwnerResponder: ")
        .append(toIndentedString(postmortemOwnerResponder))
        .append("\n");
    sb.append("    postmortemOwnerUser: ")
        .append(toIndentedString(postmortemOwnerUser))
        .append("\n");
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

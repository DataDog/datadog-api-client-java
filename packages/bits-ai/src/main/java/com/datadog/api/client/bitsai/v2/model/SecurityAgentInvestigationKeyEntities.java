/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.bitsai.v2.model;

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

/** The entities the investigation found, by role. */
@JsonPropertyOrder({
  SecurityAgentInvestigationKeyEntities.JSON_PROPERTY_ACTORS,
  SecurityAgentInvestigationKeyEntities.JSON_PROPERTY_TARGETS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentInvestigationKeyEntities {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACTORS = "actors";
  private List<SecurityAgentInvestigationEntity> actors = new ArrayList<>();

  public static final String JSON_PROPERTY_TARGETS = "targets";
  private List<SecurityAgentInvestigationEntity> targets = new ArrayList<>();

  public SecurityAgentInvestigationKeyEntities() {}

  @JsonCreator
  public SecurityAgentInvestigationKeyEntities(
      @JsonProperty(required = true, value = JSON_PROPERTY_ACTORS)
          List<SecurityAgentInvestigationEntity> actors,
      @JsonProperty(required = true, value = JSON_PROPERTY_TARGETS)
          List<SecurityAgentInvestigationEntity> targets) {
    this.actors = actors;
    for (SecurityAgentInvestigationEntity item : actors) {
      this.unparsed |= item.unparsed;
    }
    this.targets = targets;
    for (SecurityAgentInvestigationEntity item : targets) {
      this.unparsed |= item.unparsed;
    }
  }

  public SecurityAgentInvestigationKeyEntities actors(
      List<SecurityAgentInvestigationEntity> actors) {
    this.actors = actors;
    for (SecurityAgentInvestigationEntity item : actors) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public SecurityAgentInvestigationKeyEntities addActorsItem(
      SecurityAgentInvestigationEntity actorsItem) {
    this.actors.add(actorsItem);
    this.unparsed |= actorsItem.unparsed;
    return this;
  }

  /**
   * Entities that performed the activity.
   *
   * @return actors
   */
  @JsonProperty(JSON_PROPERTY_ACTORS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SecurityAgentInvestigationEntity> getActors() {
    return actors;
  }

  public void setActors(List<SecurityAgentInvestigationEntity> actors) {
    this.actors = actors;
    if (actors != null) {
      for (SecurityAgentInvestigationEntity item : actors) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public SecurityAgentInvestigationKeyEntities targets(
      List<SecurityAgentInvestigationEntity> targets) {
    this.targets = targets;
    for (SecurityAgentInvestigationEntity item : targets) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public SecurityAgentInvestigationKeyEntities addTargetsItem(
      SecurityAgentInvestigationEntity targetsItem) {
    this.targets.add(targetsItem);
    this.unparsed |= targetsItem.unparsed;
    return this;
  }

  /**
   * Entities the activity was aimed at.
   *
   * @return targets
   */
  @JsonProperty(JSON_PROPERTY_TARGETS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SecurityAgentInvestigationEntity> getTargets() {
    return targets;
  }

  public void setTargets(List<SecurityAgentInvestigationEntity> targets) {
    this.targets = targets;
    if (targets != null) {
      for (SecurityAgentInvestigationEntity item : targets) {
        this.unparsed |= item.unparsed;
      }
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
   * @return SecurityAgentInvestigationKeyEntities
   */
  @JsonAnySetter
  public SecurityAgentInvestigationKeyEntities putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityAgentInvestigationKeyEntities object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentInvestigationKeyEntities securityAgentInvestigationKeyEntities =
        (SecurityAgentInvestigationKeyEntities) o;
    return Objects.equals(this.actors, securityAgentInvestigationKeyEntities.actors)
        && Objects.equals(this.targets, securityAgentInvestigationKeyEntities.targets)
        && Objects.equals(
            this.additionalProperties, securityAgentInvestigationKeyEntities.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(actors, targets, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentInvestigationKeyEntities {\n");
    sb.append("    actors: ").append(toIndentedString(actors)).append("\n");
    sb.append("    targets: ").append(toIndentedString(targets)).append("\n");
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

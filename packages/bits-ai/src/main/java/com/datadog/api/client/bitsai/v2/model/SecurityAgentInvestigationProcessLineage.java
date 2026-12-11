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

/** A process tree around the processes that an alert was raised on. */
@JsonPropertyOrder({
  SecurityAgentInvestigationProcessLineage.JSON_PROPERTY_ENTITIES,
  SecurityAgentInvestigationProcessLineage.JSON_PROPERTY_PROCESSES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentInvestigationProcessLineage {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ENTITIES = "entities";
  private List<SecurityAgentInvestigationStepEntity> entities = null;

  public static final String JSON_PROPERTY_PROCESSES = "processes";
  private List<SecurityAgentInvestigationLineageProcess> processes = new ArrayList<>();

  public SecurityAgentInvestigationProcessLineage() {}

  @JsonCreator
  public SecurityAgentInvestigationProcessLineage(
      @JsonProperty(required = true, value = JSON_PROPERTY_PROCESSES)
          List<SecurityAgentInvestigationLineageProcess> processes) {
    this.processes = processes;
    for (SecurityAgentInvestigationLineageProcess item : processes) {
      this.unparsed |= item.unparsed;
    }
  }

  public SecurityAgentInvestigationProcessLineage entities(
      List<SecurityAgentInvestigationStepEntity> entities) {
    this.entities = entities;
    if (entities != null) {
      for (SecurityAgentInvestigationStepEntity item : entities) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public SecurityAgentInvestigationProcessLineage addEntitiesItem(
      SecurityAgentInvestigationStepEntity entitiesItem) {
    if (this.entities == null) {
      this.entities = new ArrayList<>();
    }
    this.entities.add(entitiesItem);
    this.unparsed |= entitiesItem.unparsed;
    return this;
  }

  /**
   * The processes that the alert was raised on.
   *
   * @return entities
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENTITIES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<SecurityAgentInvestigationStepEntity> getEntities() {
    return entities;
  }

  public void setEntities(List<SecurityAgentInvestigationStepEntity> entities) {
    this.entities = entities;
    if (entities != null) {
      for (SecurityAgentInvestigationStepEntity item : entities) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public SecurityAgentInvestigationProcessLineage processes(
      List<SecurityAgentInvestigationLineageProcess> processes) {
    this.processes = processes;
    for (SecurityAgentInvestigationLineageProcess item : processes) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public SecurityAgentInvestigationProcessLineage addProcessesItem(
      SecurityAgentInvestigationLineageProcess processesItem) {
    this.processes.add(processesItem);
    this.unparsed |= processesItem.unparsed;
    return this;
  }

  /**
   * The processes in the tree.
   *
   * @return processes
   */
  @JsonProperty(JSON_PROPERTY_PROCESSES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SecurityAgentInvestigationLineageProcess> getProcesses() {
    return processes;
  }

  public void setProcesses(List<SecurityAgentInvestigationLineageProcess> processes) {
    this.processes = processes;
    if (processes != null) {
      for (SecurityAgentInvestigationLineageProcess item : processes) {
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
   * @return SecurityAgentInvestigationProcessLineage
   */
  @JsonAnySetter
  public SecurityAgentInvestigationProcessLineage putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityAgentInvestigationProcessLineage object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentInvestigationProcessLineage securityAgentInvestigationProcessLineage =
        (SecurityAgentInvestigationProcessLineage) o;
    return Objects.equals(this.entities, securityAgentInvestigationProcessLineage.entities)
        && Objects.equals(this.processes, securityAgentInvestigationProcessLineage.processes)
        && Objects.equals(
            this.additionalProperties,
            securityAgentInvestigationProcessLineage.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(entities, processes, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentInvestigationProcessLineage {\n");
    sb.append("    entities: ").append(toIndentedString(entities)).append("\n");
    sb.append("    processes: ").append(toIndentedString(processes)).append("\n");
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

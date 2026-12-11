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

/** The full analysis of a step and the entities it looked at. */
@JsonPropertyOrder({
  SecurityAgentInvestigationStepDetail.JSON_PROPERTY_ANALYSIS,
  SecurityAgentInvestigationStepDetail.JSON_PROPERTY_ENTITIES,
  SecurityAgentInvestigationStepDetail.JSON_PROPERTY_NAME
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentInvestigationStepDetail {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ANALYSIS = "analysis";
  private String analysis;

  public static final String JSON_PROPERTY_ENTITIES = "entities";
  private List<SecurityAgentInvestigationStepEntity> entities = null;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public SecurityAgentInvestigationStepDetail() {}

  @JsonCreator
  public SecurityAgentInvestigationStepDetail(
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name) {
    this.name = name;
  }

  public SecurityAgentInvestigationStepDetail analysis(String analysis) {
    this.analysis = analysis;
    return this;
  }

  /**
   * The step's full analysis. URLs and email addresses in it are rewritten so they can't be
   * clicked, such as <code>hxxps://example[.]com</code>.
   *
   * @return analysis
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ANALYSIS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAnalysis() {
    return analysis;
  }

  public void setAnalysis(String analysis) {
    this.analysis = analysis;
  }

  public SecurityAgentInvestigationStepDetail entities(
      List<SecurityAgentInvestigationStepEntity> entities) {
    this.entities = entities;
    if (entities != null) {
      for (SecurityAgentInvestigationStepEntity item : entities) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public SecurityAgentInvestigationStepDetail addEntitiesItem(
      SecurityAgentInvestigationStepEntity entitiesItem) {
    if (this.entities == null) {
      this.entities = new ArrayList<>();
    }
    this.entities.add(entitiesItem);
    this.unparsed |= entitiesItem.unparsed;
    return this;
  }

  /**
   * The entities the step looked at.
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

  public SecurityAgentInvestigationStepDetail name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the step, as in <code>steps</code>.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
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
   * @return SecurityAgentInvestigationStepDetail
   */
  @JsonAnySetter
  public SecurityAgentInvestigationStepDetail putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityAgentInvestigationStepDetail object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentInvestigationStepDetail securityAgentInvestigationStepDetail =
        (SecurityAgentInvestigationStepDetail) o;
    return Objects.equals(this.analysis, securityAgentInvestigationStepDetail.analysis)
        && Objects.equals(this.entities, securityAgentInvestigationStepDetail.entities)
        && Objects.equals(this.name, securityAgentInvestigationStepDetail.name)
        && Objects.equals(
            this.additionalProperties, securityAgentInvestigationStepDetail.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(analysis, entities, name, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentInvestigationStepDetail {\n");
    sb.append("    analysis: ").append(toIndentedString(analysis)).append("\n");
    sb.append("    entities: ").append(toIndentedString(entities)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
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

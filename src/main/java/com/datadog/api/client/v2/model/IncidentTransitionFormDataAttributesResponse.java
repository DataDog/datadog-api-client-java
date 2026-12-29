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
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Attributes of an incident transition form. */
@JsonPropertyOrder({
  IncidentTransitionFormDataAttributesResponse.JSON_PROPERTY_CREATED,
  IncidentTransitionFormDataAttributesResponse.JSON_PROPERTY_ELEMENTS,
  IncidentTransitionFormDataAttributesResponse.JSON_PROPERTY_INCIDENT_STATE,
  IncidentTransitionFormDataAttributesResponse.JSON_PROPERTY_MODIFIED
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IncidentTransitionFormDataAttributesResponse {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CREATED = "created";
  private OffsetDateTime created;

  public static final String JSON_PROPERTY_ELEMENTS = "elements";
  private List<IncidentTransitionFormElement> elements = new ArrayList<>();

  public static final String JSON_PROPERTY_INCIDENT_STATE = "incident_state";
  private String incidentState;

  public static final String JSON_PROPERTY_MODIFIED = "modified";
  private OffsetDateTime modified;

  public IncidentTransitionFormDataAttributesResponse() {}

  @JsonCreator
  public IncidentTransitionFormDataAttributesResponse(
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED) OffsetDateTime created,
      @JsonProperty(required = true, value = JSON_PROPERTY_ELEMENTS)
          List<IncidentTransitionFormElement> elements,
      @JsonProperty(required = true, value = JSON_PROPERTY_INCIDENT_STATE) String incidentState,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODIFIED) OffsetDateTime modified) {
    this.created = created;
    this.elements = elements;
    for (IncidentTransitionFormElement item : elements) {
      this.unparsed |= item.unparsed;
    }
    this.incidentState = incidentState;
    this.modified = modified;
  }

  public IncidentTransitionFormDataAttributesResponse created(OffsetDateTime created) {
    this.created = created;
    return this;
  }

  /**
   * Timestamp when the transition form was created.
   *
   * @return created
   */
  @JsonProperty(JSON_PROPERTY_CREATED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getCreated() {
    return created;
  }

  public void setCreated(OffsetDateTime created) {
    this.created = created;
  }

  public IncidentTransitionFormDataAttributesResponse elements(
      List<IncidentTransitionFormElement> elements) {
    this.elements = elements;
    for (IncidentTransitionFormElement item : elements) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public IncidentTransitionFormDataAttributesResponse addElementsItem(
      IncidentTransitionFormElement elementsItem) {
    this.elements.add(elementsItem);
    this.unparsed |= elementsItem.unparsed;
    return this;
  }

  /**
   * The inputs shown on the form, in display order. A form can have at most 25 elements, and each
   * object can appear only once.
   *
   * @return elements
   */
  @JsonProperty(JSON_PROPERTY_ELEMENTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<IncidentTransitionFormElement> getElements() {
    return elements;
  }

  public void setElements(List<IncidentTransitionFormElement> elements) {
    this.elements = elements;
    if (elements != null) {
      for (IncidentTransitionFormElement item : elements) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public IncidentTransitionFormDataAttributesResponse incidentState(String incidentState) {
    this.incidentState = incidentState;
    return this;
  }

  /**
   * The incident status that shows the form when an incident moves to it.
   *
   * @return incidentState
   */
  @JsonProperty(JSON_PROPERTY_INCIDENT_STATE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getIncidentState() {
    return incidentState;
  }

  public void setIncidentState(String incidentState) {
    this.incidentState = incidentState;
  }

  public IncidentTransitionFormDataAttributesResponse modified(OffsetDateTime modified) {
    this.modified = modified;
    return this;
  }

  /**
   * Timestamp when the transition form was last modified.
   *
   * @return modified
   */
  @JsonProperty(JSON_PROPERTY_MODIFIED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getModified() {
    return modified;
  }

  public void setModified(OffsetDateTime modified) {
    this.modified = modified;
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
   * @return IncidentTransitionFormDataAttributesResponse
   */
  @JsonAnySetter
  public IncidentTransitionFormDataAttributesResponse putAdditionalProperty(
      String key, Object value) {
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

  /** Return true if this IncidentTransitionFormDataAttributesResponse object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IncidentTransitionFormDataAttributesResponse incidentTransitionFormDataAttributesResponse =
        (IncidentTransitionFormDataAttributesResponse) o;
    return Objects.equals(this.created, incidentTransitionFormDataAttributesResponse.created)
        && Objects.equals(this.elements, incidentTransitionFormDataAttributesResponse.elements)
        && Objects.equals(
            this.incidentState, incidentTransitionFormDataAttributesResponse.incidentState)
        && Objects.equals(this.modified, incidentTransitionFormDataAttributesResponse.modified)
        && Objects.equals(
            this.additionalProperties,
            incidentTransitionFormDataAttributesResponse.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(created, elements, incidentState, modified, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IncidentTransitionFormDataAttributesResponse {\n");
    sb.append("    created: ").append(toIndentedString(created)).append("\n");
    sb.append("    elements: ").append(toIndentedString(elements)).append("\n");
    sb.append("    incidentState: ").append(toIndentedString(incidentState)).append("\n");
    sb.append("    modified: ").append(toIndentedString(modified)).append("\n");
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

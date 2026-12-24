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

/** An input that responders are prompted to fill in when the form is shown. */
@JsonPropertyOrder({
  IncidentTransitionFormElement.JSON_PROPERTY_ELEMENT_TYPE,
  IncidentTransitionFormElement.JSON_PROPERTY_OBJECT_ID,
  IncidentTransitionFormElement.JSON_PROPERTY_REQUIRED
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IncidentTransitionFormElement {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ELEMENT_TYPE = "element_type";
  private IncidentTransitionFormElementType elementType;

  public static final String JSON_PROPERTY_OBJECT_ID = "object_id";
  private String objectId;

  public static final String JSON_PROPERTY_REQUIRED = "required";
  private Boolean required;

  public IncidentTransitionFormElement() {}

  @JsonCreator
  public IncidentTransitionFormElement(
      @JsonProperty(required = true, value = JSON_PROPERTY_ELEMENT_TYPE)
          IncidentTransitionFormElementType elementType,
      @JsonProperty(required = true, value = JSON_PROPERTY_OBJECT_ID) String objectId,
      @JsonProperty(required = true, value = JSON_PROPERTY_REQUIRED) Boolean required) {
    this.elementType = elementType;
    this.unparsed |= !elementType.isValid();
    this.objectId = objectId;
    this.required = required;
  }

  public IncidentTransitionFormElement elementType(IncidentTransitionFormElementType elementType) {
    this.elementType = elementType;
    this.unparsed |= !elementType.isValid();
    return this;
  }

  /**
   * The kind of input the form element asks for. <code>user_defined_field</code> asks for the value
   * of an incident field; <code>responder_role</code> asks for a responder to fill a role.
   *
   * @return elementType
   */
  @JsonProperty(JSON_PROPERTY_ELEMENT_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public IncidentTransitionFormElementType getElementType() {
    return elementType;
  }

  public void setElementType(IncidentTransitionFormElementType elementType) {
    if (!elementType.isValid()) {
      this.unparsed = true;
    }
    this.elementType = elementType;
  }

  public IncidentTransitionFormElement objectId(String objectId) {
    this.objectId = objectId;
    return this;
  }

  /**
   * The ID of the object the element refers to: the ID of a user-defined field of the same incident
   * type for <code>user_defined_field</code> elements, or the ID of a user-defined or reserved role
   * for <code>responder_role</code> elements. Reserved fields such as <code>state</code> cannot be
   * used.
   *
   * @return objectId
   */
  @JsonProperty(JSON_PROPERTY_OBJECT_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getObjectId() {
    return objectId;
  }

  public void setObjectId(String objectId) {
    this.objectId = objectId;
  }

  public IncidentTransitionFormElement required(Boolean required) {
    this.required = required;
    return this;
  }

  /**
   * Whether responders must fill in the element before changing the incident status.
   *
   * @return required
   */
  @JsonProperty(JSON_PROPERTY_REQUIRED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getRequired() {
    return required;
  }

  public void setRequired(Boolean required) {
    this.required = required;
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
   * @return IncidentTransitionFormElement
   */
  @JsonAnySetter
  public IncidentTransitionFormElement putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IncidentTransitionFormElement object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IncidentTransitionFormElement incidentTransitionFormElement = (IncidentTransitionFormElement) o;
    return Objects.equals(this.elementType, incidentTransitionFormElement.elementType)
        && Objects.equals(this.objectId, incidentTransitionFormElement.objectId)
        && Objects.equals(this.required, incidentTransitionFormElement.required)
        && Objects.equals(
            this.additionalProperties, incidentTransitionFormElement.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(elementType, objectId, required, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IncidentTransitionFormElement {\n");
    sb.append("    elementType: ").append(toIndentedString(elementType)).append("\n");
    sb.append("    objectId: ").append(toIndentedString(objectId)).append("\n");
    sb.append("    required: ").append(toIndentedString(required)).append("\n");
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

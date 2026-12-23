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

/** JSON:API data payload for creating deployment gate evaluation feedback. */
@JsonPropertyOrder({
  CreateDeploymentGateEvaluationFeedbackData.JSON_PROPERTY_ATTRIBUTES,
  CreateDeploymentGateEvaluationFeedbackData.JSON_PROPERTY_ID,
  CreateDeploymentGateEvaluationFeedbackData.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CreateDeploymentGateEvaluationFeedbackData {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ATTRIBUTES = "attributes";
  private CreateDeploymentGateEvaluationFeedbackAttributes attributes;

  public static final String JSON_PROPERTY_ID = "id";
  private String id;

  public static final String JSON_PROPERTY_TYPE = "type";
  private DeploymentGateEvaluationFeedbackRequestDataType type =
      DeploymentGateEvaluationFeedbackRequestDataType.GATE_EVALUATION_FEEDBACK;

  public CreateDeploymentGateEvaluationFeedbackData() {}

  @JsonCreator
  public CreateDeploymentGateEvaluationFeedbackData(
      @JsonProperty(required = true, value = JSON_PROPERTY_ATTRIBUTES)
          CreateDeploymentGateEvaluationFeedbackAttributes attributes,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          DeploymentGateEvaluationFeedbackRequestDataType type) {
    this.attributes = attributes;
    this.unparsed |= attributes.unparsed;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public CreateDeploymentGateEvaluationFeedbackData attributes(
      CreateDeploymentGateEvaluationFeedbackAttributes attributes) {
    this.attributes = attributes;
    this.unparsed |= attributes.unparsed;
    return this;
  }

  /**
   * Attributes for creating feedback on a deployment gate evaluation or one of its rule
   * evaluations.
   *
   * @return attributes
   */
  @JsonProperty(JSON_PROPERTY_ATTRIBUTES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public CreateDeploymentGateEvaluationFeedbackAttributes getAttributes() {
    return attributes;
  }

  public void setAttributes(CreateDeploymentGateEvaluationFeedbackAttributes attributes) {
    this.attributes = attributes;
    if (attributes != null) {
      this.unparsed |= attributes.unparsed;
    }
  }

  public CreateDeploymentGateEvaluationFeedbackData id(String id) {
    this.id = id;
    return this;
  }

  /**
   * Optional client-supplied JSON:API resource identifier. Ignored by the server; a new UUID is
   * generated for the created feedback record.
   *
   * @return id
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public CreateDeploymentGateEvaluationFeedbackData type(
      DeploymentGateEvaluationFeedbackRequestDataType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * JSON:API type for creating deployment gate evaluation feedback.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public DeploymentGateEvaluationFeedbackRequestDataType getType() {
    return type;
  }

  public void setType(DeploymentGateEvaluationFeedbackRequestDataType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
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
   * @return CreateDeploymentGateEvaluationFeedbackData
   */
  @JsonAnySetter
  public CreateDeploymentGateEvaluationFeedbackData putAdditionalProperty(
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

  /** Return true if this CreateDeploymentGateEvaluationFeedbackData object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateDeploymentGateEvaluationFeedbackData createDeploymentGateEvaluationFeedbackData =
        (CreateDeploymentGateEvaluationFeedbackData) o;
    return Objects.equals(this.attributes, createDeploymentGateEvaluationFeedbackData.attributes)
        && Objects.equals(this.id, createDeploymentGateEvaluationFeedbackData.id)
        && Objects.equals(this.type, createDeploymentGateEvaluationFeedbackData.type)
        && Objects.equals(
            this.additionalProperties,
            createDeploymentGateEvaluationFeedbackData.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(attributes, id, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateDeploymentGateEvaluationFeedbackData {\n");
    sb.append("    attributes: ").append(toIndentedString(attributes)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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

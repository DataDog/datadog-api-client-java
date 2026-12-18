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

/** Holdout order resource object. */
@JsonPropertyOrder({
  ExperimentsUpdateExperimentHoldoutOrderV2RequestData.JSON_PROPERTY_ATTRIBUTES,
  ExperimentsUpdateExperimentHoldoutOrderV2RequestData.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ExperimentsUpdateExperimentHoldoutOrderV2RequestData {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ATTRIBUTES = "attributes";
  private ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes attributes;

  public static final String JSON_PROPERTY_TYPE = "type";
  private ExperimentsExperimentHoldoutOrderV2DTODataType type =
      ExperimentsExperimentHoldoutOrderV2DTODataType.EXPERIMENT_HOLDOUT_ORDERS;

  public ExperimentsUpdateExperimentHoldoutOrderV2RequestData() {}

  @JsonCreator
  public ExperimentsUpdateExperimentHoldoutOrderV2RequestData(
      @JsonProperty(required = true, value = JSON_PROPERTY_ATTRIBUTES)
          ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes attributes,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          ExperimentsExperimentHoldoutOrderV2DTODataType type) {
    this.attributes = attributes;
    this.unparsed |= attributes.unparsed;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public ExperimentsUpdateExperimentHoldoutOrderV2RequestData attributes(
      ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes attributes) {
    this.attributes = attributes;
    this.unparsed |= attributes.unparsed;
    return this;
  }

  /**
   * Complete ordered list of active managed selective holdout UUIDs.
   *
   * @return attributes
   */
  @JsonProperty(JSON_PROPERTY_ATTRIBUTES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes getAttributes() {
    return attributes;
  }

  public void setAttributes(
      ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes attributes) {
    this.attributes = attributes;
    if (attributes != null) {
      this.unparsed |= attributes.unparsed;
    }
  }

  public ExperimentsUpdateExperimentHoldoutOrderV2RequestData type(
      ExperimentsExperimentHoldoutOrderV2DTODataType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Experiment holdout order resource type.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ExperimentsExperimentHoldoutOrderV2DTODataType getType() {
    return type;
  }

  public void setType(ExperimentsExperimentHoldoutOrderV2DTODataType type) {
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
   * @return ExperimentsUpdateExperimentHoldoutOrderV2RequestData
   */
  @JsonAnySetter
  public ExperimentsUpdateExperimentHoldoutOrderV2RequestData putAdditionalProperty(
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

  /**
   * Return true if this ExperimentsUpdateExperimentHoldoutOrderV2RequestData object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ExperimentsUpdateExperimentHoldoutOrderV2RequestData
        experimentsUpdateExperimentHoldoutOrderV2RequestData =
            (ExperimentsUpdateExperimentHoldoutOrderV2RequestData) o;
    return Objects.equals(
            this.attributes, experimentsUpdateExperimentHoldoutOrderV2RequestData.attributes)
        && Objects.equals(this.type, experimentsUpdateExperimentHoldoutOrderV2RequestData.type)
        && Objects.equals(
            this.additionalProperties,
            experimentsUpdateExperimentHoldoutOrderV2RequestData.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(attributes, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ExperimentsUpdateExperimentHoldoutOrderV2RequestData {\n");
    sb.append("    attributes: ").append(toIndentedString(attributes)).append("\n");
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

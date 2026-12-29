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

/** Attributes for the steer investigation response. */
@JsonPropertyOrder({
  SteerInvestigationResponseDataAttributes.JSON_PROPERTY_STATUS,
  SteerInvestigationResponseDataAttributes.JSON_PROPERTY_STEER_REQUEST_UUID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SteerInvestigationResponseDataAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_STATUS = "status";
  private String status;

  public static final String JSON_PROPERTY_STEER_REQUEST_UUID = "steer_request_uuid";
  private String steerRequestUuid;

  public SteerInvestigationResponseDataAttributes() {}

  @JsonCreator
  public SteerInvestigationResponseDataAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS) String status,
      @JsonProperty(required = true, value = JSON_PROPERTY_STEER_REQUEST_UUID)
          String steerRequestUuid) {
    this.status = status;
    this.steerRequestUuid = steerRequestUuid;
  }

  public SteerInvestigationResponseDataAttributes status(String status) {
    this.status = status;
    return this;
  }

  /**
   * The processing status of the steering message when it was accepted.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public SteerInvestigationResponseDataAttributes steerRequestUuid(String steerRequestUuid) {
    this.steerRequestUuid = steerRequestUuid;
    return this;
  }

  /**
   * The unique identifier of the steering message.
   *
   * @return steerRequestUuid
   */
  @JsonProperty(JSON_PROPERTY_STEER_REQUEST_UUID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getSteerRequestUuid() {
    return steerRequestUuid;
  }

  public void setSteerRequestUuid(String steerRequestUuid) {
    this.steerRequestUuid = steerRequestUuid;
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
   * @return SteerInvestigationResponseDataAttributes
   */
  @JsonAnySetter
  public SteerInvestigationResponseDataAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SteerInvestigationResponseDataAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SteerInvestigationResponseDataAttributes steerInvestigationResponseDataAttributes =
        (SteerInvestigationResponseDataAttributes) o;
    return Objects.equals(this.status, steerInvestigationResponseDataAttributes.status)
        && Objects.equals(
            this.steerRequestUuid, steerInvestigationResponseDataAttributes.steerRequestUuid)
        && Objects.equals(
            this.additionalProperties,
            steerInvestigationResponseDataAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(status, steerRequestUuid, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SteerInvestigationResponseDataAttributes {\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    steerRequestUuid: ").append(toIndentedString(steerRequestUuid)).append("\n");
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

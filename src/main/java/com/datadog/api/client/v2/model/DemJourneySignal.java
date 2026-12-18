/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * A technical signal that contributes to the journey's health state. A configured association with
 * the journey doesn't guarantee that a signal appears in this response.
 */
@JsonPropertyOrder({
  DemJourneySignal.JSON_PROPERTY_DETAIL,
  DemJourneySignal.JSON_PROPERTY_SIGNAL_REF,
  DemJourneySignal.JSON_PROPERTY_SIGNAL_TYPE,
  DemJourneySignal.JSON_PROPERTY_STATUS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class DemJourneySignal {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DETAIL = "detail";
  private DemJourneySignalDetail detail;

  public static final String JSON_PROPERTY_SIGNAL_REF = "signal_ref";
  private String signalRef;

  public static final String JSON_PROPERTY_SIGNAL_TYPE = "signal_type";
  private String signalType;

  public static final String JSON_PROPERTY_STATUS = "status";
  private String status;

  public DemJourneySignal detail(DemJourneySignalDetail detail) {
    this.detail = detail;
    this.unparsed |= detail.unparsed;
    return this;
  }

  /**
   * Optional signal-specific details. Only details applicable to the signal type and available in
   * this response are populated.
   *
   * @return detail
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DETAIL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public DemJourneySignalDetail getDetail() {
    return detail;
  }

  public void setDetail(DemJourneySignalDetail detail) {
    this.detail = detail;
    if (detail != null) {
      this.unparsed |= detail.unparsed;
    }
  }

  public DemJourneySignal signalRef(String signalRef) {
    this.signalRef = signalRef;
    return this;
  }

  /**
   * The ID of the contributing SLO, not the ID of the related test, test suite, or RUM operation.
   *
   * @return signalRef
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SIGNAL_REF)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSignalRef() {
    return signalRef;
  }

  public void setSignalRef(String signalRef) {
    this.signalRef = signalRef;
  }

  public DemJourneySignal signalType(String signalType) {
    this.signalType = signalType;
    return this;
  }

  /**
   * The type of the contributing SLO, such as <code>test_suite_slo</code> or <code>operation_slo
   * </code>.
   *
   * @return signalType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SIGNAL_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSignalType() {
    return signalType;
  }

  public void setSignalType(String signalType) {
    this.signalType = signalType;
  }

  public DemJourneySignal status(String status) {
    this.status = status;
    return this;
  }

  /**
   * The evaluated status of this signal, such as <code>ok</code>. An unknown or no-data status
   * doesn't indicate an execution result or a specific cause.
   *
   * @return status
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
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
   * @return DemJourneySignal
   */
  @JsonAnySetter
  public DemJourneySignal putAdditionalProperty(String key, Object value) {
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

  /** Return true if this DemJourneySignal object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DemJourneySignal demJourneySignal = (DemJourneySignal) o;
    return Objects.equals(this.detail, demJourneySignal.detail)
        && Objects.equals(this.signalRef, demJourneySignal.signalRef)
        && Objects.equals(this.signalType, demJourneySignal.signalType)
        && Objects.equals(this.status, demJourneySignal.status)
        && Objects.equals(this.additionalProperties, demJourneySignal.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(detail, signalRef, signalType, status, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DemJourneySignal {\n");
    sb.append("    detail: ").append(toIndentedString(detail)).append("\n");
    sb.append("    signalRef: ").append(toIndentedString(signalRef)).append("\n");
    sb.append("    signalType: ").append(toIndentedString(signalType)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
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

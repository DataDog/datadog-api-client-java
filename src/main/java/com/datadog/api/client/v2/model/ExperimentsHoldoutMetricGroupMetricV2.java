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
import java.util.UUID;
import org.openapitools.jackson.nullable.JsonNullable;

/** Metric binding within an additional holdout metric group. */
@JsonPropertyOrder({
  ExperimentsHoldoutMetricGroupMetricV2.JSON_PROPERTY_GUARDRAIL_CUTOFF,
  ExperimentsHoldoutMetricGroupMetricV2.JSON_PROPERTY_METRIC_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ExperimentsHoldoutMetricGroupMetricV2 {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_GUARDRAIL_CUTOFF = "guardrail_cutoff";
  private JsonNullable<Double> guardrailCutoff = JsonNullable.<Double>undefined();

  public static final String JSON_PROPERTY_METRIC_ID = "metric_id";
  private UUID metricId;

  public ExperimentsHoldoutMetricGroupMetricV2() {}

  @JsonCreator
  public ExperimentsHoldoutMetricGroupMetricV2(
      @JsonProperty(required = true, value = JSON_PROPERTY_METRIC_ID) UUID metricId) {
    this.metricId = metricId;
  }

  public ExperimentsHoldoutMetricGroupMetricV2 guardrailCutoff(Double guardrailCutoff) {
    this.guardrailCutoff = JsonNullable.<Double>of(guardrailCutoff);
    return this;
  }

  /**
   * Optional guardrail cutoff threshold between 0 and 1. minimum: 0 maximum: 1
   *
   * @return guardrailCutoff
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Double getGuardrailCutoff() {
    return guardrailCutoff.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_GUARDRAIL_CUTOFF)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Double> getGuardrailCutoff_JsonNullable() {
    return guardrailCutoff;
  }

  @JsonProperty(JSON_PROPERTY_GUARDRAIL_CUTOFF)
  public void setGuardrailCutoff_JsonNullable(JsonNullable<Double> guardrailCutoff) {
    this.guardrailCutoff = guardrailCutoff;
  }

  public void setGuardrailCutoff(Double guardrailCutoff) {
    this.guardrailCutoff = JsonNullable.<Double>of(guardrailCutoff);
  }

  public ExperimentsHoldoutMetricGroupMetricV2 metricId(UUID metricId) {
    this.metricId = metricId;
    return this;
  }

  /**
   * UUID of the metric.
   *
   * @return metricId
   */
  @JsonProperty(JSON_PROPERTY_METRIC_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getMetricId() {
    return metricId;
  }

  public void setMetricId(UUID metricId) {
    this.metricId = metricId;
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
   * @return ExperimentsHoldoutMetricGroupMetricV2
   */
  @JsonAnySetter
  public ExperimentsHoldoutMetricGroupMetricV2 putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ExperimentsHoldoutMetricGroupMetricV2 object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ExperimentsHoldoutMetricGroupMetricV2 experimentsHoldoutMetricGroupMetricV2 =
        (ExperimentsHoldoutMetricGroupMetricV2) o;
    return Objects.equals(
            this.guardrailCutoff, experimentsHoldoutMetricGroupMetricV2.guardrailCutoff)
        && Objects.equals(this.metricId, experimentsHoldoutMetricGroupMetricV2.metricId)
        && Objects.equals(
            this.additionalProperties, experimentsHoldoutMetricGroupMetricV2.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(guardrailCutoff, metricId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ExperimentsHoldoutMetricGroupMetricV2 {\n");
    sb.append("    guardrailCutoff: ").append(toIndentedString(guardrailCutoff)).append("\n");
    sb.append("    metricId: ").append(toIndentedString(metricId)).append("\n");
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

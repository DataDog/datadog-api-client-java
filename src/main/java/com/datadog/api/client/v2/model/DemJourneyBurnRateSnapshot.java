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
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The stored SLO burn-rate snapshot, if available. This detail is returned when you get a single
 * journey and can be omitted from search results. An omitted numeric field doesn't mean the value
 * is zero.
 */
@JsonPropertyOrder({
  DemJourneyBurnRateSnapshot.JSON_PROPERTY_ERROR_BUDGET_CONSUMED,
  DemJourneyBurnRateSnapshot.JSON_PROPERTY_INDEXED_AT,
  DemJourneyBurnRateSnapshot.JSON_PROPERTY_TIMEFRAME,
  DemJourneyBurnRateSnapshot.JSON_PROPERTY_VALUE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class DemJourneyBurnRateSnapshot {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ERROR_BUDGET_CONSUMED = "error_budget_consumed";
  private Double errorBudgetConsumed;

  public static final String JSON_PROPERTY_INDEXED_AT = "indexed_at";
  private OffsetDateTime indexedAt;

  public static final String JSON_PROPERTY_TIMEFRAME = "timeframe";
  private String timeframe;

  public static final String JSON_PROPERTY_VALUE = "value";
  private Double value;

  public DemJourneyBurnRateSnapshot errorBudgetConsumed(Double errorBudgetConsumed) {
    this.errorBudgetConsumed = errorBudgetConsumed;
    return this;
  }

  /**
   * The percentage of the error budget consumed over the snapshot window. For example, <code>12.5
   * </code> means 12.5% of the budget is consumed. Values above 100 indicate that the budget is
   * exceeded.
   *
   * @return errorBudgetConsumed
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ERROR_BUDGET_CONSUMED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getErrorBudgetConsumed() {
    return errorBudgetConsumed;
  }

  public void setErrorBudgetConsumed(Double errorBudgetConsumed) {
    this.errorBudgetConsumed = errorBudgetConsumed;
  }

  public DemJourneyBurnRateSnapshot indexedAt(OffsetDateTime indexedAt) {
    this.indexedAt = indexedAt;
    return this;
  }

  /**
   * The time this snapshot was computed or stored, if available. Use this value to assess the
   * freshness of the snapshot, independent of the requested analysis window.
   *
   * @return indexedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INDEXED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getIndexedAt() {
    return indexedAt;
  }

  public void setIndexedAt(OffsetDateTime indexedAt) {
    this.indexedAt = indexedAt;
  }

  public DemJourneyBurnRateSnapshot timeframe(String timeframe) {
    this.timeframe = timeframe;
    return this;
  }

  /**
   * Window over which this burn rate and budget-consumed value were computed.
   *
   * @return timeframe
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TIMEFRAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTimeframe() {
    return timeframe;
  }

  public void setTimeframe(String timeframe) {
    this.timeframe = timeframe;
  }

  public DemJourneyBurnRateSnapshot value(Double value) {
    this.value = value;
    return this;
  }

  /**
   * The burn rate as a multiple of the sustainable error rate. A value of 1 means the error budget
   * is being consumed at exactly the sustainable rate. This value isn't a percentage of budget
   * consumed.
   *
   * @return value
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VALUE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getValue() {
    return value;
  }

  public void setValue(Double value) {
    this.value = value;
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
   * @return DemJourneyBurnRateSnapshot
   */
  @JsonAnySetter
  public DemJourneyBurnRateSnapshot putAdditionalProperty(String key, Object value) {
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

  /** Return true if this DemJourneyBurnRateSnapshot object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DemJourneyBurnRateSnapshot demJourneyBurnRateSnapshot = (DemJourneyBurnRateSnapshot) o;
    return Objects.equals(this.errorBudgetConsumed, demJourneyBurnRateSnapshot.errorBudgetConsumed)
        && Objects.equals(this.indexedAt, demJourneyBurnRateSnapshot.indexedAt)
        && Objects.equals(this.timeframe, demJourneyBurnRateSnapshot.timeframe)
        && Objects.equals(this.value, demJourneyBurnRateSnapshot.value)
        && Objects.equals(
            this.additionalProperties, demJourneyBurnRateSnapshot.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(errorBudgetConsumed, indexedAt, timeframe, value, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DemJourneyBurnRateSnapshot {\n");
    sb.append("    errorBudgetConsumed: ")
        .append(toIndentedString(errorBudgetConsumed))
        .append("\n");
    sb.append("    indexedAt: ").append(toIndentedString(indexedAt)).append("\n");
    sb.append("    timeframe: ").append(toIndentedString(timeframe)).append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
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

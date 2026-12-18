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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The current technical health of the journey, evaluated from its contributing signals. Technical
 * health is separate from journey conversion and observed user outcomes. An unknown or no-data
 * state doesn't indicate a specific cause.
 */
@JsonPropertyOrder({
  DemJourneyState.JSON_PROPERTY_KIND,
  DemJourneyState.JSON_PROPERTY_LAST_CHANGED_AT,
  DemJourneyState.JSON_PROPERTY_SIGNALS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class DemJourneyState {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_KIND = "kind";
  private String kind;

  public static final String JSON_PROPERTY_LAST_CHANGED_AT = "last_changed_at";
  private OffsetDateTime lastChangedAt;

  public static final String JSON_PROPERTY_SIGNALS = "signals";
  private List<DemJourneySignal> signals = null;

  public DemJourneyState kind(String kind) {
    this.kind = kind;
    return this;
  }

  /**
   * The overall technical health category of the journey, such as <code>good</code>. The list of
   * categories can expand, so don't treat unrecognized values as healthy.
   *
   * @return kind
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_KIND)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getKind() {
    return kind;
  }

  public void setKind(String kind) {
    this.kind = kind;
  }

  public DemJourneyState lastChangedAt(OffsetDateTime lastChangedAt) {
    this.lastChangedAt = lastChangedAt;
    return this;
  }

  /**
   * The time of the most recent change to the health category, if available. This value doesn't
   * reflect when each contributing metric was observed.
   *
   * @return lastChangedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LAST_CHANGED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getLastChangedAt() {
    return lastChangedAt;
  }

  public void setLastChangedAt(OffsetDateTime lastChangedAt) {
    this.lastChangedAt = lastChangedAt;
  }

  public DemJourneyState signals(List<DemJourneySignal> signals) {
    this.signals = signals;
    if (signals != null) {
      for (DemJourneySignal item : signals) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public DemJourneyState addSignalsItem(DemJourneySignal signalsItem) {
    if (this.signals == null) {
      this.signals = new ArrayList<>();
    }
    this.signals.add(signalsItem);
    this.unparsed |= signalsItem.unparsed;
    return this;
  }

  /**
   * The technical signals that contribute to this health state. This list doesn't include every
   * configured relationship and isn't a count of triggered monitors.
   *
   * @return signals
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SIGNALS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<DemJourneySignal> getSignals() {
    return signals;
  }

  public void setSignals(List<DemJourneySignal> signals) {
    this.signals = signals;
    if (signals != null) {
      for (DemJourneySignal item : signals) {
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
   * @return DemJourneyState
   */
  @JsonAnySetter
  public DemJourneyState putAdditionalProperty(String key, Object value) {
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

  /** Return true if this DemJourneyState object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DemJourneyState demJourneyState = (DemJourneyState) o;
    return Objects.equals(this.kind, demJourneyState.kind)
        && Objects.equals(this.lastChangedAt, demJourneyState.lastChangedAt)
        && Objects.equals(this.signals, demJourneyState.signals)
        && Objects.equals(this.additionalProperties, demJourneyState.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(kind, lastChangedAt, signals, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DemJourneyState {\n");
    sb.append("    kind: ").append(toIndentedString(kind)).append("\n");
    sb.append("    lastChangedAt: ").append(toIndentedString(lastChangedAt)).append("\n");
    sb.append("    signals: ").append(toIndentedString(signals)).append("\n");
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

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

/** Search and filter query settings. */
@JsonPropertyOrder({
  CSMThreatsAgentEventsQueryFilter.JSON_PROPERTY_FROM,
  CSMThreatsAgentEventsQueryFilter.JSON_PROPERTY_INCLUDE_INTERNAL_EVENTS,
  CSMThreatsAgentEventsQueryFilter.JSON_PROPERTY_QUERY,
  CSMThreatsAgentEventsQueryFilter.JSON_PROPERTY_TO
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CSMThreatsAgentEventsQueryFilter {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FROM = "from";
  private String from = "now-15m";

  public static final String JSON_PROPERTY_INCLUDE_INTERNAL_EVENTS = "include_internal_events";
  private Boolean includeInternalEvents = false;

  public static final String JSON_PROPERTY_QUERY = "query";
  private String query = "*";

  public static final String JSON_PROPERTY_TO = "to";
  private String to = "now";

  public CSMThreatsAgentEventsQueryFilter from(String from) {
    this.from = from;
    return this;
  }

  /**
   * Minimum time for the requested events. Supports ISO 8601 dates, date math, and timestamps in
   * milliseconds.
   *
   * @return from
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FROM)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getFrom() {
    return from;
  }

  public void setFrom(String from) {
    this.from = from;
  }

  public CSMThreatsAgentEventsQueryFilter includeInternalEvents(Boolean includeInternalEvents) {
    this.includeInternalEvents = includeInternalEvents;
    return this;
  }

  /**
   * Include internal agent events, such as heartbeats, rule set loads, self-tests, and activity
   * dumps. By default, internal events are excluded, matching the Agent Events explorer.
   *
   * @return includeInternalEvents
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INCLUDE_INTERNAL_EVENTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getIncludeInternalEvents() {
    return includeInternalEvents;
  }

  public void setIncludeInternalEvents(Boolean includeInternalEvents) {
    this.includeInternalEvents = includeInternalEvents;
  }

  public CSMThreatsAgentEventsQueryFilter query(String query) {
    this.query = query;
    return this;
  }

  /**
   * Search query following the event search syntax. The query is always scoped to Workload
   * Protection agent events.
   *
   * @return query
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_QUERY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getQuery() {
    return query;
  }

  public void setQuery(String query) {
    this.query = query;
  }

  public CSMThreatsAgentEventsQueryFilter to(String to) {
    this.to = to;
    return this;
  }

  /**
   * Maximum time for the requested events. Supports ISO 8601 dates, date math, and timestamps in
   * milliseconds.
   *
   * @return to
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TO)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTo() {
    return to;
  }

  public void setTo(String to) {
    this.to = to;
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
   * @return CSMThreatsAgentEventsQueryFilter
   */
  @JsonAnySetter
  public CSMThreatsAgentEventsQueryFilter putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CSMThreatsAgentEventsQueryFilter object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CSMThreatsAgentEventsQueryFilter csmThreatsAgentEventsQueryFilter =
        (CSMThreatsAgentEventsQueryFilter) o;
    return Objects.equals(this.from, csmThreatsAgentEventsQueryFilter.from)
        && Objects.equals(
            this.includeInternalEvents, csmThreatsAgentEventsQueryFilter.includeInternalEvents)
        && Objects.equals(this.query, csmThreatsAgentEventsQueryFilter.query)
        && Objects.equals(this.to, csmThreatsAgentEventsQueryFilter.to)
        && Objects.equals(
            this.additionalProperties, csmThreatsAgentEventsQueryFilter.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(from, includeInternalEvents, query, to, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CSMThreatsAgentEventsQueryFilter {\n");
    sb.append("    from: ").append(toIndentedString(from)).append("\n");
    sb.append("    includeInternalEvents: ")
        .append(toIndentedString(includeInternalEvents))
        .append("\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
    sb.append("    to: ").append(toIndentedString(to)).append("\n");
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

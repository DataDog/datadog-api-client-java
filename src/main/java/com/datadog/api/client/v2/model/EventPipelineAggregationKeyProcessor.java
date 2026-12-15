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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Use the aggregation key processor to set the aggregation key of an event, which groups related
 * events together, from the values of up to five event attributes or tags.
 *
 * <p><strong>Notes</strong>:
 *
 * <ul>
 *   <li>The values of the sources are sorted, joined and hashed, so the order of the sources does
 *       not matter.
 *   <li>When none of the sources has a value, the event is left unchanged.
 *   <li>The event's source is added to the key unless <code>@evt.source_id</code> is one of the
 *       sources.
 *   <li>Alert events are skipped.
 * </ul>
 */
@JsonPropertyOrder({
  EventPipelineAggregationKeyProcessor.JSON_PROPERTY_IS_ENABLED,
  EventPipelineAggregationKeyProcessor.JSON_PROPERTY_NAME,
  EventPipelineAggregationKeyProcessor.JSON_PROPERTY_OVERWRITE_EXISTING,
  EventPipelineAggregationKeyProcessor.JSON_PROPERTY_SOURCES,
  EventPipelineAggregationKeyProcessor.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class EventPipelineAggregationKeyProcessor {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_IS_ENABLED = "is_enabled";
  private Boolean isEnabled = false;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_OVERWRITE_EXISTING = "overwrite_existing";
  private Boolean overwriteExisting = false;

  public static final String JSON_PROPERTY_SOURCES = "sources";
  private List<String> sources = new ArrayList<>();

  public static final String JSON_PROPERTY_TYPE = "type";
  private EventPipelineAggregationKeyProcessorType type =
      EventPipelineAggregationKeyProcessorType.AGGREGATION_KEY_PROCESSOR;

  public EventPipelineAggregationKeyProcessor() {}

  @JsonCreator
  public EventPipelineAggregationKeyProcessor(
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCES) List<String> sources,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          EventPipelineAggregationKeyProcessorType type) {
    this.sources = sources;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public EventPipelineAggregationKeyProcessor isEnabled(Boolean isEnabled) {
    this.isEnabled = isEnabled;
    return this;
  }

  /**
   * Whether or not the processor is enabled.
   *
   * @return isEnabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IS_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getIsEnabled() {
    return isEnabled;
  }

  public void setIsEnabled(Boolean isEnabled) {
    this.isEnabled = isEnabled;
  }

  public EventPipelineAggregationKeyProcessor name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the processor.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public EventPipelineAggregationKeyProcessor overwriteExisting(Boolean overwriteExisting) {
    this.overwriteExisting = overwriteExisting;
    return this;
  }

  /**
   * If <code>true</code>, replaces an aggregation key the event already has. If <code>false</code>,
   * leaves events that already have an aggregation key unchanged.
   *
   * @return overwriteExisting
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OVERWRITE_EXISTING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getOverwriteExisting() {
    return overwriteExisting;
  }

  public void setOverwriteExisting(Boolean overwriteExisting) {
    this.overwriteExisting = overwriteExisting;
  }

  public EventPipelineAggregationKeyProcessor sources(List<String> sources) {
    this.sources = sources;
    return this;
  }

  public EventPipelineAggregationKeyProcessor addSourcesItem(String sourcesItem) {
    this.sources.add(sourcesItem);
    return this;
  }

  /**
   * Event attributes and tags whose values are hashed into the aggregation key. Prefix a value with
   * <code>@</code> to use an event attribute (for example <code>@check.name</code>); any other
   * value is a tag key (for example <code>host</code>). Between 1 and 5 sources are accepted.
   *
   * @return sources
   */
  @JsonProperty(JSON_PROPERTY_SOURCES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getSources() {
    return sources;
  }

  public void setSources(List<String> sources) {
    this.sources = sources;
  }

  public EventPipelineAggregationKeyProcessor type(EventPipelineAggregationKeyProcessorType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Type of aggregation key processor.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public EventPipelineAggregationKeyProcessorType getType() {
    return type;
  }

  public void setType(EventPipelineAggregationKeyProcessorType type) {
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
   * @return EventPipelineAggregationKeyProcessor
   */
  @JsonAnySetter
  public EventPipelineAggregationKeyProcessor putAdditionalProperty(String key, Object value) {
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

  /** Return true if this EventPipelineAggregationKeyProcessor object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EventPipelineAggregationKeyProcessor eventPipelineAggregationKeyProcessor =
        (EventPipelineAggregationKeyProcessor) o;
    return Objects.equals(this.isEnabled, eventPipelineAggregationKeyProcessor.isEnabled)
        && Objects.equals(this.name, eventPipelineAggregationKeyProcessor.name)
        && Objects.equals(
            this.overwriteExisting, eventPipelineAggregationKeyProcessor.overwriteExisting)
        && Objects.equals(this.sources, eventPipelineAggregationKeyProcessor.sources)
        && Objects.equals(this.type, eventPipelineAggregationKeyProcessor.type)
        && Objects.equals(
            this.additionalProperties, eventPipelineAggregationKeyProcessor.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(isEnabled, name, overwriteExisting, sources, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EventPipelineAggregationKeyProcessor {\n");
    sb.append("    isEnabled: ").append(toIndentedString(isEnabled)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    overwriteExisting: ").append(toIndentedString(overwriteExisting)).append("\n");
    sb.append("    sources: ").append(toIndentedString(sources)).append("\n");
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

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
 * Use this processor if you want to assign some attributes as the official status.
 *
 * <p>Each incoming status value is mapped as follows.
 *
 * <ul>
 *   <li>Integers from 0 to 7 map to the Syslog severity standards
 *   <li>Strings beginning with <code>emerg</code> or f (case-insensitive) map to <code>emerg</code>
 *       (0)
 *   <li>Strings beginning with <code>a</code> (case-insensitive) map to <code>alert</code> (1)
 *   <li>Strings beginning with <code>c</code> (case-insensitive) map to <code>critical</code> (2)
 *   <li>Strings beginning with <code>err</code> (case-insensitive) map to <code>error</code> (3)
 *   <li>Strings beginning with <code>w</code> (case-insensitive) map to <code>warning</code> (4)
 *   <li>Strings beginning with <code>n</code> (case-insensitive) map to <code>notice</code> (5)
 *   <li>Strings beginning with <code>i</code> (case-insensitive) map to <code>info</code> (6)
 *   <li>Strings beginning with <code>d</code>, <code>trace</code> or <code>verbose</code>
 *       (case-insensitive) map to <code>debug</code> (7)
 *   <li>Strings beginning with <code>o</code> or matching <code>OK</code> or <code>Success</code>
 *       (case-insensitive) map to OK
 *   <li>All others map to <code>info</code> (6)
 * </ul>
 *
 * <p><strong>Note:</strong> If multiple status remapper processors can be applied to a given event,
 * only the first one (according to the pipelines order) is taken into account.
 */
@JsonPropertyOrder({
  EventPipelineStatusRemapper.JSON_PROPERTY_IS_ENABLED,
  EventPipelineStatusRemapper.JSON_PROPERTY_NAME,
  EventPipelineStatusRemapper.JSON_PROPERTY_SOURCES,
  EventPipelineStatusRemapper.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class EventPipelineStatusRemapper {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_IS_ENABLED = "is_enabled";
  private Boolean isEnabled = false;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SOURCES = "sources";
  private List<String> sources = new ArrayList<>();

  public static final String JSON_PROPERTY_TYPE = "type";
  private EventPipelineStatusRemapperType type = EventPipelineStatusRemapperType.STATUS_REMAPPER;

  public EventPipelineStatusRemapper() {}

  @JsonCreator
  public EventPipelineStatusRemapper(
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCES) List<String> sources,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          EventPipelineStatusRemapperType type) {
    this.sources = sources;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public EventPipelineStatusRemapper isEnabled(Boolean isEnabled) {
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

  public EventPipelineStatusRemapper name(String name) {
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

  public EventPipelineStatusRemapper sources(List<String> sources) {
    this.sources = sources;
    return this;
  }

  public EventPipelineStatusRemapper addSourcesItem(String sourcesItem) {
    this.sources.add(sourcesItem);
    return this;
  }

  /**
   * Array of source attributes.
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

  public EventPipelineStatusRemapper type(EventPipelineStatusRemapperType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Type of status remapper.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public EventPipelineStatusRemapperType getType() {
    return type;
  }

  public void setType(EventPipelineStatusRemapperType type) {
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
   * @return EventPipelineStatusRemapper
   */
  @JsonAnySetter
  public EventPipelineStatusRemapper putAdditionalProperty(String key, Object value) {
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

  /** Return true if this EventPipelineStatusRemapper object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EventPipelineStatusRemapper eventPipelineStatusRemapper = (EventPipelineStatusRemapper) o;
    return Objects.equals(this.isEnabled, eventPipelineStatusRemapper.isEnabled)
        && Objects.equals(this.name, eventPipelineStatusRemapper.name)
        && Objects.equals(this.sources, eventPipelineStatusRemapper.sources)
        && Objects.equals(this.type, eventPipelineStatusRemapper.type)
        && Objects.equals(
            this.additionalProperties, eventPipelineStatusRemapper.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(isEnabled, name, sources, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EventPipelineStatusRemapper {\n");
    sb.append("    isEnabled: ").append(toIndentedString(isEnabled)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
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

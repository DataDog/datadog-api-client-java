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

/** Attributes of an event pipeline. */
@JsonPropertyOrder({
  EventPipelineAttributes.JSON_PROPERTY_DESCRIPTION,
  EventPipelineAttributes.JSON_PROPERTY_FILTER,
  EventPipelineAttributes.JSON_PROPERTY_IS_ENABLED,
  EventPipelineAttributes.JSON_PROPERTY_IS_READ_ONLY,
  EventPipelineAttributes.JSON_PROPERTY_NAME,
  EventPipelineAttributes.JSON_PROPERTY_PROCESSORS,
  EventPipelineAttributes.JSON_PROPERTY_TAGS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class EventPipelineAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_FILTER = "filter";
  private EventPipelineFilter filter;

  public static final String JSON_PROPERTY_IS_ENABLED = "is_enabled";
  private Boolean isEnabled;

  public static final String JSON_PROPERTY_IS_READ_ONLY = "is_read_only";
  private Boolean isReadOnly;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_PROCESSORS = "processors";
  private List<EventPipelineProcessor> processors = new ArrayList<>();

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = new ArrayList<>();

  public EventPipelineAttributes() {}

  @JsonCreator
  public EventPipelineAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_DESCRIPTION) String description,
      @JsonProperty(required = true, value = JSON_PROPERTY_FILTER) EventPipelineFilter filter,
      @JsonProperty(required = true, value = JSON_PROPERTY_IS_ENABLED) Boolean isEnabled,
      @JsonProperty(required = true, value = JSON_PROPERTY_IS_READ_ONLY) Boolean isReadOnly,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_PROCESSORS)
          List<EventPipelineProcessor> processors,
      @JsonProperty(required = true, value = JSON_PROPERTY_TAGS) List<String> tags) {
    this.description = description;
    this.filter = filter;
    this.unparsed |= filter.unparsed;
    this.isEnabled = isEnabled;
    this.isReadOnly = isReadOnly;
    this.name = name;
    this.processors = processors;
    for (EventPipelineProcessor item : processors) {
      this.unparsed |= item.unparsed;
    }
    this.tags = tags;
  }

  public EventPipelineAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * A description of the pipeline.
   *
   * @return description
   */
  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public EventPipelineAttributes filter(EventPipelineFilter filter) {
    this.filter = filter;
    this.unparsed |= filter.unparsed;
    return this;
  }

  /**
   * Filter that selects the events a pipeline or category applies to.
   *
   * @return filter
   */
  @JsonProperty(JSON_PROPERTY_FILTER)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public EventPipelineFilter getFilter() {
    return filter;
  }

  public void setFilter(EventPipelineFilter filter) {
    this.filter = filter;
    if (filter != null) {
      this.unparsed |= filter.unparsed;
    }
  }

  public EventPipelineAttributes isEnabled(Boolean isEnabled) {
    this.isEnabled = isEnabled;
    return this;
  }

  /**
   * Whether or not the pipeline is enabled.
   *
   * @return isEnabled
   */
  @JsonProperty(JSON_PROPERTY_IS_ENABLED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsEnabled() {
    return isEnabled;
  }

  public void setIsEnabled(Boolean isEnabled) {
    this.isEnabled = isEnabled;
  }

  public EventPipelineAttributes isReadOnly(Boolean isReadOnly) {
    this.isReadOnly = isReadOnly;
    return this;
  }

  /**
   * Whether the pipeline is a read-only integration pipeline managed by Datadog. Read-only
   * pipelines can be reordered, but updating or deleting them returns 403.
   *
   * @return isReadOnly
   */
  @JsonProperty(JSON_PROPERTY_IS_READ_ONLY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsReadOnly() {
    return isReadOnly;
  }

  public void setIsReadOnly(Boolean isReadOnly) {
    this.isReadOnly = isReadOnly;
  }

  public EventPipelineAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the pipeline.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public EventPipelineAttributes processors(List<EventPipelineProcessor> processors) {
    this.processors = processors;
    for (EventPipelineProcessor item : processors) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public EventPipelineAttributes addProcessorsItem(EventPipelineProcessor processorsItem) {
    this.processors.add(processorsItem);
    this.unparsed |= processorsItem.unparsed;
    return this;
  }

  /**
   * Ordered list of processors in this pipeline. Processors run in the order listed.
   *
   * @return processors
   */
  @JsonProperty(JSON_PROPERTY_PROCESSORS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<EventPipelineProcessor> getProcessors() {
    return processors;
  }

  public void setProcessors(List<EventPipelineProcessor> processors) {
    this.processors = processors;
    if (processors != null) {
      for (EventPipelineProcessor item : processors) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public EventPipelineAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public EventPipelineAttributes addTagsItem(String tagsItem) {
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * A list of tags associated with the pipeline.
   *
   * @return tags
   */
  @JsonProperty(JSON_PROPERTY_TAGS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getTags() {
    return tags;
  }

  public void setTags(List<String> tags) {
    this.tags = tags;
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
   * @return EventPipelineAttributes
   */
  @JsonAnySetter
  public EventPipelineAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this EventPipelineAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EventPipelineAttributes eventPipelineAttributes = (EventPipelineAttributes) o;
    return Objects.equals(this.description, eventPipelineAttributes.description)
        && Objects.equals(this.filter, eventPipelineAttributes.filter)
        && Objects.equals(this.isEnabled, eventPipelineAttributes.isEnabled)
        && Objects.equals(this.isReadOnly, eventPipelineAttributes.isReadOnly)
        && Objects.equals(this.name, eventPipelineAttributes.name)
        && Objects.equals(this.processors, eventPipelineAttributes.processors)
        && Objects.equals(this.tags, eventPipelineAttributes.tags)
        && Objects.equals(this.additionalProperties, eventPipelineAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        description, filter, isEnabled, isReadOnly, name, processors, tags, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EventPipelineAttributes {\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    filter: ").append(toIndentedString(filter)).append("\n");
    sb.append("    isEnabled: ").append(toIndentedString(isEnabled)).append("\n");
    sb.append("    isReadOnly: ").append(toIndentedString(isReadOnly)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    processors: ").append(toIndentedString(processors)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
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

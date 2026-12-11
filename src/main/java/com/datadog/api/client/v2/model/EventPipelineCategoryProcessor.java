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
 * Use the category processor to add a new attribute (without spaces or special characters in the
 * new attribute name) to an event matching a provided search query. Use categories to create groups
 * for an analytical view.
 *
 * <p><strong>Notes</strong>:
 *
 * <ul>
 *   <li>The query can be done on any event attribute or tag, whether it is a facet or not.
 *       Wildcards can also be used inside your query.
 *   <li>Once the event has matched one of the processor queries, it stops. Make sure they are
 *       properly ordered in case an event could match several queries.
 *   <li>The names of the categories must be unique.
 * </ul>
 */
@JsonPropertyOrder({
  EventPipelineCategoryProcessor.JSON_PROPERTY_CATEGORIES,
  EventPipelineCategoryProcessor.JSON_PROPERTY_IS_ENABLED,
  EventPipelineCategoryProcessor.JSON_PROPERTY_NAME,
  EventPipelineCategoryProcessor.JSON_PROPERTY_TARGET,
  EventPipelineCategoryProcessor.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class EventPipelineCategoryProcessor {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CATEGORIES = "categories";
  private List<EventPipelineCategoryProcessorCategory> categories = new ArrayList<>();

  public static final String JSON_PROPERTY_IS_ENABLED = "is_enabled";
  private Boolean isEnabled = false;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_TARGET = "target";
  private String target;

  public static final String JSON_PROPERTY_TYPE = "type";
  private EventPipelineCategoryProcessorType type =
      EventPipelineCategoryProcessorType.CATEGORY_PROCESSOR;

  public EventPipelineCategoryProcessor() {}

  @JsonCreator
  public EventPipelineCategoryProcessor(
      @JsonProperty(required = true, value = JSON_PROPERTY_CATEGORIES)
          List<EventPipelineCategoryProcessorCategory> categories,
      @JsonProperty(required = true, value = JSON_PROPERTY_TARGET) String target,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          EventPipelineCategoryProcessorType type) {
    this.categories = categories;
    for (EventPipelineCategoryProcessorCategory item : categories) {
      this.unparsed |= item.unparsed;
    }
    this.target = target;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public EventPipelineCategoryProcessor categories(
      List<EventPipelineCategoryProcessorCategory> categories) {
    this.categories = categories;
    for (EventPipelineCategoryProcessorCategory item : categories) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public EventPipelineCategoryProcessor addCategoriesItem(
      EventPipelineCategoryProcessorCategory categoriesItem) {
    this.categories.add(categoriesItem);
    this.unparsed |= categoriesItem.unparsed;
    return this;
  }

  /**
   * Array of categories, each with a filter and the <code>name</code> value to assign to events
   * that match it.
   *
   * @return categories
   */
  @JsonProperty(JSON_PROPERTY_CATEGORIES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<EventPipelineCategoryProcessorCategory> getCategories() {
    return categories;
  }

  public void setCategories(List<EventPipelineCategoryProcessorCategory> categories) {
    this.categories = categories;
    if (categories != null) {
      for (EventPipelineCategoryProcessorCategory item : categories) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public EventPipelineCategoryProcessor isEnabled(Boolean isEnabled) {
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

  public EventPipelineCategoryProcessor name(String name) {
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

  public EventPipelineCategoryProcessor target(String target) {
    this.target = target;
    return this;
  }

  /**
   * Name of the target attribute whose value is defined by the matching category.
   *
   * @return target
   */
  @JsonProperty(JSON_PROPERTY_TARGET)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getTarget() {
    return target;
  }

  public void setTarget(String target) {
    this.target = target;
  }

  public EventPipelineCategoryProcessor type(EventPipelineCategoryProcessorType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Type of category processor.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public EventPipelineCategoryProcessorType getType() {
    return type;
  }

  public void setType(EventPipelineCategoryProcessorType type) {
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
   * @return EventPipelineCategoryProcessor
   */
  @JsonAnySetter
  public EventPipelineCategoryProcessor putAdditionalProperty(String key, Object value) {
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

  /** Return true if this EventPipelineCategoryProcessor object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EventPipelineCategoryProcessor eventPipelineCategoryProcessor =
        (EventPipelineCategoryProcessor) o;
    return Objects.equals(this.categories, eventPipelineCategoryProcessor.categories)
        && Objects.equals(this.isEnabled, eventPipelineCategoryProcessor.isEnabled)
        && Objects.equals(this.name, eventPipelineCategoryProcessor.name)
        && Objects.equals(this.target, eventPipelineCategoryProcessor.target)
        && Objects.equals(this.type, eventPipelineCategoryProcessor.type)
        && Objects.equals(
            this.additionalProperties, eventPipelineCategoryProcessor.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(categories, isEnabled, name, target, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EventPipelineCategoryProcessor {\n");
    sb.append("    categories: ").append(toIndentedString(categories)).append("\n");
    sb.append("    isEnabled: ").append(toIndentedString(isEnabled)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    target: ").append(toIndentedString(target)).append("\n");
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

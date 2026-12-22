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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Server filtering rule update attributes. */
@JsonPropertyOrder({
  MetricServerFilteringRuleUpdateAttributes.JSON_PROPERTY_ENTRIES_TO_ADD,
  MetricServerFilteringRuleUpdateAttributes.JSON_PROPERTY_ENTRIES_TO_REMOVE,
  MetricServerFilteringRuleUpdateAttributes.JSON_PROPERTY_NAME
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MetricServerFilteringRuleUpdateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ENTRIES_TO_ADD = "entries_to_add";
  private List<MetricServerFilteringEntryInput> entriesToAdd = null;

  public static final String JSON_PROPERTY_ENTRIES_TO_REMOVE = "entries_to_remove";
  private List<MetricServerFilteringEntryInput> entriesToRemove = null;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public MetricServerFilteringRuleUpdateAttributes entriesToAdd(
      List<MetricServerFilteringEntryInput> entriesToAdd) {
    this.entriesToAdd = entriesToAdd;
    if (entriesToAdd != null) {
      for (MetricServerFilteringEntryInput item : entriesToAdd) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public MetricServerFilteringRuleUpdateAttributes addEntriesToAddItem(
      MetricServerFilteringEntryInput entriesToAddItem) {
    if (this.entriesToAdd == null) {
      this.entriesToAdd = new ArrayList<>();
    }
    this.entriesToAdd.add(entriesToAddItem);
    this.unparsed |= entriesToAddItem.unparsed;
    return this;
  }

  /**
   * Entries to add.
   *
   * @return entriesToAdd
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENTRIES_TO_ADD)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<MetricServerFilteringEntryInput> getEntriesToAdd() {
    return entriesToAdd;
  }

  public void setEntriesToAdd(List<MetricServerFilteringEntryInput> entriesToAdd) {
    this.entriesToAdd = entriesToAdd;
    if (entriesToAdd != null) {
      for (MetricServerFilteringEntryInput item : entriesToAdd) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public MetricServerFilteringRuleUpdateAttributes entriesToRemove(
      List<MetricServerFilteringEntryInput> entriesToRemove) {
    this.entriesToRemove = entriesToRemove;
    if (entriesToRemove != null) {
      for (MetricServerFilteringEntryInput item : entriesToRemove) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public MetricServerFilteringRuleUpdateAttributes addEntriesToRemoveItem(
      MetricServerFilteringEntryInput entriesToRemoveItem) {
    if (this.entriesToRemove == null) {
      this.entriesToRemove = new ArrayList<>();
    }
    this.entriesToRemove.add(entriesToRemoveItem);
    this.unparsed |= entriesToRemoveItem.unparsed;
    return this;
  }

  /**
   * Entries to remove.
   *
   * @return entriesToRemove
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENTRIES_TO_REMOVE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<MetricServerFilteringEntryInput> getEntriesToRemove() {
    return entriesToRemove;
  }

  public void setEntriesToRemove(List<MetricServerFilteringEntryInput> entriesToRemove) {
    this.entriesToRemove = entriesToRemove;
    if (entriesToRemove != null) {
      for (MetricServerFilteringEntryInput item : entriesToRemove) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public MetricServerFilteringRuleUpdateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the filtering rule.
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
   * @return MetricServerFilteringRuleUpdateAttributes
   */
  @JsonAnySetter
  public MetricServerFilteringRuleUpdateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this MetricServerFilteringRuleUpdateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MetricServerFilteringRuleUpdateAttributes metricServerFilteringRuleUpdateAttributes =
        (MetricServerFilteringRuleUpdateAttributes) o;
    return Objects.equals(this.entriesToAdd, metricServerFilteringRuleUpdateAttributes.entriesToAdd)
        && Objects.equals(
            this.entriesToRemove, metricServerFilteringRuleUpdateAttributes.entriesToRemove)
        && Objects.equals(this.name, metricServerFilteringRuleUpdateAttributes.name)
        && Objects.equals(
            this.additionalProperties,
            metricServerFilteringRuleUpdateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(entriesToAdd, entriesToRemove, name, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MetricServerFilteringRuleUpdateAttributes {\n");
    sb.append("    entriesToAdd: ").append(toIndentedString(entriesToAdd)).append("\n");
    sb.append("    entriesToRemove: ").append(toIndentedString(entriesToRemove)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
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

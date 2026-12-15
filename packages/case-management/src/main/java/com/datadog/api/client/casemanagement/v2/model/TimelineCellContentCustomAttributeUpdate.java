/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.casemanagement.v2.model;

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

/** The content of a <code>CUSTOM_ATTRIBUTE_UPDATED</code> timeline cell. */
@JsonPropertyOrder({
  TimelineCellContentCustomAttributeUpdate.JSON_PROPERTY_CURRENT,
  TimelineCellContentCustomAttributeUpdate.JSON_PROPERTY_DISPLAY_NAME,
  TimelineCellContentCustomAttributeUpdate.JSON_PROPERTY_IS_MULTI,
  TimelineCellContentCustomAttributeUpdate.JSON_PROPERTY_PREVIOUS,
  TimelineCellContentCustomAttributeUpdate.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class TimelineCellContentCustomAttributeUpdate {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CURRENT = "current";
  private Object current = null;

  public static final String JSON_PROPERTY_DISPLAY_NAME = "display_name";
  private String displayName;

  public static final String JSON_PROPERTY_IS_MULTI = "is_multi";
  private Boolean isMulti;

  public static final String JSON_PROPERTY_PREVIOUS = "previous";
  private Object previous = null;

  public static final String JSON_PROPERTY_TYPE = "type";
  private String type;

  public TimelineCellContentCustomAttributeUpdate() {}

  @JsonCreator
  public TimelineCellContentCustomAttributeUpdate(
      @JsonProperty(required = true, value = JSON_PROPERTY_DISPLAY_NAME) String displayName) {
    this.displayName = displayName;
  }

  public TimelineCellContentCustomAttributeUpdate current(Object current) {
    this.current = current;
    return this;
  }

  /**
   * The value of the custom attribute after the change.
   *
   * @return current
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CURRENT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Object getCurrent() {
    return current;
  }

  public void setCurrent(Object current) {
    this.current = current;
  }

  public TimelineCellContentCustomAttributeUpdate displayName(String displayName) {
    this.displayName = displayName;
    return this;
  }

  /**
   * The display name of the custom attribute that changed.
   *
   * @return displayName
   */
  @JsonProperty(JSON_PROPERTY_DISPLAY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDisplayName() {
    return displayName;
  }

  public void setDisplayName(String displayName) {
    this.displayName = displayName;
  }

  public TimelineCellContentCustomAttributeUpdate isMulti(Boolean isMulti) {
    this.isMulti = isMulti;
    return this;
  }

  /**
   * Whether the custom attribute holds multiple values.
   *
   * @return isMulti
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IS_MULTI)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getIsMulti() {
    return isMulti;
  }

  public void setIsMulti(Boolean isMulti) {
    this.isMulti = isMulti;
  }

  public TimelineCellContentCustomAttributeUpdate previous(Object previous) {
    this.previous = previous;
    return this;
  }

  /**
   * The value of the custom attribute before the change.
   *
   * @return previous
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PREVIOUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Object getPrevious() {
    return previous;
  }

  public void setPrevious(Object previous) {
    this.previous = previous;
  }

  public TimelineCellContentCustomAttributeUpdate type(String type) {
    this.type = type;
    return this;
  }

  /**
   * The type of the custom attribute, for example <code>TEXT</code>, <code>NUMBER</code>, <code>
   * SELECT</code>, <code>USER</code>, <code>URL</code> or <code>DATE</code>.
   *
   * @return type
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getType() {
    return type;
  }

  public void setType(String type) {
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
   * @return TimelineCellContentCustomAttributeUpdate
   */
  @JsonAnySetter
  public TimelineCellContentCustomAttributeUpdate putAdditionalProperty(String key, Object value) {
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

  /** Return true if this TimelineCellContentCustomAttributeUpdate object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TimelineCellContentCustomAttributeUpdate timelineCellContentCustomAttributeUpdate =
        (TimelineCellContentCustomAttributeUpdate) o;
    return Objects.equals(this.current, timelineCellContentCustomAttributeUpdate.current)
        && Objects.equals(this.displayName, timelineCellContentCustomAttributeUpdate.displayName)
        && Objects.equals(this.isMulti, timelineCellContentCustomAttributeUpdate.isMulti)
        && Objects.equals(this.previous, timelineCellContentCustomAttributeUpdate.previous)
        && Objects.equals(this.type, timelineCellContentCustomAttributeUpdate.type)
        && Objects.equals(
            this.additionalProperties,
            timelineCellContentCustomAttributeUpdate.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(current, displayName, isMulti, previous, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TimelineCellContentCustomAttributeUpdate {\n");
    sb.append("    current: ").append(toIndentedString(current)).append("\n");
    sb.append("    displayName: ").append(toIndentedString(displayName)).append("\n");
    sb.append("    isMulti: ").append(toIndentedString(isMulti)).append("\n");
    sb.append("    previous: ").append(toIndentedString(previous)).append("\n");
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

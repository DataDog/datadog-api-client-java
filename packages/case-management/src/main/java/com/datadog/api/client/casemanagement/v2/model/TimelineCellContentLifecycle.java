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

/**
 * The content of a <code>CASE_LIFECYCLE</code> timeline cell. A <code>field</code> of <code>
 * status_name</code> is a status change.
 */
@JsonPropertyOrder({
  TimelineCellContentLifecycle.JSON_PROPERTY_FIELD,
  TimelineCellContentLifecycle.JSON_PROPERTY_MAINTENANCE_WINDOW_NAME,
  TimelineCellContentLifecycle.JSON_PROPERTY_VALUE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class TimelineCellContentLifecycle {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FIELD = "field";
  private String field;

  public static final String JSON_PROPERTY_MAINTENANCE_WINDOW_NAME = "maintenance_window_name";
  private String maintenanceWindowName;

  public static final String JSON_PROPERTY_VALUE = "value";
  private Object value = new Object();

  public TimelineCellContentLifecycle() {}

  @JsonCreator
  public TimelineCellContentLifecycle(
      @JsonProperty(required = true, value = JSON_PROPERTY_FIELD) String field,
      @JsonProperty(required = true, value = JSON_PROPERTY_VALUE) Object value) {
    this.field = field;
    this.value = value;
  }

  public TimelineCellContentLifecycle field(String field) {
    this.field = field;
    return this;
  }

  /**
   * The lifecycle field that changed, for example <code>status_name</code>.
   *
   * @return field
   */
  @JsonProperty(JSON_PROPERTY_FIELD)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getField() {
    return field;
  }

  public void setField(String field) {
    this.field = field;
  }

  public TimelineCellContentLifecycle maintenanceWindowName(String maintenanceWindowName) {
    this.maintenanceWindowName = maintenanceWindowName;
    return this;
  }

  /**
   * The name of the maintenance window that caused the change, if any.
   *
   * @return maintenanceWindowName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MAINTENANCE_WINDOW_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getMaintenanceWindowName() {
    return maintenanceWindowName;
  }

  public void setMaintenanceWindowName(String maintenanceWindowName) {
    this.maintenanceWindowName = maintenanceWindowName;
  }

  public TimelineCellContentLifecycle value(Object value) {
    this.value = value;
    return this;
  }

  /**
   * The new value of the field.
   *
   * @return value
   */
  @JsonProperty(JSON_PROPERTY_VALUE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Object getValue() {
    return value;
  }

  public void setValue(Object value) {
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
   * @return TimelineCellContentLifecycle
   */
  @JsonAnySetter
  public TimelineCellContentLifecycle putAdditionalProperty(String key, Object value) {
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

  /** Return true if this TimelineCellContentLifecycle object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TimelineCellContentLifecycle timelineCellContentLifecycle = (TimelineCellContentLifecycle) o;
    return Objects.equals(this.field, timelineCellContentLifecycle.field)
        && Objects.equals(
            this.maintenanceWindowName, timelineCellContentLifecycle.maintenanceWindowName)
        && Objects.equals(this.value, timelineCellContentLifecycle.value)
        && Objects.equals(
            this.additionalProperties, timelineCellContentLifecycle.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(field, maintenanceWindowName, value, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TimelineCellContentLifecycle {\n");
    sb.append("    field: ").append(toIndentedString(field)).append("\n");
    sb.append("    maintenanceWindowName: ")
        .append(toIndentedString(maintenanceWindowName))
        .append("\n");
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

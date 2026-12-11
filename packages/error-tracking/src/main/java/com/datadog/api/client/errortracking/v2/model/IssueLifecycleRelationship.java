/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.errortracking.v2.model;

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
 * Relationship between the issue and the events Error Tracking recorded on it. Returned when <code>
 * lifecycle</code> is included. Comments and other activity on the issue's case are in the case
 * timeline, <code>GET /api/v2/cases/{case_id}/timelines</code>, where <code>case_id</code> is the
 * ID in the <code>case</code> relationship.
 */
@JsonPropertyOrder({IssueLifecycleRelationship.JSON_PROPERTY_DATA})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IssueLifecycleRelationship {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DATA = "data";
  private List<IssueLifecycleEventReference> data = new ArrayList<>();

  public IssueLifecycleRelationship() {}

  @JsonCreator
  public IssueLifecycleRelationship(
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA)
          List<IssueLifecycleEventReference> data) {
    this.data = data;
    for (IssueLifecycleEventReference item : data) {
      this.unparsed |= item.unparsed;
    }
  }

  public IssueLifecycleRelationship data(List<IssueLifecycleEventReference> data) {
    this.data = data;
    for (IssueLifecycleEventReference item : data) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public IssueLifecycleRelationship addDataItem(IssueLifecycleEventReference dataItem) {
    this.data.add(dataItem);
    this.unparsed |= dataItem.unparsed;
    return this;
  }

  /**
   * Events in the issue's life cycle, newest first.
   *
   * @return data
   */
  @JsonProperty(JSON_PROPERTY_DATA)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<IssueLifecycleEventReference> getData() {
    return data;
  }

  public void setData(List<IssueLifecycleEventReference> data) {
    this.data = data;
    if (data != null) {
      for (IssueLifecycleEventReference item : data) {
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
   * @return IssueLifecycleRelationship
   */
  @JsonAnySetter
  public IssueLifecycleRelationship putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IssueLifecycleRelationship object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IssueLifecycleRelationship issueLifecycleRelationship = (IssueLifecycleRelationship) o;
    return Objects.equals(this.data, issueLifecycleRelationship.data)
        && Objects.equals(
            this.additionalProperties, issueLifecycleRelationship.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(data, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IssueLifecycleRelationship {\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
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

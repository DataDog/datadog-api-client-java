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
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The content of a <code>CASE_CREATED</code> timeline cell, with the initial fields of the work
 * item.
 */
@JsonPropertyOrder({
  TimelineCellContentCaseCreated.JSON_PROPERTY_ASSIGNEE,
  TimelineCellContentCaseCreated.JSON_PROPERTY_ATTRIBUTES,
  TimelineCellContentCaseCreated.JSON_PROPERTY_CASE_KEY,
  TimelineCellContentCaseCreated.JSON_PROPERTY_NOTEBOOK_ID,
  TimelineCellContentCaseCreated.JSON_PROPERTY_PRIORITY,
  TimelineCellContentCaseCreated.JSON_PROPERTY_SPLIT_FROM_CASE_ID,
  TimelineCellContentCaseCreated.JSON_PROPERTY_SPLIT_REASON,
  TimelineCellContentCaseCreated.JSON_PROPERTY_STATUS_NAME,
  TimelineCellContentCaseCreated.JSON_PROPERTY_TITLE,
  TimelineCellContentCaseCreated.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class TimelineCellContentCaseCreated {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ASSIGNEE = "assignee";
  private String assignee;

  public static final String JSON_PROPERTY_ATTRIBUTES = "attributes";
  private Map<String, List<String>> attributes = null;

  public static final String JSON_PROPERTY_CASE_KEY = "case_key";
  private String caseKey;

  public static final String JSON_PROPERTY_NOTEBOOK_ID = "notebook_id";
  private Long notebookId;

  public static final String JSON_PROPERTY_PRIORITY = "priority";
  private String priority;

  public static final String JSON_PROPERTY_SPLIT_FROM_CASE_ID = "split_from_case_id";
  private String splitFromCaseId;

  public static final String JSON_PROPERTY_SPLIT_REASON = "split_reason";
  private String splitReason;

  public static final String JSON_PROPERTY_STATUS_NAME = "status_name";
  private String statusName;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public static final String JSON_PROPERTY_TYPE = "type";
  private String type;

  public TimelineCellContentCaseCreated() {}

  @JsonCreator
  public TimelineCellContentCaseCreated(
      @JsonProperty(required = true, value = JSON_PROPERTY_CASE_KEY) String caseKey) {
    this.caseKey = caseKey;
  }

  public TimelineCellContentCaseCreated assignee(String assignee) {
    this.assignee = assignee;
    return this;
  }

  /**
   * The UUID of the user the work item was assigned to at creation.
   *
   * @return assignee
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ASSIGNEE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAssignee() {
    return assignee;
  }

  public void setAssignee(String assignee) {
    this.assignee = assignee;
  }

  public TimelineCellContentCaseCreated attributes(Map<String, List<String>> attributes) {
    this.attributes = attributes;
    return this;
  }

  public TimelineCellContentCaseCreated putAttributesItem(String key, List<String> attributesItem) {
    if (this.attributes == null) {
      this.attributes = new HashMap<>();
    }
    this.attributes.put(key, attributesItem);
    return this;
  }

  /**
   * Key-value pairs of work item attributes. Each key maps to an array of string values, used for
   * flexible metadata such as labels or tags.
   *
   * @return attributes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ATTRIBUTES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, List<String>> getAttributes() {
    return attributes;
  }

  public void setAttributes(Map<String, List<String>> attributes) {
    this.attributes = attributes;
  }

  public TimelineCellContentCaseCreated caseKey(String caseKey) {
    this.caseKey = caseKey;
    return this;
  }

  /**
   * The key of the work item.
   *
   * @return caseKey
   */
  @JsonProperty(JSON_PROPERTY_CASE_KEY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCaseKey() {
    return caseKey;
  }

  public void setCaseKey(String caseKey) {
    this.caseKey = caseKey;
  }

  public TimelineCellContentCaseCreated notebookId(Long notebookId) {
    this.notebookId = notebookId;
    return this;
  }

  /**
   * The ID of the investigation notebook linked at creation.
   *
   * @return notebookId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NOTEBOOK_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getNotebookId() {
    return notebookId;
  }

  public void setNotebookId(Long notebookId) {
    this.notebookId = notebookId;
  }

  public TimelineCellContentCaseCreated priority(String priority) {
    this.priority = priority;
    return this;
  }

  /**
   * The priority of the work item at creation.
   *
   * @return priority
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PRIORITY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getPriority() {
    return priority;
  }

  public void setPriority(String priority) {
    this.priority = priority;
  }

  public TimelineCellContentCaseCreated splitFromCaseId(String splitFromCaseId) {
    this.splitFromCaseId = splitFromCaseId;
    return this;
  }

  /**
   * The ID of the work item this one was split from.
   *
   * @return splitFromCaseId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SPLIT_FROM_CASE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSplitFromCaseId() {
    return splitFromCaseId;
  }

  public void setSplitFromCaseId(String splitFromCaseId) {
    this.splitFromCaseId = splitFromCaseId;
  }

  public TimelineCellContentCaseCreated splitReason(String splitReason) {
    this.splitReason = splitReason;
    return this;
  }

  /**
   * The reason the work item was split from another.
   *
   * @return splitReason
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SPLIT_REASON)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSplitReason() {
    return splitReason;
  }

  public void setSplitReason(String splitReason) {
    this.splitReason = splitReason;
  }

  public TimelineCellContentCaseCreated statusName(String statusName) {
    this.statusName = statusName;
    return this;
  }

  /**
   * The status of the work item at creation.
   *
   * @return statusName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getStatusName() {
    return statusName;
  }

  public void setStatusName(String statusName) {
    this.statusName = statusName;
  }

  public TimelineCellContentCaseCreated title(String title) {
    this.title = title;
    return this;
  }

  /**
   * The title of the work item at creation.
   *
   * @return title
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TITLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public TimelineCellContentCaseCreated type(String type) {
    this.type = type;
    return this;
  }

  /**
   * The work item type at creation.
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
   * @return TimelineCellContentCaseCreated
   */
  @JsonAnySetter
  public TimelineCellContentCaseCreated putAdditionalProperty(String key, Object value) {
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

  /** Return true if this TimelineCellContentCaseCreated object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TimelineCellContentCaseCreated timelineCellContentCaseCreated =
        (TimelineCellContentCaseCreated) o;
    return Objects.equals(this.assignee, timelineCellContentCaseCreated.assignee)
        && Objects.equals(this.attributes, timelineCellContentCaseCreated.attributes)
        && Objects.equals(this.caseKey, timelineCellContentCaseCreated.caseKey)
        && Objects.equals(this.notebookId, timelineCellContentCaseCreated.notebookId)
        && Objects.equals(this.priority, timelineCellContentCaseCreated.priority)
        && Objects.equals(this.splitFromCaseId, timelineCellContentCaseCreated.splitFromCaseId)
        && Objects.equals(this.splitReason, timelineCellContentCaseCreated.splitReason)
        && Objects.equals(this.statusName, timelineCellContentCaseCreated.statusName)
        && Objects.equals(this.title, timelineCellContentCaseCreated.title)
        && Objects.equals(this.type, timelineCellContentCaseCreated.type)
        && Objects.equals(
            this.additionalProperties, timelineCellContentCaseCreated.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        assignee,
        attributes,
        caseKey,
        notebookId,
        priority,
        splitFromCaseId,
        splitReason,
        statusName,
        title,
        type,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TimelineCellContentCaseCreated {\n");
    sb.append("    assignee: ").append(toIndentedString(assignee)).append("\n");
    sb.append("    attributes: ").append(toIndentedString(attributes)).append("\n");
    sb.append("    caseKey: ").append(toIndentedString(caseKey)).append("\n");
    sb.append("    notebookId: ").append(toIndentedString(notebookId)).append("\n");
    sb.append("    priority: ").append(toIndentedString(priority)).append("\n");
    sb.append("    splitFromCaseId: ").append(toIndentedString(splitFromCaseId)).append("\n");
    sb.append("    splitReason: ").append(toIndentedString(splitReason)).append("\n");
    sb.append("    statusName: ").append(toIndentedString(statusName)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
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

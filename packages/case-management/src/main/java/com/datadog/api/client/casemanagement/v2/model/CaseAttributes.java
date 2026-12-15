/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.casemanagement.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.openapitools.jackson.nullable.JsonNullable;

/** Work item resource attributes */
@JsonPropertyOrder({
  CaseAttributes.JSON_PROPERTY_ARCHIVED_AT,
  CaseAttributes.JSON_PROPERTY_ASSIGNED_AGENT_ID,
  CaseAttributes.JSON_PROPERTY_ATTRIBUTES,
  CaseAttributes.JSON_PROPERTY_CLOSED_AT,
  CaseAttributes.JSON_PROPERTY_CREATED_AT,
  CaseAttributes.JSON_PROPERTY_CREATION_SOURCE,
  CaseAttributes.JSON_PROPERTY_CUSTOM_ATTRIBUTES,
  CaseAttributes.JSON_PROPERTY_DESCRIPTION,
  CaseAttributes.JSON_PROPERTY_DUE_DATE,
  CaseAttributes.JSON_PROPERTY_INCIDENT_ID,
  CaseAttributes.JSON_PROPERTY_INSIGHTS,
  CaseAttributes.JSON_PROPERTY_JIRA_ISSUE,
  CaseAttributes.JSON_PROPERTY_KEY,
  CaseAttributes.JSON_PROPERTY_LINEAR_ISSUE,
  CaseAttributes.JSON_PROPERTY_MERGE_STATUS,
  CaseAttributes.JSON_PROPERTY_MODIFIED_AT,
  CaseAttributes.JSON_PROPERTY_PRIORITY,
  CaseAttributes.JSON_PROPERTY_PUBLIC_ID,
  CaseAttributes.JSON_PROPERTY_SECURITY_RESOLVED_REASON,
  CaseAttributes.JSON_PROPERTY_SERVICE_NOW_TICKET,
  CaseAttributes.JSON_PROPERTY_SERVICENOW_TICKET,
  CaseAttributes.JSON_PROPERTY_STATUS,
  CaseAttributes.JSON_PROPERTY_STATUS_GROUP,
  CaseAttributes.JSON_PROPERTY_STATUS_NAME,
  CaseAttributes.JSON_PROPERTY_TITLE,
  CaseAttributes.JSON_PROPERTY_TYPE,
  CaseAttributes.JSON_PROPERTY_TYPE_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CaseAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ARCHIVED_AT = "archived_at";
  private JsonNullable<OffsetDateTime> archivedAt = JsonNullable.<OffsetDateTime>undefined();

  public static final String JSON_PROPERTY_ASSIGNED_AGENT_ID = "assigned_agent_id";
  private String assignedAgentId;

  public static final String JSON_PROPERTY_ATTRIBUTES = "attributes";
  private Map<String, List<String>> attributes = null;

  public static final String JSON_PROPERTY_CLOSED_AT = "closed_at";
  private JsonNullable<OffsetDateTime> closedAt = JsonNullable.<OffsetDateTime>undefined();

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_CREATION_SOURCE = "creation_source";
  private String creationSource;

  public static final String JSON_PROPERTY_CUSTOM_ATTRIBUTES = "custom_attributes";
  private Map<String, CustomAttributeValue> customAttributes = null;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_DUE_DATE = "due_date";
  private String dueDate;

  public static final String JSON_PROPERTY_INCIDENT_ID = "incident_id";
  private String incidentId;

  public static final String JSON_PROPERTY_INSIGHTS = "insights";
  private List<CaseInsight> insights = null;

  public static final String JSON_PROPERTY_JIRA_ISSUE = "jira_issue";
  private JsonNullable<JiraIssue> jiraIssue = JsonNullable.<JiraIssue>undefined();

  public static final String JSON_PROPERTY_KEY = "key";
  private String key;

  public static final String JSON_PROPERTY_LINEAR_ISSUE = "linear_issue";
  private JsonNullable<LinearIssue> linearIssue = JsonNullable.<LinearIssue>undefined();

  public static final String JSON_PROPERTY_MERGE_STATUS = "merge_status";
  private String mergeStatus;

  public static final String JSON_PROPERTY_MODIFIED_AT = "modified_at";
  private JsonNullable<OffsetDateTime> modifiedAt = JsonNullable.<OffsetDateTime>undefined();

  public static final String JSON_PROPERTY_PRIORITY = "priority";
  private CasePriority priority = CasePriority.NOT_DEFINED;

  public static final String JSON_PROPERTY_PUBLIC_ID = "public_id";
  private String publicId;

  public static final String JSON_PROPERTY_SECURITY_RESOLVED_REASON = "security_resolved_reason";
  private String securityResolvedReason;

  public static final String JSON_PROPERTY_SERVICE_NOW_TICKET = "service_now_ticket";
  private JsonNullable<ServiceNowTicket> serviceNowTicket =
      JsonNullable.<ServiceNowTicket>undefined();

  public static final String JSON_PROPERTY_SERVICENOW_TICKET = "servicenow_ticket";
  private JsonNullable<ServiceNowTicket> servicenowTicket =
      JsonNullable.<ServiceNowTicket>undefined();

  public static final String JSON_PROPERTY_STATUS = "status";
  private CaseStatus status;

  public static final String JSON_PROPERTY_STATUS_GROUP = "status_group";
  private CaseStatusGroup statusGroup;

  public static final String JSON_PROPERTY_STATUS_NAME = "status_name";
  private String statusName;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public static final String JSON_PROPERTY_TYPE = "type";
  private CaseType type;

  public static final String JSON_PROPERTY_TYPE_ID = "type_id";
  private String typeId;

  /**
   * Timestamp of when the work item was archived
   *
   * @return archivedAt
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public OffsetDateTime getArchivedAt() {

    if (archivedAt == null) {
      archivedAt = JsonNullable.<OffsetDateTime>undefined();
    }
    return archivedAt.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_ARCHIVED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<OffsetDateTime> getArchivedAt_JsonNullable() {
    return archivedAt;
  }

  @JsonProperty(JSON_PROPERTY_ARCHIVED_AT)
  private void setArchivedAt_JsonNullable(JsonNullable<OffsetDateTime> archivedAt) {
    this.archivedAt = archivedAt;
  }

  public CaseAttributes assignedAgentId(String assignedAgentId) {
    this.assignedAgentId = assignedAgentId;
    return this;
  }

  /**
   * Identifier of the agent assigned to the work item. Omitted when no agent is assigned.
   *
   * @return assignedAgentId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ASSIGNED_AGENT_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAssignedAgentId() {
    return assignedAgentId;
  }

  public void setAssignedAgentId(String assignedAgentId) {
    this.assignedAgentId = assignedAgentId;
  }

  public CaseAttributes attributes(Map<String, List<String>> attributes) {
    this.attributes = attributes;
    return this;
  }

  public CaseAttributes putAttributesItem(String key, List<String> attributesItem) {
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

  /**
   * Timestamp of when the work item was closed
   *
   * @return closedAt
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public OffsetDateTime getClosedAt() {

    if (closedAt == null) {
      closedAt = JsonNullable.<OffsetDateTime>undefined();
    }
    return closedAt.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CLOSED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<OffsetDateTime> getClosedAt_JsonNullable() {
    return closedAt;
  }

  @JsonProperty(JSON_PROPERTY_CLOSED_AT)
  private void setClosedAt_JsonNullable(JsonNullable<OffsetDateTime> closedAt) {
    this.closedAt = closedAt;
  }

  /**
   * Timestamp of when the work item was created
   *
   * @return createdAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public CaseAttributes creationSource(String creationSource) {
    this.creationSource = creationSource;
    return this;
  }

  /**
   * How the work item was created, for example <code>MANUAL</code> or <code>MCP_DATADOG</code>.
   *
   * @return creationSource
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATION_SOURCE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCreationSource() {
    return creationSource;
  }

  public void setCreationSource(String creationSource) {
    this.creationSource = creationSource;
  }

  public CaseAttributes customAttributes(Map<String, CustomAttributeValue> customAttributes) {
    this.customAttributes = customAttributes;
    return this;
  }

  public CaseAttributes putCustomAttributesItem(
      String key, CustomAttributeValue customAttributesItem) {
    if (this.customAttributes == null) {
      this.customAttributes = new HashMap<>();
    }
    this.customAttributes.put(key, customAttributesItem);
    return this;
  }

  /**
   * Work item custom attributes
   *
   * @return customAttributes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CUSTOM_ATTRIBUTES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, CustomAttributeValue> getCustomAttributes() {
    return customAttributes;
  }

  public void setCustomAttributes(Map<String, CustomAttributeValue> customAttributes) {
    this.customAttributes = customAttributes;
  }

  public CaseAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Description
   *
   * @return description
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public CaseAttributes dueDate(String dueDate) {
    this.dueDate = dueDate;
    return this;
  }

  /**
   * Due date of the work item in <code>YYYY-MM-DD</code> format. Omitted when no due date is set.
   *
   * @return dueDate
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DUE_DATE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDueDate() {
    return dueDate;
  }

  public void setDueDate(String dueDate) {
    this.dueDate = dueDate;
  }

  public CaseAttributes incidentId(String incidentId) {
    this.incidentId = incidentId;
    return this;
  }

  /**
   * Identifier of the incident linked to the work item. Omitted when no incident is linked.
   *
   * @return incidentId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INCIDENT_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getIncidentId() {
    return incidentId;
  }

  public void setIncidentId(String incidentId) {
    this.incidentId = incidentId;
  }

  public CaseAttributes insights(List<CaseInsight> insights) {
    this.insights = insights;
    if (insights != null) {
      for (CaseInsight item : insights) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public CaseAttributes addInsightsItem(CaseInsight insightsItem) {
    if (this.insights == null) {
      this.insights = new ArrayList<>();
    }
    this.insights.add(insightsItem);
    this.unparsed |= insightsItem.unparsed;
    return this;
  }

  /**
   * Insights attached to the work item.
   *
   * @return insights
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INSIGHTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<CaseInsight> getInsights() {
    return insights;
  }

  public void setInsights(List<CaseInsight> insights) {
    this.insights = insights;
    if (insights != null) {
      for (CaseInsight item : insights) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  /**
   * Jira issue attached to work item
   *
   * @return jiraIssue
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public JiraIssue getJiraIssue() {

    if (jiraIssue == null) {
      jiraIssue = JsonNullable.<JiraIssue>undefined();
    }
    return jiraIssue.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_JIRA_ISSUE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<JiraIssue> getJiraIssue_JsonNullable() {
    return jiraIssue;
  }

  @JsonProperty(JSON_PROPERTY_JIRA_ISSUE)
  private void setJiraIssue_JsonNullable(JsonNullable<JiraIssue> jiraIssue) {
    this.jiraIssue = jiraIssue;
  }

  public CaseAttributes key(String key) {
    this.key = key;
    return this;
  }

  /**
   * Key
   *
   * @return key
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_KEY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getKey() {
    return key;
  }

  public void setKey(String key) {
    this.key = key;
  }

  /**
   * Linear issue attached to work item.
   *
   * @return linearIssue
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public LinearIssue getLinearIssue() {

    if (linearIssue == null) {
      linearIssue = JsonNullable.<LinearIssue>undefined();
    }
    return linearIssue.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_LINEAR_ISSUE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<LinearIssue> getLinearIssue_JsonNullable() {
    return linearIssue;
  }

  @JsonProperty(JSON_PROPERTY_LINEAR_ISSUE)
  private void setLinearIssue_JsonNullable(JsonNullable<LinearIssue> linearIssue) {
    this.linearIssue = linearIssue;
  }

  public CaseAttributes mergeStatus(String mergeStatus) {
    this.mergeStatus = mergeStatus;
    return this;
  }

  /**
   * Merge status of the work item, for example <code>NOT_MERGED</code>.
   *
   * @return mergeStatus
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MERGE_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getMergeStatus() {
    return mergeStatus;
  }

  public void setMergeStatus(String mergeStatus) {
    this.mergeStatus = mergeStatus;
  }

  /**
   * Timestamp of when the work item was last modified
   *
   * @return modifiedAt
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public OffsetDateTime getModifiedAt() {

    if (modifiedAt == null) {
      modifiedAt = JsonNullable.<OffsetDateTime>undefined();
    }
    return modifiedAt.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_MODIFIED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<OffsetDateTime> getModifiedAt_JsonNullable() {
    return modifiedAt;
  }

  @JsonProperty(JSON_PROPERTY_MODIFIED_AT)
  private void setModifiedAt_JsonNullable(JsonNullable<OffsetDateTime> modifiedAt) {
    this.modifiedAt = modifiedAt;
  }

  public CaseAttributes priority(CasePriority priority) {
    this.priority = priority;
    this.unparsed |= !priority.isValid();
    return this;
  }

  /**
   * Work item priority
   *
   * @return priority
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PRIORITY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CasePriority getPriority() {
    return priority;
  }

  public void setPriority(CasePriority priority) {
    if (!priority.isValid()) {
      this.unparsed = true;
    }
    this.priority = priority;
  }

  public CaseAttributes publicId(String publicId) {
    this.publicId = publicId;
    return this;
  }

  /**
   * Deprecated numeric identifier of the work item, as a string.
   *
   * @return publicId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PUBLIC_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getPublicId() {
    return publicId;
  }

  public void setPublicId(String publicId) {
    this.publicId = publicId;
  }

  public CaseAttributes securityResolvedReason(String securityResolvedReason) {
    this.securityResolvedReason = securityResolvedReason;
    return this;
  }

  /**
   * Reason a security work item was resolved. Only returned for security work items that have a
   * resolution reason.
   *
   * @return securityResolvedReason
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SECURITY_RESOLVED_REASON)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSecurityResolvedReason() {
    return securityResolvedReason;
  }

  public void setSecurityResolvedReason(String securityResolvedReason) {
    this.securityResolvedReason = securityResolvedReason;
  }

  /**
   * ServiceNow ticket attached to work item
   *
   * @return serviceNowTicket
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public ServiceNowTicket getServiceNowTicket() {

    if (serviceNowTicket == null) {
      serviceNowTicket = JsonNullable.<ServiceNowTicket>undefined();
    }
    return serviceNowTicket.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_SERVICE_NOW_TICKET)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<ServiceNowTicket> getServiceNowTicket_JsonNullable() {
    return serviceNowTicket;
  }

  @JsonProperty(JSON_PROPERTY_SERVICE_NOW_TICKET)
  private void setServiceNowTicket_JsonNullable(JsonNullable<ServiceNowTicket> serviceNowTicket) {
    this.serviceNowTicket = serviceNowTicket;
  }

  /**
   * ServiceNow ticket attached to work item
   *
   * @return servicenowTicket
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public ServiceNowTicket getServicenowTicket() {

    if (servicenowTicket == null) {
      servicenowTicket = JsonNullable.<ServiceNowTicket>undefined();
    }
    return servicenowTicket.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_SERVICENOW_TICKET)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<ServiceNowTicket> getServicenowTicket_JsonNullable() {
    return servicenowTicket;
  }

  @JsonProperty(JSON_PROPERTY_SERVICENOW_TICKET)
  private void setServicenowTicket_JsonNullable(JsonNullable<ServiceNowTicket> servicenowTicket) {
    this.servicenowTicket = servicenowTicket;
  }

  public CaseAttributes status(CaseStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * Deprecated way of representing the work item status, which only supports OPEN, IN_PROGRESS, and
   * CLOSED statuses. Use <code>status_name</code> instead.
   *
   * @return status
   * @deprecated
   */
  @Deprecated
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CaseStatus getStatus() {
    return status;
  }

  @Deprecated
  public void setStatus(CaseStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public CaseAttributes statusGroup(CaseStatusGroup statusGroup) {
    this.statusGroup = statusGroup;
    this.unparsed |= !statusGroup.isValid();
    return this;
  }

  /**
   * Status group of the work item.
   *
   * @return statusGroup
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS_GROUP)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CaseStatusGroup getStatusGroup() {
    return statusGroup;
  }

  public void setStatusGroup(CaseStatusGroup statusGroup) {
    if (!statusGroup.isValid()) {
      this.unparsed = true;
    }
    this.statusGroup = statusGroup;
  }

  public CaseAttributes statusName(String statusName) {
    this.statusName = statusName;
    return this;
  }

  /**
   * Status of the work item. Must be one of the existing statuses for the work item's type.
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

  public CaseAttributes title(String title) {
    this.title = title;
    return this;
  }

  /**
   * Title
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

  public CaseAttributes type(CaseType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Work item type
   *
   * @return type
   * @deprecated
   */
  @Deprecated
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CaseType getType() {
    return type;
  }

  @Deprecated
  public void setType(CaseType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  public CaseAttributes typeId(String typeId) {
    this.typeId = typeId;
    return this;
  }

  /**
   * Work item type UUID
   *
   * @return typeId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TYPE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTypeId() {
    return typeId;
  }

  public void setTypeId(String typeId) {
    this.typeId = typeId;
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
   * @return CaseAttributes
   */
  @JsonAnySetter
  public CaseAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CaseAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CaseAttributes caseAttributes = (CaseAttributes) o;
    return Objects.equals(this.archivedAt, caseAttributes.archivedAt)
        && Objects.equals(this.assignedAgentId, caseAttributes.assignedAgentId)
        && Objects.equals(this.attributes, caseAttributes.attributes)
        && Objects.equals(this.closedAt, caseAttributes.closedAt)
        && Objects.equals(this.createdAt, caseAttributes.createdAt)
        && Objects.equals(this.creationSource, caseAttributes.creationSource)
        && Objects.equals(this.customAttributes, caseAttributes.customAttributes)
        && Objects.equals(this.description, caseAttributes.description)
        && Objects.equals(this.dueDate, caseAttributes.dueDate)
        && Objects.equals(this.incidentId, caseAttributes.incidentId)
        && Objects.equals(this.insights, caseAttributes.insights)
        && Objects.equals(this.jiraIssue, caseAttributes.jiraIssue)
        && Objects.equals(this.key, caseAttributes.key)
        && Objects.equals(this.linearIssue, caseAttributes.linearIssue)
        && Objects.equals(this.mergeStatus, caseAttributes.mergeStatus)
        && Objects.equals(this.modifiedAt, caseAttributes.modifiedAt)
        && Objects.equals(this.priority, caseAttributes.priority)
        && Objects.equals(this.publicId, caseAttributes.publicId)
        && Objects.equals(this.securityResolvedReason, caseAttributes.securityResolvedReason)
        && Objects.equals(this.serviceNowTicket, caseAttributes.serviceNowTicket)
        && Objects.equals(this.servicenowTicket, caseAttributes.servicenowTicket)
        && Objects.equals(this.status, caseAttributes.status)
        && Objects.equals(this.statusGroup, caseAttributes.statusGroup)
        && Objects.equals(this.statusName, caseAttributes.statusName)
        && Objects.equals(this.title, caseAttributes.title)
        && Objects.equals(this.type, caseAttributes.type)
        && Objects.equals(this.typeId, caseAttributes.typeId)
        && Objects.equals(this.additionalProperties, caseAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        archivedAt,
        assignedAgentId,
        attributes,
        closedAt,
        createdAt,
        creationSource,
        customAttributes,
        description,
        dueDate,
        incidentId,
        insights,
        jiraIssue,
        key,
        linearIssue,
        mergeStatus,
        modifiedAt,
        priority,
        publicId,
        securityResolvedReason,
        serviceNowTicket,
        servicenowTicket,
        status,
        statusGroup,
        statusName,
        title,
        type,
        typeId,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CaseAttributes {\n");
    sb.append("    archivedAt: ").append(toIndentedString(archivedAt)).append("\n");
    sb.append("    assignedAgentId: ").append(toIndentedString(assignedAgentId)).append("\n");
    sb.append("    attributes: ").append(toIndentedString(attributes)).append("\n");
    sb.append("    closedAt: ").append(toIndentedString(closedAt)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    creationSource: ").append(toIndentedString(creationSource)).append("\n");
    sb.append("    customAttributes: ").append(toIndentedString(customAttributes)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    dueDate: ").append(toIndentedString(dueDate)).append("\n");
    sb.append("    incidentId: ").append(toIndentedString(incidentId)).append("\n");
    sb.append("    insights: ").append(toIndentedString(insights)).append("\n");
    sb.append("    jiraIssue: ").append(toIndentedString(jiraIssue)).append("\n");
    sb.append("    key: ").append(toIndentedString(key)).append("\n");
    sb.append("    linearIssue: ").append(toIndentedString(linearIssue)).append("\n");
    sb.append("    mergeStatus: ").append(toIndentedString(mergeStatus)).append("\n");
    sb.append("    modifiedAt: ").append(toIndentedString(modifiedAt)).append("\n");
    sb.append("    priority: ").append(toIndentedString(priority)).append("\n");
    sb.append("    publicId: ").append(toIndentedString(publicId)).append("\n");
    sb.append("    securityResolvedReason: ")
        .append(toIndentedString(securityResolvedReason))
        .append("\n");
    sb.append("    serviceNowTicket: ").append(toIndentedString(serviceNowTicket)).append("\n");
    sb.append("    servicenowTicket: ").append(toIndentedString(servicenowTicket)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    statusGroup: ").append(toIndentedString(statusGroup)).append("\n");
    sb.append("    statusName: ").append(toIndentedString(statusName)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    typeId: ").append(toIndentedString(typeId)).append("\n");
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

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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * The action to take when the ticket creation rule matches a finding. The action needs a <code>
 * project_id</code>, an <code>integration_template_id</code>, or both.
 */
@JsonPropertyOrder({
  TicketCreationRuleActionResponse.JSON_PROPERTY_ASSIGNEE_ID,
  TicketCreationRuleActionResponse.JSON_PROPERTY_AUTO_DISABLED_REASON,
  TicketCreationRuleActionResponse.JSON_PROPERTY_FIELDS,
  TicketCreationRuleActionResponse.JSON_PROPERTY_INTEGRATION_TEMPLATE_ID,
  TicketCreationRuleActionResponse.JSON_PROPERTY_MAX_TICKETS_PER_DAY,
  TicketCreationRuleActionResponse.JSON_PROPERTY_PROJECT_ID,
  TicketCreationRuleActionResponse.JSON_PROPERTY_TARGET
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class TicketCreationRuleActionResponse {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ASSIGNEE_ID = "assignee_id";
  private UUID assigneeId;

  public static final String JSON_PROPERTY_AUTO_DISABLED_REASON = "auto_disabled_reason";
  private String autoDisabledReason;

  public static final String JSON_PROPERTY_FIELDS = "fields";
  private Object fields;

  public static final String JSON_PROPERTY_INTEGRATION_TEMPLATE_ID = "integration_template_id";
  private UUID integrationTemplateId;

  public static final String JSON_PROPERTY_MAX_TICKETS_PER_DAY = "max_tickets_per_day";
  private Long maxTicketsPerDay;

  public static final String JSON_PROPERTY_PROJECT_ID = "project_id";
  private UUID projectId;

  public static final String JSON_PROPERTY_TARGET = "target";
  private TicketCreationTarget target;

  public TicketCreationRuleActionResponse() {}

  @JsonCreator
  public TicketCreationRuleActionResponse(
      @JsonProperty(required = true, value = JSON_PROPERTY_MAX_TICKETS_PER_DAY)
          Long maxTicketsPerDay,
      @JsonProperty(required = true, value = JSON_PROPERTY_TARGET) TicketCreationTarget target) {
    this.maxTicketsPerDay = maxTicketsPerDay;
    this.target = target;
    this.unparsed |= !target.isValid();
  }

  public TicketCreationRuleActionResponse assigneeId(UUID assigneeId) {
    this.assigneeId = assigneeId;
    return this;
  }

  /**
   * The UUID of the default assignee for created tickets.
   *
   * @return assigneeId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ASSIGNEE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getAssigneeId() {
    return assigneeId;
  }

  public void setAssigneeId(UUID assigneeId) {
    this.assigneeId = assigneeId;
  }

  public TicketCreationRuleActionResponse autoDisabledReason(String autoDisabledReason) {
    this.autoDisabledReason = autoDisabledReason;
    return this;
  }

  /**
   * The reason the rule was automatically disabled by the system due to a ticketing integration
   * error.
   *
   * @return autoDisabledReason
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_AUTO_DISABLED_REASON)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAutoDisabledReason() {
    return autoDisabledReason;
  }

  public void setAutoDisabledReason(String autoDisabledReason) {
    this.autoDisabledReason = autoDisabledReason;
  }

  public TicketCreationRuleActionResponse fields(Object fields) {
    this.fields = fields;
    return this;
  }

  /**
   * Target-specific fields of the ticket to create.
   *
   * <p>For <code>target: jira</code>, the custom fields of the Jira issue. For the list of
   * available fields, see <a
   * href="https://developer.atlassian.com/cloud/jira/platform/rest/v2/api-group-issues/#api-rest-api-2-issue-createmeta-projectidorkey-issuetypes-issuetypeid-get">Jira
   * documentation</a>.
   *
   * <p>For <code>target: linear</code>, the optional keys <code>linear_project_id</code> (string,
   * the identifier of the Linear project the issue is created in) and <code>linear_label_ids</code>
   * (array of strings, the identifiers of the Linear labels applied to the issue).
   *
   * <p>For <code>target: servicenow</code>, must be empty.
   *
   * @return fields
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FIELDS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Object getFields() {
    return fields;
  }

  public void setFields(Object fields) {
    this.fields = fields;
  }

  public TicketCreationRuleActionResponse integrationTemplateId(UUID integrationTemplateId) {
    this.integrationTemplateId = integrationTemplateId;
    return this;
  }

  /**
   * The UUID of the integration template used to create the tickets: a Jira template for <code>
   * target: jira</code>, a Linear template for <code>target: linear</code>, or a ServiceNow
   * template for <code>target: servicenow</code>. Not supported for <code>target: case_management
   * </code>. To set up integration templates, see <a
   * href="https://docs.datadoghq.com/incident_response/work_management/notifications_integrations/#third-party-tickets">Third-party
   * tickets</a>. Required when <code>project_id</code> is not set. Datadog checks the template when
   * the rule creates tickets, not when the rule is saved: if the template doesn't exist, was
   * deleted, is for another integration, or isn't a case template, Datadog disables the rule and
   * sets <code>auto_disabled_reason</code>.
   *
   * @return integrationTemplateId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INTEGRATION_TEMPLATE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getIntegrationTemplateId() {
    return integrationTemplateId;
  }

  public void setIntegrationTemplateId(UUID integrationTemplateId) {
    this.integrationTemplateId = integrationTemplateId;
  }

  public TicketCreationRuleActionResponse maxTicketsPerDay(Long maxTicketsPerDay) {
    this.maxTicketsPerDay = maxTicketsPerDay;
    return this;
  }

  /**
   * The maximum number of tickets the rule may create per day. If exceeded, one final ticket will
   * be created, explaining the limit was hit and link back to the responsible rule. minimum: 1
   * maximum: 500
   *
   * @return maxTicketsPerDay
   */
  @JsonProperty(JSON_PROPERTY_MAX_TICKETS_PER_DAY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getMaxTicketsPerDay() {
    return maxTicketsPerDay;
  }

  public void setMaxTicketsPerDay(Long maxTicketsPerDay) {
    this.maxTicketsPerDay = maxTicketsPerDay;
  }

  public TicketCreationRuleActionResponse projectId(UUID projectId) {
    this.projectId = projectId;
    return this;
  }

  /**
   * The UUID of the Datadog Work Management project in which the cases are created. Without <code>
   * integration_template_id</code>, Jira, Linear, and ServiceNow tickets are created from the
   * project's default integration template for <code>target</code>, so the project must have one.
   * To set a project's default integration template, see <a
   * href="https://docs.datadoghq.com/incident_response/work_management/notifications_integrations/#third-party-tickets">Third-party
   * tickets</a>. Required when <code>integration_template_id</code> is not set or <code>target
   * </code> is <code>case_management</code>. If not set, the cases are created in the Security
   * Findings project (<code>SECFIND</code>), which Datadog creates on first use. If the project
   * doesn't exist or has no default integration template for <code>target</code>, Datadog disables
   * the rule and sets <code>auto_disabled_reason</code>.
   *
   * @return projectId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PROJECT_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getProjectId() {
    return projectId;
  }

  public void setProjectId(UUID projectId) {
    this.projectId = projectId;
  }

  public TicketCreationRuleActionResponse target(TicketCreationTarget target) {
    this.target = target;
    this.unparsed |= !target.isValid();
    return this;
  }

  /**
   * The ticketing system to create tickets in. <code>case_management</code> is Datadog Work
   * Management, formerly called Case Management. <code>linear</code> is not available on the
   * Government sites (US1-FED and US2-FED).
   *
   * @return target
   */
  @JsonProperty(JSON_PROPERTY_TARGET)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TicketCreationTarget getTarget() {
    return target;
  }

  public void setTarget(TicketCreationTarget target) {
    if (!target.isValid()) {
      this.unparsed = true;
    }
    this.target = target;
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
   * @return TicketCreationRuleActionResponse
   */
  @JsonAnySetter
  public TicketCreationRuleActionResponse putAdditionalProperty(String key, Object value) {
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

  /** Return true if this TicketCreationRuleActionResponse object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TicketCreationRuleActionResponse ticketCreationRuleActionResponse =
        (TicketCreationRuleActionResponse) o;
    return Objects.equals(this.assigneeId, ticketCreationRuleActionResponse.assigneeId)
        && Objects.equals(
            this.autoDisabledReason, ticketCreationRuleActionResponse.autoDisabledReason)
        && Objects.equals(this.fields, ticketCreationRuleActionResponse.fields)
        && Objects.equals(
            this.integrationTemplateId, ticketCreationRuleActionResponse.integrationTemplateId)
        && Objects.equals(this.maxTicketsPerDay, ticketCreationRuleActionResponse.maxTicketsPerDay)
        && Objects.equals(this.projectId, ticketCreationRuleActionResponse.projectId)
        && Objects.equals(this.target, ticketCreationRuleActionResponse.target)
        && Objects.equals(
            this.additionalProperties, ticketCreationRuleActionResponse.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        assigneeId,
        autoDisabledReason,
        fields,
        integrationTemplateId,
        maxTicketsPerDay,
        projectId,
        target,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TicketCreationRuleActionResponse {\n");
    sb.append("    assigneeId: ").append(toIndentedString(assigneeId)).append("\n");
    sb.append("    autoDisabledReason: ").append(toIndentedString(autoDisabledReason)).append("\n");
    sb.append("    fields: ").append(toIndentedString(fields)).append("\n");
    sb.append("    integrationTemplateId: ")
        .append(toIndentedString(integrationTemplateId))
        .append("\n");
    sb.append("    maxTicketsPerDay: ").append(toIndentedString(maxTicketsPerDay)).append("\n");
    sb.append("    projectId: ").append(toIndentedString(projectId)).append("\n");
    sb.append("    target: ").append(toIndentedString(target)).append("\n");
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

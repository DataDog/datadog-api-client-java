/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.actions.v2.model;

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

/** The definition of <code>WorkflowDataUpdateAttributes</code> object. */
@JsonPropertyOrder({
  WorkflowDataUpdateAttributes.JSON_PROPERTY_CREATED_AT,
  WorkflowDataUpdateAttributes.JSON_PROPERTY_DESCRIPTION,
  WorkflowDataUpdateAttributes.JSON_PROPERTY_NAME,
  WorkflowDataUpdateAttributes.JSON_PROPERTY_PUBLISHED,
  WorkflowDataUpdateAttributes.JSON_PROPERTY_RUN_AS,
  WorkflowDataUpdateAttributes.JSON_PROPERTY_RUN_AS_USER_MODE,
  WorkflowDataUpdateAttributes.JSON_PROPERTY_SENSITIVE_PRIVILEGES,
  WorkflowDataUpdateAttributes.JSON_PROPERTY_SPEC,
  WorkflowDataUpdateAttributes.JSON_PROPERTY_TAGS,
  WorkflowDataUpdateAttributes.JSON_PROPERTY_UPDATED_AT,
  WorkflowDataUpdateAttributes.JSON_PROPERTY_WEBHOOK_SECRET
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class WorkflowDataUpdateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CREATED_AT = "createdAt";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_PUBLISHED = "published";
  private Boolean published;

  public static final String JSON_PROPERTY_RUN_AS = "runAs";
  private WorkflowRunAs runAs;

  public static final String JSON_PROPERTY_RUN_AS_USER_MODE = "runAsUserMode";
  private WorkflowRunAsUserMode runAsUserMode;

  public static final String JSON_PROPERTY_SENSITIVE_PRIVILEGES = "sensitivePrivileges";
  private Boolean sensitivePrivileges;

  public static final String JSON_PROPERTY_SPEC = "spec";
  private Spec spec;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = null;

  public static final String JSON_PROPERTY_UPDATED_AT = "updatedAt";
  private OffsetDateTime updatedAt;

  public static final String JSON_PROPERTY_WEBHOOK_SECRET = "webhookSecret";
  private String webhookSecret;

  /**
   * When the workflow was created.
   *
   * @return createdAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public WorkflowDataUpdateAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Description of the workflow.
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

  public WorkflowDataUpdateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the workflow.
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

  public WorkflowDataUpdateAttributes published(Boolean published) {
    this.published = published;
    return this;
  }

  /**
   * Set the workflow to published or unpublished. Workflows in an unpublished state will only be
   * executable via manual runs. Automatic triggers such as Schedule will not execute the workflow
   * until it is published.
   *
   * @return published
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PUBLISHED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getPublished() {
    return published;
  }

  public void setPublished(Boolean published) {
    this.published = published;
  }

  public WorkflowDataUpdateAttributes runAs(WorkflowRunAs runAs) {
    this.runAs = runAs;
    this.unparsed |= runAs.unparsed;
    return this;
  }

  /**
   * Identity used to run the workflow.
   *
   * @return runAs
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RUN_AS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public WorkflowRunAs getRunAs() {
    return runAs;
  }

  public void setRunAs(WorkflowRunAs runAs) {
    this.runAs = runAs;
    if (runAs != null) {
      this.unparsed |= runAs.unparsed;
    }
  }

  public WorkflowDataUpdateAttributes runAsUserMode(WorkflowRunAsUserMode runAsUserMode) {
    this.runAsUserMode = runAsUserMode;
    this.unparsed |= !runAsUserMode.isValid();
    return this;
  }

  /**
   * The effective type of identity used to run the workflow.
   *
   * @return runAsUserMode
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RUN_AS_USER_MODE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public WorkflowRunAsUserMode getRunAsUserMode() {
    return runAsUserMode;
  }

  public void setRunAsUserMode(WorkflowRunAsUserMode runAsUserMode) {
    if (!runAsUserMode.isValid()) {
      this.unparsed = true;
    }
    this.runAsUserMode = runAsUserMode;
  }

  public WorkflowDataUpdateAttributes sensitivePrivileges(Boolean sensitivePrivileges) {
    this.sensitivePrivileges = sensitivePrivileges;
    return this;
  }

  /**
   * Whether the workflow requires sensitive privileges to run. Only the workflow owner can update
   * this field. This allows it to run actions that use <a
   * href="https://docs.datadoghq.com/actions/private_actions/execution_policies/">Execution
   * Policies</a>.
   *
   * @return sensitivePrivileges
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SENSITIVE_PRIVILEGES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getSensitivePrivileges() {
    return sensitivePrivileges;
  }

  public void setSensitivePrivileges(Boolean sensitivePrivileges) {
    this.sensitivePrivileges = sensitivePrivileges;
  }

  public WorkflowDataUpdateAttributes spec(Spec spec) {
    this.spec = spec;
    this.unparsed |= spec.unparsed;
    return this;
  }

  /**
   * A complete Workflow Automation definition, including its triggers, steps, and connections.
   *
   * @return spec
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SPEC)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Spec getSpec() {
    return spec;
  }

  public void setSpec(Spec spec) {
    this.spec = spec;
    if (spec != null) {
      this.unparsed |= spec.unparsed;
    }
  }

  public WorkflowDataUpdateAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public WorkflowDataUpdateAttributes addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Tags of the workflow.
   *
   * @return tags
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TAGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getTags() {
    return tags;
  }

  public void setTags(List<String> tags) {
    this.tags = tags;
  }

  /**
   * When the workflow was last updated.
   *
   * @return updatedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UPDATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }

  public WorkflowDataUpdateAttributes webhookSecret(String webhookSecret) {
    this.webhookSecret = webhookSecret;
    return this;
  }

  /**
   * If a Webhook trigger is defined on this workflow, a webhookSecret is required and should be
   * provided here.
   *
   * @return webhookSecret
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_WEBHOOK_SECRET)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getWebhookSecret() {
    return webhookSecret;
  }

  public void setWebhookSecret(String webhookSecret) {
    this.webhookSecret = webhookSecret;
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
   * @return WorkflowDataUpdateAttributes
   */
  @JsonAnySetter
  public WorkflowDataUpdateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this WorkflowDataUpdateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    WorkflowDataUpdateAttributes workflowDataUpdateAttributes = (WorkflowDataUpdateAttributes) o;
    return Objects.equals(this.createdAt, workflowDataUpdateAttributes.createdAt)
        && Objects.equals(this.description, workflowDataUpdateAttributes.description)
        && Objects.equals(this.name, workflowDataUpdateAttributes.name)
        && Objects.equals(this.published, workflowDataUpdateAttributes.published)
        && Objects.equals(this.runAs, workflowDataUpdateAttributes.runAs)
        && Objects.equals(this.runAsUserMode, workflowDataUpdateAttributes.runAsUserMode)
        && Objects.equals(
            this.sensitivePrivileges, workflowDataUpdateAttributes.sensitivePrivileges)
        && Objects.equals(this.spec, workflowDataUpdateAttributes.spec)
        && Objects.equals(this.tags, workflowDataUpdateAttributes.tags)
        && Objects.equals(this.updatedAt, workflowDataUpdateAttributes.updatedAt)
        && Objects.equals(this.webhookSecret, workflowDataUpdateAttributes.webhookSecret)
        && Objects.equals(
            this.additionalProperties, workflowDataUpdateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        createdAt,
        description,
        name,
        published,
        runAs,
        runAsUserMode,
        sensitivePrivileges,
        spec,
        tags,
        updatedAt,
        webhookSecret,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class WorkflowDataUpdateAttributes {\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    published: ").append(toIndentedString(published)).append("\n");
    sb.append("    runAs: ").append(toIndentedString(runAs)).append("\n");
    sb.append("    runAsUserMode: ").append(toIndentedString(runAsUserMode)).append("\n");
    sb.append("    sensitivePrivileges: ")
        .append(toIndentedString(sensitivePrivileges))
        .append("\n");
    sb.append("    spec: ").append(toIndentedString(spec)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    webhookSecret: ").append(toIndentedString(webhookSecret)).append("\n");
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

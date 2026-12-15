/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.actions.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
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

/** Attributes of a workflow returned in a list response. */
@JsonPropertyOrder({
  WorkflowListItemAttributes.JSON_PROPERTY_CREATED_AT,
  WorkflowListItemAttributes.JSON_PROPERTY_DESCRIPTION,
  WorkflowListItemAttributes.JSON_PROPERTY_NAME,
  WorkflowListItemAttributes.JSON_PROPERTY_PUBLISHED,
  WorkflowListItemAttributes.JSON_PROPERTY_RUN_AS_USER_MODE,
  WorkflowListItemAttributes.JSON_PROPERTY_SENSITIVE_PRIVILEGES,
  WorkflowListItemAttributes.JSON_PROPERTY_SPEC,
  WorkflowListItemAttributes.JSON_PROPERTY_TAGS,
  WorkflowListItemAttributes.JSON_PROPERTY_UPDATED_AT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class WorkflowListItemAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CREATED_AT = "createdAt";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_PUBLISHED = "published";
  private Boolean published;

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

  public WorkflowListItemAttributes() {}

  @JsonCreator
  public WorkflowListItemAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name) {
    this.name = name;
  }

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

  public WorkflowListItemAttributes description(String description) {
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

  public WorkflowListItemAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the workflow.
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

  public WorkflowListItemAttributes published(Boolean published) {
    this.published = published;
    return this;
  }

  /**
   * Whether the workflow is published. Unpublished workflows can only be run manually. Automatic
   * triggers such as Schedule do not fire until the workflow is published.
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

  public WorkflowListItemAttributes runAsUserMode(WorkflowRunAsUserMode runAsUserMode) {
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

  public WorkflowListItemAttributes sensitivePrivileges(Boolean sensitivePrivileges) {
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

  public WorkflowListItemAttributes spec(Spec spec) {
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

  public WorkflowListItemAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public WorkflowListItemAttributes addTagsItem(String tagsItem) {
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
   * @return WorkflowListItemAttributes
   */
  @JsonAnySetter
  public WorkflowListItemAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this WorkflowListItemAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    WorkflowListItemAttributes workflowListItemAttributes = (WorkflowListItemAttributes) o;
    return Objects.equals(this.createdAt, workflowListItemAttributes.createdAt)
        && Objects.equals(this.description, workflowListItemAttributes.description)
        && Objects.equals(this.name, workflowListItemAttributes.name)
        && Objects.equals(this.published, workflowListItemAttributes.published)
        && Objects.equals(this.runAsUserMode, workflowListItemAttributes.runAsUserMode)
        && Objects.equals(this.sensitivePrivileges, workflowListItemAttributes.sensitivePrivileges)
        && Objects.equals(this.spec, workflowListItemAttributes.spec)
        && Objects.equals(this.tags, workflowListItemAttributes.tags)
        && Objects.equals(this.updatedAt, workflowListItemAttributes.updatedAt)
        && Objects.equals(
            this.additionalProperties, workflowListItemAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        createdAt,
        description,
        name,
        published,
        runAsUserMode,
        sensitivePrivileges,
        spec,
        tags,
        updatedAt,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class WorkflowListItemAttributes {\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    published: ").append(toIndentedString(published)).append("\n");
    sb.append("    runAsUserMode: ").append(toIndentedString(runAsUserMode)).append("\n");
    sb.append("    sensitivePrivileges: ")
        .append(toIndentedString(sensitivePrivileges))
        .append("\n");
    sb.append("    spec: ").append(toIndentedString(spec)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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

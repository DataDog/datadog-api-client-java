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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Project creation attributes. */
@JsonPropertyOrder({
  ProjectCreateAttributes.JSON_PROPERTY_DEFAULT_WORK_TYPE_ID,
  ProjectCreateAttributes.JSON_PROPERTY_ENABLED_CUSTOM_CASE_TYPES,
  ProjectCreateAttributes.JSON_PROPERTY_KEY,
  ProjectCreateAttributes.JSON_PROPERTY_NAME,
  ProjectCreateAttributes.JSON_PROPERTY_TEAM_UUID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ProjectCreateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DEFAULT_WORK_TYPE_ID = "default_work_type_id";
  private String defaultWorkTypeId;

  public static final String JSON_PROPERTY_ENABLED_CUSTOM_CASE_TYPES = "enabled_custom_case_types";
  private List<String> enabledCustomCaseTypes = null;

  public static final String JSON_PROPERTY_KEY = "key";
  private String key;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_TEAM_UUID = "team_uuid";
  private String teamUuid;

  public ProjectCreateAttributes() {}

  @JsonCreator
  public ProjectCreateAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_KEY) String key,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name) {
    this.key = key;
    this.name = name;
  }

  public ProjectCreateAttributes defaultWorkTypeId(String defaultWorkTypeId) {
    this.defaultWorkTypeId = defaultWorkTypeId;
    return this;
  }

  /**
   * The project's default work item type ID. Must be the Standard work item type ID (<code>
   * 00000000-0000-0000-0000-000000000001</code>) or one of <code>enabled_custom_case_types</code>.
   * Defaults to the Standard type ID when omitted.
   *
   * @return defaultWorkTypeId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DEFAULT_WORK_TYPE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDefaultWorkTypeId() {
    return defaultWorkTypeId;
  }

  public void setDefaultWorkTypeId(String defaultWorkTypeId) {
    this.defaultWorkTypeId = defaultWorkTypeId;
  }

  public ProjectCreateAttributes enabledCustomCaseTypes(List<String> enabledCustomCaseTypes) {
    this.enabledCustomCaseTypes = enabledCustomCaseTypes;
    return this;
  }

  public ProjectCreateAttributes addEnabledCustomCaseTypesItem(String enabledCustomCaseTypesItem) {
    if (this.enabledCustomCaseTypes == null) {
      this.enabledCustomCaseTypes = new ArrayList<>();
    }
    this.enabledCustomCaseTypes.add(enabledCustomCaseTypesItem);
    return this;
  }

  /**
   * List of enabled custom work item type IDs.
   *
   * @return enabledCustomCaseTypes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENABLED_CUSTOM_CASE_TYPES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getEnabledCustomCaseTypes() {
    return enabledCustomCaseTypes;
  }

  public void setEnabledCustomCaseTypes(List<String> enabledCustomCaseTypes) {
    this.enabledCustomCaseTypes = enabledCustomCaseTypes;
  }

  public ProjectCreateAttributes key(String key) {
    this.key = key;
    return this;
  }

  /**
   * Project's key. Cannot be "CASE".
   *
   * @return key
   */
  @JsonProperty(JSON_PROPERTY_KEY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getKey() {
    return key;
  }

  public void setKey(String key) {
    this.key = key;
  }

  public ProjectCreateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Project name.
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

  public ProjectCreateAttributes teamUuid(String teamUuid) {
    this.teamUuid = teamUuid;
    return this;
  }

  /**
   * Team UUID to associate with the project.
   *
   * @return teamUuid
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TEAM_UUID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTeamUuid() {
    return teamUuid;
  }

  public void setTeamUuid(String teamUuid) {
    this.teamUuid = teamUuid;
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
   * @return ProjectCreateAttributes
   */
  @JsonAnySetter
  public ProjectCreateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ProjectCreateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ProjectCreateAttributes projectCreateAttributes = (ProjectCreateAttributes) o;
    return Objects.equals(this.defaultWorkTypeId, projectCreateAttributes.defaultWorkTypeId)
        && Objects.equals(
            this.enabledCustomCaseTypes, projectCreateAttributes.enabledCustomCaseTypes)
        && Objects.equals(this.key, projectCreateAttributes.key)
        && Objects.equals(this.name, projectCreateAttributes.name)
        && Objects.equals(this.teamUuid, projectCreateAttributes.teamUuid)
        && Objects.equals(this.additionalProperties, projectCreateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        defaultWorkTypeId, enabledCustomCaseTypes, key, name, teamUuid, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ProjectCreateAttributes {\n");
    sb.append("    defaultWorkTypeId: ").append(toIndentedString(defaultWorkTypeId)).append("\n");
    sb.append("    enabledCustomCaseTypes: ")
        .append(toIndentedString(enabledCustomCaseTypes))
        .append("\n");
    sb.append("    key: ").append(toIndentedString(key)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    teamUuid: ").append(toIndentedString(teamUuid)).append("\n");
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

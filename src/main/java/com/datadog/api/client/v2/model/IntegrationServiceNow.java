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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * ServiceNow integration settings. Use <code>template_id</code>; legacy sync fields are deprecated.
 */
@JsonPropertyOrder({
  IntegrationServiceNow.JSON_PROPERTY_ASSIGNMENT_GROUP,
  IntegrationServiceNow.JSON_PROPERTY_AUTO_CREATION,
  IntegrationServiceNow.JSON_PROPERTY_ENABLED,
  IntegrationServiceNow.JSON_PROPERTY_INSTANCE_NAME,
  IntegrationServiceNow.JSON_PROPERTY_SYNC_CONFIG,
  IntegrationServiceNow.JSON_PROPERTY_TEMPLATE_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IntegrationServiceNow {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ASSIGNMENT_GROUP = "assignment_group";
  private String assignmentGroup;

  public static final String JSON_PROPERTY_AUTO_CREATION = "auto_creation";
  private IntegrationServiceNowAutoCreation autoCreation;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_INSTANCE_NAME = "instance_name";
  private String instanceName;

  public static final String JSON_PROPERTY_SYNC_CONFIG = "sync_config";
  private IntegrationServiceNowSyncConfig syncConfig;

  public static final String JSON_PROPERTY_TEMPLATE_ID = "template_id";
  private String templateId;

  public IntegrationServiceNow assignmentGroup(String assignmentGroup) {
    this.assignmentGroup = assignmentGroup;
    return this;
  }

  /**
   * Deprecated: Assignment group. Use <code>template_id</code> and integration templates instead.
   *
   * @return assignmentGroup
   * @deprecated
   */
  @Deprecated
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ASSIGNMENT_GROUP)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAssignmentGroup() {
    return assignmentGroup;
  }

  @Deprecated
  public void setAssignmentGroup(String assignmentGroup) {
    this.assignmentGroup = assignmentGroup;
  }

  public IntegrationServiceNow autoCreation(IntegrationServiceNowAutoCreation autoCreation) {
    this.autoCreation = autoCreation;
    this.unparsed |= autoCreation.unparsed;
    return this;
  }

  /**
   * Deprecated: Auto-creation settings for ServiceNow incidents from work items. Use automation
   * rules with <code>ROUTE_TO_INTEGRATION</code> instead.
   *
   * @return autoCreation
   * @deprecated
   */
  @Deprecated
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_AUTO_CREATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IntegrationServiceNowAutoCreation getAutoCreation() {
    return autoCreation;
  }

  @Deprecated
  public void setAutoCreation(IntegrationServiceNowAutoCreation autoCreation) {
    this.autoCreation = autoCreation;
    if (autoCreation != null) {
      this.unparsed |= autoCreation.unparsed;
    }
  }

  public IntegrationServiceNow enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Deprecated: Whether ServiceNow integration is enabled. Use <code>template_id</code> and
   * integration templates instead.
   *
   * @return enabled
   * @deprecated
   */
  @Deprecated
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getEnabled() {
    return enabled;
  }

  @Deprecated
  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  public IntegrationServiceNow instanceName(String instanceName) {
    this.instanceName = instanceName;
    return this;
  }

  /**
   * Deprecated: ServiceNow instance name. Use <code>template_id</code> and integration templates
   * instead.
   *
   * @return instanceName
   * @deprecated
   */
  @Deprecated
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INSTANCE_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getInstanceName() {
    return instanceName;
  }

  @Deprecated
  public void setInstanceName(String instanceName) {
    this.instanceName = instanceName;
  }

  public IntegrationServiceNow syncConfig(IntegrationServiceNowSyncConfig syncConfig) {
    this.syncConfig = syncConfig;
    this.unparsed |= syncConfig.unparsed;
    return this;
  }

  /**
   * Deprecated: Synchronization configuration for ServiceNow integration. Use <code>template_id
   * </code> and integration templates instead.
   *
   * @return syncConfig
   * @deprecated
   */
  @Deprecated
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SYNC_CONFIG)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IntegrationServiceNowSyncConfig getSyncConfig() {
    return syncConfig;
  }

  @Deprecated
  public void setSyncConfig(IntegrationServiceNowSyncConfig syncConfig) {
    this.syncConfig = syncConfig;
    if (syncConfig != null) {
      this.unparsed |= syncConfig.unparsed;
    }
  }

  public IntegrationServiceNow templateId(String templateId) {
    this.templateId = templateId;
    return this;
  }

  /**
   * Identifier of the ServiceNow integration template pinned to this project as its default
   * destination. Set to an empty string on update to clear the pin.
   *
   * @return templateId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TEMPLATE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTemplateId() {
    return templateId;
  }

  public void setTemplateId(String templateId) {
    this.templateId = templateId;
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
   * @return IntegrationServiceNow
   */
  @JsonAnySetter
  public IntegrationServiceNow putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IntegrationServiceNow object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IntegrationServiceNow integrationServiceNow = (IntegrationServiceNow) o;
    return Objects.equals(this.assignmentGroup, integrationServiceNow.assignmentGroup)
        && Objects.equals(this.autoCreation, integrationServiceNow.autoCreation)
        && Objects.equals(this.enabled, integrationServiceNow.enabled)
        && Objects.equals(this.instanceName, integrationServiceNow.instanceName)
        && Objects.equals(this.syncConfig, integrationServiceNow.syncConfig)
        && Objects.equals(this.templateId, integrationServiceNow.templateId)
        && Objects.equals(this.additionalProperties, integrationServiceNow.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        assignmentGroup,
        autoCreation,
        enabled,
        instanceName,
        syncConfig,
        templateId,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IntegrationServiceNow {\n");
    sb.append("    assignmentGroup: ").append(toIndentedString(assignmentGroup)).append("\n");
    sb.append("    autoCreation: ").append(toIndentedString(autoCreation)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    instanceName: ").append(toIndentedString(instanceName)).append("\n");
    sb.append("    syncConfig: ").append(toIndentedString(syncConfig)).append("\n");
    sb.append("    templateId: ").append(toIndentedString(templateId)).append("\n");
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

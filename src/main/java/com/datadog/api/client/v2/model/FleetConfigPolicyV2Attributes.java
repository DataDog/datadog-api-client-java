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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Attributes of a Fleet Automation configuration policy returned on read. */
@JsonPropertyOrder({
  FleetConfigPolicyV2Attributes.JSON_PROPERTY_CONFIG_OPERATIONS,
  FleetConfigPolicyV2Attributes.JSON_PROPERTY_CREATED_AT_UNIX,
  FleetConfigPolicyV2Attributes.JSON_PROPERTY_CREATED_BY,
  FleetConfigPolicyV2Attributes.JSON_PROPERTY_DESCRIPTION,
  FleetConfigPolicyV2Attributes.JSON_PROPERTY_LATEST_RECONCILIATION,
  FleetConfigPolicyV2Attributes.JSON_PROPERTY_NAME,
  FleetConfigPolicyV2Attributes.JSON_PROPERTY_QUERY,
  FleetConfigPolicyV2Attributes.JSON_PROPERTY_STATUS,
  FleetConfigPolicyV2Attributes.JSON_PROPERTY_TAGS,
  FleetConfigPolicyV2Attributes.JSON_PROPERTY_TARGET_PACKAGES,
  FleetConfigPolicyV2Attributes.JSON_PROPERTY_UPDATED_AT_UNIX,
  FleetConfigPolicyV2Attributes.JSON_PROPERTY_UPDATED_BY,
  FleetConfigPolicyV2Attributes.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FleetConfigPolicyV2Attributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONFIG_OPERATIONS = "config_operations";
  private String configOperations;

  public static final String JSON_PROPERTY_CREATED_AT_UNIX = "created_at_unix";
  private Long createdAtUnix;

  public static final String JSON_PROPERTY_CREATED_BY = "created_by";
  private String createdBy;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_LATEST_RECONCILIATION = "latest_reconciliation";
  private FleetConfigPolicyV2ReconciliationSummary latestReconciliation;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_QUERY = "query";
  private String query;

  public static final String JSON_PROPERTY_STATUS = "status";
  private FleetConfigPolicyV2Status status = FleetConfigPolicyV2Status.ACTIVE;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = new ArrayList<>();

  public static final String JSON_PROPERTY_TARGET_PACKAGES = "target_packages";
  private List<FleetConfigPolicyV2TargetPackage> targetPackages = new ArrayList<>();

  public static final String JSON_PROPERTY_UPDATED_AT_UNIX = "updated_at_unix";
  private Long updatedAtUnix;

  public static final String JSON_PROPERTY_UPDATED_BY = "updated_by";
  private String updatedBy;

  public static final String JSON_PROPERTY_VERSION = "version";
  private Long version;

  public FleetConfigPolicyV2Attributes() {}

  @JsonCreator
  public FleetConfigPolicyV2Attributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CONFIG_OPERATIONS)
          String configOperations,
      @JsonProperty(required = true, value = JSON_PROPERTY_DESCRIPTION) String description,
      @JsonProperty(required = true, value = JSON_PROPERTY_LATEST_RECONCILIATION)
          FleetConfigPolicyV2ReconciliationSummary latestReconciliation,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY) String query,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS) FleetConfigPolicyV2Status status,
      @JsonProperty(required = true, value = JSON_PROPERTY_TAGS) List<String> tags,
      @JsonProperty(required = true, value = JSON_PROPERTY_TARGET_PACKAGES)
          List<FleetConfigPolicyV2TargetPackage> targetPackages,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERSION) Long version) {
    this.configOperations = configOperations;
    this.description = description;
    this.latestReconciliation = latestReconciliation;
    if (latestReconciliation != null) {
      this.unparsed |= latestReconciliation.unparsed;
    }
    this.name = name;
    this.query = query;
    this.status = status;
    this.unparsed |= !status.isValid();
    this.tags = tags;
    this.targetPackages = targetPackages;
    for (FleetConfigPolicyV2TargetPackage item : targetPackages) {
      this.unparsed |= item.unparsed;
    }
    this.version = version;
  }

  public FleetConfigPolicyV2Attributes configOperations(String configOperations) {
    this.configOperations = configOperations;
    return this;
  }

  /**
   * JSON-encoded array of installer file operations. Extracted secrets are represented as <code>
   * SEC[uuid]</code> references, never plain text.
   *
   * @return configOperations
   */
  @JsonProperty(JSON_PROPERTY_CONFIG_OPERATIONS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getConfigOperations() {
    return configOperations;
  }

  public void setConfigOperations(String configOperations) {
    this.configOperations = configOperations;
  }

  public FleetConfigPolicyV2Attributes createdAtUnix(Long createdAtUnix) {
    this.createdAtUnix = createdAtUnix;
    return this;
  }

  /**
   * Unix timestamp in seconds when the configuration policy was created.
   *
   * @return createdAtUnix
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_AT_UNIX)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getCreatedAtUnix() {
    return createdAtUnix;
  }

  public void setCreatedAtUnix(Long createdAtUnix) {
    this.createdAtUnix = createdAtUnix;
  }

  public FleetConfigPolicyV2Attributes createdBy(String createdBy) {
    this.createdBy = createdBy;
    return this;
  }

  /**
   * Handle of the authenticated user or service account that created the configuration policy.
   *
   * @return createdBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
  }

  public FleetConfigPolicyV2Attributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Description of the configuration policy.
   *
   * @return description
   */
  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public FleetConfigPolicyV2Attributes latestReconciliation(
      FleetConfigPolicyV2ReconciliationSummary latestReconciliation) {
    this.latestReconciliation = latestReconciliation;
    if (latestReconciliation != null) {
      this.unparsed |= latestReconciliation.unparsed;
    }
    return this;
  }

  /**
   * Summary of the latest reconciliation job for the configuration policy, or <code>null</code> if
   * none has run.
   *
   * @return latestReconciliation
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LATEST_RECONCILIATION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public FleetConfigPolicyV2ReconciliationSummary getLatestReconciliation() {
    return latestReconciliation;
  }

  public void setLatestReconciliation(
      FleetConfigPolicyV2ReconciliationSummary latestReconciliation) {
    this.latestReconciliation = latestReconciliation;
    if (latestReconciliation != null) {
      this.unparsed |= latestReconciliation.unparsed;
    }
  }

  public FleetConfigPolicyV2Attributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Human-readable name of the configuration policy.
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

  public FleetConfigPolicyV2Attributes query(String query) {
    this.query = query;
    return this;
  }

  /**
   * Fleet host filter query. An empty string matches all hosts.
   *
   * @return query
   */
  @JsonProperty(JSON_PROPERTY_QUERY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getQuery() {
    return query;
  }

  public void setQuery(String query) {
    this.query = query;
  }

  public FleetConfigPolicyV2Attributes status(FleetConfigPolicyV2Status status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * Lifecycle status of a configuration policy.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public FleetConfigPolicyV2Status getStatus() {
    return status;
  }

  public void setStatus(FleetConfigPolicyV2Status status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public FleetConfigPolicyV2Attributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public FleetConfigPolicyV2Attributes addTagsItem(String tagsItem) {
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Policy metadata tags, separate from agent configuration tags.
   *
   * @return tags
   */
  @JsonProperty(JSON_PROPERTY_TAGS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getTags() {
    return tags;
  }

  public void setTags(List<String> tags) {
    this.tags = tags;
  }

  public FleetConfigPolicyV2Attributes targetPackages(
      List<FleetConfigPolicyV2TargetPackage> targetPackages) {
    this.targetPackages = targetPackages;
    for (FleetConfigPolicyV2TargetPackage item : targetPackages) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public FleetConfigPolicyV2Attributes addTargetPackagesItem(
      FleetConfigPolicyV2TargetPackage targetPackagesItem) {
    this.targetPackages.add(targetPackagesItem);
    this.unparsed |= targetPackagesItem.unparsed;
    return this;
  }

  /**
   * Prepared APM packages managed by the configuration policy.
   *
   * @return targetPackages
   */
  @JsonProperty(JSON_PROPERTY_TARGET_PACKAGES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<FleetConfigPolicyV2TargetPackage> getTargetPackages() {
    return targetPackages;
  }

  public void setTargetPackages(List<FleetConfigPolicyV2TargetPackage> targetPackages) {
    this.targetPackages = targetPackages;
    if (targetPackages != null) {
      for (FleetConfigPolicyV2TargetPackage item : targetPackages) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public FleetConfigPolicyV2Attributes updatedAtUnix(Long updatedAtUnix) {
    this.updatedAtUnix = updatedAtUnix;
    return this;
  }

  /**
   * Unix timestamp in seconds when the configuration policy was last updated.
   *
   * @return updatedAtUnix
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UPDATED_AT_UNIX)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getUpdatedAtUnix() {
    return updatedAtUnix;
  }

  public void setUpdatedAtUnix(Long updatedAtUnix) {
    this.updatedAtUnix = updatedAtUnix;
  }

  public FleetConfigPolicyV2Attributes updatedBy(String updatedBy) {
    this.updatedBy = updatedBy;
    return this;
  }

  /**
   * Handle of the authenticated user or service account that last updated the configuration policy.
   *
   * @return updatedBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UPDATED_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getUpdatedBy() {
    return updatedBy;
  }

  public void setUpdatedBy(String updatedBy) {
    this.updatedBy = updatedBy;
  }

  public FleetConfigPolicyV2Attributes version(Long version) {
    this.version = version;
    return this;
  }

  /**
   * Server-owned version, starting at 1 and incremented on each replacement. minimum: 1
   *
   * @return version
   */
  @JsonProperty(JSON_PROPERTY_VERSION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getVersion() {
    return version;
  }

  public void setVersion(Long version) {
    this.version = version;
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
   * @return FleetConfigPolicyV2Attributes
   */
  @JsonAnySetter
  public FleetConfigPolicyV2Attributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this FleetConfigPolicyV2Attributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FleetConfigPolicyV2Attributes fleetConfigPolicyV2Attributes = (FleetConfigPolicyV2Attributes) o;
    return Objects.equals(this.configOperations, fleetConfigPolicyV2Attributes.configOperations)
        && Objects.equals(this.createdAtUnix, fleetConfigPolicyV2Attributes.createdAtUnix)
        && Objects.equals(this.createdBy, fleetConfigPolicyV2Attributes.createdBy)
        && Objects.equals(this.description, fleetConfigPolicyV2Attributes.description)
        && Objects.equals(
            this.latestReconciliation, fleetConfigPolicyV2Attributes.latestReconciliation)
        && Objects.equals(this.name, fleetConfigPolicyV2Attributes.name)
        && Objects.equals(this.query, fleetConfigPolicyV2Attributes.query)
        && Objects.equals(this.status, fleetConfigPolicyV2Attributes.status)
        && Objects.equals(this.tags, fleetConfigPolicyV2Attributes.tags)
        && Objects.equals(this.targetPackages, fleetConfigPolicyV2Attributes.targetPackages)
        && Objects.equals(this.updatedAtUnix, fleetConfigPolicyV2Attributes.updatedAtUnix)
        && Objects.equals(this.updatedBy, fleetConfigPolicyV2Attributes.updatedBy)
        && Objects.equals(this.version, fleetConfigPolicyV2Attributes.version)
        && Objects.equals(
            this.additionalProperties, fleetConfigPolicyV2Attributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        configOperations,
        createdAtUnix,
        createdBy,
        description,
        latestReconciliation,
        name,
        query,
        status,
        tags,
        targetPackages,
        updatedAtUnix,
        updatedBy,
        version,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FleetConfigPolicyV2Attributes {\n");
    sb.append("    configOperations: ").append(toIndentedString(configOperations)).append("\n");
    sb.append("    createdAtUnix: ").append(toIndentedString(createdAtUnix)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    latestReconciliation: ")
        .append(toIndentedString(latestReconciliation))
        .append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    targetPackages: ").append(toIndentedString(targetPackages)).append("\n");
    sb.append("    updatedAtUnix: ").append(toIndentedString(updatedAtUnix)).append("\n");
    sb.append("    updatedBy: ").append(toIndentedString(updatedBy)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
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

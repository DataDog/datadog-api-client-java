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
import org.openapitools.jackson.nullable.JsonNullable;

/** Attributes for creating a configuration policy. */
@JsonPropertyOrder({
  FleetConfigPolicyV2CreateAttributes.JSON_PROPERTY_CONFIG_OPERATIONS,
  FleetConfigPolicyV2CreateAttributes.JSON_PROPERTY_DESCRIPTION,
  FleetConfigPolicyV2CreateAttributes.JSON_PROPERTY_NAME,
  FleetConfigPolicyV2CreateAttributes.JSON_PROPERTY_QUERY,
  FleetConfigPolicyV2CreateAttributes.JSON_PROPERTY_STATUS,
  FleetConfigPolicyV2CreateAttributes.JSON_PROPERTY_TAGS,
  FleetConfigPolicyV2CreateAttributes.JSON_PROPERTY_TARGET_PACKAGES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FleetConfigPolicyV2CreateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONFIG_OPERATIONS = "config_operations";
  private String configOperations;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_QUERY = "query";
  private String query;

  public static final String JSON_PROPERTY_STATUS = "status";
  private FleetConfigPolicyV2Status status = FleetConfigPolicyV2Status.ACTIVE;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private JsonNullable<List<String>> tags = JsonNullable.<List<String>>undefined();

  public static final String JSON_PROPERTY_TARGET_PACKAGES = "target_packages";
  private JsonNullable<List<FleetConfigPolicyV2TargetPackage>> targetPackages =
      JsonNullable.<List<FleetConfigPolicyV2TargetPackage>>undefined();

  public FleetConfigPolicyV2CreateAttributes() {}

  @JsonCreator
  public FleetConfigPolicyV2CreateAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CONFIG_OPERATIONS)
          String configOperations,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name) {
    this.configOperations = configOperations;
    this.name = name;
  }

  public FleetConfigPolicyV2CreateAttributes configOperations(String configOperations) {
    this.configOperations = configOperations;
    return this;
  }

  /**
   * JSON string encoding a non-empty array of installer file operations (<code>delete</code>,
   * <code>merge-patch</code> with an object <code>patch</code>, or <code>jq</code> with an object
   * <code>arguments</code> and a canonical add-tag, delete-tag, or replace-tag <code>transform
   * </code>). Plain text secrets marked by the configuration schema are extracted into <code>
   * SEC[uuid]</code> references; external <code>ENC[...]</code> handles are preserved.
   * Customer-supplied <code>SEC[...]</code> references and <code>RES[...]</code> restore
   * placeholders are rejected with <code>400</code>.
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

  public FleetConfigPolicyV2CreateAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Optional policy description. Defaults to an empty string when omitted.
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

  public FleetConfigPolicyV2CreateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Non-empty, non-whitespace human-readable name for the configuration policy.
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

  public FleetConfigPolicyV2CreateAttributes query(String query) {
    this.query = query;
    return this;
  }

  /**
   * Fleet host filter query. An omitted or empty query matches all hosts.
   *
   * @return query
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_QUERY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getQuery() {
    return query;
  }

  public void setQuery(String query) {
    this.query = query;
  }

  public FleetConfigPolicyV2CreateAttributes status(FleetConfigPolicyV2Status status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * Lifecycle status of a configuration policy.
   *
   * @return status
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public FleetConfigPolicyV2Status getStatus() {
    return status;
  }

  public void setStatus(FleetConfigPolicyV2Status status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public FleetConfigPolicyV2CreateAttributes tags(List<String> tags) {
    this.tags = JsonNullable.<List<String>>of(tags);
    return this;
  }

  public FleetConfigPolicyV2CreateAttributes addTagsItem(String tagsItem) {
    if (this.tags == null || !this.tags.isPresent()) {
      this.tags = JsonNullable.<List<String>>of(new ArrayList<>());
    }
    try {
      this.tags.get().add(tagsItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * Policy metadata tags, separate from agent configuration tags. Omitted or <code>null</code>
   * values become an empty array.
   *
   * @return tags
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public List<String> getTags() {
    return tags.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_TAGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<List<String>> getTags_JsonNullable() {
    return tags;
  }

  @JsonProperty(JSON_PROPERTY_TAGS)
  public void setTags_JsonNullable(JsonNullable<List<String>> tags) {
    this.tags = tags;
  }

  public void setTags(List<String> tags) {
    this.tags = JsonNullable.<List<String>>of(tags);
  }

  public FleetConfigPolicyV2CreateAttributes targetPackages(
      List<FleetConfigPolicyV2TargetPackage> targetPackages) {
    this.targetPackages = JsonNullable.<List<FleetConfigPolicyV2TargetPackage>>of(targetPackages);
    return this;
  }

  public FleetConfigPolicyV2CreateAttributes addTargetPackagesItem(
      FleetConfigPolicyV2TargetPackage targetPackagesItem) {
    if (this.targetPackages == null || !this.targetPackages.isPresent()) {
      this.targetPackages =
          JsonNullable.<List<FleetConfigPolicyV2TargetPackage>>of(new ArrayList<>());
    }
    try {
      this.targetPackages.get().add(targetPackagesItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * APM packages with names starting with the case-sensitive prefix <code>datadog-apm</code>.
   * Omitted or <code>null</code> values become an empty array. Non-injector packages require a
   * version available in the organization's catalog; library major/minor aliases are preserved.
   * Explicit <code>datadog-apm-inject</code> entries are stripped, and the latest available
   * injector is selected automatically when an APM library is present.
   *
   * @return targetPackages
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public List<FleetConfigPolicyV2TargetPackage> getTargetPackages() {
    return targetPackages.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_TARGET_PACKAGES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<List<FleetConfigPolicyV2TargetPackage>> getTargetPackages_JsonNullable() {
    return targetPackages;
  }

  @JsonProperty(JSON_PROPERTY_TARGET_PACKAGES)
  public void setTargetPackages_JsonNullable(
      JsonNullable<List<FleetConfigPolicyV2TargetPackage>> targetPackages) {
    this.targetPackages = targetPackages;
  }

  public void setTargetPackages(List<FleetConfigPolicyV2TargetPackage> targetPackages) {
    this.targetPackages = JsonNullable.<List<FleetConfigPolicyV2TargetPackage>>of(targetPackages);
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
   * @return FleetConfigPolicyV2CreateAttributes
   */
  @JsonAnySetter
  public FleetConfigPolicyV2CreateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this FleetConfigPolicyV2CreateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FleetConfigPolicyV2CreateAttributes fleetConfigPolicyV2CreateAttributes =
        (FleetConfigPolicyV2CreateAttributes) o;
    return Objects.equals(
            this.configOperations, fleetConfigPolicyV2CreateAttributes.configOperations)
        && Objects.equals(this.description, fleetConfigPolicyV2CreateAttributes.description)
        && Objects.equals(this.name, fleetConfigPolicyV2CreateAttributes.name)
        && Objects.equals(this.query, fleetConfigPolicyV2CreateAttributes.query)
        && Objects.equals(this.status, fleetConfigPolicyV2CreateAttributes.status)
        && Objects.equals(this.tags, fleetConfigPolicyV2CreateAttributes.tags)
        && Objects.equals(this.targetPackages, fleetConfigPolicyV2CreateAttributes.targetPackages)
        && Objects.equals(
            this.additionalProperties, fleetConfigPolicyV2CreateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        configOperations,
        description,
        name,
        query,
        status,
        tags,
        targetPackages,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FleetConfigPolicyV2CreateAttributes {\n");
    sb.append("    configOperations: ").append(toIndentedString(configOperations)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    targetPackages: ").append(toIndentedString(targetPackages)).append("\n");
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

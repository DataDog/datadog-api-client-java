/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.featureflags.v2.model;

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

/** The fields of the saved filter to create. */
@JsonPropertyOrder({
  CreateSavedFilterAttributes.JSON_PROPERTY_CREATION_TYPE,
  CreateSavedFilterAttributes.JSON_PROPERTY_DESCRIPTION,
  CreateSavedFilterAttributes.JSON_PROPERTY_MIGRATION_METADATA,
  CreateSavedFilterAttributes.JSON_PROPERTY_NAME,
  CreateSavedFilterAttributes.JSON_PROPERTY_TARGETING_RULES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CreateSavedFilterAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CREATION_TYPE = "creation_type";
  private SavedFilterCreationType creationType;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_MIGRATION_METADATA = "migration_metadata";
  private Map<String, Object> migrationMetadata = null;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_TARGETING_RULES = "targeting_rules";
  private List<SavedFilterTargetingRuleRequest> targetingRules = new ArrayList<>();

  public CreateSavedFilterAttributes() {}

  @JsonCreator
  public CreateSavedFilterAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_TARGETING_RULES)
          List<SavedFilterTargetingRuleRequest> targetingRules) {
    this.name = name;
    this.targetingRules = targetingRules;
    for (SavedFilterTargetingRuleRequest item : targetingRules) {
      this.unparsed |= item.unparsed;
    }
  }

  public CreateSavedFilterAttributes creationType(SavedFilterCreationType creationType) {
    this.creationType = creationType;
    this.unparsed |= !creationType.isValid();
    return this;
  }

  /**
   * How the saved filter was authored. RULES indicates rule-based authoring and LIST indicates list
   * import. Both types return targeting rules and conditions.
   *
   * @return creationType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATION_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SavedFilterCreationType getCreationType() {
    return creationType;
  }

  public void setCreationType(SavedFilterCreationType creationType) {
    if (!creationType.isValid()) {
      this.unparsed = true;
    }
    this.creationType = creationType;
  }

  public CreateSavedFilterAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * An optional description of the saved filter.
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

  public CreateSavedFilterAttributes migrationMetadata(Map<String, Object> migrationMetadata) {
    this.migrationMetadata = migrationMetadata;
    return this;
  }

  public CreateSavedFilterAttributes putMigrationMetadataItem(
      String key, Object migrationMetadataItem) {
    if (this.migrationMetadata == null) {
      this.migrationMetadata = new HashMap<>();
    }
    this.migrationMetadata.put(key, migrationMetadataItem);
    return this;
  }

  /**
   * Optional JSON metadata recording where a saved filter came from. Returned by both the create
   * and list operations, which lets a migration tool match stored filters against its source system
   * and skip the ones it has already imported. The serialized value must not exceed 4096 bytes.
   *
   * @return migrationMetadata
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MIGRATION_METADATA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, Object> getMigrationMetadata() {
    return migrationMetadata;
  }

  public void setMigrationMetadata(Map<String, Object> migrationMetadata) {
    this.migrationMetadata = migrationMetadata;
  }

  public CreateSavedFilterAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the saved filter. Must be unique within the organization. A name that is already in
   * use returns a 409 response.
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

  public CreateSavedFilterAttributes targetingRules(
      List<SavedFilterTargetingRuleRequest> targetingRules) {
    this.targetingRules = targetingRules;
    for (SavedFilterTargetingRuleRequest item : targetingRules) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public CreateSavedFilterAttributes addTargetingRulesItem(
      SavedFilterTargetingRuleRequest targetingRulesItem) {
    this.targetingRules.add(targetingRulesItem);
    this.unparsed |= targetingRulesItem.unparsed;
    return this;
  }

  /**
   * Targeting rules combined with OR. Conditions within each rule are combined with AND. Must
   * contain at least one rule. Saved filters cannot reference other saved filters, so a condition
   * that carries a saved filter reference returns a 400 response. Feature flag allocations and
   * experiment protocol targeting rules can both reference a saved filter.
   *
   * @return targetingRules
   */
  @JsonProperty(JSON_PROPERTY_TARGETING_RULES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SavedFilterTargetingRuleRequest> getTargetingRules() {
    return targetingRules;
  }

  public void setTargetingRules(List<SavedFilterTargetingRuleRequest> targetingRules) {
    this.targetingRules = targetingRules;
    if (targetingRules != null) {
      for (SavedFilterTargetingRuleRequest item : targetingRules) {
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
   * @return CreateSavedFilterAttributes
   */
  @JsonAnySetter
  public CreateSavedFilterAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CreateSavedFilterAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateSavedFilterAttributes createSavedFilterAttributes = (CreateSavedFilterAttributes) o;
    return Objects.equals(this.creationType, createSavedFilterAttributes.creationType)
        && Objects.equals(this.description, createSavedFilterAttributes.description)
        && Objects.equals(this.migrationMetadata, createSavedFilterAttributes.migrationMetadata)
        && Objects.equals(this.name, createSavedFilterAttributes.name)
        && Objects.equals(this.targetingRules, createSavedFilterAttributes.targetingRules)
        && Objects.equals(
            this.additionalProperties, createSavedFilterAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        creationType, description, migrationMetadata, name, targetingRules, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateSavedFilterAttributes {\n");
    sb.append("    creationType: ").append(toIndentedString(creationType)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    migrationMetadata: ").append(toIndentedString(migrationMetadata)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    targetingRules: ").append(toIndentedString(targetingRules)).append("\n");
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

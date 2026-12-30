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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Attributes of an entity. */
@JsonPropertyOrder({
  OutcomeIncludedEntityAttributes.JSON_PROPERTY_DEFINITION_API_VERSION,
  OutcomeIncludedEntityAttributes.JSON_PROPERTY_DEFINITION_INGESTION_SOURCE,
  OutcomeIncludedEntityAttributes.JSON_PROPERTY_DISPLAY_NAME,
  OutcomeIncludedEntityAttributes.JSON_PROPERTY_KIND,
  OutcomeIncludedEntityAttributes.JSON_PROPERTY_LANGUAGES,
  OutcomeIncludedEntityAttributes.JSON_PROPERTY_LIFECYCLE,
  OutcomeIncludedEntityAttributes.JSON_PROPERTY_NAME,
  OutcomeIncludedEntityAttributes.JSON_PROPERTY_NAMESPACE,
  OutcomeIncludedEntityAttributes.JSON_PROPERTY_OWNER,
  OutcomeIncludedEntityAttributes.JSON_PROPERTY_TAGS,
  OutcomeIncludedEntityAttributes.JSON_PROPERTY_TIER
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class OutcomeIncludedEntityAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DEFINITION_API_VERSION = "definition_api_version";
  private String definitionApiVersion;

  public static final String JSON_PROPERTY_DEFINITION_INGESTION_SOURCE =
      "definition_ingestion_source";
  private String definitionIngestionSource;

  public static final String JSON_PROPERTY_DISPLAY_NAME = "display_name";
  private String displayName;

  public static final String JSON_PROPERTY_KIND = "kind";
  private String kind;

  public static final String JSON_PROPERTY_LANGUAGES = "languages";
  private List<String> languages = null;

  public static final String JSON_PROPERTY_LIFECYCLE = "lifecycle";
  private String lifecycle;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_NAMESPACE = "namespace";
  private String namespace;

  public static final String JSON_PROPERTY_OWNER = "owner";
  private String owner;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = null;

  public static final String JSON_PROPERTY_TIER = "tier";
  private String tier;

  public OutcomeIncludedEntityAttributes definitionApiVersion(String definitionApiVersion) {
    this.definitionApiVersion = definitionApiVersion;
    return this;
  }

  /**
   * The API version of the entity definition.
   *
   * @return definitionApiVersion
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DEFINITION_API_VERSION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDefinitionApiVersion() {
    return definitionApiVersion;
  }

  public void setDefinitionApiVersion(String definitionApiVersion) {
    this.definitionApiVersion = definitionApiVersion;
  }

  public OutcomeIncludedEntityAttributes definitionIngestionSource(
      String definitionIngestionSource) {
    this.definitionIngestionSource = definitionIngestionSource;
    return this;
  }

  /**
   * How the entity definition was ingested.
   *
   * @return definitionIngestionSource
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DEFINITION_INGESTION_SOURCE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDefinitionIngestionSource() {
    return definitionIngestionSource;
  }

  public void setDefinitionIngestionSource(String definitionIngestionSource) {
    this.definitionIngestionSource = definitionIngestionSource;
  }

  public OutcomeIncludedEntityAttributes displayName(String displayName) {
    this.displayName = displayName;
    return this;
  }

  /**
   * The display name of the entity.
   *
   * @return displayName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DISPLAY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDisplayName() {
    return displayName;
  }

  public void setDisplayName(String displayName) {
    this.displayName = displayName;
  }

  public OutcomeIncludedEntityAttributes kind(String kind) {
    this.kind = kind;
    return this;
  }

  /**
   * The kind of the entity.
   *
   * @return kind
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_KIND)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getKind() {
    return kind;
  }

  public void setKind(String kind) {
    this.kind = kind;
  }

  public OutcomeIncludedEntityAttributes languages(List<String> languages) {
    this.languages = languages;
    return this;
  }

  public OutcomeIncludedEntityAttributes addLanguagesItem(String languagesItem) {
    if (this.languages == null) {
      this.languages = new ArrayList<>();
    }
    this.languages.add(languagesItem);
    return this;
  }

  /**
   * The languages of the entity.
   *
   * @return languages
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LANGUAGES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getLanguages() {
    return languages;
  }

  public void setLanguages(List<String> languages) {
    this.languages = languages;
  }

  public OutcomeIncludedEntityAttributes lifecycle(String lifecycle) {
    this.lifecycle = lifecycle;
    return this;
  }

  /**
   * The lifecycle of the entity.
   *
   * @return lifecycle
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LIFECYCLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getLifecycle() {
    return lifecycle;
  }

  public void setLifecycle(String lifecycle) {
    this.lifecycle = lifecycle;
  }

  public OutcomeIncludedEntityAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the entity.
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

  public OutcomeIncludedEntityAttributes namespace(String namespace) {
    this.namespace = namespace;
    return this;
  }

  /**
   * The namespace of the entity.
   *
   * @return namespace
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAMESPACE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getNamespace() {
    return namespace;
  }

  public void setNamespace(String namespace) {
    this.namespace = namespace;
  }

  public OutcomeIncludedEntityAttributes owner(String owner) {
    this.owner = owner;
    return this;
  }

  /**
   * The team that owns the entity.
   *
   * @return owner
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OWNER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getOwner() {
    return owner;
  }

  public void setOwner(String owner) {
    this.owner = owner;
  }

  public OutcomeIncludedEntityAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public OutcomeIncludedEntityAttributes addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * The tags of the entity.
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

  public OutcomeIncludedEntityAttributes tier(String tier) {
    this.tier = tier;
    return this;
  }

  /**
   * The tier of the entity.
   *
   * @return tier
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TIER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTier() {
    return tier;
  }

  public void setTier(String tier) {
    this.tier = tier;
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
   * @return OutcomeIncludedEntityAttributes
   */
  @JsonAnySetter
  public OutcomeIncludedEntityAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this OutcomeIncludedEntityAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OutcomeIncludedEntityAttributes outcomeIncludedEntityAttributes =
        (OutcomeIncludedEntityAttributes) o;
    return Objects.equals(
            this.definitionApiVersion, outcomeIncludedEntityAttributes.definitionApiVersion)
        && Objects.equals(
            this.definitionIngestionSource,
            outcomeIncludedEntityAttributes.definitionIngestionSource)
        && Objects.equals(this.displayName, outcomeIncludedEntityAttributes.displayName)
        && Objects.equals(this.kind, outcomeIncludedEntityAttributes.kind)
        && Objects.equals(this.languages, outcomeIncludedEntityAttributes.languages)
        && Objects.equals(this.lifecycle, outcomeIncludedEntityAttributes.lifecycle)
        && Objects.equals(this.name, outcomeIncludedEntityAttributes.name)
        && Objects.equals(this.namespace, outcomeIncludedEntityAttributes.namespace)
        && Objects.equals(this.owner, outcomeIncludedEntityAttributes.owner)
        && Objects.equals(this.tags, outcomeIncludedEntityAttributes.tags)
        && Objects.equals(this.tier, outcomeIncludedEntityAttributes.tier)
        && Objects.equals(
            this.additionalProperties, outcomeIncludedEntityAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        definitionApiVersion,
        definitionIngestionSource,
        displayName,
        kind,
        languages,
        lifecycle,
        name,
        namespace,
        owner,
        tags,
        tier,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OutcomeIncludedEntityAttributes {\n");
    sb.append("    definitionApiVersion: ")
        .append(toIndentedString(definitionApiVersion))
        .append("\n");
    sb.append("    definitionIngestionSource: ")
        .append(toIndentedString(definitionIngestionSource))
        .append("\n");
    sb.append("    displayName: ").append(toIndentedString(displayName)).append("\n");
    sb.append("    kind: ").append(toIndentedString(kind)).append("\n");
    sb.append("    languages: ").append(toIndentedString(languages)).append("\n");
    sb.append("    lifecycle: ").append(toIndentedString(lifecycle)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    namespace: ").append(toIndentedString(namespace)).append("\n");
    sb.append("    owner: ").append(toIndentedString(owner)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    tier: ").append(toIndentedString(tier)).append("\n");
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

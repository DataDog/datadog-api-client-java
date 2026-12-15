/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.codesecurity.v2.model;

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

/** A custom static analysis rule as embedded in the rules list of a ruleset response. */
@JsonPropertyOrder({
  CustomRulesetRuleEmbedded.JSON_PROPERTY_CREATED_AT,
  CustomRulesetRuleEmbedded.JSON_PROPERTY_CREATED_BY,
  CustomRulesetRuleEmbedded.JSON_PROPERTY_ID,
  CustomRulesetRuleEmbedded.JSON_PROPERTY_LAST_REVISION,
  CustomRulesetRuleEmbedded.JSON_PROPERTY_NAME,
  CustomRulesetRuleEmbedded.JSON_PROPERTY_REVISIONS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CustomRulesetRuleEmbedded {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_CREATED_BY = "created_by";
  private String createdBy;

  public static final String JSON_PROPERTY_ID = "id";
  private String id;

  public static final String JSON_PROPERTY_LAST_REVISION = "last_revision";
  private CustomRuleNullableRevisionEmbedded lastRevision;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_REVISIONS = "revisions";
  private List<CustomRuleRevisionEmbedded> revisions = new ArrayList<>();

  public CustomRulesetRuleEmbedded() {}

  @JsonCreator
  public CustomRulesetRuleEmbedded(
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_BY) String createdBy,
      @JsonProperty(required = true, value = JSON_PROPERTY_ID) String id,
      @JsonProperty(required = true, value = JSON_PROPERTY_LAST_REVISION)
          CustomRuleNullableRevisionEmbedded lastRevision,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_REVISIONS)
          List<CustomRuleRevisionEmbedded> revisions) {
    this.createdAt = createdAt;
    this.createdBy = createdBy;
    this.id = id;
    this.lastRevision = lastRevision;
    if (lastRevision != null) {
      this.unparsed |= lastRevision.unparsed;
    }
    this.name = name;
    this.revisions = revisions;
    if (revisions != null) {
      for (CustomRuleRevisionEmbedded item : revisions) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public CustomRulesetRuleEmbedded createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Creation timestamp
   *
   * @return createdAt
   */
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public CustomRulesetRuleEmbedded createdBy(String createdBy) {
    this.createdBy = createdBy;
    return this;
  }

  /**
   * Creator identifier
   *
   * @return createdBy
   */
  @JsonProperty(JSON_PROPERTY_CREATED_BY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
  }

  public CustomRulesetRuleEmbedded id(String id) {
    this.id = id;
    return this;
  }

  /**
   * Rule identifier, which is the same as the rule name.
   *
   * @return id
   */
  @JsonProperty(JSON_PROPERTY_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public CustomRulesetRuleEmbedded lastRevision(CustomRuleNullableRevisionEmbedded lastRevision) {
    this.lastRevision = lastRevision;
    if (lastRevision != null) {
      this.unparsed |= lastRevision.unparsed;
    }
    return this;
  }

  /**
   * The most recent revision of the rule, or null when the rule has no revisions.
   *
   * @return lastRevision
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LAST_REVISION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public CustomRuleNullableRevisionEmbedded getLastRevision() {
    return lastRevision;
  }

  public void setLastRevision(CustomRuleNullableRevisionEmbedded lastRevision) {
    this.lastRevision = lastRevision;
    if (lastRevision != null) {
      this.unparsed |= lastRevision.unparsed;
    }
  }

  public CustomRulesetRuleEmbedded name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Rule name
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

  public CustomRulesetRuleEmbedded revisions(List<CustomRuleRevisionEmbedded> revisions) {
    this.revisions = revisions;
    for (CustomRuleRevisionEmbedded item : revisions) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public CustomRulesetRuleEmbedded addRevisionsItem(CustomRuleRevisionEmbedded revisionsItem) {
    this.revisions.add(revisionsItem);
    this.unparsed |= revisionsItem.unparsed;
    return this;
  }

  /**
   * Revision history of the rule.
   *
   * @return revisions
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REVISIONS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<CustomRuleRevisionEmbedded> getRevisions() {
    return revisions;
  }

  public void setRevisions(List<CustomRuleRevisionEmbedded> revisions) {
    this.revisions = revisions;
    if (revisions != null) {
      for (CustomRuleRevisionEmbedded item : revisions) {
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
   * @return CustomRulesetRuleEmbedded
   */
  @JsonAnySetter
  public CustomRulesetRuleEmbedded putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CustomRulesetRuleEmbedded object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CustomRulesetRuleEmbedded customRulesetRuleEmbedded = (CustomRulesetRuleEmbedded) o;
    return Objects.equals(this.createdAt, customRulesetRuleEmbedded.createdAt)
        && Objects.equals(this.createdBy, customRulesetRuleEmbedded.createdBy)
        && Objects.equals(this.id, customRulesetRuleEmbedded.id)
        && Objects.equals(this.lastRevision, customRulesetRuleEmbedded.lastRevision)
        && Objects.equals(this.name, customRulesetRuleEmbedded.name)
        && Objects.equals(this.revisions, customRulesetRuleEmbedded.revisions)
        && Objects.equals(
            this.additionalProperties, customRulesetRuleEmbedded.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        createdAt, createdBy, id, lastRevision, name, revisions, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CustomRulesetRuleEmbedded {\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    lastRevision: ").append(toIndentedString(lastRevision)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    revisions: ").append(toIndentedString(revisions)).append("\n");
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

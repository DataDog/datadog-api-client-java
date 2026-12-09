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
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.openapitools.jackson.nullable.JsonNullable;

/** Attributes of a situational knowledge entry. */
@JsonPropertyOrder({
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_APPLICABLE_DATASOURCE,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_CONTENT,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_CREATED_AT,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_EXPIRES_AT,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_PROVENANCE,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_STATUS,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_TAGS,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_TITLE,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_UPDATED_AT,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_UPDATED_BY,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentSituationalKnowledgeAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_APPLICABLE_DATASOURCE = "applicable_datasource";
  private JsonNullable<String> applicableDatasource = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_CONTENT = "content";
  private String content;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_EXPIRES_AT = "expires_at";
  private JsonNullable<OffsetDateTime> expiresAt = JsonNullable.<OffsetDateTime>undefined();

  public static final String JSON_PROPERTY_PROVENANCE = "provenance";
  private JsonNullable<SecurityAgentKnowledgeProvenance> provenance =
      JsonNullable.<SecurityAgentKnowledgeProvenance>undefined();

  public static final String JSON_PROPERTY_STATUS = "status";
  private SecurityAgentSituationalKnowledgeStatus status =
      SecurityAgentSituationalKnowledgeStatus.ENABLED;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = null;

  public static final String JSON_PROPERTY_TITLE = "title";
  private JsonNullable<String> title = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_UPDATED_AT = "updated_at";
  private OffsetDateTime updatedAt;

  public static final String JSON_PROPERTY_UPDATED_BY = "updated_by";
  private String updatedBy;

  public static final String JSON_PROPERTY_VERSION = "version";
  private Long version;

  public SecurityAgentSituationalKnowledgeAttributes() {}

  @JsonCreator
  public SecurityAgentSituationalKnowledgeAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CONTENT) String content,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS)
          SecurityAgentSituationalKnowledgeStatus status,
      @JsonProperty(required = true, value = JSON_PROPERTY_UPDATED_AT) OffsetDateTime updatedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_UPDATED_BY) String updatedBy,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERSION) Long version) {
    this.content = content;
    this.createdAt = createdAt;
    this.status = status;
    this.unparsed |= !status.isValid();
    this.updatedAt = updatedAt;
    this.updatedBy = updatedBy;
    this.version = version;
  }

  public SecurityAgentSituationalKnowledgeAttributes applicableDatasource(
      String applicableDatasource) {
    this.applicableDatasource = JsonNullable.<String>of(applicableDatasource);
    return this;
  }

  /**
   * Optional data source scope for the entry (maximum 100 bytes).
   *
   * @return applicableDatasource
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getApplicableDatasource() {
    return applicableDatasource.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_APPLICABLE_DATASOURCE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getApplicableDatasource_JsonNullable() {
    return applicableDatasource;
  }

  @JsonProperty(JSON_PROPERTY_APPLICABLE_DATASOURCE)
  public void setApplicableDatasource_JsonNullable(JsonNullable<String> applicableDatasource) {
    this.applicableDatasource = applicableDatasource;
  }

  public void setApplicableDatasource(String applicableDatasource) {
    this.applicableDatasource = JsonNullable.<String>of(applicableDatasource);
  }

  public SecurityAgentSituationalKnowledgeAttributes content(String content) {
    this.content = content;
    return this;
  }

  /**
   * Situational knowledge statement (maximum 1,000 bytes).
   *
   * @return content
   */
  @JsonProperty(JSON_PROPERTY_CONTENT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getContent() {
    return content;
  }

  public void setContent(String content) {
    this.content = content;
  }

  /**
   * Timestamp when the entry was created.
   *
   * @return createdAt
   */
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public SecurityAgentSituationalKnowledgeAttributes expiresAt(OffsetDateTime expiresAt) {
    this.expiresAt = JsonNullable.<OffsetDateTime>of(expiresAt);
    return this;
  }

  /**
   * Optional <code>RFC3339</code> UTC expiration timestamp, or <code>null</code> if the entry never
   * expires.
   *
   * @return expiresAt
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public OffsetDateTime getExpiresAt() {
    return expiresAt.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_EXPIRES_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<OffsetDateTime> getExpiresAt_JsonNullable() {
    return expiresAt;
  }

  @JsonProperty(JSON_PROPERTY_EXPIRES_AT)
  public void setExpiresAt_JsonNullable(JsonNullable<OffsetDateTime> expiresAt) {
    this.expiresAt = expiresAt;
  }

  public void setExpiresAt(OffsetDateTime expiresAt) {
    this.expiresAt = JsonNullable.<OffsetDateTime>of(expiresAt);
  }

  /**
   * Read-only provenance information for a learned situational knowledge entry, or <code>null
   * </code> for manually authored entries.
   *
   * @return provenance
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public SecurityAgentKnowledgeProvenance getProvenance() {

    if (provenance == null) {
      provenance = JsonNullable.<SecurityAgentKnowledgeProvenance>undefined();
    }
    return provenance.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_PROVENANCE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<SecurityAgentKnowledgeProvenance> getProvenance_JsonNullable() {
    return provenance;
  }

  @JsonProperty(JSON_PROPERTY_PROVENANCE)
  private void setProvenance_JsonNullable(
      JsonNullable<SecurityAgentKnowledgeProvenance> provenance) {
    this.provenance = provenance;
  }

  public SecurityAgentSituationalKnowledgeAttributes status(
      SecurityAgentSituationalKnowledgeStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * Lifecycle status of a situational knowledge entry: <code>enabled</code> (active during
   * investigations), <code>disabled</code> (paused), or <code>pending_approval</code> (AI-suggested
   * memory awaiting analyst review).
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityAgentSituationalKnowledgeStatus getStatus() {
    return status;
  }

  public void setStatus(SecurityAgentSituationalKnowledgeStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public SecurityAgentSituationalKnowledgeAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public SecurityAgentSituationalKnowledgeAttributes addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Optional list of up to 20 tags (each up to 60 bytes).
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

  public SecurityAgentSituationalKnowledgeAttributes title(String title) {
    this.title = JsonNullable.<String>of(title);
    return this;
  }

  /**
   * Optional short title for the entry (maximum 200 bytes).
   *
   * @return title
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getTitle() {
    return title.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_TITLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getTitle_JsonNullable() {
    return title;
  }

  @JsonProperty(JSON_PROPERTY_TITLE)
  public void setTitle_JsonNullable(JsonNullable<String> title) {
    this.title = title;
  }

  public void setTitle(String title) {
    this.title = JsonNullable.<String>of(title);
  }

  /**
   * Timestamp when the entry was last updated.
   *
   * @return updatedAt
   */
  @JsonProperty(JSON_PROPERTY_UPDATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }

  /**
   * UUID of the author of the latest version.
   *
   * @return updatedBy
   */
  @JsonProperty(JSON_PROPERTY_UPDATED_BY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getUpdatedBy() {
    return updatedBy;
  }

  /**
   * Current monotonically increasing version number.
   *
   * @return version
   */
  @JsonProperty(JSON_PROPERTY_VERSION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getVersion() {
    return version;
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
   * @return SecurityAgentSituationalKnowledgeAttributes
   */
  @JsonAnySetter
  public SecurityAgentSituationalKnowledgeAttributes putAdditionalProperty(
      String key, Object value) {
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

  /** Return true if this SecurityAgentSituationalKnowledgeAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentSituationalKnowledgeAttributes securityAgentSituationalKnowledgeAttributes =
        (SecurityAgentSituationalKnowledgeAttributes) o;
    return Objects.equals(
            this.applicableDatasource,
            securityAgentSituationalKnowledgeAttributes.applicableDatasource)
        && Objects.equals(this.content, securityAgentSituationalKnowledgeAttributes.content)
        && Objects.equals(this.createdAt, securityAgentSituationalKnowledgeAttributes.createdAt)
        && Objects.equals(this.expiresAt, securityAgentSituationalKnowledgeAttributes.expiresAt)
        && Objects.equals(this.provenance, securityAgentSituationalKnowledgeAttributes.provenance)
        && Objects.equals(this.status, securityAgentSituationalKnowledgeAttributes.status)
        && Objects.equals(this.tags, securityAgentSituationalKnowledgeAttributes.tags)
        && Objects.equals(this.title, securityAgentSituationalKnowledgeAttributes.title)
        && Objects.equals(this.updatedAt, securityAgentSituationalKnowledgeAttributes.updatedAt)
        && Objects.equals(this.updatedBy, securityAgentSituationalKnowledgeAttributes.updatedBy)
        && Objects.equals(this.version, securityAgentSituationalKnowledgeAttributes.version)
        && Objects.equals(
            this.additionalProperties,
            securityAgentSituationalKnowledgeAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        applicableDatasource,
        content,
        createdAt,
        expiresAt,
        provenance,
        status,
        tags,
        title,
        updatedAt,
        updatedBy,
        version,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentSituationalKnowledgeAttributes {\n");
    sb.append("    applicableDatasource: ")
        .append(toIndentedString(applicableDatasource))
        .append("\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    expiresAt: ").append(toIndentedString(expiresAt)).append("\n");
    sb.append("    provenance: ").append(toIndentedString(provenance)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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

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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Attributes of the organization's global knowledge. */
@JsonPropertyOrder({
  SecurityAgentGlobalKnowledgeAttributes.JSON_PROPERTY_AUTHOR_UUID,
  SecurityAgentGlobalKnowledgeAttributes.JSON_PROPERTY_CONTENT,
  SecurityAgentGlobalKnowledgeAttributes.JSON_PROPERTY_CREATED_AT,
  SecurityAgentGlobalKnowledgeAttributes.JSON_PROPERTY_KNOWLEDGE_ID,
  SecurityAgentGlobalKnowledgeAttributes.JSON_PROPERTY_MAX_CONTENTS_LENGTH,
  SecurityAgentGlobalKnowledgeAttributes.JSON_PROPERTY_MODIFIED_AT,
  SecurityAgentGlobalKnowledgeAttributes.JSON_PROPERTY_ORG_ID,
  SecurityAgentGlobalKnowledgeAttributes.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentGlobalKnowledgeAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AUTHOR_UUID = "author_uuid";
  private String authorUuid;

  public static final String JSON_PROPERTY_CONTENT = "content";
  private String content;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_KNOWLEDGE_ID = "knowledge_id";
  private String knowledgeId;

  public static final String JSON_PROPERTY_MAX_CONTENTS_LENGTH = "max_contents_length";
  private Long maxContentsLength;

  public static final String JSON_PROPERTY_MODIFIED_AT = "modified_at";
  private OffsetDateTime modifiedAt;

  public static final String JSON_PROPERTY_ORG_ID = "org_id";
  private Long orgId;

  public static final String JSON_PROPERTY_VERSION = "version";
  private Long version;

  public SecurityAgentGlobalKnowledgeAttributes() {}

  @JsonCreator
  public SecurityAgentGlobalKnowledgeAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_AUTHOR_UUID) String authorUuid,
      @JsonProperty(required = true, value = JSON_PROPERTY_CONTENT) String content,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_KNOWLEDGE_ID) String knowledgeId,
      @JsonProperty(required = true, value = JSON_PROPERTY_MAX_CONTENTS_LENGTH)
          Long maxContentsLength,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODIFIED_AT) OffsetDateTime modifiedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_ORG_ID) Long orgId,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERSION) Long version) {
    this.authorUuid = authorUuid;
    if (authorUuid != null) {}
    this.content = content;
    this.createdAt = createdAt;
    if (createdAt != null) {}
    this.knowledgeId = knowledgeId;
    if (knowledgeId != null) {}
    this.maxContentsLength = maxContentsLength;
    this.modifiedAt = modifiedAt;
    if (modifiedAt != null) {}
    this.orgId = orgId;
    this.version = version;
  }

  public SecurityAgentGlobalKnowledgeAttributes authorUuid(String authorUuid) {
    this.authorUuid = authorUuid;
    if (authorUuid != null) {}
    return this;
  }

  /**
   * UUID of the user who saved this version. <code>null</code> when the organization never saved
   * it.
   *
   * @return authorUuid
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_AUTHOR_UUID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getAuthorUuid() {
    return authorUuid;
  }

  public void setAuthorUuid(String authorUuid) {
    this.authorUuid = authorUuid;
  }

  public SecurityAgentGlobalKnowledgeAttributes content(String content) {
    this.content = content;
    return this;
  }

  /**
   * The document, in Markdown. Empty when the organization never saved it or cleared it.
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

  public SecurityAgentGlobalKnowledgeAttributes createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    if (createdAt != null) {}
    return this;
  }

  /**
   * When this version was saved. Same as <code>modified_at</code>. <code>null</code> when the
   * organization never saved it.
   *
   * @return createdAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public SecurityAgentGlobalKnowledgeAttributes knowledgeId(String knowledgeId) {
    this.knowledgeId = knowledgeId;
    if (knowledgeId != null) {}
    return this;
  }

  /**
   * ID of the document. <code>null</code> when the organization never saved it.
   *
   * @return knowledgeId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_KNOWLEDGE_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getKnowledgeId() {
    return knowledgeId;
  }

  public void setKnowledgeId(String knowledgeId) {
    this.knowledgeId = knowledgeId;
  }

  public SecurityAgentGlobalKnowledgeAttributes maxContentsLength(Long maxContentsLength) {
    this.maxContentsLength = maxContentsLength;
    return this;
  }

  /**
   * The maximum length of <code>content</code>, in bytes.
   *
   * @return maxContentsLength
   */
  @JsonProperty(JSON_PROPERTY_MAX_CONTENTS_LENGTH)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getMaxContentsLength() {
    return maxContentsLength;
  }

  public void setMaxContentsLength(Long maxContentsLength) {
    this.maxContentsLength = maxContentsLength;
  }

  public SecurityAgentGlobalKnowledgeAttributes modifiedAt(OffsetDateTime modifiedAt) {
    this.modifiedAt = modifiedAt;
    if (modifiedAt != null) {}
    return this;
  }

  /**
   * When this version was saved. <code>null</code> when the organization never saved it.
   *
   * @return modifiedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MODIFIED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getModifiedAt() {
    return modifiedAt;
  }

  public void setModifiedAt(OffsetDateTime modifiedAt) {
    this.modifiedAt = modifiedAt;
  }

  public SecurityAgentGlobalKnowledgeAttributes orgId(Long orgId) {
    this.orgId = orgId;
    return this;
  }

  /**
   * The organization ID.
   *
   * @return orgId
   */
  @JsonProperty(JSON_PROPERTY_ORG_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getOrgId() {
    return orgId;
  }

  public void setOrgId(Long orgId) {
    this.orgId = orgId;
  }

  public SecurityAgentGlobalKnowledgeAttributes version(Long version) {
    this.version = version;
    return this;
  }

  /**
   * Version of the document, incremented by each change. <code>0</code> when the organization never
   * saved it.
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
   * @return SecurityAgentGlobalKnowledgeAttributes
   */
  @JsonAnySetter
  public SecurityAgentGlobalKnowledgeAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityAgentGlobalKnowledgeAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentGlobalKnowledgeAttributes securityAgentGlobalKnowledgeAttributes =
        (SecurityAgentGlobalKnowledgeAttributes) o;
    return Objects.equals(this.authorUuid, securityAgentGlobalKnowledgeAttributes.authorUuid)
        && Objects.equals(this.content, securityAgentGlobalKnowledgeAttributes.content)
        && Objects.equals(this.createdAt, securityAgentGlobalKnowledgeAttributes.createdAt)
        && Objects.equals(this.knowledgeId, securityAgentGlobalKnowledgeAttributes.knowledgeId)
        && Objects.equals(
            this.maxContentsLength, securityAgentGlobalKnowledgeAttributes.maxContentsLength)
        && Objects.equals(this.modifiedAt, securityAgentGlobalKnowledgeAttributes.modifiedAt)
        && Objects.equals(this.orgId, securityAgentGlobalKnowledgeAttributes.orgId)
        && Objects.equals(this.version, securityAgentGlobalKnowledgeAttributes.version)
        && Objects.equals(
            this.additionalProperties, securityAgentGlobalKnowledgeAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        authorUuid,
        content,
        createdAt,
        knowledgeId,
        maxContentsLength,
        modifiedAt,
        orgId,
        version,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentGlobalKnowledgeAttributes {\n");
    sb.append("    authorUuid: ").append(toIndentedString(authorUuid)).append("\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    knowledgeId: ").append(toIndentedString(knowledgeId)).append("\n");
    sb.append("    maxContentsLength: ").append(toIndentedString(maxContentsLength)).append("\n");
    sb.append("    modifiedAt: ").append(toIndentedString(modifiedAt)).append("\n");
    sb.append("    orgId: ").append(toIndentedString(orgId)).append("\n");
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

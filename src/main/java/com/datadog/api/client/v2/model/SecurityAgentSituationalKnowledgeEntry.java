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

/** A situational knowledge entry. */
@JsonPropertyOrder({
  SecurityAgentSituationalKnowledgeEntry.JSON_PROPERTY_APPLICABLE_DATASOURCE,
  SecurityAgentSituationalKnowledgeEntry.JSON_PROPERTY_AUTHOR_UUID,
  SecurityAgentSituationalKnowledgeEntry.JSON_PROPERTY_CONTENT,
  SecurityAgentSituationalKnowledgeEntry.JSON_PROPERTY_CREATED_AT,
  SecurityAgentSituationalKnowledgeEntry.JSON_PROPERTY_EXPIRATION_TIME,
  SecurityAgentSituationalKnowledgeEntry.JSON_PROPERTY_KNOWLEDGE_ID,
  SecurityAgentSituationalKnowledgeEntry.JSON_PROPERTY_KNOWLEDGE_SOURCE_ID,
  SecurityAgentSituationalKnowledgeEntry.JSON_PROPERTY_MODIFIED_AT,
  SecurityAgentSituationalKnowledgeEntry.JSON_PROPERTY_SOURCE,
  SecurityAgentSituationalKnowledgeEntry.JSON_PROPERTY_STATUS,
  SecurityAgentSituationalKnowledgeEntry.JSON_PROPERTY_TAGS,
  SecurityAgentSituationalKnowledgeEntry.JSON_PROPERTY_TITLE,
  SecurityAgentSituationalKnowledgeEntry.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentSituationalKnowledgeEntry {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_APPLICABLE_DATASOURCE = "applicable_datasource";
  private String applicableDatasource;

  public static final String JSON_PROPERTY_AUTHOR_UUID = "author_uuid";
  private String authorUuid;

  public static final String JSON_PROPERTY_CONTENT = "content";
  private String content;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_EXPIRATION_TIME = "expiration_time";
  private OffsetDateTime expirationTime;

  public static final String JSON_PROPERTY_KNOWLEDGE_ID = "knowledge_id";
  private String knowledgeId;

  public static final String JSON_PROPERTY_KNOWLEDGE_SOURCE_ID = "knowledge_source_id";
  private String knowledgeSourceId;

  public static final String JSON_PROPERTY_MODIFIED_AT = "modified_at";
  private OffsetDateTime modifiedAt;

  public static final String JSON_PROPERTY_SOURCE = "source";
  private SecurityAgentSituationalKnowledgeSource source;

  public static final String JSON_PROPERTY_STATUS = "status";
  private SecurityAgentSituationalKnowledgeStatus status;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = new ArrayList<>();

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public static final String JSON_PROPERTY_VERSION = "version";
  private Long version;

  public SecurityAgentSituationalKnowledgeEntry() {}

  @JsonCreator
  public SecurityAgentSituationalKnowledgeEntry(
      @JsonProperty(required = true, value = JSON_PROPERTY_APPLICABLE_DATASOURCE)
          String applicableDatasource,
      @JsonProperty(required = true, value = JSON_PROPERTY_AUTHOR_UUID) String authorUuid,
      @JsonProperty(required = true, value = JSON_PROPERTY_CONTENT) String content,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_EXPIRATION_TIME)
          OffsetDateTime expirationTime,
      @JsonProperty(required = true, value = JSON_PROPERTY_KNOWLEDGE_ID) String knowledgeId,
      @JsonProperty(required = true, value = JSON_PROPERTY_KNOWLEDGE_SOURCE_ID)
          String knowledgeSourceId,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODIFIED_AT) OffsetDateTime modifiedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE)
          SecurityAgentSituationalKnowledgeSource source,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS)
          SecurityAgentSituationalKnowledgeStatus status,
      @JsonProperty(required = true, value = JSON_PROPERTY_TAGS) List<String> tags,
      @JsonProperty(required = true, value = JSON_PROPERTY_TITLE) String title,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERSION) Long version) {
    this.applicableDatasource = applicableDatasource;
    if (applicableDatasource != null) {}
    this.authorUuid = authorUuid;
    this.content = content;
    this.createdAt = createdAt;
    this.expirationTime = expirationTime;
    if (expirationTime != null) {}
    this.knowledgeId = knowledgeId;
    this.knowledgeSourceId = knowledgeSourceId;
    if (knowledgeSourceId != null) {}
    this.modifiedAt = modifiedAt;
    this.source = source;
    if (source != null) {
      this.unparsed |= source.unparsed;
    }
    this.status = status;
    this.unparsed |= !status.isValid();
    this.tags = tags;
    this.title = title;
    if (title != null) {}
    this.version = version;
  }

  public SecurityAgentSituationalKnowledgeEntry applicableDatasource(String applicableDatasource) {
    this.applicableDatasource = applicableDatasource;
    if (applicableDatasource != null) {}
    return this;
  }

  /**
   * The data source the entry applies to. <code>null</code> when it applies to every data source.
   *
   * @return applicableDatasource
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_APPLICABLE_DATASOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getApplicableDatasource() {
    return applicableDatasource;
  }

  public void setApplicableDatasource(String applicableDatasource) {
    this.applicableDatasource = applicableDatasource;
  }

  public SecurityAgentSituationalKnowledgeEntry authorUuid(String authorUuid) {
    this.authorUuid = authorUuid;
    return this;
  }

  /**
   * The UUID of the user who saved this version.
   *
   * @return authorUuid
   */
  @JsonProperty(JSON_PROPERTY_AUTHOR_UUID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getAuthorUuid() {
    return authorUuid;
  }

  public void setAuthorUuid(String authorUuid) {
    this.authorUuid = authorUuid;
  }

  public SecurityAgentSituationalKnowledgeEntry content(String content) {
    this.content = content;
    return this;
  }

  /**
   * The note Bits Security Analyst reads.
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

  public SecurityAgentSituationalKnowledgeEntry createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * When this version was saved. Same as <code>modified_at</code>.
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

  public SecurityAgentSituationalKnowledgeEntry expirationTime(OffsetDateTime expirationTime) {
    this.expirationTime = expirationTime;
    if (expirationTime != null) {}
    return this;
  }

  /**
   * When the entry expires. <code>null</code> when it never expires.
   *
   * @return expirationTime
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXPIRATION_TIME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getExpirationTime() {
    return expirationTime;
  }

  public void setExpirationTime(OffsetDateTime expirationTime) {
    this.expirationTime = expirationTime;
  }

  public SecurityAgentSituationalKnowledgeEntry knowledgeId(String knowledgeId) {
    this.knowledgeId = knowledgeId;
    return this;
  }

  /**
   * The ID of the entry.
   *
   * @return knowledgeId
   */
  @JsonProperty(JSON_PROPERTY_KNOWLEDGE_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getKnowledgeId() {
    return knowledgeId;
  }

  public void setKnowledgeId(String knowledgeId) {
    this.knowledgeId = knowledgeId;
  }

  public SecurityAgentSituationalKnowledgeEntry knowledgeSourceId(String knowledgeSourceId) {
    this.knowledgeSourceId = knowledgeSourceId;
    if (knowledgeSourceId != null) {}
    return this;
  }

  /**
   * An identifier of where the entry came from. <code>null</code> when not set.
   *
   * @return knowledgeSourceId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_KNOWLEDGE_SOURCE_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getKnowledgeSourceId() {
    return knowledgeSourceId;
  }

  public void setKnowledgeSourceId(String knowledgeSourceId) {
    this.knowledgeSourceId = knowledgeSourceId;
  }

  public SecurityAgentSituationalKnowledgeEntry modifiedAt(OffsetDateTime modifiedAt) {
    this.modifiedAt = modifiedAt;
    return this;
  }

  /**
   * When this version was saved.
   *
   * @return modifiedAt
   */
  @JsonProperty(JSON_PROPERTY_MODIFIED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getModifiedAt() {
    return modifiedAt;
  }

  public void setModifiedAt(OffsetDateTime modifiedAt) {
    this.modifiedAt = modifiedAt;
  }

  public SecurityAgentSituationalKnowledgeEntry source(
      SecurityAgentSituationalKnowledgeSource source) {
    this.source = source;
    if (source != null) {
      this.unparsed |= source.unparsed;
    }
    return this;
  }

  /**
   * Read-only. Where an entry Bits Security Analyst learned came from. <code>null</code> for
   * entries saved by users and when the source cannot be resolved.
   *
   * @return source
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityAgentSituationalKnowledgeSource getSource() {
    return source;
  }

  public void setSource(SecurityAgentSituationalKnowledgeSource source) {
    this.source = source;
    if (source != null) {
      this.unparsed |= source.unparsed;
    }
  }

  public SecurityAgentSituationalKnowledgeEntry status(
      SecurityAgentSituationalKnowledgeStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * The status of an entry. Bits Security Analyst reads <code>enabled</code> entries only. <code>
   * pending_approval</code> marks an entry Bits Security Analyst suggested, which waits for review.
   * <code>deleted</code> is only returned by the delete endpoint.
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

  public SecurityAgentSituationalKnowledgeEntry tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public SecurityAgentSituationalKnowledgeEntry addTagsItem(String tagsItem) {
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * The tags of the entry. Empty when the entry has none.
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

  public SecurityAgentSituationalKnowledgeEntry title(String title) {
    this.title = title;
    if (title != null) {}
    return this;
  }

  /**
   * The title of the entry. <code>null</code> when the entry has none.
   *
   * @return title
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TITLE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public SecurityAgentSituationalKnowledgeEntry version(Long version) {
    this.version = version;
    return this;
  }

  /**
   * The version of the entry, incremented by each change.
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
   * @return SecurityAgentSituationalKnowledgeEntry
   */
  @JsonAnySetter
  public SecurityAgentSituationalKnowledgeEntry putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityAgentSituationalKnowledgeEntry object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentSituationalKnowledgeEntry securityAgentSituationalKnowledgeEntry =
        (SecurityAgentSituationalKnowledgeEntry) o;
    return Objects.equals(
            this.applicableDatasource, securityAgentSituationalKnowledgeEntry.applicableDatasource)
        && Objects.equals(this.authorUuid, securityAgentSituationalKnowledgeEntry.authorUuid)
        && Objects.equals(this.content, securityAgentSituationalKnowledgeEntry.content)
        && Objects.equals(this.createdAt, securityAgentSituationalKnowledgeEntry.createdAt)
        && Objects.equals(
            this.expirationTime, securityAgentSituationalKnowledgeEntry.expirationTime)
        && Objects.equals(this.knowledgeId, securityAgentSituationalKnowledgeEntry.knowledgeId)
        && Objects.equals(
            this.knowledgeSourceId, securityAgentSituationalKnowledgeEntry.knowledgeSourceId)
        && Objects.equals(this.modifiedAt, securityAgentSituationalKnowledgeEntry.modifiedAt)
        && Objects.equals(this.source, securityAgentSituationalKnowledgeEntry.source)
        && Objects.equals(this.status, securityAgentSituationalKnowledgeEntry.status)
        && Objects.equals(this.tags, securityAgentSituationalKnowledgeEntry.tags)
        && Objects.equals(this.title, securityAgentSituationalKnowledgeEntry.title)
        && Objects.equals(this.version, securityAgentSituationalKnowledgeEntry.version)
        && Objects.equals(
            this.additionalProperties, securityAgentSituationalKnowledgeEntry.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        applicableDatasource,
        authorUuid,
        content,
        createdAt,
        expirationTime,
        knowledgeId,
        knowledgeSourceId,
        modifiedAt,
        source,
        status,
        tags,
        title,
        version,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentSituationalKnowledgeEntry {\n");
    sb.append("    applicableDatasource: ")
        .append(toIndentedString(applicableDatasource))
        .append("\n");
    sb.append("    authorUuid: ").append(toIndentedString(authorUuid)).append("\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    expirationTime: ").append(toIndentedString(expirationTime)).append("\n");
    sb.append("    knowledgeId: ").append(toIndentedString(knowledgeId)).append("\n");
    sb.append("    knowledgeSourceId: ").append(toIndentedString(knowledgeSourceId)).append("\n");
    sb.append("    modifiedAt: ").append(toIndentedString(modifiedAt)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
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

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

/**
 * Attributes of a situational knowledge entry (a context entry, shown as Situational Context in
 * Datadog).
 */
@JsonPropertyOrder({
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_APPLICABLE_DATASOURCE,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_AUTHOR_TYPE,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_AUTHOR_UUID,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_CONTENT,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_EXPIRATION_TIME,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_LEARNED_BY_BITS,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_MODIFIED_AT,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_STATUS,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_TAGS,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_TITLE,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentSituationalKnowledgeAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_APPLICABLE_DATASOURCE = "applicable_datasource";
  private String applicableDatasource;

  public static final String JSON_PROPERTY_AUTHOR_TYPE = "author_type";
  private SecurityAgentSituationalKnowledgeAuthorType authorType;

  public static final String JSON_PROPERTY_AUTHOR_UUID = "author_uuid";
  private String authorUuid;

  public static final String JSON_PROPERTY_CONTENT = "content";
  private String content;

  public static final String JSON_PROPERTY_EXPIRATION_TIME = "expiration_time";
  private OffsetDateTime expirationTime;

  public static final String JSON_PROPERTY_LEARNED_BY_BITS = "learned_by_bits";
  private Boolean learnedByBits;

  public static final String JSON_PROPERTY_MODIFIED_AT = "modified_at";
  private OffsetDateTime modifiedAt;

  public static final String JSON_PROPERTY_STATUS = "status";
  private SecurityAgentSituationalKnowledgeStatus status;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = new ArrayList<>();

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public static final String JSON_PROPERTY_VERSION = "version";
  private Long version;

  public SecurityAgentSituationalKnowledgeAttributes() {}

  @JsonCreator
  public SecurityAgentSituationalKnowledgeAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_APPLICABLE_DATASOURCE)
          String applicableDatasource,
      @JsonProperty(required = true, value = JSON_PROPERTY_AUTHOR_UUID) String authorUuid,
      @JsonProperty(required = true, value = JSON_PROPERTY_CONTENT) String content,
      @JsonProperty(required = true, value = JSON_PROPERTY_EXPIRATION_TIME)
          OffsetDateTime expirationTime,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODIFIED_AT) OffsetDateTime modifiedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS)
          SecurityAgentSituationalKnowledgeStatus status,
      @JsonProperty(required = true, value = JSON_PROPERTY_TAGS) List<String> tags,
      @JsonProperty(required = true, value = JSON_PROPERTY_TITLE) String title,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERSION) Long version) {
    this.applicableDatasource = applicableDatasource;
    if (applicableDatasource != null) {}
    this.authorUuid = authorUuid;
    this.content = content;
    this.expirationTime = expirationTime;
    if (expirationTime != null) {}
    this.modifiedAt = modifiedAt;
    this.status = status;
    this.unparsed |= !status.isValid();
    this.tags = tags;
    this.title = title;
    if (title != null) {}
    this.version = version;
  }

  public SecurityAgentSituationalKnowledgeAttributes applicableDatasource(
      String applicableDatasource) {
    this.applicableDatasource = applicableDatasource;
    if (applicableDatasource != null) {}
    return this;
  }

  /**
   * The data source the entry is about. <code>null</code> when none is set.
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

  public SecurityAgentSituationalKnowledgeAttributes authorType(
      SecurityAgentSituationalKnowledgeAuthorType authorType) {
    this.authorType = authorType;
    this.unparsed |= !authorType.isValid();
    return this;
  }

  /**
   * Who saved this version: <code>bits</code> when Bits Security Analyst wrote the entry and no
   * person has changed it since, otherwise <code>user</code>.
   *
   * @return authorType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_AUTHOR_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SecurityAgentSituationalKnowledgeAuthorType getAuthorType() {
    return authorType;
  }

  public void setAuthorType(SecurityAgentSituationalKnowledgeAuthorType authorType) {
    if (!authorType.isValid()) {
      this.unparsed = true;
    }
    this.authorType = authorType;
  }

  public SecurityAgentSituationalKnowledgeAttributes authorUuid(String authorUuid) {
    this.authorUuid = authorUuid;
    return this;
  }

  /**
   * The UUID of the user who saved this version. <code>00000000-0000-0000-0000-000000000000</code>
   * when Bits Security Analyst saved it (see <code>author_type</code>).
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

  public SecurityAgentSituationalKnowledgeAttributes content(String content) {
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

  public SecurityAgentSituationalKnowledgeAttributes expirationTime(OffsetDateTime expirationTime) {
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

  public SecurityAgentSituationalKnowledgeAttributes learnedByBits(Boolean learnedByBits) {
    this.learnedByBits = learnedByBits;
    return this;
  }

  /**
   * Whether Bits Security Analyst learned the entry. Stays <code>true</code> after a person edits
   * it.
   *
   * @return learnedByBits
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LEARNED_BY_BITS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getLearnedByBits() {
    return learnedByBits;
  }

  public void setLearnedByBits(Boolean learnedByBits) {
    this.learnedByBits = learnedByBits;
  }

  public SecurityAgentSituationalKnowledgeAttributes modifiedAt(OffsetDateTime modifiedAt) {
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

  public SecurityAgentSituationalKnowledgeAttributes status(
      SecurityAgentSituationalKnowledgeStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * The status of an entry. Bits Security Analyst reads <code>enabled</code> entries only. These
   * operations only ever return <code>enabled</code> or <code>disabled</code>: entries awaiting
   * review in Datadog never appear in them. An entry past its <code>expiration_time</code> keeps
   * its status, and Bits Security Analyst no longer reads it.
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

  public SecurityAgentSituationalKnowledgeAttributes title(String title) {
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

  public SecurityAgentSituationalKnowledgeAttributes version(Long version) {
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
        && Objects.equals(this.authorType, securityAgentSituationalKnowledgeAttributes.authorType)
        && Objects.equals(this.authorUuid, securityAgentSituationalKnowledgeAttributes.authorUuid)
        && Objects.equals(this.content, securityAgentSituationalKnowledgeAttributes.content)
        && Objects.equals(
            this.expirationTime, securityAgentSituationalKnowledgeAttributes.expirationTime)
        && Objects.equals(
            this.learnedByBits, securityAgentSituationalKnowledgeAttributes.learnedByBits)
        && Objects.equals(this.modifiedAt, securityAgentSituationalKnowledgeAttributes.modifiedAt)
        && Objects.equals(this.status, securityAgentSituationalKnowledgeAttributes.status)
        && Objects.equals(this.tags, securityAgentSituationalKnowledgeAttributes.tags)
        && Objects.equals(this.title, securityAgentSituationalKnowledgeAttributes.title)
        && Objects.equals(this.version, securityAgentSituationalKnowledgeAttributes.version)
        && Objects.equals(
            this.additionalProperties,
            securityAgentSituationalKnowledgeAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        applicableDatasource,
        authorType,
        authorUuid,
        content,
        expirationTime,
        learnedByBits,
        modifiedAt,
        status,
        tags,
        title,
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
    sb.append("    authorType: ").append(toIndentedString(authorType)).append("\n");
    sb.append("    authorUuid: ").append(toIndentedString(authorUuid)).append("\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
    sb.append("    expirationTime: ").append(toIndentedString(expirationTime)).append("\n");
    sb.append("    learnedByBits: ").append(toIndentedString(learnedByBits)).append("\n");
    sb.append("    modifiedAt: ").append(toIndentedString(modifiedAt)).append("\n");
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

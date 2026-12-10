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

/** The fields of a situational knowledge entry to save. */
@JsonPropertyOrder({
  SecurityAgentSituationalKnowledgeRequestAttributes.JSON_PROPERTY_APPLICABLE_DATASOURCE,
  SecurityAgentSituationalKnowledgeRequestAttributes.JSON_PROPERTY_APPROVE,
  SecurityAgentSituationalKnowledgeRequestAttributes.JSON_PROPERTY_CONTENT,
  SecurityAgentSituationalKnowledgeRequestAttributes.JSON_PROPERTY_EXPECTED_VERSION,
  SecurityAgentSituationalKnowledgeRequestAttributes.JSON_PROPERTY_EXPIRATION_TIME,
  SecurityAgentSituationalKnowledgeRequestAttributes.JSON_PROPERTY_KNOWLEDGE_SOURCE_ID,
  SecurityAgentSituationalKnowledgeRequestAttributes.JSON_PROPERTY_STATUS,
  SecurityAgentSituationalKnowledgeRequestAttributes.JSON_PROPERTY_TAGS,
  SecurityAgentSituationalKnowledgeRequestAttributes.JSON_PROPERTY_TITLE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentSituationalKnowledgeRequestAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_APPLICABLE_DATASOURCE = "applicable_datasource";
  private String applicableDatasource;

  public static final String JSON_PROPERTY_APPROVE = "approve";
  private Boolean approve;

  public static final String JSON_PROPERTY_CONTENT = "content";
  private String content;

  public static final String JSON_PROPERTY_EXPECTED_VERSION = "expected_version";
  private Long expectedVersion;

  public static final String JSON_PROPERTY_EXPIRATION_TIME = "expiration_time";
  private OffsetDateTime expirationTime;

  public static final String JSON_PROPERTY_KNOWLEDGE_SOURCE_ID = "knowledge_source_id";
  private String knowledgeSourceId;

  public static final String JSON_PROPERTY_STATUS = "status";
  private SecurityAgentSituationalKnowledgeNonDeletedStatus status;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = null;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public SecurityAgentSituationalKnowledgeRequestAttributes() {}

  @JsonCreator
  public SecurityAgentSituationalKnowledgeRequestAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CONTENT) String content,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS)
          SecurityAgentSituationalKnowledgeNonDeletedStatus status) {
    this.content = content;
    this.status = status;
    this.unparsed |= !status.isValid();
  }

  public SecurityAgentSituationalKnowledgeRequestAttributes applicableDatasource(
      String applicableDatasource) {
    this.applicableDatasource = applicableDatasource;
    return this;
  }

  /**
   * The data source the entry applies to, at most 100 bytes. Omit it for every data source.
   *
   * @return applicableDatasource
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_APPLICABLE_DATASOURCE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getApplicableDatasource() {
    return applicableDatasource;
  }

  public void setApplicableDatasource(String applicableDatasource) {
    this.applicableDatasource = applicableDatasource;
  }

  public SecurityAgentSituationalKnowledgeRequestAttributes approve(Boolean approve) {
    this.approve = approve;
    return this;
  }

  /**
   * Approve a <code>pending_approval</code> entry. Requires <code>status</code> <code>enabled
   * </code> and <code>expected_version</code>.
   *
   * @return approve
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_APPROVE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getApprove() {
    return approve;
  }

  public void setApprove(Boolean approve) {
    this.approve = approve;
  }

  public SecurityAgentSituationalKnowledgeRequestAttributes content(String content) {
    this.content = content;
    return this;
  }

  /**
   * The note Bits Security Analyst reads, at most 1000 bytes. Must not be empty.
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

  public SecurityAgentSituationalKnowledgeRequestAttributes expectedVersion(Long expectedVersion) {
    this.expectedVersion = expectedVersion;
    return this;
  }

  /**
   * The version of the entry the caller reviewed. When set, the request fails with <code>409</code>
   * if the entry changed since. Required to edit or approve a <code>pending_approval</code> entry.
   * minimum: 1
   *
   * @return expectedVersion
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXPECTED_VERSION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getExpectedVersion() {
    return expectedVersion;
  }

  public void setExpectedVersion(Long expectedVersion) {
    this.expectedVersion = expectedVersion;
  }

  public SecurityAgentSituationalKnowledgeRequestAttributes expirationTime(
      OffsetDateTime expirationTime) {
    this.expirationTime = expirationTime;
    return this;
  }

  /**
   * When the entry expires, in UTC. A new entry's expiration must be in the future. Omit it for an
   * entry that never expires.
   *
   * @return expirationTime
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXPIRATION_TIME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getExpirationTime() {
    return expirationTime;
  }

  public void setExpirationTime(OffsetDateTime expirationTime) {
    this.expirationTime = expirationTime;
  }

  public SecurityAgentSituationalKnowledgeRequestAttributes knowledgeSourceId(
      String knowledgeSourceId) {
    this.knowledgeSourceId = knowledgeSourceId;
    return this;
  }

  /**
   * An identifier of where the entry came from, at most 100 bytes.
   *
   * @return knowledgeSourceId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_KNOWLEDGE_SOURCE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getKnowledgeSourceId() {
    return knowledgeSourceId;
  }

  public void setKnowledgeSourceId(String knowledgeSourceId) {
    this.knowledgeSourceId = knowledgeSourceId;
  }

  public SecurityAgentSituationalKnowledgeRequestAttributes status(
      SecurityAgentSituationalKnowledgeNonDeletedStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * A status other than <code>deleted</code>. To save: a new entry must be <code>enabled</code> or
   * <code>disabled</code>, and <code>pending_approval</code> is only accepted when updating an
   * entry that is already pending.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityAgentSituationalKnowledgeNonDeletedStatus getStatus() {
    return status;
  }

  public void setStatus(SecurityAgentSituationalKnowledgeNonDeletedStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public SecurityAgentSituationalKnowledgeRequestAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public SecurityAgentSituationalKnowledgeRequestAttributes addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * The tags of the entry, at most 20 of at most 60 bytes each.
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

  public SecurityAgentSituationalKnowledgeRequestAttributes title(String title) {
    this.title = title;
    return this;
  }

  /**
   * The title of the entry, at most 200 bytes. A blank title is saved as none.
   *
   * @return title
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TITLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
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
   * @return SecurityAgentSituationalKnowledgeRequestAttributes
   */
  @JsonAnySetter
  public SecurityAgentSituationalKnowledgeRequestAttributes putAdditionalProperty(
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

  /**
   * Return true if this SecurityAgentSituationalKnowledgeRequestAttributes object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentSituationalKnowledgeRequestAttributes
        securityAgentSituationalKnowledgeRequestAttributes =
            (SecurityAgentSituationalKnowledgeRequestAttributes) o;
    return Objects.equals(
            this.applicableDatasource,
            securityAgentSituationalKnowledgeRequestAttributes.applicableDatasource)
        && Objects.equals(this.approve, securityAgentSituationalKnowledgeRequestAttributes.approve)
        && Objects.equals(this.content, securityAgentSituationalKnowledgeRequestAttributes.content)
        && Objects.equals(
            this.expectedVersion,
            securityAgentSituationalKnowledgeRequestAttributes.expectedVersion)
        && Objects.equals(
            this.expirationTime, securityAgentSituationalKnowledgeRequestAttributes.expirationTime)
        && Objects.equals(
            this.knowledgeSourceId,
            securityAgentSituationalKnowledgeRequestAttributes.knowledgeSourceId)
        && Objects.equals(this.status, securityAgentSituationalKnowledgeRequestAttributes.status)
        && Objects.equals(this.tags, securityAgentSituationalKnowledgeRequestAttributes.tags)
        && Objects.equals(this.title, securityAgentSituationalKnowledgeRequestAttributes.title)
        && Objects.equals(
            this.additionalProperties,
            securityAgentSituationalKnowledgeRequestAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        applicableDatasource,
        approve,
        content,
        expectedVersion,
        expirationTime,
        knowledgeSourceId,
        status,
        tags,
        title,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentSituationalKnowledgeRequestAttributes {\n");
    sb.append("    applicableDatasource: ")
        .append(toIndentedString(applicableDatasource))
        .append("\n");
    sb.append("    approve: ").append(toIndentedString(approve)).append("\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
    sb.append("    expectedVersion: ").append(toIndentedString(expectedVersion)).append("\n");
    sb.append("    expirationTime: ").append(toIndentedString(expirationTime)).append("\n");
    sb.append("    knowledgeSourceId: ").append(toIndentedString(knowledgeSourceId)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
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

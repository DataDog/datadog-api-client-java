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
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.openapitools.jackson.nullable.JsonNullable;

/** Attributes for partially updating a situational knowledge entry. */
@JsonPropertyOrder({
  SecurityAgentSituationalKnowledgeUpdateAttributes.JSON_PROPERTY_APPLICABLE_DATASOURCE,
  SecurityAgentSituationalKnowledgeUpdateAttributes.JSON_PROPERTY_CONTENT,
  SecurityAgentSituationalKnowledgeUpdateAttributes.JSON_PROPERTY_EXPECTED_VERSION,
  SecurityAgentSituationalKnowledgeUpdateAttributes.JSON_PROPERTY_EXPIRES_AT,
  SecurityAgentSituationalKnowledgeUpdateAttributes.JSON_PROPERTY_STATUS,
  SecurityAgentSituationalKnowledgeUpdateAttributes.JSON_PROPERTY_TAGS,
  SecurityAgentSituationalKnowledgeUpdateAttributes.JSON_PROPERTY_TITLE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentSituationalKnowledgeUpdateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_APPLICABLE_DATASOURCE = "applicable_datasource";
  private JsonNullable<String> applicableDatasource = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_CONTENT = "content";
  private String content;

  public static final String JSON_PROPERTY_EXPECTED_VERSION = "expected_version";
  private Long expectedVersion;

  public static final String JSON_PROPERTY_EXPIRES_AT = "expires_at";
  private JsonNullable<OffsetDateTime> expiresAt = JsonNullable.<OffsetDateTime>undefined();

  public static final String JSON_PROPERTY_STATUS = "status";
  private SecurityAgentSituationalKnowledgeStatus status =
      SecurityAgentSituationalKnowledgeStatus.ENABLED;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = null;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public SecurityAgentSituationalKnowledgeUpdateAttributes applicableDatasource(
      String applicableDatasource) {
    this.applicableDatasource = JsonNullable.<String>of(applicableDatasource);
    return this;
  }

  /**
   * Updated data source scope (maximum 100 bytes). Omit to leave it unchanged, or pass <code>null
   * </code> to clear it.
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

  public SecurityAgentSituationalKnowledgeUpdateAttributes content(String content) {
    this.content = content;
    return this;
  }

  /**
   * Updated situational knowledge statement (maximum 1,000 bytes).
   *
   * @return content
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONTENT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getContent() {
    return content;
  }

  public void setContent(String content) {
    this.content = content;
  }

  public SecurityAgentSituationalKnowledgeUpdateAttributes expectedVersion(Long expectedVersion) {
    this.expectedVersion = expectedVersion;
    return this;
  }

  /**
   * Version number for optimistic locking. Returns <code>409 Conflict</code> if the entry changed.
   * Required when approving a <code>pending_approval</code> entry; an approval without it returns
   * <code>400 Bad Request</code>. minimum: 1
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

  public SecurityAgentSituationalKnowledgeUpdateAttributes expiresAt(OffsetDateTime expiresAt) {
    this.expiresAt = JsonNullable.<OffsetDateTime>of(expiresAt);
    return this;
  }

  /**
   * Updated <code>RFC3339</code> UTC expiration timestamp. Omit to leave it unchanged, or pass
   * <code>null</code> to clear it so the entry never expires.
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

  public SecurityAgentSituationalKnowledgeUpdateAttributes status(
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
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SecurityAgentSituationalKnowledgeStatus getStatus() {
    return status;
  }

  public void setStatus(SecurityAgentSituationalKnowledgeStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public SecurityAgentSituationalKnowledgeUpdateAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public SecurityAgentSituationalKnowledgeUpdateAttributes addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Updated list of up to 20 tags (each up to 60 bytes).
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

  public SecurityAgentSituationalKnowledgeUpdateAttributes title(String title) {
    this.title = title;
    return this;
  }

  /**
   * Updated short title (maximum 200 bytes). Omit to leave it unchanged.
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
   * @return SecurityAgentSituationalKnowledgeUpdateAttributes
   */
  @JsonAnySetter
  public SecurityAgentSituationalKnowledgeUpdateAttributes putAdditionalProperty(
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

  /** Return true if this SecurityAgentSituationalKnowledgeUpdateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentSituationalKnowledgeUpdateAttributes
        securityAgentSituationalKnowledgeUpdateAttributes =
            (SecurityAgentSituationalKnowledgeUpdateAttributes) o;
    return Objects.equals(
            this.applicableDatasource,
            securityAgentSituationalKnowledgeUpdateAttributes.applicableDatasource)
        && Objects.equals(this.content, securityAgentSituationalKnowledgeUpdateAttributes.content)
        && Objects.equals(
            this.expectedVersion, securityAgentSituationalKnowledgeUpdateAttributes.expectedVersion)
        && Objects.equals(
            this.expiresAt, securityAgentSituationalKnowledgeUpdateAttributes.expiresAt)
        && Objects.equals(this.status, securityAgentSituationalKnowledgeUpdateAttributes.status)
        && Objects.equals(this.tags, securityAgentSituationalKnowledgeUpdateAttributes.tags)
        && Objects.equals(this.title, securityAgentSituationalKnowledgeUpdateAttributes.title)
        && Objects.equals(
            this.additionalProperties,
            securityAgentSituationalKnowledgeUpdateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        applicableDatasource,
        content,
        expectedVersion,
        expiresAt,
        status,
        tags,
        title,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentSituationalKnowledgeUpdateAttributes {\n");
    sb.append("    applicableDatasource: ")
        .append(toIndentedString(applicableDatasource))
        .append("\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
    sb.append("    expectedVersion: ").append(toIndentedString(expectedVersion)).append("\n");
    sb.append("    expiresAt: ").append(toIndentedString(expiresAt)).append("\n");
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

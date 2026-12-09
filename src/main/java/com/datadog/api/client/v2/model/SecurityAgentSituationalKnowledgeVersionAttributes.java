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

/** Attributes of a single situational knowledge version. */
@JsonPropertyOrder({
  SecurityAgentSituationalKnowledgeVersionAttributes.JSON_PROPERTY_CONTENT,
  SecurityAgentSituationalKnowledgeVersionAttributes.JSON_PROPERTY_CREATED_AT,
  SecurityAgentSituationalKnowledgeVersionAttributes.JSON_PROPERTY_CREATED_BY,
  SecurityAgentSituationalKnowledgeVersionAttributes.JSON_PROPERTY_STATUS,
  SecurityAgentSituationalKnowledgeVersionAttributes.JSON_PROPERTY_TAGS,
  SecurityAgentSituationalKnowledgeVersionAttributes.JSON_PROPERTY_TITLE,
  SecurityAgentSituationalKnowledgeVersionAttributes.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentSituationalKnowledgeVersionAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONTENT = "content";
  private String content;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_CREATED_BY = "created_by";
  private String createdBy;

  public static final String JSON_PROPERTY_STATUS = "status";
  private SecurityAgentSituationalKnowledgeStatus status =
      SecurityAgentSituationalKnowledgeStatus.ENABLED;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = null;

  public static final String JSON_PROPERTY_TITLE = "title";
  private JsonNullable<String> title = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_VERSION = "version";
  private Long version;

  public SecurityAgentSituationalKnowledgeVersionAttributes() {}

  @JsonCreator
  public SecurityAgentSituationalKnowledgeVersionAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CONTENT) String content,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_BY) String createdBy,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS)
          SecurityAgentSituationalKnowledgeStatus status,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERSION) Long version) {
    this.content = content;
    this.createdAt = createdAt;
    this.createdBy = createdBy;
    this.status = status;
    this.unparsed |= !status.isValid();
    this.version = version;
  }

  public SecurityAgentSituationalKnowledgeVersionAttributes content(String content) {
    this.content = content;
    return this;
  }

  /**
   * Statement content at this version.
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

  public SecurityAgentSituationalKnowledgeVersionAttributes createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Timestamp when this version was created.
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

  public SecurityAgentSituationalKnowledgeVersionAttributes createdBy(String createdBy) {
    this.createdBy = createdBy;
    return this;
  }

  /**
   * UUID of the author who created this version.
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

  public SecurityAgentSituationalKnowledgeVersionAttributes status(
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

  public SecurityAgentSituationalKnowledgeVersionAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public SecurityAgentSituationalKnowledgeVersionAttributes addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Tags at this version.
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

  public SecurityAgentSituationalKnowledgeVersionAttributes title(String title) {
    this.title = JsonNullable.<String>of(title);
    return this;
  }

  /**
   * Short title at this version.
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

  public SecurityAgentSituationalKnowledgeVersionAttributes version(Long version) {
    this.version = version;
    return this;
  }

  /**
   * Version number.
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
   * @return SecurityAgentSituationalKnowledgeVersionAttributes
   */
  @JsonAnySetter
  public SecurityAgentSituationalKnowledgeVersionAttributes putAdditionalProperty(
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
   * Return true if this SecurityAgentSituationalKnowledgeVersionAttributes object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentSituationalKnowledgeVersionAttributes
        securityAgentSituationalKnowledgeVersionAttributes =
            (SecurityAgentSituationalKnowledgeVersionAttributes) o;
    return Objects.equals(this.content, securityAgentSituationalKnowledgeVersionAttributes.content)
        && Objects.equals(
            this.createdAt, securityAgentSituationalKnowledgeVersionAttributes.createdAt)
        && Objects.equals(
            this.createdBy, securityAgentSituationalKnowledgeVersionAttributes.createdBy)
        && Objects.equals(this.status, securityAgentSituationalKnowledgeVersionAttributes.status)
        && Objects.equals(this.tags, securityAgentSituationalKnowledgeVersionAttributes.tags)
        && Objects.equals(this.title, securityAgentSituationalKnowledgeVersionAttributes.title)
        && Objects.equals(this.version, securityAgentSituationalKnowledgeVersionAttributes.version)
        && Objects.equals(
            this.additionalProperties,
            securityAgentSituationalKnowledgeVersionAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        content, createdAt, createdBy, status, tags, title, version, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentSituationalKnowledgeVersionAttributes {\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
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

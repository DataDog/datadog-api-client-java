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

/** Attributes of a skill, also called a playbook. */
@JsonPropertyOrder({
  SecurityAgentSkillAttributes.JSON_PROPERTY_AUTHOR_UUID,
  SecurityAgentSkillAttributes.JSON_PROPERTY_CONTENT,
  SecurityAgentSkillAttributes.JSON_PROPERTY_MODIFIED_AT,
  SecurityAgentSkillAttributes.JSON_PROPERTY_NAME,
  SecurityAgentSkillAttributes.JSON_PROPERTY_STATUS,
  SecurityAgentSkillAttributes.JSON_PROPERTY_TAGS,
  SecurityAgentSkillAttributes.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentSkillAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AUTHOR_UUID = "author_uuid";
  private String authorUuid;

  public static final String JSON_PROPERTY_CONTENT = "content";
  private String content;

  public static final String JSON_PROPERTY_MODIFIED_AT = "modified_at";
  private OffsetDateTime modifiedAt;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_STATUS = "status";
  private SecurityAgentSkillStatus status;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = new ArrayList<>();

  public static final String JSON_PROPERTY_VERSION = "version";
  private Long version;

  public SecurityAgentSkillAttributes() {}

  @JsonCreator
  public SecurityAgentSkillAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_AUTHOR_UUID) String authorUuid,
      @JsonProperty(required = true, value = JSON_PROPERTY_CONTENT) String content,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODIFIED_AT) OffsetDateTime modifiedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS) SecurityAgentSkillStatus status,
      @JsonProperty(required = true, value = JSON_PROPERTY_TAGS) List<String> tags,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERSION) Long version) {
    this.authorUuid = authorUuid;
    this.content = content;
    this.modifiedAt = modifiedAt;
    this.name = name;
    this.status = status;
    this.unparsed |= !status.isValid();
    this.tags = tags;
    this.version = version;
  }

  public SecurityAgentSkillAttributes authorUuid(String authorUuid) {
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

  public SecurityAgentSkillAttributes content(String content) {
    this.content = content;
    return this;
  }

  /**
   * The steps Bits Security Analyst follows.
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

  public SecurityAgentSkillAttributes modifiedAt(OffsetDateTime modifiedAt) {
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

  public SecurityAgentSkillAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the skill, unique in the organization.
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

  public SecurityAgentSkillAttributes status(SecurityAgentSkillStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * The status of a skill. Bits Security Analyst follows <code>enabled</code> skills only. These
   * operations only ever return <code>enabled</code> or <code>disabled</code>: entries awaiting
   * review in Datadog never appear in them.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityAgentSkillStatus getStatus() {
    return status;
  }

  public void setStatus(SecurityAgentSkillStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public SecurityAgentSkillAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public SecurityAgentSkillAttributes addTagsItem(String tagsItem) {
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * The signal tags the skill applies to, as <code>key:value</code> or <code>key:*</code>, in
   * lowercase. Empty when the skill applies to every investigation.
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

  public SecurityAgentSkillAttributes version(Long version) {
    this.version = version;
    return this;
  }

  /**
   * The version of the skill, incremented by each change.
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
   * @return SecurityAgentSkillAttributes
   */
  @JsonAnySetter
  public SecurityAgentSkillAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityAgentSkillAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentSkillAttributes securityAgentSkillAttributes = (SecurityAgentSkillAttributes) o;
    return Objects.equals(this.authorUuid, securityAgentSkillAttributes.authorUuid)
        && Objects.equals(this.content, securityAgentSkillAttributes.content)
        && Objects.equals(this.modifiedAt, securityAgentSkillAttributes.modifiedAt)
        && Objects.equals(this.name, securityAgentSkillAttributes.name)
        && Objects.equals(this.status, securityAgentSkillAttributes.status)
        && Objects.equals(this.tags, securityAgentSkillAttributes.tags)
        && Objects.equals(this.version, securityAgentSkillAttributes.version)
        && Objects.equals(
            this.additionalProperties, securityAgentSkillAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        authorUuid, content, modifiedAt, name, status, tags, version, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentSkillAttributes {\n");
    sb.append("    authorUuid: ").append(toIndentedString(authorUuid)).append("\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
    sb.append("    modifiedAt: ").append(toIndentedString(modifiedAt)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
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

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

/** Attributes for partially updating a guidance entry. */
@JsonPropertyOrder({
  SecurityAgentGuidanceUpdateAttributes.JSON_PROPERTY_CONTENT,
  SecurityAgentGuidanceUpdateAttributes.JSON_PROPERTY_EXPECTED_VERSION,
  SecurityAgentGuidanceUpdateAttributes.JSON_PROPERTY_NAME,
  SecurityAgentGuidanceUpdateAttributes.JSON_PROPERTY_STATUS,
  SecurityAgentGuidanceUpdateAttributes.JSON_PROPERTY_TAGS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentGuidanceUpdateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONTENT = "content";
  private String content;

  public static final String JSON_PROPERTY_EXPECTED_VERSION = "expected_version";
  private Long expectedVersion;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_STATUS = "status";
  private SecurityAgentGuidanceStatus status = SecurityAgentGuidanceStatus.ENABLED;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = null;

  public SecurityAgentGuidanceUpdateAttributes content(String content) {
    this.content = content;
    return this;
  }

  /**
   * Updated guidance instructions or playbook content (maximum 30,000 Unicode characters).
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

  public SecurityAgentGuidanceUpdateAttributes expectedVersion(Long expectedVersion) {
    this.expectedVersion = expectedVersion;
    return this;
  }

  /**
   * Optional version number for optimistic locking. Returns <code>409 Conflict</code> if the entry
   * changed. minimum: 1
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

  public SecurityAgentGuidanceUpdateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Updated unique name of the guidance entry (maximum 200 bytes).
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

  public SecurityAgentGuidanceUpdateAttributes status(SecurityAgentGuidanceStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * Status of a guidance entry (<code>enabled</code> or <code>disabled</code>).
   *
   * @return status
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SecurityAgentGuidanceStatus getStatus() {
    return status;
  }

  public void setStatus(SecurityAgentGuidanceStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public SecurityAgentGuidanceUpdateAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public SecurityAgentGuidanceUpdateAttributes addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Updated signal-tag scopes (<code>key:value</code> or <code>key:*</code>, up to 20 tags, 60
   * bytes each), stored in lowercase.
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
   * @return SecurityAgentGuidanceUpdateAttributes
   */
  @JsonAnySetter
  public SecurityAgentGuidanceUpdateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityAgentGuidanceUpdateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentGuidanceUpdateAttributes securityAgentGuidanceUpdateAttributes =
        (SecurityAgentGuidanceUpdateAttributes) o;
    return Objects.equals(this.content, securityAgentGuidanceUpdateAttributes.content)
        && Objects.equals(
            this.expectedVersion, securityAgentGuidanceUpdateAttributes.expectedVersion)
        && Objects.equals(this.name, securityAgentGuidanceUpdateAttributes.name)
        && Objects.equals(this.status, securityAgentGuidanceUpdateAttributes.status)
        && Objects.equals(this.tags, securityAgentGuidanceUpdateAttributes.tags)
        && Objects.equals(
            this.additionalProperties, securityAgentGuidanceUpdateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(content, expectedVersion, name, status, tags, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentGuidanceUpdateAttributes {\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
    sb.append("    expectedVersion: ").append(toIndentedString(expectedVersion)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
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

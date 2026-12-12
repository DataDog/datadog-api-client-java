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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Attributes that replace a procedure, also called a playbook. */
@JsonPropertyOrder({
  SecurityAgentProceduralKnowledgeUpdateAttributes.JSON_PROPERTY_CONTENT,
  SecurityAgentProceduralKnowledgeUpdateAttributes.JSON_PROPERTY_NAME,
  SecurityAgentProceduralKnowledgeUpdateAttributes.JSON_PROPERTY_STATUS,
  SecurityAgentProceduralKnowledgeUpdateAttributes.JSON_PROPERTY_TAGS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentProceduralKnowledgeUpdateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONTENT = "content";
  private String content;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_STATUS = "status";
  private SecurityAgentProceduralKnowledgeStatus status;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = null;

  public SecurityAgentProceduralKnowledgeUpdateAttributes() {}

  @JsonCreator
  public SecurityAgentProceduralKnowledgeUpdateAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CONTENT) String content,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS)
          SecurityAgentProceduralKnowledgeStatus status) {
    this.content = content;
    this.name = name;
    this.status = status;
    this.unparsed |= !status.isValid();
  }

  public SecurityAgentProceduralKnowledgeUpdateAttributes content(String content) {
    this.content = content;
    return this;
  }

  /**
   * The steps Bits Security Analyst follows, at most 30000 characters. NUL characters return <code>
   * 400</code>.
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

  public SecurityAgentProceduralKnowledgeUpdateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the procedure, at most 200 characters, unique in the organization. An empty name,
   * or one with leading or trailing whitespace, returns <code>400</code>.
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

  public SecurityAgentProceduralKnowledgeUpdateAttributes status(
      SecurityAgentProceduralKnowledgeStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * The status of a procedure. Bits Security Analyst follows <code>enabled</code> procedures only.
   * These operations only ever return <code>enabled</code> or <code>disabled</code>: entries
   * awaiting review in Datadog never appear in them.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityAgentProceduralKnowledgeStatus getStatus() {
    return status;
  }

  public void setStatus(SecurityAgentProceduralKnowledgeStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public SecurityAgentProceduralKnowledgeUpdateAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public SecurityAgentProceduralKnowledgeUpdateAttributes addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * The signal tags the procedure applies to, at most 20, each <code>key:value</code> or <code>
   * key:*</code> of at most 60 characters. Unlike situational tags, which are free-form and keep
   * their case, procedure tags must be lowercase: a tag with an uppercase letter returns <code>400
   * </code>, including a non-ASCII one such as <code>É</code>, which the pattern does not check.
   * Tags with leading or trailing whitespace return <code>400</code>. Omit tags for a procedure
   * that applies to every investigation.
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
   * @return SecurityAgentProceduralKnowledgeUpdateAttributes
   */
  @JsonAnySetter
  public SecurityAgentProceduralKnowledgeUpdateAttributes putAdditionalProperty(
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

  /** Return true if this SecurityAgentProceduralKnowledgeUpdateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentProceduralKnowledgeUpdateAttributes
        securityAgentProceduralKnowledgeUpdateAttributes =
            (SecurityAgentProceduralKnowledgeUpdateAttributes) o;
    return Objects.equals(this.content, securityAgentProceduralKnowledgeUpdateAttributes.content)
        && Objects.equals(this.name, securityAgentProceduralKnowledgeUpdateAttributes.name)
        && Objects.equals(this.status, securityAgentProceduralKnowledgeUpdateAttributes.status)
        && Objects.equals(this.tags, securityAgentProceduralKnowledgeUpdateAttributes.tags)
        && Objects.equals(
            this.additionalProperties,
            securityAgentProceduralKnowledgeUpdateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(content, name, status, tags, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentProceduralKnowledgeUpdateAttributes {\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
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

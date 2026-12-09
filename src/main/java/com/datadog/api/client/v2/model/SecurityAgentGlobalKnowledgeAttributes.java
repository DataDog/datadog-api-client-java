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
import org.openapitools.jackson.nullable.JsonNullable;

/** Attributes of the organization's global knowledge document. */
@JsonPropertyOrder({
  SecurityAgentGlobalKnowledgeAttributes.JSON_PROPERTY_CONTENT,
  SecurityAgentGlobalKnowledgeAttributes.JSON_PROPERTY_UPDATED_AT,
  SecurityAgentGlobalKnowledgeAttributes.JSON_PROPERTY_UPDATED_BY,
  SecurityAgentGlobalKnowledgeAttributes.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentGlobalKnowledgeAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONTENT = "content";
  private String content;

  public static final String JSON_PROPERTY_UPDATED_AT = "updated_at";
  private JsonNullable<OffsetDateTime> updatedAt = JsonNullable.<OffsetDateTime>undefined();

  public static final String JSON_PROPERTY_UPDATED_BY = "updated_by";
  private JsonNullable<String> updatedBy = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_VERSION = "version";
  private Long version;

  public SecurityAgentGlobalKnowledgeAttributes() {}

  @JsonCreator
  public SecurityAgentGlobalKnowledgeAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CONTENT) String content,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERSION) Long version) {
    this.content = content;
    this.version = version;
  }

  public SecurityAgentGlobalKnowledgeAttributes content(String content) {
    this.content = content;
    return this;
  }

  /**
   * Markdown or plain-text global knowledge document (maximum 10,000 bytes).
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
   * Timestamp of the latest version, or <code>null</code> when never saved.
   *
   * @return updatedAt
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public OffsetDateTime getUpdatedAt() {

    if (updatedAt == null) {
      updatedAt = JsonNullable.<OffsetDateTime>undefined();
    }
    return updatedAt.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_UPDATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<OffsetDateTime> getUpdatedAt_JsonNullable() {
    return updatedAt;
  }

  @JsonProperty(JSON_PROPERTY_UPDATED_AT)
  private void setUpdatedAt_JsonNullable(JsonNullable<OffsetDateTime> updatedAt) {
    this.updatedAt = updatedAt;
  }

  /**
   * UUID of the author of the latest version, or <code>null</code> when never saved.
   *
   * @return updatedBy
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getUpdatedBy() {

    if (updatedBy == null) {
      updatedBy = JsonNullable.<String>undefined();
    }
    return updatedBy.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_UPDATED_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getUpdatedBy_JsonNullable() {
    return updatedBy;
  }

  @JsonProperty(JSON_PROPERTY_UPDATED_BY)
  private void setUpdatedBy_JsonNullable(JsonNullable<String> updatedBy) {
    this.updatedBy = updatedBy;
  }

  /**
   * Monotonically increasing version number, or <code>0</code> when the document has never been
   * saved.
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
    return Objects.equals(this.content, securityAgentGlobalKnowledgeAttributes.content)
        && Objects.equals(this.updatedAt, securityAgentGlobalKnowledgeAttributes.updatedAt)
        && Objects.equals(this.updatedBy, securityAgentGlobalKnowledgeAttributes.updatedBy)
        && Objects.equals(this.version, securityAgentGlobalKnowledgeAttributes.version)
        && Objects.equals(
            this.additionalProperties, securityAgentGlobalKnowledgeAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(content, updatedAt, updatedBy, version, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentGlobalKnowledgeAttributes {\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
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

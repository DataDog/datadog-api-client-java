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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Attributes of a situational knowledge entry response. */
@JsonPropertyOrder({
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_ENTRY,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_MAX_CONTENTS_LENGTH,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_MAX_TITLE_LENGTH,
  SecurityAgentSituationalKnowledgeAttributes.JSON_PROPERTY_ORG_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentSituationalKnowledgeAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ENTRY = "entry";
  private SecurityAgentSituationalKnowledgeEntry entry;

  public static final String JSON_PROPERTY_MAX_CONTENTS_LENGTH = "max_contents_length";
  private Long maxContentsLength;

  public static final String JSON_PROPERTY_MAX_TITLE_LENGTH = "max_title_length";
  private Long maxTitleLength;

  public static final String JSON_PROPERTY_ORG_ID = "org_id";
  private Long orgId;

  public SecurityAgentSituationalKnowledgeAttributes() {}

  @JsonCreator
  public SecurityAgentSituationalKnowledgeAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_ENTRY)
          SecurityAgentSituationalKnowledgeEntry entry,
      @JsonProperty(required = true, value = JSON_PROPERTY_MAX_CONTENTS_LENGTH)
          Long maxContentsLength,
      @JsonProperty(required = true, value = JSON_PROPERTY_MAX_TITLE_LENGTH) Long maxTitleLength,
      @JsonProperty(required = true, value = JSON_PROPERTY_ORG_ID) Long orgId) {
    this.entry = entry;
    this.unparsed |= entry.unparsed;
    this.maxContentsLength = maxContentsLength;
    this.maxTitleLength = maxTitleLength;
    this.orgId = orgId;
  }

  public SecurityAgentSituationalKnowledgeAttributes entry(
      SecurityAgentSituationalKnowledgeEntry entry) {
    this.entry = entry;
    this.unparsed |= entry.unparsed;
    return this;
  }

  /**
   * A situational knowledge entry.
   *
   * @return entry
   */
  @JsonProperty(JSON_PROPERTY_ENTRY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityAgentSituationalKnowledgeEntry getEntry() {
    return entry;
  }

  public void setEntry(SecurityAgentSituationalKnowledgeEntry entry) {
    this.entry = entry;
    if (entry != null) {
      this.unparsed |= entry.unparsed;
    }
  }

  public SecurityAgentSituationalKnowledgeAttributes maxContentsLength(Long maxContentsLength) {
    this.maxContentsLength = maxContentsLength;
    return this;
  }

  /**
   * The maximum length of an entry's <code>content</code>, in bytes.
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

  public SecurityAgentSituationalKnowledgeAttributes maxTitleLength(Long maxTitleLength) {
    this.maxTitleLength = maxTitleLength;
    return this;
  }

  /**
   * The maximum length of an entry's <code>title</code>, in bytes.
   *
   * @return maxTitleLength
   */
  @JsonProperty(JSON_PROPERTY_MAX_TITLE_LENGTH)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getMaxTitleLength() {
    return maxTitleLength;
  }

  public void setMaxTitleLength(Long maxTitleLength) {
    this.maxTitleLength = maxTitleLength;
  }

  public SecurityAgentSituationalKnowledgeAttributes orgId(Long orgId) {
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
    return Objects.equals(this.entry, securityAgentSituationalKnowledgeAttributes.entry)
        && Objects.equals(
            this.maxContentsLength, securityAgentSituationalKnowledgeAttributes.maxContentsLength)
        && Objects.equals(
            this.maxTitleLength, securityAgentSituationalKnowledgeAttributes.maxTitleLength)
        && Objects.equals(this.orgId, securityAgentSituationalKnowledgeAttributes.orgId)
        && Objects.equals(
            this.additionalProperties,
            securityAgentSituationalKnowledgeAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(entry, maxContentsLength, maxTitleLength, orgId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentSituationalKnowledgeAttributes {\n");
    sb.append("    entry: ").append(toIndentedString(entry)).append("\n");
    sb.append("    maxContentsLength: ").append(toIndentedString(maxContentsLength)).append("\n");
    sb.append("    maxTitleLength: ").append(toIndentedString(maxTitleLength)).append("\n");
    sb.append("    orgId: ").append(toIndentedString(orgId)).append("\n");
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

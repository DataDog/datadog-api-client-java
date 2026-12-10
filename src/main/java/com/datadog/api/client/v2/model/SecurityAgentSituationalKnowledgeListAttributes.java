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

/** Attributes of a page of situational knowledge entries. */
@JsonPropertyOrder({
  SecurityAgentSituationalKnowledgeListAttributes.JSON_PROPERTY_ENTRIES,
  SecurityAgentSituationalKnowledgeListAttributes.JSON_PROPERTY_MAX_CONTENTS_LENGTH,
  SecurityAgentSituationalKnowledgeListAttributes.JSON_PROPERTY_MAX_TITLE_LENGTH,
  SecurityAgentSituationalKnowledgeListAttributes.JSON_PROPERTY_ORG_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentSituationalKnowledgeListAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ENTRIES = "entries";
  private List<SecurityAgentSituationalKnowledgeEntry> entries = new ArrayList<>();

  public static final String JSON_PROPERTY_MAX_CONTENTS_LENGTH = "max_contents_length";
  private Long maxContentsLength;

  public static final String JSON_PROPERTY_MAX_TITLE_LENGTH = "max_title_length";
  private Long maxTitleLength;

  public static final String JSON_PROPERTY_ORG_ID = "org_id";
  private Long orgId;

  public SecurityAgentSituationalKnowledgeListAttributes() {}

  @JsonCreator
  public SecurityAgentSituationalKnowledgeListAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_ENTRIES)
          List<SecurityAgentSituationalKnowledgeEntry> entries,
      @JsonProperty(required = true, value = JSON_PROPERTY_MAX_CONTENTS_LENGTH)
          Long maxContentsLength,
      @JsonProperty(required = true, value = JSON_PROPERTY_MAX_TITLE_LENGTH) Long maxTitleLength,
      @JsonProperty(required = true, value = JSON_PROPERTY_ORG_ID) Long orgId) {
    this.entries = entries;
    for (SecurityAgentSituationalKnowledgeEntry item : entries) {
      this.unparsed |= item.unparsed;
    }
    this.maxContentsLength = maxContentsLength;
    this.maxTitleLength = maxTitleLength;
    this.orgId = orgId;
  }

  public SecurityAgentSituationalKnowledgeListAttributes entries(
      List<SecurityAgentSituationalKnowledgeEntry> entries) {
    this.entries = entries;
    for (SecurityAgentSituationalKnowledgeEntry item : entries) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public SecurityAgentSituationalKnowledgeListAttributes addEntriesItem(
      SecurityAgentSituationalKnowledgeEntry entriesItem) {
    this.entries.add(entriesItem);
    this.unparsed |= entriesItem.unparsed;
    return this;
  }

  /**
   * The entries of the page.
   *
   * @return entries
   */
  @JsonProperty(JSON_PROPERTY_ENTRIES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SecurityAgentSituationalKnowledgeEntry> getEntries() {
    return entries;
  }

  public void setEntries(List<SecurityAgentSituationalKnowledgeEntry> entries) {
    this.entries = entries;
    if (entries != null) {
      for (SecurityAgentSituationalKnowledgeEntry item : entries) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public SecurityAgentSituationalKnowledgeListAttributes maxContentsLength(Long maxContentsLength) {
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

  public SecurityAgentSituationalKnowledgeListAttributes maxTitleLength(Long maxTitleLength) {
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

  public SecurityAgentSituationalKnowledgeListAttributes orgId(Long orgId) {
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
   * @return SecurityAgentSituationalKnowledgeListAttributes
   */
  @JsonAnySetter
  public SecurityAgentSituationalKnowledgeListAttributes putAdditionalProperty(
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

  /** Return true if this SecurityAgentSituationalKnowledgeListAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentSituationalKnowledgeListAttributes
        securityAgentSituationalKnowledgeListAttributes =
            (SecurityAgentSituationalKnowledgeListAttributes) o;
    return Objects.equals(this.entries, securityAgentSituationalKnowledgeListAttributes.entries)
        && Objects.equals(
            this.maxContentsLength,
            securityAgentSituationalKnowledgeListAttributes.maxContentsLength)
        && Objects.equals(
            this.maxTitleLength, securityAgentSituationalKnowledgeListAttributes.maxTitleLength)
        && Objects.equals(this.orgId, securityAgentSituationalKnowledgeListAttributes.orgId)
        && Objects.equals(
            this.additionalProperties,
            securityAgentSituationalKnowledgeListAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(entries, maxContentsLength, maxTitleLength, orgId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentSituationalKnowledgeListAttributes {\n");
    sb.append("    entries: ").append(toIndentedString(entries)).append("\n");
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

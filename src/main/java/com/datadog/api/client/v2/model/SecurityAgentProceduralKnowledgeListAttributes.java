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

/** Attributes of the organization's procedures. */
@JsonPropertyOrder({
  SecurityAgentProceduralKnowledgeListAttributes.JSON_PROPERTY_ENTRIES,
  SecurityAgentProceduralKnowledgeListAttributes.JSON_PROPERTY_MAX_CONTENTS_LENGTH,
  SecurityAgentProceduralKnowledgeListAttributes.JSON_PROPERTY_MAX_NAME_LENGTH,
  SecurityAgentProceduralKnowledgeListAttributes.JSON_PROPERTY_ORG_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentProceduralKnowledgeListAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ENTRIES = "entries";
  private List<SecurityAgentProceduralKnowledgeEntry> entries = new ArrayList<>();

  public static final String JSON_PROPERTY_MAX_CONTENTS_LENGTH = "max_contents_length";
  private Long maxContentsLength;

  public static final String JSON_PROPERTY_MAX_NAME_LENGTH = "max_name_length";
  private Long maxNameLength;

  public static final String JSON_PROPERTY_ORG_ID = "org_id";
  private Long orgId;

  public SecurityAgentProceduralKnowledgeListAttributes() {}

  @JsonCreator
  public SecurityAgentProceduralKnowledgeListAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_ENTRIES)
          List<SecurityAgentProceduralKnowledgeEntry> entries,
      @JsonProperty(required = true, value = JSON_PROPERTY_MAX_CONTENTS_LENGTH)
          Long maxContentsLength,
      @JsonProperty(required = true, value = JSON_PROPERTY_MAX_NAME_LENGTH) Long maxNameLength,
      @JsonProperty(required = true, value = JSON_PROPERTY_ORG_ID) Long orgId) {
    this.entries = entries;
    for (SecurityAgentProceduralKnowledgeEntry item : entries) {
      this.unparsed |= item.unparsed;
    }
    this.maxContentsLength = maxContentsLength;
    this.maxNameLength = maxNameLength;
    this.orgId = orgId;
  }

  public SecurityAgentProceduralKnowledgeListAttributes entries(
      List<SecurityAgentProceduralKnowledgeEntry> entries) {
    this.entries = entries;
    for (SecurityAgentProceduralKnowledgeEntry item : entries) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public SecurityAgentProceduralKnowledgeListAttributes addEntriesItem(
      SecurityAgentProceduralKnowledgeEntry entriesItem) {
    this.entries.add(entriesItem);
    this.unparsed |= entriesItem.unparsed;
    return this;
  }

  /**
   * The procedures.
   *
   * @return entries
   */
  @JsonProperty(JSON_PROPERTY_ENTRIES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SecurityAgentProceduralKnowledgeEntry> getEntries() {
    return entries;
  }

  public void setEntries(List<SecurityAgentProceduralKnowledgeEntry> entries) {
    this.entries = entries;
    if (entries != null) {
      for (SecurityAgentProceduralKnowledgeEntry item : entries) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public SecurityAgentProceduralKnowledgeListAttributes maxContentsLength(Long maxContentsLength) {
    this.maxContentsLength = maxContentsLength;
    return this;
  }

  /**
   * The maximum length of a procedure's <code>content</code>, in Unicode code points.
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

  public SecurityAgentProceduralKnowledgeListAttributes maxNameLength(Long maxNameLength) {
    this.maxNameLength = maxNameLength;
    return this;
  }

  /**
   * The maximum length of a procedure's <code>name</code>, in bytes.
   *
   * @return maxNameLength
   */
  @JsonProperty(JSON_PROPERTY_MAX_NAME_LENGTH)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getMaxNameLength() {
    return maxNameLength;
  }

  public void setMaxNameLength(Long maxNameLength) {
    this.maxNameLength = maxNameLength;
  }

  public SecurityAgentProceduralKnowledgeListAttributes orgId(Long orgId) {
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
   * @return SecurityAgentProceduralKnowledgeListAttributes
   */
  @JsonAnySetter
  public SecurityAgentProceduralKnowledgeListAttributes putAdditionalProperty(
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

  /** Return true if this SecurityAgentProceduralKnowledgeListAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentProceduralKnowledgeListAttributes securityAgentProceduralKnowledgeListAttributes =
        (SecurityAgentProceduralKnowledgeListAttributes) o;
    return Objects.equals(this.entries, securityAgentProceduralKnowledgeListAttributes.entries)
        && Objects.equals(
            this.maxContentsLength,
            securityAgentProceduralKnowledgeListAttributes.maxContentsLength)
        && Objects.equals(
            this.maxNameLength, securityAgentProceduralKnowledgeListAttributes.maxNameLength)
        && Objects.equals(this.orgId, securityAgentProceduralKnowledgeListAttributes.orgId)
        && Objects.equals(
            this.additionalProperties,
            securityAgentProceduralKnowledgeListAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(entries, maxContentsLength, maxNameLength, orgId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentProceduralKnowledgeListAttributes {\n");
    sb.append("    entries: ").append(toIndentedString(entries)).append("\n");
    sb.append("    maxContentsLength: ").append(toIndentedString(maxContentsLength)).append("\n");
    sb.append("    maxNameLength: ").append(toIndentedString(maxNameLength)).append("\n");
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

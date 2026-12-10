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

/** Attributes of situational knowledge entry counts. */
@JsonPropertyOrder({
  SecurityAgentSituationalKnowledgeCountsAttributes.JSON_PROPERTY_ENTRIES,
  SecurityAgentSituationalKnowledgeCountsAttributes.JSON_PROPERTY_ORG_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentSituationalKnowledgeCountsAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ENTRIES = "entries";
  private List<SecurityAgentSituationalKnowledgeCount> entries = new ArrayList<>();

  public static final String JSON_PROPERTY_ORG_ID = "org_id";
  private Long orgId;

  public SecurityAgentSituationalKnowledgeCountsAttributes() {}

  @JsonCreator
  public SecurityAgentSituationalKnowledgeCountsAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_ENTRIES)
          List<SecurityAgentSituationalKnowledgeCount> entries,
      @JsonProperty(required = true, value = JSON_PROPERTY_ORG_ID) Long orgId) {
    this.entries = entries;
    for (SecurityAgentSituationalKnowledgeCount item : entries) {
      this.unparsed |= item.unparsed;
    }
    this.orgId = orgId;
  }

  public SecurityAgentSituationalKnowledgeCountsAttributes entries(
      List<SecurityAgentSituationalKnowledgeCount> entries) {
    this.entries = entries;
    for (SecurityAgentSituationalKnowledgeCount item : entries) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public SecurityAgentSituationalKnowledgeCountsAttributes addEntriesItem(
      SecurityAgentSituationalKnowledgeCount entriesItem) {
    this.entries.add(entriesItem);
    this.unparsed |= entriesItem.unparsed;
    return this;
  }

  /**
   * One count per group, largest first.
   *
   * @return entries
   */
  @JsonProperty(JSON_PROPERTY_ENTRIES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SecurityAgentSituationalKnowledgeCount> getEntries() {
    return entries;
  }

  public void setEntries(List<SecurityAgentSituationalKnowledgeCount> entries) {
    this.entries = entries;
    if (entries != null) {
      for (SecurityAgentSituationalKnowledgeCount item : entries) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public SecurityAgentSituationalKnowledgeCountsAttributes orgId(Long orgId) {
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
   * @return SecurityAgentSituationalKnowledgeCountsAttributes
   */
  @JsonAnySetter
  public SecurityAgentSituationalKnowledgeCountsAttributes putAdditionalProperty(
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

  /** Return true if this SecurityAgentSituationalKnowledgeCountsAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentSituationalKnowledgeCountsAttributes
        securityAgentSituationalKnowledgeCountsAttributes =
            (SecurityAgentSituationalKnowledgeCountsAttributes) o;
    return Objects.equals(this.entries, securityAgentSituationalKnowledgeCountsAttributes.entries)
        && Objects.equals(this.orgId, securityAgentSituationalKnowledgeCountsAttributes.orgId)
        && Objects.equals(
            this.additionalProperties,
            securityAgentSituationalKnowledgeCountsAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(entries, orgId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentSituationalKnowledgeCountsAttributes {\n");
    sb.append("    entries: ").append(toIndentedString(entries)).append("\n");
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

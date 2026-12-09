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

/** Response metadata for listing situational knowledge entries. */
@JsonPropertyOrder({
  SecurityAgentSituationalKnowledgeListMeta.JSON_PROPERTY_COUNTS_BY_STATUS,
  SecurityAgentSituationalKnowledgeListMeta.JSON_PROPERTY_PAGE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentSituationalKnowledgeListMeta {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COUNTS_BY_STATUS = "counts_by_status";
  private SecurityAgentSituationalKnowledgeCountsByStatus countsByStatus;

  public static final String JSON_PROPERTY_PAGE = "page";
  private SecurityAgentSituationalKnowledgeListMetaPage page;

  public SecurityAgentSituationalKnowledgeListMeta() {}

  @JsonCreator
  public SecurityAgentSituationalKnowledgeListMeta(
      @JsonProperty(required = true, value = JSON_PROPERTY_COUNTS_BY_STATUS)
          SecurityAgentSituationalKnowledgeCountsByStatus countsByStatus,
      @JsonProperty(required = true, value = JSON_PROPERTY_PAGE)
          SecurityAgentSituationalKnowledgeListMetaPage page) {
    this.countsByStatus = countsByStatus;
    this.unparsed |= countsByStatus.unparsed;
    this.page = page;
    this.unparsed |= page.unparsed;
  }

  public SecurityAgentSituationalKnowledgeListMeta countsByStatus(
      SecurityAgentSituationalKnowledgeCountsByStatus countsByStatus) {
    this.countsByStatus = countsByStatus;
    this.unparsed |= countsByStatus.unparsed;
    return this;
  }

  /**
   * Counts of non-deleted situational knowledge entries grouped by status.
   *
   * @return countsByStatus
   */
  @JsonProperty(JSON_PROPERTY_COUNTS_BY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityAgentSituationalKnowledgeCountsByStatus getCountsByStatus() {
    return countsByStatus;
  }

  public void setCountsByStatus(SecurityAgentSituationalKnowledgeCountsByStatus countsByStatus) {
    this.countsByStatus = countsByStatus;
    if (countsByStatus != null) {
      this.unparsed |= countsByStatus.unparsed;
    }
  }

  public SecurityAgentSituationalKnowledgeListMeta page(
      SecurityAgentSituationalKnowledgeListMetaPage page) {
    this.page = page;
    this.unparsed |= page.unparsed;
    return this;
  }

  /**
   * Pagination metadata for situational knowledge listing.
   *
   * @return page
   */
  @JsonProperty(JSON_PROPERTY_PAGE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityAgentSituationalKnowledgeListMetaPage getPage() {
    return page;
  }

  public void setPage(SecurityAgentSituationalKnowledgeListMetaPage page) {
    this.page = page;
    if (page != null) {
      this.unparsed |= page.unparsed;
    }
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
   * @return SecurityAgentSituationalKnowledgeListMeta
   */
  @JsonAnySetter
  public SecurityAgentSituationalKnowledgeListMeta putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityAgentSituationalKnowledgeListMeta object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentSituationalKnowledgeListMeta securityAgentSituationalKnowledgeListMeta =
        (SecurityAgentSituationalKnowledgeListMeta) o;
    return Objects.equals(
            this.countsByStatus, securityAgentSituationalKnowledgeListMeta.countsByStatus)
        && Objects.equals(this.page, securityAgentSituationalKnowledgeListMeta.page)
        && Objects.equals(
            this.additionalProperties,
            securityAgentSituationalKnowledgeListMeta.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(countsByStatus, page, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentSituationalKnowledgeListMeta {\n");
    sb.append("    countsByStatus: ").append(toIndentedString(countsByStatus)).append("\n");
    sb.append("    page: ").append(toIndentedString(page)).append("\n");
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

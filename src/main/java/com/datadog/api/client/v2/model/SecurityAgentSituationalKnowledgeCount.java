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

/** The number of entries in one group. Only the grouped-by fields are set. */
@JsonPropertyOrder({
  SecurityAgentSituationalKnowledgeCount.JSON_PROPERTY_AUTHOR_UUID,
  SecurityAgentSituationalKnowledgeCount.JSON_PROPERTY_COUNT,
  SecurityAgentSituationalKnowledgeCount.JSON_PROPERTY_EXPIRED,
  SecurityAgentSituationalKnowledgeCount.JSON_PROPERTY_STATUS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentSituationalKnowledgeCount {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AUTHOR_UUID = "author_uuid";
  private String authorUuid;

  public static final String JSON_PROPERTY_COUNT = "count";
  private Long count;

  public static final String JSON_PROPERTY_EXPIRED = "expired";
  private Boolean expired;

  public static final String JSON_PROPERTY_STATUS = "status";
  private SecurityAgentSituationalKnowledgeStatus status;

  public SecurityAgentSituationalKnowledgeCount() {}

  @JsonCreator
  public SecurityAgentSituationalKnowledgeCount(
      @JsonProperty(required = true, value = JSON_PROPERTY_COUNT) Long count) {
    this.count = count;
  }

  public SecurityAgentSituationalKnowledgeCount authorUuid(String authorUuid) {
    this.authorUuid = authorUuid;
    return this;
  }

  /**
   * The UUID of the user who saved the entries, when grouping by <code>author_uuid</code>.
   *
   * @return authorUuid
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_AUTHOR_UUID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAuthorUuid() {
    return authorUuid;
  }

  public void setAuthorUuid(String authorUuid) {
    this.authorUuid = authorUuid;
  }

  public SecurityAgentSituationalKnowledgeCount count(Long count) {
    this.count = count;
    return this;
  }

  /**
   * The number of entries in the group.
   *
   * @return count
   */
  @JsonProperty(JSON_PROPERTY_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getCount() {
    return count;
  }

  public void setCount(Long count) {
    this.count = count;
  }

  public SecurityAgentSituationalKnowledgeCount expired(Boolean expired) {
    this.expired = expired;
    return this;
  }

  /**
   * Whether the entries are expired, when grouping by <code>expired</code>.
   *
   * @return expired
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXPIRED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getExpired() {
    return expired;
  }

  public void setExpired(Boolean expired) {
    this.expired = expired;
  }

  public SecurityAgentSituationalKnowledgeCount status(
      SecurityAgentSituationalKnowledgeStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * The status of an entry. Bits Security Analyst reads <code>enabled</code> entries only. <code>
   * pending_approval</code> marks an entry Bits Security Analyst suggested, which waits for review.
   * <code>deleted</code> is only returned by the delete endpoint.
   *
   * @return status
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SecurityAgentSituationalKnowledgeStatus getStatus() {
    return status;
  }

  public void setStatus(SecurityAgentSituationalKnowledgeStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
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
   * @return SecurityAgentSituationalKnowledgeCount
   */
  @JsonAnySetter
  public SecurityAgentSituationalKnowledgeCount putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityAgentSituationalKnowledgeCount object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentSituationalKnowledgeCount securityAgentSituationalKnowledgeCount =
        (SecurityAgentSituationalKnowledgeCount) o;
    return Objects.equals(this.authorUuid, securityAgentSituationalKnowledgeCount.authorUuid)
        && Objects.equals(this.count, securityAgentSituationalKnowledgeCount.count)
        && Objects.equals(this.expired, securityAgentSituationalKnowledgeCount.expired)
        && Objects.equals(this.status, securityAgentSituationalKnowledgeCount.status)
        && Objects.equals(
            this.additionalProperties, securityAgentSituationalKnowledgeCount.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(authorUuid, count, expired, status, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentSituationalKnowledgeCount {\n");
    sb.append("    authorUuid: ").append(toIndentedString(authorUuid)).append("\n");
    sb.append("    count: ").append(toIndentedString(count)).append("\n");
    sb.append("    expired: ").append(toIndentedString(expired)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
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

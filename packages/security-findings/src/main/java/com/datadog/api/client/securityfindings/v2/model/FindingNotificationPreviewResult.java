/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securityfindings.v2.model;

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

/** The preview result for a single finding type. */
@JsonPropertyOrder({
  FindingNotificationPreviewResult.JSON_PROPERTY_FINDING_TYPE,
  FindingNotificationPreviewResult.JSON_PROPERTY_NOTIFICATION_STATUS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FindingNotificationPreviewResult {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FINDING_TYPE = "finding_type";
  private FindingNotificationRuleFindingType findingType;

  public static final String JSON_PROPERTY_NOTIFICATION_STATUS = "notification_status";
  private FindingNotificationPreviewStatus notificationStatus;

  public FindingNotificationPreviewResult() {}

  @JsonCreator
  public FindingNotificationPreviewResult(
      @JsonProperty(required = true, value = JSON_PROPERTY_FINDING_TYPE)
          FindingNotificationRuleFindingType findingType,
      @JsonProperty(required = true, value = JSON_PROPERTY_NOTIFICATION_STATUS)
          FindingNotificationPreviewStatus notificationStatus) {
    this.findingType = findingType;
    this.unparsed |= !findingType.isValid();
    this.notificationStatus = notificationStatus;
    this.unparsed |= !notificationStatus.isValid();
  }

  public FindingNotificationPreviewResult findingType(
      FindingNotificationRuleFindingType findingType) {
    this.findingType = findingType;
    this.unparsed |= !findingType.isValid();
    return this;
  }

  /**
   * The type of security finding that the notification rule applies to.
   *
   * @return findingType
   */
  @JsonProperty(JSON_PROPERTY_FINDING_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public FindingNotificationRuleFindingType getFindingType() {
    return findingType;
  }

  public void setFindingType(FindingNotificationRuleFindingType findingType) {
    if (!findingType.isValid()) {
      this.unparsed = true;
    }
    this.findingType = findingType;
  }

  public FindingNotificationPreviewResult notificationStatus(
      FindingNotificationPreviewStatus notificationStatus) {
    this.notificationStatus = notificationStatus;
    this.unparsed |= !notificationStatus.isValid();
    return this;
  }

  /**
   * The notification status for the given finding type. <code>success</code> means a matching
   * finding was found and the test notification was queued. <code>default</code> means no matching
   * finding was found and a placeholder test notification was queued instead. <code>error</code>
   * means the test notification couldn't be built or queued. A queued notification can still fail
   * to reach its target later; the response doesn't report it.
   *
   * @return notificationStatus
   */
  @JsonProperty(JSON_PROPERTY_NOTIFICATION_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public FindingNotificationPreviewStatus getNotificationStatus() {
    return notificationStatus;
  }

  public void setNotificationStatus(FindingNotificationPreviewStatus notificationStatus) {
    if (!notificationStatus.isValid()) {
      this.unparsed = true;
    }
    this.notificationStatus = notificationStatus;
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
   * @return FindingNotificationPreviewResult
   */
  @JsonAnySetter
  public FindingNotificationPreviewResult putAdditionalProperty(String key, Object value) {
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

  /** Return true if this FindingNotificationPreviewResult object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FindingNotificationPreviewResult findingNotificationPreviewResult =
        (FindingNotificationPreviewResult) o;
    return Objects.equals(this.findingType, findingNotificationPreviewResult.findingType)
        && Objects.equals(
            this.notificationStatus, findingNotificationPreviewResult.notificationStatus)
        && Objects.equals(
            this.additionalProperties, findingNotificationPreviewResult.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(findingType, notificationStatus, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FindingNotificationPreviewResult {\n");
    sb.append("    findingType: ").append(toIndentedString(findingType)).append("\n");
    sb.append("    notificationStatus: ").append(toIndentedString(notificationStatus)).append("\n");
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

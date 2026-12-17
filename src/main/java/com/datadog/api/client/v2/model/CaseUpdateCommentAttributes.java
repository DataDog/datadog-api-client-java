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

/** Attributes for updating a comment. */
@JsonPropertyOrder({
  CaseUpdateCommentAttributes.JSON_PROPERTY_ATTACHMENT_IDS,
  CaseUpdateCommentAttributes.JSON_PROPERTY_COMMENT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CaseUpdateCommentAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ATTACHMENT_IDS = "attachment_ids";
  private List<String> attachmentIds = null;

  public static final String JSON_PROPERTY_COMMENT = "comment";
  private String comment;

  public CaseUpdateCommentAttributes() {}

  @JsonCreator
  public CaseUpdateCommentAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_COMMENT) String comment) {
    this.comment = comment;
  }

  public CaseUpdateCommentAttributes attachmentIds(List<String> attachmentIds) {
    this.attachmentIds = attachmentIds;
    return this;
  }

  public CaseUpdateCommentAttributes addAttachmentIdsItem(String attachmentIdsItem) {
    if (this.attachmentIds == null) {
      this.attachmentIds = new ArrayList<>();
    }
    this.attachmentIds.add(attachmentIdsItem);
    return this;
  }

  /**
   * UUIDs of attachments to link to the comment. The attachments must already be uploaded to the
   * work item. Attachments already linked to the comment are preserved.
   *
   * @return attachmentIds
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ATTACHMENT_IDS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getAttachmentIds() {
    return attachmentIds;
  }

  public void setAttachmentIds(List<String> attachmentIds) {
    this.attachmentIds = attachmentIds;
  }

  public CaseUpdateCommentAttributes comment(String comment) {
    this.comment = comment;
    return this;
  }

  /**
   * The updated comment message. Supports Markdown formatting. The maximum length is 20,000
   * characters.
   *
   * @return comment
   */
  @JsonProperty(JSON_PROPERTY_COMMENT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getComment() {
    return comment;
  }

  public void setComment(String comment) {
    this.comment = comment;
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
   * @return CaseUpdateCommentAttributes
   */
  @JsonAnySetter
  public CaseUpdateCommentAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CaseUpdateCommentAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CaseUpdateCommentAttributes caseUpdateCommentAttributes = (CaseUpdateCommentAttributes) o;
    return Objects.equals(this.attachmentIds, caseUpdateCommentAttributes.attachmentIds)
        && Objects.equals(this.comment, caseUpdateCommentAttributes.comment)
        && Objects.equals(
            this.additionalProperties, caseUpdateCommentAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(attachmentIds, comment, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CaseUpdateCommentAttributes {\n");
    sb.append("    attachmentIds: ").append(toIndentedString(attachmentIds)).append("\n");
    sb.append("    comment: ").append(toIndentedString(comment)).append("\n");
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

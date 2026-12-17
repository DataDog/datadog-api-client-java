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

/** Work item comment attributes */
@JsonPropertyOrder({
  CaseCommentAttributes.JSON_PROPERTY_ACTION_METADATA,
  CaseCommentAttributes.JSON_PROPERTY_ATTACHMENT_IDS,
  CaseCommentAttributes.JSON_PROPERTY_COMMENT,
  CaseCommentAttributes.JSON_PROPERTY_MENTIONED_USERS_UUIDS,
  CaseCommentAttributes.JSON_PROPERTY_PARENT_CELL_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CaseCommentAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACTION_METADATA = "action_metadata";
  private Map<String, Object> actionMetadata = null;

  public static final String JSON_PROPERTY_ATTACHMENT_IDS = "attachment_ids";
  private List<String> attachmentIds = null;

  public static final String JSON_PROPERTY_COMMENT = "comment";
  private String comment;

  public static final String JSON_PROPERTY_MENTIONED_USERS_UUIDS = "mentioned_users_uuids";
  private List<String> mentionedUsersUuids = null;

  public static final String JSON_PROPERTY_PARENT_CELL_ID = "parent_cell_id";
  private String parentCellId;

  public CaseCommentAttributes() {}

  @JsonCreator
  public CaseCommentAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_COMMENT) String comment) {
    this.comment = comment;
  }

  public CaseCommentAttributes actionMetadata(Map<String, Object> actionMetadata) {
    this.actionMetadata = actionMetadata;
    return this;
  }

  public CaseCommentAttributes putActionMetadataItem(String key, Object actionMetadataItem) {
    if (this.actionMetadata == null) {
      this.actionMetadata = new HashMap<>();
    }
    this.actionMetadata.put(key, actionMetadataItem);
    return this;
  }

  /**
   * Client-specific key-value metadata to store on the created timeline cell.
   *
   * @return actionMetadata
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ACTION_METADATA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, Object> getActionMetadata() {
    return actionMetadata;
  }

  public void setActionMetadata(Map<String, Object> actionMetadata) {
    this.actionMetadata = actionMetadata;
  }

  public CaseCommentAttributes attachmentIds(List<String> attachmentIds) {
    this.attachmentIds = attachmentIds;
    return this;
  }

  public CaseCommentAttributes addAttachmentIdsItem(String attachmentIdsItem) {
    if (this.attachmentIds == null) {
      this.attachmentIds = new ArrayList<>();
    }
    this.attachmentIds.add(attachmentIdsItem);
    return this;
  }

  /**
   * UUIDs of attachments to link to the comment. The attachments must already be uploaded to the
   * work item.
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

  public CaseCommentAttributes comment(String comment) {
    this.comment = comment;
    return this;
  }

  /**
   * The comment message. Supports Markdown formatting. The maximum length is 20,000 characters.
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

  public CaseCommentAttributes mentionedUsersUuids(List<String> mentionedUsersUuids) {
    this.mentionedUsersUuids = mentionedUsersUuids;
    return this;
  }

  public CaseCommentAttributes addMentionedUsersUuidsItem(String mentionedUsersUuidsItem) {
    if (this.mentionedUsersUuids == null) {
      this.mentionedUsersUuids = new ArrayList<>();
    }
    this.mentionedUsersUuids.add(mentionedUsersUuidsItem);
    return this;
  }

  /**
   * UUIDs of users mentioned in the comment.
   *
   * @return mentionedUsersUuids
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MENTIONED_USERS_UUIDS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getMentionedUsersUuids() {
    return mentionedUsersUuids;
  }

  public void setMentionedUsersUuids(List<String> mentionedUsersUuids) {
    this.mentionedUsersUuids = mentionedUsersUuids;
  }

  public CaseCommentAttributes parentCellId(String parentCellId) {
    this.parentCellId = parentCellId;
    return this;
  }

  /**
   * The UUID of the root timeline cell to reply to. Omit to post a top-level comment. If the target
   * cell's <code>can_reply</code> value is <code>false</code>, the request returns a <code>400
   * </code> error.
   *
   * @return parentCellId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PARENT_CELL_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getParentCellId() {
    return parentCellId;
  }

  public void setParentCellId(String parentCellId) {
    this.parentCellId = parentCellId;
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
   * @return CaseCommentAttributes
   */
  @JsonAnySetter
  public CaseCommentAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CaseCommentAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CaseCommentAttributes caseCommentAttributes = (CaseCommentAttributes) o;
    return Objects.equals(this.actionMetadata, caseCommentAttributes.actionMetadata)
        && Objects.equals(this.attachmentIds, caseCommentAttributes.attachmentIds)
        && Objects.equals(this.comment, caseCommentAttributes.comment)
        && Objects.equals(this.mentionedUsersUuids, caseCommentAttributes.mentionedUsersUuids)
        && Objects.equals(this.parentCellId, caseCommentAttributes.parentCellId)
        && Objects.equals(this.additionalProperties, caseCommentAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        actionMetadata,
        attachmentIds,
        comment,
        mentionedUsersUuids,
        parentCellId,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CaseCommentAttributes {\n");
    sb.append("    actionMetadata: ").append(toIndentedString(actionMetadata)).append("\n");
    sb.append("    attachmentIds: ").append(toIndentedString(attachmentIds)).append("\n");
    sb.append("    comment: ").append(toIndentedString(comment)).append("\n");
    sb.append("    mentionedUsersUuids: ")
        .append(toIndentedString(mentionedUsersUuids))
        .append("\n");
    sb.append("    parentCellId: ").append(toIndentedString(parentCellId)).append("\n");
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

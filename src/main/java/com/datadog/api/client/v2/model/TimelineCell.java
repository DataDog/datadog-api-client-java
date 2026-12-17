/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Attributes of a timeline cell, representing a single event in a work item's chronological
 * activity log (for example, a comment, status change, or assignment update).
 */
@JsonPropertyOrder({
  TimelineCell.JSON_PROPERTY_ACTION_METADATA,
  TimelineCell.JSON_PROPERTY_AUTHOR,
  TimelineCell.JSON_PROPERTY_CAN_REPLY,
  TimelineCell.JSON_PROPERTY_CELL_CONTENT,
  TimelineCell.JSON_PROPERTY_CREATED_AT,
  TimelineCell.JSON_PROPERTY_DELETED_AT,
  TimelineCell.JSON_PROPERTY_DELETED_BY,
  TimelineCell.JSON_PROPERTY_MODIFIED_AT,
  TimelineCell.JSON_PROPERTY_PARENT_CELL_ID,
  TimelineCell.JSON_PROPERTY_REPLY_COUNT,
  TimelineCell.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class TimelineCell {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACTION_METADATA = "action_metadata";
  private Map<String, Object> actionMetadata = null;

  public static final String JSON_PROPERTY_AUTHOR = "author";
  private TimelineCellAuthor author;

  public static final String JSON_PROPERTY_CAN_REPLY = "can_reply";
  private Boolean canReply;

  public static final String JSON_PROPERTY_CELL_CONTENT = "cell_content";
  private TimelineCellContent cellContent;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_DELETED_AT = "deleted_at";
  private OffsetDateTime deletedAt;

  public static final String JSON_PROPERTY_DELETED_BY = "deleted_by";
  private String deletedBy;

  public static final String JSON_PROPERTY_MODIFIED_AT = "modified_at";
  private OffsetDateTime modifiedAt;

  public static final String JSON_PROPERTY_PARENT_CELL_ID = "parent_cell_id";
  private String parentCellId;

  public static final String JSON_PROPERTY_REPLY_COUNT = "reply_count";
  private Long replyCount;

  public static final String JSON_PROPERTY_TYPE = "type";
  private TimelineCellType type;

  /**
   * Optional client-specific metadata attached when the timeline cell was created.
   *
   * @return actionMetadata
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ACTION_METADATA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, Object> getActionMetadata() {
    return actionMetadata;
  }

  public TimelineCell author(TimelineCellAuthor author) {
    this.author = author;
    this.unparsed |= author.unparsed;
    return this;
  }

  /**
   * The author of the timeline cell. Currently only user authors are supported.
   *
   * @return author
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_AUTHOR)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public TimelineCellAuthor getAuthor() {
    return author;
  }

  public void setAuthor(TimelineCellAuthor author) {
    this.author = author;
    if (author != null) {
      this.unparsed |= author.unparsed;
    }
  }

  /**
   * Whether replies can be posted to this timeline cell using <code>parent_cell_id</code>.
   *
   * @return canReply
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CAN_REPLY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getCanReply() {
    return canReply;
  }

  public TimelineCell cellContent(TimelineCellContent cellContent) {
    this.cellContent = cellContent;
    this.unparsed |= cellContent.unparsed;
    return this;
  }

  /**
   * The content payload of a timeline cell, varying by cell type. Cell types without a typed
   * payload do not match any of these schemas, so strictly typed clients receive their <code>
   * cell_content</code> unparsed.
   *
   * @return cellContent
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CELL_CONTENT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public TimelineCellContent getCellContent() {
    return cellContent;
  }

  public void setCellContent(TimelineCellContent cellContent) {
    this.cellContent = cellContent;
    if (cellContent != null) {
      this.unparsed |= cellContent.unparsed;
    }
  }

  /**
   * Timestamp of when the cell was created
   *
   * @return createdAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  /**
   * Timestamp of when the cell was deleted
   *
   * @return deletedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DELETED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getDeletedAt() {
    return deletedAt;
  }

  /**
   * The UUID of the user who deleted the cell.
   *
   * @return deletedBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DELETED_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDeletedBy() {
    return deletedBy;
  }

  /**
   * Timestamp of when the cell was last modified
   *
   * @return modifiedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MODIFIED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getModifiedAt() {
    return modifiedAt;
  }

  /**
   * The UUID of the root timeline cell this cell replies to. Omitted for root cells.
   *
   * @return parentCellId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PARENT_CELL_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getParentCellId() {
    return parentCellId;
  }

  /**
   * The number of active direct replies to this root timeline cell. Always 0 for reply cells.
   * minimum: 0
   *
   * @return replyCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REPLY_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getReplyCount() {
    return replyCount;
  }

  public TimelineCell type(TimelineCellType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The type of the timeline event. <code>COMMENT</code> cells carry a comment message, <code>
   * CASE_CREATED</code> the work item's initial fields, <code>CASE_LIFECYCLE</code> a status
   * change, <code>ATTRIBUTE_UPDATE</code> and <code>CUSTOM_ATTRIBUTE_UPDATED</code> a field change.
   * The other types have no typed content, so strictly typed clients receive their <code>
   * cell_content</code> unparsed.
   *
   * @return type
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public TimelineCellType getType() {
    return type;
  }

  public void setType(TimelineCellType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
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
   * @return TimelineCell
   */
  @JsonAnySetter
  public TimelineCell putAdditionalProperty(String key, Object value) {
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

  /** Return true if this TimelineCell object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TimelineCell timelineCell = (TimelineCell) o;
    return Objects.equals(this.actionMetadata, timelineCell.actionMetadata)
        && Objects.equals(this.author, timelineCell.author)
        && Objects.equals(this.canReply, timelineCell.canReply)
        && Objects.equals(this.cellContent, timelineCell.cellContent)
        && Objects.equals(this.createdAt, timelineCell.createdAt)
        && Objects.equals(this.deletedAt, timelineCell.deletedAt)
        && Objects.equals(this.deletedBy, timelineCell.deletedBy)
        && Objects.equals(this.modifiedAt, timelineCell.modifiedAt)
        && Objects.equals(this.parentCellId, timelineCell.parentCellId)
        && Objects.equals(this.replyCount, timelineCell.replyCount)
        && Objects.equals(this.type, timelineCell.type)
        && Objects.equals(this.additionalProperties, timelineCell.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        actionMetadata,
        author,
        canReply,
        cellContent,
        createdAt,
        deletedAt,
        deletedBy,
        modifiedAt,
        parentCellId,
        replyCount,
        type,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TimelineCell {\n");
    sb.append("    actionMetadata: ").append(toIndentedString(actionMetadata)).append("\n");
    sb.append("    author: ").append(toIndentedString(author)).append("\n");
    sb.append("    canReply: ").append(toIndentedString(canReply)).append("\n");
    sb.append("    cellContent: ").append(toIndentedString(cellContent)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    deletedAt: ").append(toIndentedString(deletedAt)).append("\n");
    sb.append("    deletedBy: ").append(toIndentedString(deletedBy)).append("\n");
    sb.append("    modifiedAt: ").append(toIndentedString(modifiedAt)).append("\n");
    sb.append("    parentCellId: ").append(toIndentedString(parentCellId)).append("\n");
    sb.append("    replyCount: ").append(toIndentedString(replyCount)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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

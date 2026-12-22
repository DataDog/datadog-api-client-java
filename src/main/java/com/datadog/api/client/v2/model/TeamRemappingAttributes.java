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
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** Attributes of a team handle remapping. */
@JsonPropertyOrder({
  TeamRemappingAttributes.JSON_PROPERTY_ACTIVATED_AT,
  TeamRemappingAttributes.JSON_PROPERTY_CREATED_AT,
  TeamRemappingAttributes.JSON_PROPERTY_CREATED_BY_ID,
  TeamRemappingAttributes.JSON_PROPERTY_CREATED_VIA,
  TeamRemappingAttributes.JSON_PROPERTY_DEST_HANDLE_AT_CREATION,
  TeamRemappingAttributes.JSON_PROPERTY_DEST_TEAM_HANDLE,
  TeamRemappingAttributes.JSON_PROPERTY_DEST_TEAM_ID,
  TeamRemappingAttributes.JSON_PROPERTY_ENDED_AT,
  TeamRemappingAttributes.JSON_PROPERTY_ENDED_BY_ID,
  TeamRemappingAttributes.JSON_PROPERTY_ENDED_VIA,
  TeamRemappingAttributes.JSON_PROPERTY_EXPIRES_AT,
  TeamRemappingAttributes.JSON_PROPERTY_SOURCE_TEAM_HANDLE,
  TeamRemappingAttributes.JSON_PROPERTY_SOURCE_TEAM_ID,
  TeamRemappingAttributes.JSON_PROPERTY_STATUS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class TeamRemappingAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACTIVATED_AT = "activated_at";
  private OffsetDateTime activatedAt;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_CREATED_BY_ID = "created_by_id";
  private UUID createdById;

  public static final String JSON_PROPERTY_CREATED_VIA = "created_via";
  private String createdVia;

  public static final String JSON_PROPERTY_DEST_HANDLE_AT_CREATION = "dest_handle_at_creation";
  private String destHandleAtCreation;

  public static final String JSON_PROPERTY_DEST_TEAM_HANDLE = "dest_team_handle";
  private String destTeamHandle;

  public static final String JSON_PROPERTY_DEST_TEAM_ID = "dest_team_id";
  private UUID destTeamId;

  public static final String JSON_PROPERTY_ENDED_AT = "ended_at";
  private OffsetDateTime endedAt;

  public static final String JSON_PROPERTY_ENDED_BY_ID = "ended_by_id";
  private UUID endedById;

  public static final String JSON_PROPERTY_ENDED_VIA = "ended_via";
  private String endedVia;

  public static final String JSON_PROPERTY_EXPIRES_AT = "expires_at";
  private OffsetDateTime expiresAt;

  public static final String JSON_PROPERTY_SOURCE_TEAM_HANDLE = "source_team_handle";
  private String sourceTeamHandle;

  public static final String JSON_PROPERTY_SOURCE_TEAM_ID = "source_team_id";
  private UUID sourceTeamId;

  public static final String JSON_PROPERTY_STATUS = "status";
  private TeamRemappingStatus status;

  public TeamRemappingAttributes() {}

  @JsonCreator
  public TeamRemappingAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_VIA) String createdVia,
      @JsonProperty(required = true, value = JSON_PROPERTY_DEST_HANDLE_AT_CREATION)
          String destHandleAtCreation,
      @JsonProperty(required = true, value = JSON_PROPERTY_DEST_TEAM_HANDLE) String destTeamHandle,
      @JsonProperty(required = true, value = JSON_PROPERTY_DEST_TEAM_ID) UUID destTeamId,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE_TEAM_HANDLE)
          String sourceTeamHandle,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS) TeamRemappingStatus status) {
    this.createdAt = createdAt;
    this.createdVia = createdVia;
    this.destHandleAtCreation = destHandleAtCreation;
    this.destTeamHandle = destTeamHandle;
    this.destTeamId = destTeamId;
    this.sourceTeamHandle = sourceTeamHandle;
    this.status = status;
    this.unparsed |= !status.isValid();
  }

  public TeamRemappingAttributes activatedAt(OffsetDateTime activatedAt) {
    this.activatedAt = activatedAt;
    return this;
  }

  /**
   * Timestamp when the remapping became active. Omitted when unset.
   *
   * @return activatedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ACTIVATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getActivatedAt() {
    return activatedAt;
  }

  public void setActivatedAt(OffsetDateTime activatedAt) {
    this.activatedAt = activatedAt;
  }

  public TeamRemappingAttributes createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Timestamp when the remapping was created.
   *
   * @return createdAt
   */
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public TeamRemappingAttributes createdById(UUID createdById) {
    this.createdById = createdById;
    return this;
  }

  /**
   * UUID of the user who created the remapping, if applicable. Omitted when unset.
   *
   * @return createdById
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_BY_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getCreatedById() {
    return createdById;
  }

  public void setCreatedById(UUID createdById) {
    this.createdById = createdById;
  }

  public TeamRemappingAttributes createdVia(String createdVia) {
    this.createdVia = createdVia;
    return this;
  }

  /**
   * Mechanism that created the remapping. Known values include <code>handle_change</code> (created
   * automatically when a team handle changed) and <code>api</code> (created via API). New values
   * may be added in the future; clients must accept unknown <code>created_via</code> values.
   *
   * @return createdVia
   */
  @JsonProperty(JSON_PROPERTY_CREATED_VIA)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCreatedVia() {
    return createdVia;
  }

  public void setCreatedVia(String createdVia) {
    this.createdVia = createdVia;
  }

  public TeamRemappingAttributes destHandleAtCreation(String destHandleAtCreation) {
    this.destHandleAtCreation = destHandleAtCreation;
    return this;
  }

  /**
   * Handle of the destination team at the time the remapping was created.
   *
   * @return destHandleAtCreation
   */
  @JsonProperty(JSON_PROPERTY_DEST_HANDLE_AT_CREATION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDestHandleAtCreation() {
    return destHandleAtCreation;
  }

  public void setDestHandleAtCreation(String destHandleAtCreation) {
    this.destHandleAtCreation = destHandleAtCreation;
  }

  public TeamRemappingAttributes destTeamHandle(String destTeamHandle) {
    this.destTeamHandle = destTeamHandle;
    return this;
  }

  /**
   * Current handle of the destination team.
   *
   * @return destTeamHandle
   */
  @JsonProperty(JSON_PROPERTY_DEST_TEAM_HANDLE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDestTeamHandle() {
    return destTeamHandle;
  }

  public void setDestTeamHandle(String destTeamHandle) {
    this.destTeamHandle = destTeamHandle;
  }

  public TeamRemappingAttributes destTeamId(UUID destTeamId) {
    this.destTeamId = destTeamId;
    return this;
  }

  /**
   * UUID of the destination team that receives traffic for the source handle.
   *
   * @return destTeamId
   */
  @JsonProperty(JSON_PROPERTY_DEST_TEAM_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getDestTeamId() {
    return destTeamId;
  }

  public void setDestTeamId(UUID destTeamId) {
    this.destTeamId = destTeamId;
  }

  public TeamRemappingAttributes endedAt(OffsetDateTime endedAt) {
    this.endedAt = endedAt;
    return this;
  }

  /**
   * Timestamp when the remapping ended. Omitted for active remappings or when unset.
   *
   * @return endedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENDED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getEndedAt() {
    return endedAt;
  }

  public void setEndedAt(OffsetDateTime endedAt) {
    this.endedAt = endedAt;
  }

  public TeamRemappingAttributes endedById(UUID endedById) {
    this.endedById = endedById;
    return this;
  }

  /**
   * UUID of the user who ended the remapping, if applicable. Omitted when unset.
   *
   * @return endedById
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENDED_BY_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getEndedById() {
    return endedById;
  }

  public void setEndedById(UUID endedById) {
    this.endedById = endedById;
  }

  public TeamRemappingAttributes endedVia(String endedVia) {
    this.endedVia = endedVia;
    return this;
  }

  /**
   * Reason the remapping ended. Omitted while the remapping is active. Known values include <code>
   * expired</code> (ended automatically when <code>expires_at</code> was reached), <code>reverted
   * </code> (the destination team changed its handle back to <code>source_team_handle</code>),
   * <code>dest_deleted</code> (the destination team was deleted), and <code>manual</code> (ended
   * early via the end endpoint). New values may be added in the future; clients must accept unknown
   * <code>ended_via</code> values.
   *
   * @return endedVia
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENDED_VIA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEndedVia() {
    return endedVia;
  }

  public void setEndedVia(String endedVia) {
    this.endedVia = endedVia;
  }

  public TeamRemappingAttributes expiresAt(OffsetDateTime expiresAt) {
    this.expiresAt = expiresAt;
    return this;
  }

  /**
   * Timestamp when the remapping is scheduled to expire automatically. Omitted when unset.
   *
   * @return expiresAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXPIRES_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getExpiresAt() {
    return expiresAt;
  }

  public void setExpiresAt(OffsetDateTime expiresAt) {
    this.expiresAt = expiresAt;
  }

  public TeamRemappingAttributes sourceTeamHandle(String sourceTeamHandle) {
    this.sourceTeamHandle = sourceTeamHandle;
    return this;
  }

  /**
   * Historical team handle being remapped to the destination team.
   *
   * @return sourceTeamHandle
   */
  @JsonProperty(JSON_PROPERTY_SOURCE_TEAM_HANDLE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getSourceTeamHandle() {
    return sourceTeamHandle;
  }

  public void setSourceTeamHandle(String sourceTeamHandle) {
    this.sourceTeamHandle = sourceTeamHandle;
  }

  public TeamRemappingAttributes sourceTeamId(UUID sourceTeamId) {
    this.sourceTeamId = sourceTeamId;
    return this;
  }

  /**
   * UUID of the source team, if applicable. Omitted when unset.
   *
   * @return sourceTeamId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SOURCE_TEAM_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getSourceTeamId() {
    return sourceTeamId;
  }

  public void setSourceTeamId(UUID sourceTeamId) {
    this.sourceTeamId = sourceTeamId;
  }

  public TeamRemappingAttributes status(TeamRemappingStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * Current lifecycle status of a team remapping. Internal pending remappings are never exposed.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TeamRemappingStatus getStatus() {
    return status;
  }

  public void setStatus(TeamRemappingStatus status) {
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
   * @return TeamRemappingAttributes
   */
  @JsonAnySetter
  public TeamRemappingAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this TeamRemappingAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TeamRemappingAttributes teamRemappingAttributes = (TeamRemappingAttributes) o;
    return Objects.equals(this.activatedAt, teamRemappingAttributes.activatedAt)
        && Objects.equals(this.createdAt, teamRemappingAttributes.createdAt)
        && Objects.equals(this.createdById, teamRemappingAttributes.createdById)
        && Objects.equals(this.createdVia, teamRemappingAttributes.createdVia)
        && Objects.equals(this.destHandleAtCreation, teamRemappingAttributes.destHandleAtCreation)
        && Objects.equals(this.destTeamHandle, teamRemappingAttributes.destTeamHandle)
        && Objects.equals(this.destTeamId, teamRemappingAttributes.destTeamId)
        && Objects.equals(this.endedAt, teamRemappingAttributes.endedAt)
        && Objects.equals(this.endedById, teamRemappingAttributes.endedById)
        && Objects.equals(this.endedVia, teamRemappingAttributes.endedVia)
        && Objects.equals(this.expiresAt, teamRemappingAttributes.expiresAt)
        && Objects.equals(this.sourceTeamHandle, teamRemappingAttributes.sourceTeamHandle)
        && Objects.equals(this.sourceTeamId, teamRemappingAttributes.sourceTeamId)
        && Objects.equals(this.status, teamRemappingAttributes.status)
        && Objects.equals(this.additionalProperties, teamRemappingAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        activatedAt,
        createdAt,
        createdById,
        createdVia,
        destHandleAtCreation,
        destTeamHandle,
        destTeamId,
        endedAt,
        endedById,
        endedVia,
        expiresAt,
        sourceTeamHandle,
        sourceTeamId,
        status,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TeamRemappingAttributes {\n");
    sb.append("    activatedAt: ").append(toIndentedString(activatedAt)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdById: ").append(toIndentedString(createdById)).append("\n");
    sb.append("    createdVia: ").append(toIndentedString(createdVia)).append("\n");
    sb.append("    destHandleAtCreation: ")
        .append(toIndentedString(destHandleAtCreation))
        .append("\n");
    sb.append("    destTeamHandle: ").append(toIndentedString(destTeamHandle)).append("\n");
    sb.append("    destTeamId: ").append(toIndentedString(destTeamId)).append("\n");
    sb.append("    endedAt: ").append(toIndentedString(endedAt)).append("\n");
    sb.append("    endedById: ").append(toIndentedString(endedById)).append("\n");
    sb.append("    endedVia: ").append(toIndentedString(endedVia)).append("\n");
    sb.append("    expiresAt: ").append(toIndentedString(expiresAt)).append("\n");
    sb.append("    sourceTeamHandle: ").append(toIndentedString(sourceTeamHandle)).append("\n");
    sb.append("    sourceTeamId: ").append(toIndentedString(sourceTeamId)).append("\n");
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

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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.openapitools.jackson.nullable.JsonNullable;

/** AI Gateway budget configuration and metadata. */
@JsonPropertyOrder({
  AiGatewayBudgetAttributes.JSON_PROPERTY_CAPACITY_MICROCENTS,
  AiGatewayBudgetAttributes.JSON_PROPERTY_CREATED_AT,
  AiGatewayBudgetAttributes.JSON_PROPERTY_CREATED_BY,
  AiGatewayBudgetAttributes.JSON_PROPERTY_ENABLED,
  AiGatewayBudgetAttributes.JSON_PROPERTY_ENFORCEMENT,
  AiGatewayBudgetAttributes.JSON_PROPERTY_MONITOR_ID,
  AiGatewayBudgetAttributes.JSON_PROPERTY_MONITOR_STATUS,
  AiGatewayBudgetAttributes.JSON_PROPERTY_MONITOR_STATUS_CHECKED_AT,
  AiGatewayBudgetAttributes.JSON_PROPERTY_MONITOR_STATUS_REASON,
  AiGatewayBudgetAttributes.JSON_PROPERTY_MONITOR_TAGS,
  AiGatewayBudgetAttributes.JSON_PROPERTY_NAME,
  AiGatewayBudgetAttributes.JSON_PROPERTY_SCOPE_RESTRICTED,
  AiGatewayBudgetAttributes.JSON_PROPERTY_SCOPE_UPDATED_AT,
  AiGatewayBudgetAttributes.JSON_PROPERTY_SELECTOR,
  AiGatewayBudgetAttributes.JSON_PROPERTY_TAGS,
  AiGatewayBudgetAttributes.JSON_PROPERTY_TEAM_ID,
  AiGatewayBudgetAttributes.JSON_PROPERTY_TRACK_EXISTING_STATUS,
  AiGatewayBudgetAttributes.JSON_PROPERTY_UPDATED_AT,
  AiGatewayBudgetAttributes.JSON_PROPERTY_USER_ID,
  AiGatewayBudgetAttributes.JSON_PROPERTY_WARNING_THRESHOLD,
  AiGatewayBudgetAttributes.JSON_PROPERTY_WINDOW_POLICY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AiGatewayBudgetAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CAPACITY_MICROCENTS = "capacity_microcents";
  private Long capacityMicrocents;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_CREATED_BY = "created_by";
  private String createdBy;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_ENFORCEMENT = "enforcement";
  private AiGatewayBudgetEnforcement enforcement;

  public static final String JSON_PROPERTY_MONITOR_ID = "monitor_id";
  private Long monitorId;

  public static final String JSON_PROPERTY_MONITOR_STATUS = "monitor_status";
  private AiGatewayMonitorStatus monitorStatus;

  public static final String JSON_PROPERTY_MONITOR_STATUS_CHECKED_AT = "monitor_status_checked_at";
  private OffsetDateTime monitorStatusCheckedAt;

  public static final String JSON_PROPERTY_MONITOR_STATUS_REASON = "monitor_status_reason";
  private String monitorStatusReason;

  public static final String JSON_PROPERTY_MONITOR_TAGS = "monitor_tags";
  private List<String> monitorTags = null;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SCOPE_RESTRICTED = "scope_restricted";
  private Boolean scopeRestricted;

  public static final String JSON_PROPERTY_SCOPE_UPDATED_AT = "scope_updated_at";
  private JsonNullable<OffsetDateTime> scopeUpdatedAt = JsonNullable.<OffsetDateTime>undefined();

  public static final String JSON_PROPERTY_SELECTOR = "selector";
  private JsonNullable<List<AiGatewayBudgetSelectorEntry>> selector =
      JsonNullable.<List<AiGatewayBudgetSelectorEntry>>undefined();

  public static final String JSON_PROPERTY_TAGS = "tags";
  private Map<String, String> tags = new HashMap<String, String>();

  public static final String JSON_PROPERTY_TEAM_ID = "team_id";
  private UUID teamId;

  public static final String JSON_PROPERTY_TRACK_EXISTING_STATUS = "track_existing_status";
  private AiGatewayBudgetTrackExistingStatus trackExistingStatus;

  public static final String JSON_PROPERTY_UPDATED_AT = "updated_at";
  private OffsetDateTime updatedAt;

  public static final String JSON_PROPERTY_USER_ID = "user_id";
  private UUID userId;

  public static final String JSON_PROPERTY_WARNING_THRESHOLD = "warning_threshold";
  private Double warningThreshold;

  public static final String JSON_PROPERTY_WINDOW_POLICY = "window_policy";
  private AiGatewayBudgetWindowPolicy windowPolicy;

  public AiGatewayBudgetAttributes() {}

  @JsonCreator
  public AiGatewayBudgetAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CAPACITY_MICROCENTS)
          Long capacityMicrocents,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_BY) String createdBy,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENABLED) Boolean enabled,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENFORCEMENT)
          AiGatewayBudgetEnforcement enforcement,
      @JsonProperty(required = true, value = JSON_PROPERTY_MONITOR_ID) Long monitorId,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_SCOPE_RESTRICTED)
          Boolean scopeRestricted,
      @JsonProperty(required = true, value = JSON_PROPERTY_TAGS) Map<String, String> tags,
      @JsonProperty(required = true, value = JSON_PROPERTY_UPDATED_AT) OffsetDateTime updatedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_WARNING_THRESHOLD)
          Double warningThreshold,
      @JsonProperty(required = true, value = JSON_PROPERTY_WINDOW_POLICY)
          AiGatewayBudgetWindowPolicy windowPolicy) {
    this.capacityMicrocents = capacityMicrocents;
    this.createdAt = createdAt;
    this.createdBy = createdBy;
    this.enabled = enabled;
    this.enforcement = enforcement;
    this.unparsed |= !enforcement.isValid();
    this.monitorId = monitorId;
    if (monitorId != null) {}
    this.name = name;
    this.scopeRestricted = scopeRestricted;
    this.tags = tags;
    this.updatedAt = updatedAt;
    this.warningThreshold = warningThreshold;
    this.windowPolicy = windowPolicy;
    this.unparsed |= !windowPolicy.isValid();
  }

  public AiGatewayBudgetAttributes capacityMicrocents(Long capacityMicrocents) {
    this.capacityMicrocents = capacityMicrocents;
    return this;
  }

  /**
   * Budget capacity in microcents.
   *
   * @return capacityMicrocents
   */
  @JsonProperty(JSON_PROPERTY_CAPACITY_MICROCENTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getCapacityMicrocents() {
    return capacityMicrocents;
  }

  public void setCapacityMicrocents(Long capacityMicrocents) {
    this.capacityMicrocents = capacityMicrocents;
  }

  public AiGatewayBudgetAttributes createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Time when the resource was created.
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

  public AiGatewayBudgetAttributes createdBy(String createdBy) {
    this.createdBy = createdBy;
    return this;
  }

  /**
   * Identifier of the principal that created the resource.
   *
   * @return createdBy
   */
  @JsonProperty(JSON_PROPERTY_CREATED_BY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
  }

  public AiGatewayBudgetAttributes enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether the resource is enabled.
   *
   * @return enabled
   */
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getEnabled() {
    return enabled;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  public AiGatewayBudgetAttributes enforcement(AiGatewayBudgetEnforcement enforcement) {
    this.enforcement = enforcement;
    this.unparsed |= !enforcement.isValid();
    return this;
  }

  /**
   * Action taken when spend exceeds the budget.
   *
   * @return enforcement
   */
  @JsonProperty(JSON_PROPERTY_ENFORCEMENT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public AiGatewayBudgetEnforcement getEnforcement() {
    return enforcement;
  }

  public void setEnforcement(AiGatewayBudgetEnforcement enforcement) {
    if (!enforcement.isValid()) {
      this.unparsed = true;
    }
    this.enforcement = enforcement;
  }

  public AiGatewayBudgetAttributes monitorId(Long monitorId) {
    this.monitorId = monitorId;
    if (monitorId != null) {}
    return this;
  }

  /**
   * Datadog monitor ID provisioned for this budget. Null when monitor provisioning was skipped or
   * failed.
   *
   * @return monitorId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MONITOR_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getMonitorId() {
    return monitorId;
  }

  public void setMonitorId(Long monitorId) {
    this.monitorId = monitorId;
  }

  public AiGatewayBudgetAttributes monitorStatus(AiGatewayMonitorStatus monitorStatus) {
    this.monitorStatus = monitorStatus;
    this.unparsed |= !monitorStatus.isValid();
    return this;
  }

  /**
   * Result of the last attempt to sync the Datadog monitor with this rule. <code>rejected</code>
   * means Datadog refused the change, for example because of the organization's monitor tag policy,
   * so the monitor doesn't reflect the latest saved rule. Saving the rule again retries the sync.
   * Absent until the first attempt is recorded.
   *
   * @return monitorStatus
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MONITOR_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AiGatewayMonitorStatus getMonitorStatus() {
    return monitorStatus;
  }

  public void setMonitorStatus(AiGatewayMonitorStatus monitorStatus) {
    if (!monitorStatus.isValid()) {
      this.unparsed = true;
    }
    this.monitorStatus = monitorStatus;
  }

  public AiGatewayBudgetAttributes monitorStatusCheckedAt(OffsetDateTime monitorStatusCheckedAt) {
    this.monitorStatusCheckedAt = monitorStatusCheckedAt;
    return this;
  }

  /**
   * When the last attempt to sync the Datadog monitor finished. Absent until the first attempt is
   * recorded.
   *
   * @return monitorStatusCheckedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MONITOR_STATUS_CHECKED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getMonitorStatusCheckedAt() {
    return monitorStatusCheckedAt;
  }

  public void setMonitorStatusCheckedAt(OffsetDateTime monitorStatusCheckedAt) {
    this.monitorStatusCheckedAt = monitorStatusCheckedAt;
  }

  public AiGatewayBudgetAttributes monitorStatusReason(String monitorStatusReason) {
    this.monitorStatusReason = monitorStatusReason;
    return this;
  }

  /**
   * Why Datadog rejected the monitor change. Set only when <code>monitor_status</code> is <code>
   * rejected</code>.
   *
   * @return monitorStatusReason
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MONITOR_STATUS_REASON)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getMonitorStatusReason() {
    return monitorStatusReason;
  }

  public void setMonitorStatusReason(String monitorStatusReason) {
    this.monitorStatusReason = monitorStatusReason;
  }

  public AiGatewayBudgetAttributes monitorTags(List<String> monitorTags) {
    this.monitorTags = monitorTags;
    return this;
  }

  public AiGatewayBudgetAttributes addMonitorTagsItem(String monitorTagsItem) {
    if (this.monitorTags == null) {
      this.monitorTags = new ArrayList<>();
    }
    this.monitorTags.add(monitorTagsItem);
    return this;
  }

  /**
   * Tags added to the budget's Datadog monitor. Empty when there are none.
   *
   * @return monitorTags
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MONITOR_TAGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getMonitorTags() {
    return monitorTags;
  }

  public void setMonitorTags(List<String> monitorTags) {
    this.monitorTags = monitorTags;
  }

  public AiGatewayBudgetAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Human-readable resource name.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public AiGatewayBudgetAttributes scopeRestricted(Boolean scopeRestricted) {
    this.scopeRestricted = scopeRestricted;
    return this;
  }

  /**
   * Whether provider or model scope metadata was withheld. Omit unchanged scope fields on an
   * unrelated update to preserve their saved values.
   *
   * @return scopeRestricted
   */
  @JsonProperty(JSON_PROPERTY_SCOPE_RESTRICTED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getScopeRestricted() {
    return scopeRestricted;
  }

  public void setScopeRestricted(Boolean scopeRestricted) {
    this.scopeRestricted = scopeRestricted;
  }

  public AiGatewayBudgetAttributes scopeUpdatedAt(OffsetDateTime scopeUpdatedAt) {
    this.scopeUpdatedAt = JsonNullable.<OffsetDateTime>of(scopeUpdatedAt);
    return this;
  }

  /**
   * Time when the budget's scope (its user, Team, tags, or selector values) last changed. Null if
   * the scope has not changed since the budget was created. Send it back as <code>
   * expected_scope_updated_at</code>, or send an empty string when it is null; the comparison uses
   * millisecond precision, so a value that round-trips through a date type with millisecond
   * precision still matches.
   *
   * @return scopeUpdatedAt
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public OffsetDateTime getScopeUpdatedAt() {
    return scopeUpdatedAt.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_SCOPE_UPDATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<OffsetDateTime> getScopeUpdatedAt_JsonNullable() {
    return scopeUpdatedAt;
  }

  @JsonProperty(JSON_PROPERTY_SCOPE_UPDATED_AT)
  public void setScopeUpdatedAt_JsonNullable(JsonNullable<OffsetDateTime> scopeUpdatedAt) {
    this.scopeUpdatedAt = scopeUpdatedAt;
  }

  public void setScopeUpdatedAt(OffsetDateTime scopeUpdatedAt) {
    this.scopeUpdatedAt = JsonNullable.<OffsetDateTime>of(scopeUpdatedAt);
  }

  public AiGatewayBudgetAttributes selector(List<AiGatewayBudgetSelectorEntry> selector) {
    this.selector = JsonNullable.<List<AiGatewayBudgetSelectorEntry>>of(selector);
    return this;
  }

  public AiGatewayBudgetAttributes addSelectorItem(AiGatewayBudgetSelectorEntry selectorItem) {
    if (this.selector == null || !this.selector.isPresent()) {
      this.selector = JsonNullable.<List<AiGatewayBudgetSelectorEntry>>of(new ArrayList<>());
    }
    try {
      this.selector.get().add(selectorItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * Dimension rules for a template budget. A nonempty selector creates independent counters for
   * matched instances. Omit or pass an empty selector for a legacy fixed-scope budget.
   *
   * @return selector
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public List<AiGatewayBudgetSelectorEntry> getSelector() {
    return selector.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_SELECTOR)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<List<AiGatewayBudgetSelectorEntry>> getSelector_JsonNullable() {
    return selector;
  }

  @JsonProperty(JSON_PROPERTY_SELECTOR)
  public void setSelector_JsonNullable(JsonNullable<List<AiGatewayBudgetSelectorEntry>> selector) {
    this.selector = selector;
  }

  public void setSelector(List<AiGatewayBudgetSelectorEntry> selector) {
    this.selector = JsonNullable.<List<AiGatewayBudgetSelectorEntry>>of(selector);
  }

  public AiGatewayBudgetAttributes tags(Map<String, String> tags) {
    this.tags = tags;
    return this;
  }

  public AiGatewayBudgetAttributes putTagsItem(String key, String tagsItem) {
    this.tags.put(key, tagsItem);
    return this;
  }

  /**
   * Request tags that must match for the budget to apply.
   *
   * @return tags
   */
  @JsonProperty(JSON_PROPERTY_TAGS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Map<String, String> getTags() {
    return tags;
  }

  public void setTags(Map<String, String> tags) {
    this.tags = tags;
  }

  public AiGatewayBudgetAttributes teamId(UUID teamId) {
    this.teamId = teamId;
    return this;
  }

  /**
   * Optional Datadog Team scope.
   *
   * @return teamId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TEAM_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getTeamId() {
    return teamId;
  }

  public void setTeamId(UUID teamId) {
    this.teamId = teamId;
  }

  public AiGatewayBudgetAttributes trackExistingStatus(
      AiGatewayBudgetTrackExistingStatus trackExistingStatus) {
    this.trackExistingStatus = trackExistingStatus;
    this.unparsed |= !trackExistingStatus.isValid();
    return this;
  }

  /**
   * Result of the <code>track_existing</code> recount. Present on update responses only when the
   * request sets <code>track_existing</code> to <code>true</code>. A failed recount leaves the
   * other changes, including a scope change, saved. Retry it with another update.
   *
   * @return trackExistingStatus
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TRACK_EXISTING_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AiGatewayBudgetTrackExistingStatus getTrackExistingStatus() {
    return trackExistingStatus;
  }

  public void setTrackExistingStatus(AiGatewayBudgetTrackExistingStatus trackExistingStatus) {
    if (!trackExistingStatus.isValid()) {
      this.unparsed = true;
    }
    this.trackExistingStatus = trackExistingStatus;
  }

  public AiGatewayBudgetAttributes updatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * Time when the resource was last updated.
   *
   * @return updatedAt
   */
  @JsonProperty(JSON_PROPERTY_UPDATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }

  public AiGatewayBudgetAttributes userId(UUID userId) {
    this.userId = userId;
    return this;
  }

  /**
   * User scope. Omitted when the budget is not user-scoped.
   *
   * @return userId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_USER_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getUserId() {
    return userId;
  }

  public void setUserId(UUID userId) {
    this.userId = userId;
  }

  public AiGatewayBudgetAttributes warningThreshold(Double warningThreshold) {
    this.warningThreshold = warningThreshold;
    return this;
  }

  /**
   * Fraction of capacity at which to issue a warning.
   *
   * @return warningThreshold
   */
  @JsonProperty(JSON_PROPERTY_WARNING_THRESHOLD)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getWarningThreshold() {
    return warningThreshold;
  }

  public void setWarningThreshold(Double warningThreshold) {
    this.warningThreshold = warningThreshold;
  }

  public AiGatewayBudgetAttributes windowPolicy(AiGatewayBudgetWindowPolicy windowPolicy) {
    this.windowPolicy = windowPolicy;
    this.unparsed |= !windowPolicy.isValid();
    return this;
  }

  /**
   * UTC accounting period for a budget.
   *
   * @return windowPolicy
   */
  @JsonProperty(JSON_PROPERTY_WINDOW_POLICY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public AiGatewayBudgetWindowPolicy getWindowPolicy() {
    return windowPolicy;
  }

  public void setWindowPolicy(AiGatewayBudgetWindowPolicy windowPolicy) {
    if (!windowPolicy.isValid()) {
      this.unparsed = true;
    }
    this.windowPolicy = windowPolicy;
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
   * @return AiGatewayBudgetAttributes
   */
  @JsonAnySetter
  public AiGatewayBudgetAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this AiGatewayBudgetAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiGatewayBudgetAttributes aiGatewayBudgetAttributes = (AiGatewayBudgetAttributes) o;
    return Objects.equals(this.capacityMicrocents, aiGatewayBudgetAttributes.capacityMicrocents)
        && Objects.equals(this.createdAt, aiGatewayBudgetAttributes.createdAt)
        && Objects.equals(this.createdBy, aiGatewayBudgetAttributes.createdBy)
        && Objects.equals(this.enabled, aiGatewayBudgetAttributes.enabled)
        && Objects.equals(this.enforcement, aiGatewayBudgetAttributes.enforcement)
        && Objects.equals(this.monitorId, aiGatewayBudgetAttributes.monitorId)
        && Objects.equals(this.monitorStatus, aiGatewayBudgetAttributes.monitorStatus)
        && Objects.equals(
            this.monitorStatusCheckedAt, aiGatewayBudgetAttributes.monitorStatusCheckedAt)
        && Objects.equals(this.monitorStatusReason, aiGatewayBudgetAttributes.monitorStatusReason)
        && Objects.equals(this.monitorTags, aiGatewayBudgetAttributes.monitorTags)
        && Objects.equals(this.name, aiGatewayBudgetAttributes.name)
        && Objects.equals(this.scopeRestricted, aiGatewayBudgetAttributes.scopeRestricted)
        && Objects.equals(this.scopeUpdatedAt, aiGatewayBudgetAttributes.scopeUpdatedAt)
        && Objects.equals(this.selector, aiGatewayBudgetAttributes.selector)
        && Objects.equals(this.tags, aiGatewayBudgetAttributes.tags)
        && Objects.equals(this.teamId, aiGatewayBudgetAttributes.teamId)
        && Objects.equals(this.trackExistingStatus, aiGatewayBudgetAttributes.trackExistingStatus)
        && Objects.equals(this.updatedAt, aiGatewayBudgetAttributes.updatedAt)
        && Objects.equals(this.userId, aiGatewayBudgetAttributes.userId)
        && Objects.equals(this.warningThreshold, aiGatewayBudgetAttributes.warningThreshold)
        && Objects.equals(this.windowPolicy, aiGatewayBudgetAttributes.windowPolicy)
        && Objects.equals(
            this.additionalProperties, aiGatewayBudgetAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        capacityMicrocents,
        createdAt,
        createdBy,
        enabled,
        enforcement,
        monitorId,
        monitorStatus,
        monitorStatusCheckedAt,
        monitorStatusReason,
        monitorTags,
        name,
        scopeRestricted,
        scopeUpdatedAt,
        selector,
        tags,
        teamId,
        trackExistingStatus,
        updatedAt,
        userId,
        warningThreshold,
        windowPolicy,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiGatewayBudgetAttributes {\n");
    sb.append("    capacityMicrocents: ").append(toIndentedString(capacityMicrocents)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    enforcement: ").append(toIndentedString(enforcement)).append("\n");
    sb.append("    monitorId: ").append(toIndentedString(monitorId)).append("\n");
    sb.append("    monitorStatus: ").append(toIndentedString(monitorStatus)).append("\n");
    sb.append("    monitorStatusCheckedAt: ")
        .append(toIndentedString(monitorStatusCheckedAt))
        .append("\n");
    sb.append("    monitorStatusReason: ")
        .append(toIndentedString(monitorStatusReason))
        .append("\n");
    sb.append("    monitorTags: ").append(toIndentedString(monitorTags)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    scopeRestricted: ").append(toIndentedString(scopeRestricted)).append("\n");
    sb.append("    scopeUpdatedAt: ").append(toIndentedString(scopeUpdatedAt)).append("\n");
    sb.append("    selector: ").append(toIndentedString(selector)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    teamId: ").append(toIndentedString(teamId)).append("\n");
    sb.append("    trackExistingStatus: ")
        .append(toIndentedString(trackExistingStatus))
        .append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
    sb.append("    warningThreshold: ").append(toIndentedString(warningThreshold)).append("\n");
    sb.append("    windowPolicy: ").append(toIndentedString(windowPolicy)).append("\n");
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

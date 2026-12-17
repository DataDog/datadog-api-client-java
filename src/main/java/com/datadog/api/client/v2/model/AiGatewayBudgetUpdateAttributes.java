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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.openapitools.jackson.nullable.JsonNullable;

/** Mutable attributes of an AI Gateway budget. Only the attributes sent are changed. */
@JsonPropertyOrder({
  AiGatewayBudgetUpdateAttributes.JSON_PROPERTY_APPLY_TO_CURRENT_PERIOD,
  AiGatewayBudgetUpdateAttributes.JSON_PROPERTY_CAPACITY_MICROCENTS,
  AiGatewayBudgetUpdateAttributes.JSON_PROPERTY_ENABLED,
  AiGatewayBudgetUpdateAttributes.JSON_PROPERTY_ENFORCEMENT,
  AiGatewayBudgetUpdateAttributes.JSON_PROPERTY_EXPECTED_SCOPE_UPDATED_AT,
  AiGatewayBudgetUpdateAttributes.JSON_PROPERTY_MONITOR_TAGS,
  AiGatewayBudgetUpdateAttributes.JSON_PROPERTY_NAME,
  AiGatewayBudgetUpdateAttributes.JSON_PROPERTY_REASON,
  AiGatewayBudgetUpdateAttributes.JSON_PROPERTY_SELECTOR,
  AiGatewayBudgetUpdateAttributes.JSON_PROPERTY_TAGS,
  AiGatewayBudgetUpdateAttributes.JSON_PROPERTY_TEAM_ID,
  AiGatewayBudgetUpdateAttributes.JSON_PROPERTY_TRACK_EXISTING,
  AiGatewayBudgetUpdateAttributes.JSON_PROPERTY_USER_ID,
  AiGatewayBudgetUpdateAttributes.JSON_PROPERTY_WARNING_THRESHOLD
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AiGatewayBudgetUpdateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_APPLY_TO_CURRENT_PERIOD = "apply_to_current_period";
  private Boolean applyToCurrentPeriod = false;

  public static final String JSON_PROPERTY_CAPACITY_MICROCENTS = "capacity_microcents";
  private Long capacityMicrocents;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_ENFORCEMENT = "enforcement";
  private AiGatewayBudgetEnforcement enforcement;

  public static final String JSON_PROPERTY_EXPECTED_SCOPE_UPDATED_AT = "expected_scope_updated_at";
  private String expectedScopeUpdatedAt;

  public static final String JSON_PROPERTY_MONITOR_TAGS = "monitor_tags";
  private JsonNullable<List<String>> monitorTags = JsonNullable.<List<String>>undefined();

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_REASON = "reason";
  private String reason;

  public static final String JSON_PROPERTY_SELECTOR = "selector";
  private List<AiGatewayBudgetSelectorEntry> selector = null;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private Map<String, String> tags = null;

  public static final String JSON_PROPERTY_TEAM_ID = "team_id";
  private String teamId;

  public static final String JSON_PROPERTY_TRACK_EXISTING = "track_existing";
  private Boolean trackExisting = false;

  public static final String JSON_PROPERTY_USER_ID = "user_id";
  private String userId;

  public static final String JSON_PROPERTY_WARNING_THRESHOLD = "warning_threshold";
  private Double warningThreshold;

  public AiGatewayBudgetUpdateAttributes applyToCurrentPeriod(Boolean applyToCurrentPeriod) {
    this.applyToCurrentPeriod = applyToCurrentPeriod;
    return this;
  }

  /**
   * Whether a capacity change also applies to the active accounting period. Requires
   * capacity_microcents. Unsupported for template budgets.
   *
   * @return applyToCurrentPeriod
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_APPLY_TO_CURRENT_PERIOD)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getApplyToCurrentPeriod() {
    return applyToCurrentPeriod;
  }

  public void setApplyToCurrentPeriod(Boolean applyToCurrentPeriod) {
    this.applyToCurrentPeriod = applyToCurrentPeriod;
  }

  public AiGatewayBudgetUpdateAttributes capacityMicrocents(Long capacityMicrocents) {
    this.capacityMicrocents = capacityMicrocents;
    return this;
  }

  /**
   * Default capacity for future accounting periods, in microcents. minimum: 1
   *
   * @return capacityMicrocents
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CAPACITY_MICROCENTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getCapacityMicrocents() {
    return capacityMicrocents;
  }

  public void setCapacityMicrocents(Long capacityMicrocents) {
    this.capacityMicrocents = capacityMicrocents;
  }

  public AiGatewayBudgetUpdateAttributes enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether the budget is enabled.
   *
   * @return enabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getEnabled() {
    return enabled;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  public AiGatewayBudgetUpdateAttributes enforcement(AiGatewayBudgetEnforcement enforcement) {
    this.enforcement = enforcement;
    this.unparsed |= !enforcement.isValid();
    return this;
  }

  /**
   * Action taken when spend exceeds the budget.
   *
   * @return enforcement
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENFORCEMENT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AiGatewayBudgetEnforcement getEnforcement() {
    return enforcement;
  }

  public void setEnforcement(AiGatewayBudgetEnforcement enforcement) {
    if (!enforcement.isValid()) {
      this.unparsed = true;
    }
    this.enforcement = enforcement;
  }

  public AiGatewayBudgetUpdateAttributes expectedScopeUpdatedAt(String expectedScopeUpdatedAt) {
    this.expectedScopeUpdatedAt = expectedScopeUpdatedAt;
    return this;
  }

  /**
   * The <code>scope_updated_at</code> value the client last read, in RFC 3339 format, or an empty
   * string if the scope has never changed. Omit to skip the check. The comparison uses millisecond
   * precision, so a value that round-trips through a date type with millisecond precision still
   * matches. When the update sends a scope attribute or sets <code>track_existing</code> to <code>
   * true</code>, and the saved scope has changed since, the update returns 409. The check detects
   * only scope changes whose timestamps differ at millisecond precision.
   *
   * @return expectedScopeUpdatedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXPECTED_SCOPE_UPDATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getExpectedScopeUpdatedAt() {
    return expectedScopeUpdatedAt;
  }

  public void setExpectedScopeUpdatedAt(String expectedScopeUpdatedAt) {
    this.expectedScopeUpdatedAt = expectedScopeUpdatedAt;
  }

  public AiGatewayBudgetUpdateAttributes monitorTags(List<String> monitorTags) {
    this.monitorTags = JsonNullable.<List<String>>of(monitorTags);
    return this;
  }

  public AiGatewayBudgetUpdateAttributes addMonitorTagsItem(String monitorTagsItem) {
    if (this.monitorTags == null || !this.monitorTags.isPresent()) {
      this.monitorTags = JsonNullable.<List<String>>of(new ArrayList<>());
    }
    try {
      this.monitorTags.get().add(monitorTagsItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * Replaces the tags added to the budget's Datadog monitor and updates the monitor. An empty array
   * removes them. Null or omitted keeps them. The rules on create apply. Returns 400 when Monitor
   * Gateway rejects the monitor with the new tags.
   *
   * @return monitorTags
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public List<String> getMonitorTags() {
    return monitorTags.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_MONITOR_TAGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<List<String>> getMonitorTags_JsonNullable() {
    return monitorTags;
  }

  @JsonProperty(JSON_PROPERTY_MONITOR_TAGS)
  public void setMonitorTags_JsonNullable(JsonNullable<List<String>> monitorTags) {
    this.monitorTags = monitorTags;
  }

  public void setMonitorTags(List<String> monitorTags) {
    this.monitorTags = JsonNullable.<List<String>>of(monitorTags);
  }

  public AiGatewayBudgetUpdateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Human-readable resource name.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public AiGatewayBudgetUpdateAttributes reason(String reason) {
    this.reason = reason;
    return this;
  }

  /**
   * Optional reason recorded with an active-period capacity adjustment.
   *
   * @return reason
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REASON)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getReason() {
    return reason;
  }

  public void setReason(String reason) {
    this.reason = reason;
  }

  public AiGatewayBudgetUpdateAttributes selector(List<AiGatewayBudgetSelectorEntry> selector) {
    this.selector = selector;
    if (selector != null) {
      for (AiGatewayBudgetSelectorEntry item : selector) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public AiGatewayBudgetUpdateAttributes addSelectorItem(
      AiGatewayBudgetSelectorEntry selectorItem) {
    if (this.selector == null) {
      this.selector = new ArrayList<>();
    }
    this.selector.add(selectorItem);
    this.unparsed |= selectorItem.unparsed;
    return this;
  }

  /**
   * Replaces the selector of a template budget. Applies only to budgets with a selector. Send the
   * same dimensions with the same <code>per_value</code> flags as the saved selector; only the
   * <code>values</code> of each entry can change. An entry with <code>per_value</code> set to
   * <code>true</code> can switch between a list and any value (<code>values</code> omitted), and
   * its list must keep at least two values. An entry with <code>per_value</code> set to <code>false
   * </code> that lists values must keep a list. Omit to keep the current selector.
   *
   * @return selector
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SELECTOR)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<AiGatewayBudgetSelectorEntry> getSelector() {
    return selector;
  }

  public void setSelector(List<AiGatewayBudgetSelectorEntry> selector) {
    this.selector = selector;
    if (selector != null) {
      for (AiGatewayBudgetSelectorEntry item : selector) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public AiGatewayBudgetUpdateAttributes tags(Map<String, String> tags) {
    this.tags = tags;
    return this;
  }

  public AiGatewayBudgetUpdateAttributes putTagsItem(String key, String tagsItem) {
    if (this.tags == null) {
      this.tags = new HashMap<>();
    }
    this.tags.put(key, tagsItem);
    return this;
  }

  /**
   * Replaces all scope tags of a budget without a selector. An empty object clears them. Omit to
   * keep the current tags. Keys must be nonempty and at most 256 characters, and reserved metadata
   * keys are rejected.
   *
   * @return tags
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TAGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, String> getTags() {
    return tags;
  }

  public void setTags(Map<String, String> tags) {
    this.tags = tags;
  }

  public AiGatewayBudgetUpdateAttributes teamId(String teamId) {
    this.teamId = teamId;
    return this;
  }

  /**
   * Replaces the Datadog Team scope with a Team UUID. An empty string clears it. Omit to keep the
   * current Team scope. Applies only to budgets without a selector.
   *
   * @return teamId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TEAM_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTeamId() {
    return teamId;
  }

  public void setTeamId(String teamId) {
    this.teamId = teamId;
  }

  public AiGatewayBudgetUpdateAttributes trackExisting(Boolean trackExisting) {
    this.trackExisting = trackExisting;
    return this;
  }

  /**
   * Recount current-period spend from historical priced LLM Observability spans. Each counter is
   * adjusted by the difference between the spend that matches the budget's current scope this
   * period and the spend already charged to the budget, and never goes below zero. Charges recorded
   * after the recount starts are kept. After a scope change, the recount adds earlier spend that
   * now matches and removes spend that no longer matches, down to zero when the new scope has none.
   * For a template budget, each counter is recounted. Defaults to false. When false, spend already
   * counted in the current period is kept. The response's <code>track_existing_status</code>
   * reports whether the recount succeeded. To retry a failed recount, including one that followed a
   * scope change, send an update with <code>track_existing</code> set to <code>true</code> and the
   * <code>scope_updated_at</code> from the failed recount's response as <code>
   * expected_scope_updated_at</code>, so the retry recounts the same scope. A 409 means the scope
   * changed since; read the budget again before retrying.
   *
   * @return trackExisting
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TRACK_EXISTING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getTrackExisting() {
    return trackExisting;
  }

  public void setTrackExisting(Boolean trackExisting) {
    this.trackExisting = trackExisting;
  }

  public AiGatewayBudgetUpdateAttributes userId(String userId) {
    this.userId = userId;
    return this;
  }

  /**
   * Replaces the user scope with a user UUID. An empty string clears it. Omit to keep the current
   * user scope. Applies only to budgets without a selector.
   *
   * @return userId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_USER_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getUserId() {
    return userId;
  }

  public void setUserId(String userId) {
    this.userId = userId;
  }

  public AiGatewayBudgetUpdateAttributes warningThreshold(Double warningThreshold) {
    this.warningThreshold = warningThreshold;
    return this;
  }

  /**
   * Fraction of capacity at which to issue a warning. minimum: 0 maximum: 1
   *
   * @return warningThreshold
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_WARNING_THRESHOLD)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getWarningThreshold() {
    return warningThreshold;
  }

  public void setWarningThreshold(Double warningThreshold) {
    this.warningThreshold = warningThreshold;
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
   * @return AiGatewayBudgetUpdateAttributes
   */
  @JsonAnySetter
  public AiGatewayBudgetUpdateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this AiGatewayBudgetUpdateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiGatewayBudgetUpdateAttributes aiGatewayBudgetUpdateAttributes =
        (AiGatewayBudgetUpdateAttributes) o;
    return Objects.equals(
            this.applyToCurrentPeriod, aiGatewayBudgetUpdateAttributes.applyToCurrentPeriod)
        && Objects.equals(
            this.capacityMicrocents, aiGatewayBudgetUpdateAttributes.capacityMicrocents)
        && Objects.equals(this.enabled, aiGatewayBudgetUpdateAttributes.enabled)
        && Objects.equals(this.enforcement, aiGatewayBudgetUpdateAttributes.enforcement)
        && Objects.equals(
            this.expectedScopeUpdatedAt, aiGatewayBudgetUpdateAttributes.expectedScopeUpdatedAt)
        && Objects.equals(this.monitorTags, aiGatewayBudgetUpdateAttributes.monitorTags)
        && Objects.equals(this.name, aiGatewayBudgetUpdateAttributes.name)
        && Objects.equals(this.reason, aiGatewayBudgetUpdateAttributes.reason)
        && Objects.equals(this.selector, aiGatewayBudgetUpdateAttributes.selector)
        && Objects.equals(this.tags, aiGatewayBudgetUpdateAttributes.tags)
        && Objects.equals(this.teamId, aiGatewayBudgetUpdateAttributes.teamId)
        && Objects.equals(this.trackExisting, aiGatewayBudgetUpdateAttributes.trackExisting)
        && Objects.equals(this.userId, aiGatewayBudgetUpdateAttributes.userId)
        && Objects.equals(this.warningThreshold, aiGatewayBudgetUpdateAttributes.warningThreshold)
        && Objects.equals(
            this.additionalProperties, aiGatewayBudgetUpdateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        applyToCurrentPeriod,
        capacityMicrocents,
        enabled,
        enforcement,
        expectedScopeUpdatedAt,
        monitorTags,
        name,
        reason,
        selector,
        tags,
        teamId,
        trackExisting,
        userId,
        warningThreshold,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiGatewayBudgetUpdateAttributes {\n");
    sb.append("    applyToCurrentPeriod: ")
        .append(toIndentedString(applyToCurrentPeriod))
        .append("\n");
    sb.append("    capacityMicrocents: ").append(toIndentedString(capacityMicrocents)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    enforcement: ").append(toIndentedString(enforcement)).append("\n");
    sb.append("    expectedScopeUpdatedAt: ")
        .append(toIndentedString(expectedScopeUpdatedAt))
        .append("\n");
    sb.append("    monitorTags: ").append(toIndentedString(monitorTags)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
    sb.append("    selector: ").append(toIndentedString(selector)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    teamId: ").append(toIndentedString(teamId)).append("\n");
    sb.append("    trackExisting: ").append(toIndentedString(trackExisting)).append("\n");
    sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
    sb.append("    warningThreshold: ").append(toIndentedString(warningThreshold)).append("\n");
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

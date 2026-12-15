/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securitydetection.v2.model;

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

/** A single contributor to an entity's risk score. */
@JsonPropertyOrder({
  EntityRiskContributor.JSON_PROPERTY_CUSTOM,
  EntityRiskContributor.JSON_PROPERTY_FINDING_ID,
  EntityRiskContributor.JSON_PROPERTY_LAST_SEEN_AT,
  EntityRiskContributor.JSON_PROPERTY_RULE_ID,
  EntityRiskContributor.JSON_PROPERTY_RULE_NAME,
  EntityRiskContributor.JSON_PROPERTY_SEVERITY,
  EntityRiskContributor.JSON_PROPERTY_SIGNAL_IDS,
  EntityRiskContributor.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class EntityRiskContributor {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CUSTOM = "custom";
  private EntityRiskContributorCustom custom;

  public static final String JSON_PROPERTY_FINDING_ID = "finding_id";
  private String findingId;

  public static final String JSON_PROPERTY_LAST_SEEN_AT = "last_seen_at";
  private Long lastSeenAt;

  public static final String JSON_PROPERTY_RULE_ID = "rule_id";
  private String ruleId;

  public static final String JSON_PROPERTY_RULE_NAME = "rule_name";
  private String ruleName;

  public static final String JSON_PROPERTY_SEVERITY = "severity";
  private SecurityEntityRiskScoreAttributesSeverity severity;

  public static final String JSON_PROPERTY_SIGNAL_IDS = "signal_ids";
  private List<String> signalIds = null;

  public static final String JSON_PROPERTY_TYPE = "type";
  private EntityRiskContributorType type;

  public EntityRiskContributor() {}

  @JsonCreator
  public EntityRiskContributor(
      @JsonProperty(required = true, value = JSON_PROPERTY_CUSTOM)
          EntityRiskContributorCustom custom,
      @JsonProperty(required = true, value = JSON_PROPERTY_LAST_SEEN_AT) Long lastSeenAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_SEVERITY)
          SecurityEntityRiskScoreAttributesSeverity severity,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE) EntityRiskContributorType type) {
    this.custom = custom;
    this.unparsed |= custom.unparsed;
    this.lastSeenAt = lastSeenAt;
    this.severity = severity;
    this.unparsed |= !severity.isValid();
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public EntityRiskContributor custom(EntityRiskContributorCustom custom) {
    this.custom = custom;
    this.unparsed |= custom.unparsed;
    return this;
  }

  /**
   * Cloud SIEM-specific scoring fields for a single contributor.
   *
   * @return custom
   */
  @JsonProperty(JSON_PROPERTY_CUSTOM)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public EntityRiskContributorCustom getCustom() {
    return custom;
  }

  public void setCustom(EntityRiskContributorCustom custom) {
    this.custom = custom;
    if (custom != null) {
      this.unparsed |= custom.unparsed;
    }
  }

  public EntityRiskContributor findingId(String findingId) {
    this.findingId = findingId;
    return this;
  }

  /**
   * Identifier of the finding behind this contributor. Only set for misconfiguration and
   * identity-risk contributors.
   *
   * @return findingId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FINDING_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getFindingId() {
    return findingId;
  }

  public void setFindingId(String findingId) {
    this.findingId = findingId;
  }

  public EntityRiskContributor lastSeenAt(Long lastSeenAt) {
    this.lastSeenAt = lastSeenAt;
    return this;
  }

  /**
   * Timestamp when the contributor was last seen (Unix milliseconds). For misconfiguration and
   * identity-risk contributors, this value is the timestamp when the finding was first seen.
   *
   * @return lastSeenAt
   */
  @JsonProperty(JSON_PROPERTY_LAST_SEEN_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getLastSeenAt() {
    return lastSeenAt;
  }

  public void setLastSeenAt(Long lastSeenAt) {
    this.lastSeenAt = lastSeenAt;
  }

  public EntityRiskContributor ruleId(String ruleId) {
    this.ruleId = ruleId;
    return this;
  }

  /**
   * Identifier of the detection rule. Only set for detection-rule contributors.
   *
   * @return ruleId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RULE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRuleId() {
    return ruleId;
  }

  public void setRuleId(String ruleId) {
    this.ruleId = ruleId;
  }

  public EntityRiskContributor ruleName(String ruleName) {
    this.ruleName = ruleName;
    return this;
  }

  /**
   * Name of the rule or policy behind this contributor.
   *
   * @return ruleName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RULE_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRuleName() {
    return ruleName;
  }

  public void setRuleName(String ruleName) {
    this.ruleName = ruleName;
  }

  public EntityRiskContributor severity(SecurityEntityRiskScoreAttributesSeverity severity) {
    this.severity = severity;
    this.unparsed |= !severity.isValid();
    return this;
  }

  /**
   * Severity level based on risk score
   *
   * @return severity
   */
  @JsonProperty(JSON_PROPERTY_SEVERITY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityEntityRiskScoreAttributesSeverity getSeverity() {
    return severity;
  }

  public void setSeverity(SecurityEntityRiskScoreAttributesSeverity severity) {
    if (!severity.isValid()) {
      this.unparsed = true;
    }
    this.severity = severity;
  }

  public EntityRiskContributor signalIds(List<String> signalIds) {
    this.signalIds = signalIds;
    return this;
  }

  public EntityRiskContributor addSignalIdsItem(String signalIdsItem) {
    if (this.signalIds == null) {
      this.signalIds = new ArrayList<>();
    }
    this.signalIds.add(signalIdsItem);
    return this;
  }

  /**
   * Identifiers of the security signals behind this contributor. Only set for detection-rule
   * contributors.
   *
   * @return signalIds
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SIGNAL_IDS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getSignalIds() {
    return signalIds;
  }

  public void setSignalIds(List<String> signalIds) {
    this.signalIds = signalIds;
  }

  public EntityRiskContributor type(EntityRiskContributorType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The contributor type.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public EntityRiskContributorType getType() {
    return type;
  }

  public void setType(EntityRiskContributorType type) {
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
   * @return EntityRiskContributor
   */
  @JsonAnySetter
  public EntityRiskContributor putAdditionalProperty(String key, Object value) {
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

  /** Return true if this EntityRiskContributor object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EntityRiskContributor entityRiskContributor = (EntityRiskContributor) o;
    return Objects.equals(this.custom, entityRiskContributor.custom)
        && Objects.equals(this.findingId, entityRiskContributor.findingId)
        && Objects.equals(this.lastSeenAt, entityRiskContributor.lastSeenAt)
        && Objects.equals(this.ruleId, entityRiskContributor.ruleId)
        && Objects.equals(this.ruleName, entityRiskContributor.ruleName)
        && Objects.equals(this.severity, entityRiskContributor.severity)
        && Objects.equals(this.signalIds, entityRiskContributor.signalIds)
        && Objects.equals(this.type, entityRiskContributor.type)
        && Objects.equals(this.additionalProperties, entityRiskContributor.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        custom,
        findingId,
        lastSeenAt,
        ruleId,
        ruleName,
        severity,
        signalIds,
        type,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EntityRiskContributor {\n");
    sb.append("    custom: ").append(toIndentedString(custom)).append("\n");
    sb.append("    findingId: ").append(toIndentedString(findingId)).append("\n");
    sb.append("    lastSeenAt: ").append(toIndentedString(lastSeenAt)).append("\n");
    sb.append("    ruleId: ").append(toIndentedString(ruleId)).append("\n");
    sb.append("    ruleName: ").append(toIndentedString(ruleName)).append("\n");
    sb.append("    severity: ").append(toIndentedString(severity)).append("\n");
    sb.append("    signalIds: ").append(toIndentedString(signalIds)).append("\n");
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

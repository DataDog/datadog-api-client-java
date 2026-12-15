/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.aigateway.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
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
import org.openapitools.jackson.nullable.JsonNullable;

/**
 * Partial route update. Omit tiers to preserve the entire graph, including hidden selections. Saved
 * target IDs retain omitted settings. Replacing tiers must explicitly retain or remove every hidden
 * occurrence.
 */
@JsonPropertyOrder({
  AiGatewayRoutingRuleReplaceAttributes.JSON_PROPERTY_DESCRIPTION,
  AiGatewayRoutingRuleReplaceAttributes.JSON_PROPERTY_DISPLAY_NAME,
  AiGatewayRoutingRuleReplaceAttributes.JSON_PROPERTY_EXPECTED_UPDATED_AT,
  AiGatewayRoutingRuleReplaceAttributes.JSON_PROPERTY_FALLBACK_STATUS_CODES,
  AiGatewayRoutingRuleReplaceAttributes.JSON_PROPERTY_REMOVED_TARGET_IDS,
  AiGatewayRoutingRuleReplaceAttributes.JSON_PROPERTY_TIERS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AiGatewayRoutingRuleReplaceAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private JsonNullable<String> description = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_DISPLAY_NAME = "display_name";
  private JsonNullable<String> displayName = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_EXPECTED_UPDATED_AT = "expected_updated_at";
  private OffsetDateTime expectedUpdatedAt;

  public static final String JSON_PROPERTY_FALLBACK_STATUS_CODES = "fallback_status_codes";
  private JsonNullable<List<AiGatewayRoutingRuleFallbackStatusCode>> fallbackStatusCodes =
      JsonNullable.<List<AiGatewayRoutingRuleFallbackStatusCode>>undefined();

  public static final String JSON_PROPERTY_REMOVED_TARGET_IDS = "removed_target_ids";
  private List<Long> removedTargetIds = null;

  public static final String JSON_PROPERTY_TIERS = "tiers";
  private List<AiGatewayRoutingRuleTierRequest> tiers = null;

  public AiGatewayRoutingRuleReplaceAttributes description(String description) {
    this.description = JsonNullable.<String>of(description);
    return this;
  }

  /**
   * Optional description of what the routing rule is for. Up to 500 characters. Omit it or send
   * null to keep the saved description. Send an empty string to clear it.
   *
   * @return description
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getDescription() {
    return description.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getDescription_JsonNullable() {
    return description;
  }

  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  public void setDescription_JsonNullable(JsonNullable<String> description) {
    this.description = description;
  }

  public void setDescription(String description) {
    this.description = JsonNullable.<String>of(description);
  }

  public AiGatewayRoutingRuleReplaceAttributes displayName(String displayName) {
    this.displayName = JsonNullable.<String>of(displayName);
    return this;
  }

  /**
   * Optional human-readable name shown in place of the slug. Up to 100 characters on one line. Omit
   * it or send null to keep the saved display name. Send an empty string to clear it.
   *
   * @return displayName
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getDisplayName() {
    return displayName.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_DISPLAY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getDisplayName_JsonNullable() {
    return displayName;
  }

  @JsonProperty(JSON_PROPERTY_DISPLAY_NAME)
  public void setDisplayName_JsonNullable(JsonNullable<String> displayName) {
    this.displayName = displayName;
  }

  public void setDisplayName(String displayName) {
    this.displayName = JsonNullable.<String>of(displayName);
  }

  public AiGatewayRoutingRuleReplaceAttributes expectedUpdatedAt(OffsetDateTime expectedUpdatedAt) {
    this.expectedUpdatedAt = expectedUpdatedAt;
    return this;
  }

  /**
   * Saved route revision. A mismatched value returns 409 without changes.
   *
   * @return expectedUpdatedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXPECTED_UPDATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getExpectedUpdatedAt() {
    return expectedUpdatedAt;
  }

  public void setExpectedUpdatedAt(OffsetDateTime expectedUpdatedAt) {
    this.expectedUpdatedAt = expectedUpdatedAt;
  }

  public AiGatewayRoutingRuleReplaceAttributes fallbackStatusCodes(
      List<AiGatewayRoutingRuleFallbackStatusCode> fallbackStatusCodes) {
    this.fallbackStatusCodes =
        JsonNullable.<List<AiGatewayRoutingRuleFallbackStatusCode>>of(fallbackStatusCodes);
    return this;
  }

  public AiGatewayRoutingRuleReplaceAttributes addFallbackStatusCodesItem(
      AiGatewayRoutingRuleFallbackStatusCode fallbackStatusCodesItem) {
    if (this.fallbackStatusCodes == null || !this.fallbackStatusCodes.isPresent()) {
      this.fallbackStatusCodes =
          JsonNullable.<List<AiGatewayRoutingRuleFallbackStatusCode>>of(new ArrayList<>());
    }
    try {
      this.fallbackStatusCodes.get().add(fallbackStatusCodesItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * Provider statuses on which a request moves on to the rule's next target, as it does for 429 and
   * 5xx. Omit it or send null to keep the saved list. Send an empty array to restore the default
   * behavior.
   *
   * @return fallbackStatusCodes
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public List<AiGatewayRoutingRuleFallbackStatusCode> getFallbackStatusCodes() {
    return fallbackStatusCodes.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_FALLBACK_STATUS_CODES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<List<AiGatewayRoutingRuleFallbackStatusCode>>
      getFallbackStatusCodes_JsonNullable() {
    return fallbackStatusCodes;
  }

  @JsonProperty(JSON_PROPERTY_FALLBACK_STATUS_CODES)
  public void setFallbackStatusCodes_JsonNullable(
      JsonNullable<List<AiGatewayRoutingRuleFallbackStatusCode>> fallbackStatusCodes) {
    this.fallbackStatusCodes = fallbackStatusCodes;
  }

  public void setFallbackStatusCodes(
      List<AiGatewayRoutingRuleFallbackStatusCode> fallbackStatusCodes) {
    this.fallbackStatusCodes =
        JsonNullable.<List<AiGatewayRoutingRuleFallbackStatusCode>>of(fallbackStatusCodes);
  }

  public AiGatewayRoutingRuleReplaceAttributes removedTargetIds(List<Long> removedTargetIds) {
    this.removedTargetIds = removedTargetIds;
    return this;
  }

  public AiGatewayRoutingRuleReplaceAttributes addRemovedTargetIdsItem(Long removedTargetIdsItem) {
    if (this.removedTargetIds == null) {
      this.removedTargetIds = new ArrayList<>();
    }
    this.removedTargetIds.add(removedTargetIdsItem);
    return this;
  }

  /**
   * Parent-local saved occurrence IDs explicitly removed from the submitted tiers. IDs must be
   * distinct, belong to this route, and not also be retained.
   *
   * @return removedTargetIds
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REMOVED_TARGET_IDS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<Long> getRemovedTargetIds() {
    return removedTargetIds;
  }

  public void setRemovedTargetIds(List<Long> removedTargetIds) {
    this.removedTargetIds = removedTargetIds;
  }

  public AiGatewayRoutingRuleReplaceAttributes tiers(List<AiGatewayRoutingRuleTierRequest> tiers) {
    this.tiers = tiers;
    if (tiers != null) {
      for (AiGatewayRoutingRuleTierRequest item : tiers) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public AiGatewayRoutingRuleReplaceAttributes addTiersItem(
      AiGatewayRoutingRuleTierRequest tiersItem) {
    if (this.tiers == null) {
      this.tiers = new ArrayList<>();
    }
    this.tiers.add(tiersItem);
    this.unparsed |= tiersItem.unparsed;
    return this;
  }

  /**
   * Gettiers
   *
   * @return tiers
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TIERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<AiGatewayRoutingRuleTierRequest> getTiers() {
    return tiers;
  }

  public void setTiers(List<AiGatewayRoutingRuleTierRequest> tiers) {
    this.tiers = tiers;
    if (tiers != null) {
      for (AiGatewayRoutingRuleTierRequest item : tiers) {
        this.unparsed |= item.unparsed;
      }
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
   * @return AiGatewayRoutingRuleReplaceAttributes
   */
  @JsonAnySetter
  public AiGatewayRoutingRuleReplaceAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this AiGatewayRoutingRuleReplaceAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiGatewayRoutingRuleReplaceAttributes aiGatewayRoutingRuleReplaceAttributes =
        (AiGatewayRoutingRuleReplaceAttributes) o;
    return Objects.equals(this.description, aiGatewayRoutingRuleReplaceAttributes.description)
        && Objects.equals(this.displayName, aiGatewayRoutingRuleReplaceAttributes.displayName)
        && Objects.equals(
            this.expectedUpdatedAt, aiGatewayRoutingRuleReplaceAttributes.expectedUpdatedAt)
        && Objects.equals(
            this.fallbackStatusCodes, aiGatewayRoutingRuleReplaceAttributes.fallbackStatusCodes)
        && Objects.equals(
            this.removedTargetIds, aiGatewayRoutingRuleReplaceAttributes.removedTargetIds)
        && Objects.equals(this.tiers, aiGatewayRoutingRuleReplaceAttributes.tiers)
        && Objects.equals(
            this.additionalProperties, aiGatewayRoutingRuleReplaceAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        description,
        displayName,
        expectedUpdatedAt,
        fallbackStatusCodes,
        removedTargetIds,
        tiers,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiGatewayRoutingRuleReplaceAttributes {\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    displayName: ").append(toIndentedString(displayName)).append("\n");
    sb.append("    expectedUpdatedAt: ").append(toIndentedString(expectedUpdatedAt)).append("\n");
    sb.append("    fallbackStatusCodes: ")
        .append(toIndentedString(fallbackStatusCodes))
        .append("\n");
    sb.append("    removedTargetIds: ").append(toIndentedString(removedTargetIds)).append("\n");
    sb.append("    tiers: ").append(toIndentedString(tiers)).append("\n");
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

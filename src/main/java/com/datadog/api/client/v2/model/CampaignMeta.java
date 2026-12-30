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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Counts for the campaign, returned with <code>include_meta=true</code>. Counts can lag a few
 * minutes behind a change to the campaign or its rules.
 */
@JsonPropertyOrder({CampaignMeta.JSON_PROPERTY_ENTITY_COUNT, CampaignMeta.JSON_PROPERTY_RULE_COUNT})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CampaignMeta {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ENTITY_COUNT = "entity_count";
  private Long entityCount;

  public static final String JSON_PROPERTY_RULE_COUNT = "rule_count";
  private Long ruleCount;

  public CampaignMeta entityCount(Long entityCount) {
    this.entityCount = entityCount;
    return this;
  }

  /**
   * The number of entities in the campaign.
   *
   * @return entityCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENTITY_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getEntityCount() {
    return entityCount;
  }

  public void setEntityCount(Long entityCount) {
    this.entityCount = entityCount;
  }

  public CampaignMeta ruleCount(Long ruleCount) {
    this.ruleCount = ruleCount;
    return this;
  }

  /**
   * The number of rules in the campaign.
   *
   * @return ruleCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RULE_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getRuleCount() {
    return ruleCount;
  }

  public void setRuleCount(Long ruleCount) {
    this.ruleCount = ruleCount;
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
   * @return CampaignMeta
   */
  @JsonAnySetter
  public CampaignMeta putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CampaignMeta object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CampaignMeta campaignMeta = (CampaignMeta) o;
    return Objects.equals(this.entityCount, campaignMeta.entityCount)
        && Objects.equals(this.ruleCount, campaignMeta.ruleCount)
        && Objects.equals(this.additionalProperties, campaignMeta.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(entityCount, ruleCount, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CampaignMeta {\n");
    sb.append("    entityCount: ").append(toIndentedString(entityCount)).append("\n");
    sb.append("    ruleCount: ").append(toIndentedString(ruleCount)).append("\n");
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

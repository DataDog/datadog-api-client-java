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

/** Resources related to a campaign. */
@JsonPropertyOrder({
  CampaignRelationships.JSON_PROPERTY_CAMPAIGN_SCORE,
  CampaignRelationships.JSON_PROPERTY_POLICY_SCOPE,
  CampaignRelationships.JSON_PROPERTY_RULE_SCORES,
  CampaignRelationships.JSON_PROPERTY_RULES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CampaignRelationships {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CAMPAIGN_SCORE = "campaign_score";
  private CampaignRelationshipScore campaignScore;

  public static final String JSON_PROPERTY_POLICY_SCOPE = "policy_scope";
  private CampaignRelationshipPolicyScope policyScope;

  public static final String JSON_PROPERTY_RULE_SCORES = "rule_scores";
  private CampaignRelationshipScores ruleScores;

  public static final String JSON_PROPERTY_RULES = "rules";
  private CampaignRelationshipRules rules;

  public CampaignRelationships campaignScore(CampaignRelationshipScore campaignScore) {
    this.campaignScore = campaignScore;
    this.unparsed |= campaignScore.unparsed;
    return this;
  }

  /**
   * The score of the campaign, returned with <code>include=scores</code>. The resource is in <code>
   * included</code>.
   *
   * @return campaignScore
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CAMPAIGN_SCORE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CampaignRelationshipScore getCampaignScore() {
    return campaignScore;
  }

  public void setCampaignScore(CampaignRelationshipScore campaignScore) {
    this.campaignScore = campaignScore;
    if (campaignScore != null) {
      this.unparsed |= campaignScore.unparsed;
    }
  }

  public CampaignRelationships policyScope(CampaignRelationshipPolicyScope policyScope) {
    this.policyScope = policyScope;
    this.unparsed |= policyScope.unparsed;
    return this;
  }

  /**
   * The policy scope of the campaign, set when the campaign has a scope. The resource is in <code>
   * included</code>.
   *
   * @return policyScope
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_POLICY_SCOPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CampaignRelationshipPolicyScope getPolicyScope() {
    return policyScope;
  }

  public void setPolicyScope(CampaignRelationshipPolicyScope policyScope) {
    this.policyScope = policyScope;
    if (policyScope != null) {
      this.unparsed |= policyScope.unparsed;
    }
  }

  public CampaignRelationships ruleScores(CampaignRelationshipScores ruleScores) {
    this.ruleScores = ruleScores;
    this.unparsed |= ruleScores.unparsed;
    return this;
  }

  /**
   * The score of each rule of the campaign that has one, returned with <code>include=scores</code>.
   * The resources are in <code>included</code>.
   *
   * @return ruleScores
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RULE_SCORES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CampaignRelationshipScores getRuleScores() {
    return ruleScores;
  }

  public void setRuleScores(CampaignRelationshipScores ruleScores) {
    this.ruleScores = ruleScores;
    if (ruleScores != null) {
      this.unparsed |= ruleScores.unparsed;
    }
  }

  public CampaignRelationships rules(CampaignRelationshipRules rules) {
    this.rules = rules;
    this.unparsed |= rules.unparsed;
    return this;
  }

  /**
   * The rules of the campaign.
   *
   * @return rules
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RULES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CampaignRelationshipRules getRules() {
    return rules;
  }

  public void setRules(CampaignRelationshipRules rules) {
    this.rules = rules;
    if (rules != null) {
      this.unparsed |= rules.unparsed;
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
   * @return CampaignRelationships
   */
  @JsonAnySetter
  public CampaignRelationships putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CampaignRelationships object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CampaignRelationships campaignRelationships = (CampaignRelationships) o;
    return Objects.equals(this.campaignScore, campaignRelationships.campaignScore)
        && Objects.equals(this.policyScope, campaignRelationships.policyScope)
        && Objects.equals(this.ruleScores, campaignRelationships.ruleScores)
        && Objects.equals(this.rules, campaignRelationships.rules)
        && Objects.equals(this.additionalProperties, campaignRelationships.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(campaignScore, policyScope, ruleScores, rules, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CampaignRelationships {\n");
    sb.append("    campaignScore: ").append(toIndentedString(campaignScore)).append("\n");
    sb.append("    policyScope: ").append(toIndentedString(policyScope)).append("\n");
    sb.append("    ruleScores: ").append(toIndentedString(ruleScores)).append("\n");
    sb.append("    rules: ").append(toIndentedString(rules)).append("\n");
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

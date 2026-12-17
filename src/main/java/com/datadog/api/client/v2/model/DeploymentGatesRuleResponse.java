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

/** The result of a single rule evaluation. */
@JsonPropertyOrder({
  DeploymentGatesRuleResponse.JSON_PROPERTY_DRY_RUN,
  DeploymentGatesRuleResponse.JSON_PROPERTY_EVIDENCE,
  DeploymentGatesRuleResponse.JSON_PROPERTY_NAME,
  DeploymentGatesRuleResponse.JSON_PROPERTY_REASON,
  DeploymentGatesRuleResponse.JSON_PROPERTY_RECOMMENDATION,
  DeploymentGatesRuleResponse.JSON_PROPERTY_RELEVANT_SIGNALS,
  DeploymentGatesRuleResponse.JSON_PROPERTY_ROOT_CAUSE,
  DeploymentGatesRuleResponse.JSON_PROPERTY_STATUS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class DeploymentGatesRuleResponse {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DRY_RUN = "dry_run";
  private Boolean dryRun;

  public static final String JSON_PROPERTY_EVIDENCE = "evidence";
  private List<DeploymentGateRuleFailureEvidence> evidence = null;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_REASON = "reason";
  private String reason;

  public static final String JSON_PROPERTY_RECOMMENDATION = "recommendation";
  private DeploymentGatesRuleRecommendation recommendation;

  public static final String JSON_PROPERTY_RELEVANT_SIGNALS = "relevant_signals";
  private List<String> relevantSignals = null;

  public static final String JSON_PROPERTY_ROOT_CAUSE = "root_cause";
  private List<DeploymentGatesRuleRootCause> rootCause = null;

  public static final String JSON_PROPERTY_STATUS = "status";
  private DeploymentGatesEvaluationResultResponseAttributesGateStatus status;

  public DeploymentGatesRuleResponse dryRun(Boolean dryRun) {
    this.dryRun = dryRun;
    return this;
  }

  /**
   * Whether this rule was evaluated in dry-run mode.
   *
   * @return dryRun
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DRY_RUN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getDryRun() {
    return dryRun;
  }

  public void setDryRun(Boolean dryRun) {
    this.dryRun = dryRun;
  }

  public DeploymentGatesRuleResponse evidence(List<DeploymentGateRuleFailureEvidence> evidence) {
    this.evidence = evidence;
    if (evidence != null) {
      for (DeploymentGateRuleFailureEvidence item : evidence) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public DeploymentGatesRuleResponse addEvidenceItem(
      DeploymentGateRuleFailureEvidence evidenceItem) {
    if (this.evidence == null) {
      this.evidence = new ArrayList<>();
    }
    this.evidence.add(evidenceItem);
    this.unparsed |= evidenceItem.unparsed;
    return this;
  }

  /**
   * Supporting evidence items for a Bits Deployment Analysis rule failure.
   *
   * @return evidence
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EVIDENCE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<DeploymentGateRuleFailureEvidence> getEvidence() {
    return evidence;
  }

  public void setEvidence(List<DeploymentGateRuleFailureEvidence> evidence) {
    this.evidence = evidence;
    if (evidence != null) {
      for (DeploymentGateRuleFailureEvidence item : evidence) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public DeploymentGatesRuleResponse name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the rule.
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

  public DeploymentGatesRuleResponse reason(String reason) {
    this.reason = reason;
    return this;
  }

  /**
   * The reason for the rule result, if applicable.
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

  public DeploymentGatesRuleResponse recommendation(
      DeploymentGatesRuleRecommendation recommendation) {
    this.recommendation = recommendation;
    this.unparsed |= recommendation.unparsed;
    return this;
  }

  /**
   * The follow-up action suggested for a failed Bits Deployment Analysis rule. Only set when a Bits
   * Deployment Analysis rule fails, including in dry-run mode. Recommendations from dry-run rules
   * or gates are informational; check both the rule-level and gate-level <code>dry_run</code> flags
   * before acting on the action.
   *
   * @return recommendation
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RECOMMENDATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public DeploymentGatesRuleRecommendation getRecommendation() {
    return recommendation;
  }

  public void setRecommendation(DeploymentGatesRuleRecommendation recommendation) {
    this.recommendation = recommendation;
    if (recommendation != null) {
      this.unparsed |= recommendation.unparsed;
    }
  }

  public DeploymentGatesRuleResponse relevantSignals(List<String> relevantSignals) {
    this.relevantSignals = relevantSignals;
    return this;
  }

  public DeploymentGatesRuleResponse addRelevantSignalsItem(String relevantSignalsItem) {
    if (this.relevantSignals == null) {
      this.relevantSignals = new ArrayList<>();
    }
    this.relevantSignals.add(relevantSignalsItem);
    return this;
  }

  /**
   * Summaries of the signals that Bits Deployment Analysis found relevant to the rule evaluation.
   *
   * @return relevantSignals
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RELEVANT_SIGNALS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getRelevantSignals() {
    return relevantSignals;
  }

  public void setRelevantSignals(List<String> relevantSignals) {
    this.relevantSignals = relevantSignals;
  }

  public DeploymentGatesRuleResponse rootCause(List<DeploymentGatesRuleRootCause> rootCause) {
    this.rootCause = rootCause;
    if (rootCause != null) {
      for (DeploymentGatesRuleRootCause item : rootCause) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public DeploymentGatesRuleResponse addRootCauseItem(DeploymentGatesRuleRootCause rootCauseItem) {
    if (this.rootCause == null) {
      this.rootCause = new ArrayList<>();
    }
    this.rootCause.add(rootCauseItem);
    this.unparsed |= rootCauseItem.unparsed;
    return this;
  }

  /**
   * The causes of a failed Bits Deployment Analysis rule, as attributed by the evaluation. Only set
   * when a Bits Deployment Analysis rule fails and names at least one cause.
   *
   * @return rootCause
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ROOT_CAUSE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<DeploymentGatesRuleRootCause> getRootCause() {
    return rootCause;
  }

  public void setRootCause(List<DeploymentGatesRuleRootCause> rootCause) {
    this.rootCause = rootCause;
    if (rootCause != null) {
      for (DeploymentGatesRuleRootCause item : rootCause) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public DeploymentGatesRuleResponse status(
      DeploymentGatesEvaluationResultResponseAttributesGateStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * The recorded result of a gate or rule evaluation. - <code>in_progress</code>: The evaluation is
   * still running. - <code>pass</code>: All rules passed successfully. - <code>fail</code>: One or
   * more rules did not pass.
   *
   * @return status
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public DeploymentGatesEvaluationResultResponseAttributesGateStatus getStatus() {
    return status;
  }

  public void setStatus(DeploymentGatesEvaluationResultResponseAttributesGateStatus status) {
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
   * @return DeploymentGatesRuleResponse
   */
  @JsonAnySetter
  public DeploymentGatesRuleResponse putAdditionalProperty(String key, Object value) {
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

  /** Return true if this DeploymentGatesRuleResponse object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DeploymentGatesRuleResponse deploymentGatesRuleResponse = (DeploymentGatesRuleResponse) o;
    return Objects.equals(this.dryRun, deploymentGatesRuleResponse.dryRun)
        && Objects.equals(this.evidence, deploymentGatesRuleResponse.evidence)
        && Objects.equals(this.name, deploymentGatesRuleResponse.name)
        && Objects.equals(this.reason, deploymentGatesRuleResponse.reason)
        && Objects.equals(this.recommendation, deploymentGatesRuleResponse.recommendation)
        && Objects.equals(this.relevantSignals, deploymentGatesRuleResponse.relevantSignals)
        && Objects.equals(this.rootCause, deploymentGatesRuleResponse.rootCause)
        && Objects.equals(this.status, deploymentGatesRuleResponse.status)
        && Objects.equals(
            this.additionalProperties, deploymentGatesRuleResponse.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        dryRun,
        evidence,
        name,
        reason,
        recommendation,
        relevantSignals,
        rootCause,
        status,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DeploymentGatesRuleResponse {\n");
    sb.append("    dryRun: ").append(toIndentedString(dryRun)).append("\n");
    sb.append("    evidence: ").append(toIndentedString(evidence)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
    sb.append("    recommendation: ").append(toIndentedString(recommendation)).append("\n");
    sb.append("    relevantSignals: ").append(toIndentedString(relevantSignals)).append("\n");
    sb.append("    rootCause: ").append(toIndentedString(rootCause)).append("\n");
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

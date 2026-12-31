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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Attributes for using <code>verdict</code> to create feedback on a deployment gate evaluation or
 * one of its rule evaluations.
 */
@JsonPropertyOrder({
  CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.JSON_PROPERTY_COMMENT,
  CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.JSON_PROPERTY_NOTIFICATION_KIND,
  CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.JSON_PROPERTY_RULE_EVALUATION_ID,
  CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.JSON_PROPERTY_VERDICT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMMENT = "comment";
  private String comment;

  public static final String JSON_PROPERTY_NOTIFICATION_KIND = "notification_kind";
  private DeploymentGateFeedbackNotificationKind notificationKind;

  public static final String JSON_PROPERTY_RULE_EVALUATION_ID = "rule_evaluation_id";
  private UUID ruleEvaluationId;

  public static final String JSON_PROPERTY_VERDICT = "verdict";
  private DeploymentGateFeedbackVerdict verdict;

  public CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes() {}

  @JsonCreator
  public CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_VERDICT)
          DeploymentGateFeedbackVerdict verdict) {
    this.verdict = verdict;
    this.unparsed |= !verdict.isValid();
  }

  public CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes comment(String comment) {
    this.comment = comment;
    return this;
  }

  /**
   * Optional free-text explanation for the verdict. The comment must be 2000 characters or fewer
   * and must not contain NUL characters.
   *
   * @return comment
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COMMENT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getComment() {
    return comment;
  }

  public void setComment(String comment) {
    this.comment = comment;
  }

  public CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes notificationKind(
      DeploymentGateFeedbackNotificationKind notificationKind) {
    this.notificationKind = notificationKind;
    this.unparsed |= !notificationKind.isValid();
    return this;
  }

  /**
   * Notification context associated with the feedback. - <code>blocking</code>: A blocking gate
   * evaluation failure. - <code>dry_run</code>: A gate evaluated in dry-run mode. - <code>shadow
   * </code>: A shadow rule evaluation. - <code>dry_run_rule_failure</code>: A dry-run rule failure
   * on an evaluation where the gate itself did not fail.
   *
   * @return notificationKind
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NOTIFICATION_KIND)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public DeploymentGateFeedbackNotificationKind getNotificationKind() {
    return notificationKind;
  }

  public void setNotificationKind(DeploymentGateFeedbackNotificationKind notificationKind) {
    if (!notificationKind.isValid()) {
      this.unparsed = true;
    }
    this.notificationKind = notificationKind;
  }

  public CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes ruleEvaluationId(
      UUID ruleEvaluationId) {
    this.ruleEvaluationId = ruleEvaluationId;
    return this;
  }

  /**
   * Rule evaluation UUID belonging to the gate evaluation. Omit for gate-level feedback.
   *
   * @return ruleEvaluationId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RULE_EVALUATION_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getRuleEvaluationId() {
    return ruleEvaluationId;
  }

  public void setRuleEvaluationId(UUID ruleEvaluationId) {
    this.ruleEvaluationId = ruleEvaluationId;
  }

  public CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes verdict(
      DeploymentGateFeedbackVerdict verdict) {
    this.verdict = verdict;
    this.unparsed |= !verdict.isValid();
    return this;
  }

  /**
   * User verdict on whether the gate or rule evaluation outcome was correct. - <code>correct</code>
   * : The evaluation outcome was accurate. - <code>incorrect</code>: The evaluation outcome was
   * wrong (for example, a false positive or false negative).
   *
   * @return verdict
   */
  @JsonProperty(JSON_PROPERTY_VERDICT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public DeploymentGateFeedbackVerdict getVerdict() {
    return verdict;
  }

  public void setVerdict(DeploymentGateFeedbackVerdict verdict) {
    if (!verdict.isValid()) {
      this.unparsed = true;
    }
    this.verdict = verdict;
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
   * @return CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes
   */
  @JsonAnySetter
  public CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes putAdditionalProperty(
      String key, Object value) {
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

  /**
   * Return true if this CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes object is equal
   * to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes
        createDeploymentGateEvaluationFeedbackWithVerdictAttributes =
            (CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes) o;
    return Objects.equals(
            this.comment, createDeploymentGateEvaluationFeedbackWithVerdictAttributes.comment)
        && Objects.equals(
            this.notificationKind,
            createDeploymentGateEvaluationFeedbackWithVerdictAttributes.notificationKind)
        && Objects.equals(
            this.ruleEvaluationId,
            createDeploymentGateEvaluationFeedbackWithVerdictAttributes.ruleEvaluationId)
        && Objects.equals(
            this.verdict, createDeploymentGateEvaluationFeedbackWithVerdictAttributes.verdict)
        && Objects.equals(
            this.additionalProperties,
            createDeploymentGateEvaluationFeedbackWithVerdictAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(comment, notificationKind, ruleEvaluationId, verdict, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes {\n");
    sb.append("    comment: ").append(toIndentedString(comment)).append("\n");
    sb.append("    notificationKind: ").append(toIndentedString(notificationKind)).append("\n");
    sb.append("    ruleEvaluationId: ").append(toIndentedString(ruleEvaluationId)).append("\n");
    sb.append("    verdict: ").append(toIndentedString(verdict)).append("\n");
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

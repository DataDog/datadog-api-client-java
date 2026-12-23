/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;
import java.util.UUID;

/**
 * Attributes for using the legacy <code>feedback</code> field to create feedback on a deployment
 * gate evaluation or one of its rule evaluations.
 */
@JsonPropertyOrder({
  CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.JSON_PROPERTY_COMMENT,
  CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.JSON_PROPERTY_FEEDBACK,
  CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.JSON_PROPERTY_NOTIFICATION_KIND,
  CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.JSON_PROPERTY_RULE_EVALUATION_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMMENT = "comment";
  private String comment;

  public static final String JSON_PROPERTY_FEEDBACK = "feedback";
  private DeploymentGateFeedbackLegacyValue feedback;

  public static final String JSON_PROPERTY_NOTIFICATION_KIND = "notification_kind";
  private DeploymentGateFeedbackNotificationKind notificationKind;

  public static final String JSON_PROPERTY_RULE_EVALUATION_ID = "rule_evaluation_id";
  private UUID ruleEvaluationId;

  public CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes() {}

  @JsonCreator
  public CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_FEEDBACK)
          DeploymentGateFeedbackLegacyValue feedback) {
    this.feedback = feedback;
    this.unparsed |= !feedback.isValid();
  }

  public CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes comment(String comment) {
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

  public CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes feedback(
      DeploymentGateFeedbackLegacyValue feedback) {
    this.feedback = feedback;
    this.unparsed |= !feedback.isValid();
    return this;
  }

  /**
   * Legacy feedback alias accepted when <code>verdict</code> is omitted. - <code>accurate</code>:
   * Maps to <code>correct</code>. - <code>false_positive</code>: Maps to <code>incorrect</code>.
   *
   * @return feedback
   */
  @JsonProperty(JSON_PROPERTY_FEEDBACK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public DeploymentGateFeedbackLegacyValue getFeedback() {
    return feedback;
  }

  public void setFeedback(DeploymentGateFeedbackLegacyValue feedback) {
    if (!feedback.isValid()) {
      this.unparsed = true;
    }
    this.feedback = feedback;
  }

  public CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes notificationKind(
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

  public CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes ruleEvaluationId(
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

  /**
   * Return true if this CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes object is equal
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
    CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes
        createDeploymentGateEvaluationFeedbackWithLegacyAttributes =
            (CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes) o;
    return Objects.equals(
            this.comment, createDeploymentGateEvaluationFeedbackWithLegacyAttributes.comment)
        && Objects.equals(
            this.feedback, createDeploymentGateEvaluationFeedbackWithLegacyAttributes.feedback)
        && Objects.equals(
            this.notificationKind,
            createDeploymentGateEvaluationFeedbackWithLegacyAttributes.notificationKind)
        && Objects.equals(
            this.ruleEvaluationId,
            createDeploymentGateEvaluationFeedbackWithLegacyAttributes.ruleEvaluationId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(comment, feedback, notificationKind, ruleEvaluationId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes {\n");
    sb.append("    comment: ").append(toIndentedString(comment)).append("\n");
    sb.append("    feedback: ").append(toIndentedString(feedback)).append("\n");
    sb.append("    notificationKind: ").append(toIndentedString(notificationKind)).append("\n");
    sb.append("    ruleEvaluationId: ").append(toIndentedString(ruleEvaluationId)).append("\n");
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

/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;
import org.openapitools.jackson.nullable.JsonNullable;

/**
 * Attributes for updating existing deployment gate evaluation feedback. At least one of <code>
 * verdict</code> (or legacy <code>feedback</code>) or <code>comment</code> must be provided.
 */
@JsonPropertyOrder({
  UpdateDeploymentGateEvaluationFeedbackAttributes.JSON_PROPERTY_COMMENT,
  UpdateDeploymentGateEvaluationFeedbackAttributes.JSON_PROPERTY_FEEDBACK,
  UpdateDeploymentGateEvaluationFeedbackAttributes.JSON_PROPERTY_VERDICT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class UpdateDeploymentGateEvaluationFeedbackAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMMENT = "comment";
  private JsonNullable<String> comment = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_FEEDBACK = "feedback";
  private DeploymentGateFeedbackLegacyValue feedback;

  public static final String JSON_PROPERTY_VERDICT = "verdict";
  private DeploymentGateFeedbackVerdict verdict;

  public UpdateDeploymentGateEvaluationFeedbackAttributes comment(String comment) {
    this.comment = JsonNullable.<String>of(comment);
    return this;
  }

  /**
   * Updated free-text comment. The comment must be 2000 characters or fewer and must not contain
   * NUL characters. Pass an empty string to clear the existing comment. Omit the field or pass
   * <code>null</code> to leave the comment unchanged.
   *
   * @return comment
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getComment() {
    return comment.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_COMMENT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getComment_JsonNullable() {
    return comment;
  }

  @JsonProperty(JSON_PROPERTY_COMMENT)
  public void setComment_JsonNullable(JsonNullable<String> comment) {
    this.comment = comment;
  }

  public void setComment(String comment) {
    this.comment = JsonNullable.<String>of(comment);
  }

  public UpdateDeploymentGateEvaluationFeedbackAttributes feedback(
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
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FEEDBACK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public DeploymentGateFeedbackLegacyValue getFeedback() {
    return feedback;
  }

  public void setFeedback(DeploymentGateFeedbackLegacyValue feedback) {
    if (!feedback.isValid()) {
      this.unparsed = true;
    }
    this.feedback = feedback;
  }

  public UpdateDeploymentGateEvaluationFeedbackAttributes verdict(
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
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VERDICT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public DeploymentGateFeedbackVerdict getVerdict() {
    return verdict;
  }

  public void setVerdict(DeploymentGateFeedbackVerdict verdict) {
    if (!verdict.isValid()) {
      this.unparsed = true;
    }
    this.verdict = verdict;
  }

  /** Return true if this UpdateDeploymentGateEvaluationFeedbackAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UpdateDeploymentGateEvaluationFeedbackAttributes
        updateDeploymentGateEvaluationFeedbackAttributes =
            (UpdateDeploymentGateEvaluationFeedbackAttributes) o;
    return Objects.equals(this.comment, updateDeploymentGateEvaluationFeedbackAttributes.comment)
        && Objects.equals(this.feedback, updateDeploymentGateEvaluationFeedbackAttributes.feedback)
        && Objects.equals(this.verdict, updateDeploymentGateEvaluationFeedbackAttributes.verdict);
  }

  @Override
  public int hashCode() {
    return Objects.hash(comment, feedback, verdict);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UpdateDeploymentGateEvaluationFeedbackAttributes {\n");
    sb.append("    comment: ").append(toIndentedString(comment)).append("\n");
    sb.append("    feedback: ").append(toIndentedString(feedback)).append("\n");
    sb.append("    verdict: ").append(toIndentedString(verdict)).append("\n");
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

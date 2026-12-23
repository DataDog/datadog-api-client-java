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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** Attributes of a deployment gate evaluation feedback record. */
@JsonPropertyOrder({
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_CLASSIFICATION,
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_COMMENT,
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_DRY_RUN,
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_ENV,
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_GATE_EVALUATION_ID,
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_GATE_ID,
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_IS_OWN,
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_NOTIFICATION_KIND,
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_OUTCOME_STATUS,
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_RESPONDED_AT,
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_RESPONDER_UUID,
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_RULE_EVALUATION_ID,
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_RULE_ID,
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_RULE_TYPE,
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_SERVICE,
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_UPDATED_AT,
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_VERDICT,
  DeploymentGateFeedbackAttributes.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class DeploymentGateFeedbackAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CLASSIFICATION = "classification";
  private String classification;

  public static final String JSON_PROPERTY_COMMENT = "comment";
  private String comment;

  public static final String JSON_PROPERTY_DRY_RUN = "dry_run";
  private Boolean dryRun;

  public static final String JSON_PROPERTY_ENV = "env";
  private String env;

  public static final String JSON_PROPERTY_GATE_EVALUATION_ID = "gate_evaluation_id";
  private UUID gateEvaluationId;

  public static final String JSON_PROPERTY_GATE_ID = "gate_id";
  private UUID gateId;

  public static final String JSON_PROPERTY_IS_OWN = "is_own";
  private Boolean isOwn;

  public static final String JSON_PROPERTY_NOTIFICATION_KIND = "notification_kind";
  private DeploymentGateFeedbackNotificationKind notificationKind;

  public static final String JSON_PROPERTY_OUTCOME_STATUS = "outcome_status";
  private String outcomeStatus;

  public static final String JSON_PROPERTY_RESPONDED_AT = "responded_at";
  private OffsetDateTime respondedAt;

  public static final String JSON_PROPERTY_RESPONDER_UUID = "responder_uuid";
  private UUID responderUuid;

  public static final String JSON_PROPERTY_RULE_EVALUATION_ID = "rule_evaluation_id";
  private UUID ruleEvaluationId;

  public static final String JSON_PROPERTY_RULE_ID = "rule_id";
  private UUID ruleId;

  public static final String JSON_PROPERTY_RULE_TYPE = "rule_type";
  private String ruleType;

  public static final String JSON_PROPERTY_SERVICE = "service";
  private String service;

  public static final String JSON_PROPERTY_UPDATED_AT = "updated_at";
  private OffsetDateTime updatedAt;

  public static final String JSON_PROPERTY_VERDICT = "verdict";
  private DeploymentGateFeedbackVerdict verdict;

  public static final String JSON_PROPERTY_VERSION = "version";
  private String version;

  public DeploymentGateFeedbackAttributes() {}

  @JsonCreator
  public DeploymentGateFeedbackAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CLASSIFICATION) String classification,
      @JsonProperty(required = true, value = JSON_PROPERTY_COMMENT) String comment,
      @JsonProperty(required = true, value = JSON_PROPERTY_DRY_RUN) Boolean dryRun,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENV) String env,
      @JsonProperty(required = true, value = JSON_PROPERTY_GATE_EVALUATION_ID)
          UUID gateEvaluationId,
      @JsonProperty(required = true, value = JSON_PROPERTY_GATE_ID) UUID gateId,
      @JsonProperty(required = true, value = JSON_PROPERTY_IS_OWN) Boolean isOwn,
      @JsonProperty(required = true, value = JSON_PROPERTY_NOTIFICATION_KIND)
          DeploymentGateFeedbackNotificationKind notificationKind,
      @JsonProperty(required = true, value = JSON_PROPERTY_OUTCOME_STATUS) String outcomeStatus,
      @JsonProperty(required = true, value = JSON_PROPERTY_RESPONDED_AT) OffsetDateTime respondedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_RESPONDER_UUID) UUID responderUuid,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE_EVALUATION_ID)
          UUID ruleEvaluationId,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE_ID) UUID ruleId,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE_TYPE) String ruleType,
      @JsonProperty(required = true, value = JSON_PROPERTY_SERVICE) String service,
      @JsonProperty(required = true, value = JSON_PROPERTY_UPDATED_AT) OffsetDateTime updatedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERDICT)
          DeploymentGateFeedbackVerdict verdict,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERSION) String version) {
    this.classification = classification;
    this.comment = comment;
    this.dryRun = dryRun;
    this.env = env;
    this.gateEvaluationId = gateEvaluationId;
    this.gateId = gateId;
    if (gateId != null) {}
    this.isOwn = isOwn;
    this.notificationKind = notificationKind;
    this.unparsed |= !notificationKind.isValid();
    this.outcomeStatus = outcomeStatus;
    this.respondedAt = respondedAt;
    this.responderUuid = responderUuid;
    this.ruleEvaluationId = ruleEvaluationId;
    if (ruleEvaluationId != null) {}
    this.ruleId = ruleId;
    if (ruleId != null) {}
    this.ruleType = ruleType;
    this.service = service;
    this.updatedAt = updatedAt;
    if (updatedAt != null) {}
    this.verdict = verdict;
    this.unparsed |= !verdict.isValid();
    this.version = version;
  }

  public DeploymentGateFeedbackAttributes classification(String classification) {
    this.classification = classification;
    return this;
  }

  /**
   * Derived classification from the outcome and verdict (<code>true_positive</code>, <code>
   * false_positive</code>, <code>true_negative</code>, or <code>false_negative</code>). Empty on
   * legacy records without an outcome snapshot.
   *
   * @return classification
   */
  @JsonProperty(JSON_PROPERTY_CLASSIFICATION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getClassification() {
    return classification;
  }

  public void setClassification(String classification) {
    this.classification = classification;
  }

  public DeploymentGateFeedbackAttributes comment(String comment) {
    this.comment = comment;
    return this;
  }

  /**
   * Free-text comment provided with the feedback. Empty when no comment was supplied.
   *
   * @return comment
   */
  @JsonProperty(JSON_PROPERTY_COMMENT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getComment() {
    return comment;
  }

  public void setComment(String comment) {
    this.comment = comment;
  }

  public DeploymentGateFeedbackAttributes dryRun(Boolean dryRun) {
    this.dryRun = dryRun;
    return this;
  }

  /**
   * Whether the evaluated gate or rule was running in dry-run mode.
   *
   * @return dryRun
   */
  @JsonProperty(JSON_PROPERTY_DRY_RUN)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getDryRun() {
    return dryRun;
  }

  public void setDryRun(Boolean dryRun) {
    this.dryRun = dryRun;
  }

  public DeploymentGateFeedbackAttributes env(String env) {
    this.env = env;
    return this;
  }

  /**
   * Environment evaluated by the deployment gate.
   *
   * @return env
   */
  @JsonProperty(JSON_PROPERTY_ENV)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getEnv() {
    return env;
  }

  public void setEnv(String env) {
    this.env = env;
  }

  public DeploymentGateFeedbackAttributes gateEvaluationId(UUID gateEvaluationId) {
    this.gateEvaluationId = gateEvaluationId;
    return this;
  }

  /**
   * Gate evaluation UUID that this feedback targets.
   *
   * @return gateEvaluationId
   */
  @JsonProperty(JSON_PROPERTY_GATE_EVALUATION_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getGateEvaluationId() {
    return gateEvaluationId;
  }

  public void setGateEvaluationId(UUID gateEvaluationId) {
    this.gateEvaluationId = gateEvaluationId;
  }

  public DeploymentGateFeedbackAttributes gateId(UUID gateId) {
    this.gateId = gateId;
    if (gateId != null) {}
    return this;
  }

  /**
   * Configured deployment gate UUID. Null for just-in-time evaluations.
   *
   * @return gateId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_GATE_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getGateId() {
    return gateId;
  }

  public void setGateId(UUID gateId) {
    this.gateId = gateId;
  }

  public DeploymentGateFeedbackAttributes isOwn(Boolean isOwn) {
    this.isOwn = isOwn;
    return this;
  }

  /**
   * Whether the feedback was submitted by the authenticated user. Only the author can edit their
   * feedback.
   *
   * @return isOwn
   */
  @JsonProperty(JSON_PROPERTY_IS_OWN)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsOwn() {
    return isOwn;
  }

  public void setIsOwn(Boolean isOwn) {
    this.isOwn = isOwn;
  }

  public DeploymentGateFeedbackAttributes notificationKind(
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
  @JsonProperty(JSON_PROPERTY_NOTIFICATION_KIND)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public DeploymentGateFeedbackNotificationKind getNotificationKind() {
    return notificationKind;
  }

  public void setNotificationKind(DeploymentGateFeedbackNotificationKind notificationKind) {
    if (!notificationKind.isValid()) {
      this.unparsed = true;
    }
    this.notificationKind = notificationKind;
  }

  public DeploymentGateFeedbackAttributes outcomeStatus(String outcomeStatus) {
    this.outcomeStatus = outcomeStatus;
    return this;
  }

  /**
   * Recorded evaluation outcome at the time of feedback (<code>pass</code> or <code>fail</code>, or
   * empty on legacy records without an outcome snapshot).
   *
   * @return outcomeStatus
   */
  @JsonProperty(JSON_PROPERTY_OUTCOME_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getOutcomeStatus() {
    return outcomeStatus;
  }

  public void setOutcomeStatus(String outcomeStatus) {
    this.outcomeStatus = outcomeStatus;
  }

  public DeploymentGateFeedbackAttributes respondedAt(OffsetDateTime respondedAt) {
    this.respondedAt = respondedAt;
    return this;
  }

  /**
   * Timestamp when the feedback was created.
   *
   * @return respondedAt
   */
  @JsonProperty(JSON_PROPERTY_RESPONDED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getRespondedAt() {
    return respondedAt;
  }

  public void setRespondedAt(OffsetDateTime respondedAt) {
    this.respondedAt = respondedAt;
  }

  public DeploymentGateFeedbackAttributes responderUuid(UUID responderUuid) {
    this.responderUuid = responderUuid;
    return this;
  }

  /**
   * UUID of the Datadog user who submitted the feedback.
   *
   * @return responderUuid
   */
  @JsonProperty(JSON_PROPERTY_RESPONDER_UUID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getResponderUuid() {
    return responderUuid;
  }

  public void setResponderUuid(UUID responderUuid) {
    this.responderUuid = responderUuid;
  }

  public DeploymentGateFeedbackAttributes ruleEvaluationId(UUID ruleEvaluationId) {
    this.ruleEvaluationId = ruleEvaluationId;
    if (ruleEvaluationId != null) {}
    return this;
  }

  /**
   * Rule evaluation UUID for per-rule feedback. Null for gate-level feedback.
   *
   * @return ruleEvaluationId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RULE_EVALUATION_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getRuleEvaluationId() {
    return ruleEvaluationId;
  }

  public void setRuleEvaluationId(UUID ruleEvaluationId) {
    this.ruleEvaluationId = ruleEvaluationId;
  }

  public DeploymentGateFeedbackAttributes ruleId(UUID ruleId) {
    this.ruleId = ruleId;
    if (ruleId != null) {}
    return this;
  }

  /**
   * Configured deployment rule UUID. Null for gate-level feedback or just-in-time rule evaluations.
   *
   * @return ruleId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RULE_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getRuleId() {
    return ruleId;
  }

  public void setRuleId(UUID ruleId) {
    this.ruleId = ruleId;
  }

  public DeploymentGateFeedbackAttributes ruleType(String ruleType) {
    this.ruleType = ruleType;
    return this;
  }

  /**
   * Rule type for per-rule feedback (for example, <code>monitor</code>, <code>
   * faulty_deployment_detection</code>, or <code>bits_deployment_analysis</code>). Empty for
   * gate-level feedback.
   *
   * @return ruleType
   */
  @JsonProperty(JSON_PROPERTY_RULE_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRuleType() {
    return ruleType;
  }

  public void setRuleType(String ruleType) {
    this.ruleType = ruleType;
  }

  public DeploymentGateFeedbackAttributes service(String service) {
    this.service = service;
    return this;
  }

  /**
   * Service evaluated by the deployment gate.
   *
   * @return service
   */
  @JsonProperty(JSON_PROPERTY_SERVICE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getService() {
    return service;
  }

  public void setService(String service) {
    this.service = service;
  }

  public DeploymentGateFeedbackAttributes updatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
    if (updatedAt != null) {}
    return this;
  }

  /**
   * Timestamp when the feedback was last updated. Null if never updated.
   *
   * @return updatedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UPDATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }

  public DeploymentGateFeedbackAttributes verdict(DeploymentGateFeedbackVerdict verdict) {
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

  public DeploymentGateFeedbackAttributes version(String version) {
    this.version = version;
    return this;
  }

  /**
   * Evaluated deployment version. Empty when no version was provided.
   *
   * @return version
   */
  @JsonProperty(JSON_PROPERTY_VERSION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getVersion() {
    return version;
  }

  public void setVersion(String version) {
    this.version = version;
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
   * @return DeploymentGateFeedbackAttributes
   */
  @JsonAnySetter
  public DeploymentGateFeedbackAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this DeploymentGateFeedbackAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DeploymentGateFeedbackAttributes deploymentGateFeedbackAttributes =
        (DeploymentGateFeedbackAttributes) o;
    return Objects.equals(this.classification, deploymentGateFeedbackAttributes.classification)
        && Objects.equals(this.comment, deploymentGateFeedbackAttributes.comment)
        && Objects.equals(this.dryRun, deploymentGateFeedbackAttributes.dryRun)
        && Objects.equals(this.env, deploymentGateFeedbackAttributes.env)
        && Objects.equals(this.gateEvaluationId, deploymentGateFeedbackAttributes.gateEvaluationId)
        && Objects.equals(this.gateId, deploymentGateFeedbackAttributes.gateId)
        && Objects.equals(this.isOwn, deploymentGateFeedbackAttributes.isOwn)
        && Objects.equals(this.notificationKind, deploymentGateFeedbackAttributes.notificationKind)
        && Objects.equals(this.outcomeStatus, deploymentGateFeedbackAttributes.outcomeStatus)
        && Objects.equals(this.respondedAt, deploymentGateFeedbackAttributes.respondedAt)
        && Objects.equals(this.responderUuid, deploymentGateFeedbackAttributes.responderUuid)
        && Objects.equals(this.ruleEvaluationId, deploymentGateFeedbackAttributes.ruleEvaluationId)
        && Objects.equals(this.ruleId, deploymentGateFeedbackAttributes.ruleId)
        && Objects.equals(this.ruleType, deploymentGateFeedbackAttributes.ruleType)
        && Objects.equals(this.service, deploymentGateFeedbackAttributes.service)
        && Objects.equals(this.updatedAt, deploymentGateFeedbackAttributes.updatedAt)
        && Objects.equals(this.verdict, deploymentGateFeedbackAttributes.verdict)
        && Objects.equals(this.version, deploymentGateFeedbackAttributes.version)
        && Objects.equals(
            this.additionalProperties, deploymentGateFeedbackAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        classification,
        comment,
        dryRun,
        env,
        gateEvaluationId,
        gateId,
        isOwn,
        notificationKind,
        outcomeStatus,
        respondedAt,
        responderUuid,
        ruleEvaluationId,
        ruleId,
        ruleType,
        service,
        updatedAt,
        verdict,
        version,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DeploymentGateFeedbackAttributes {\n");
    sb.append("    classification: ").append(toIndentedString(classification)).append("\n");
    sb.append("    comment: ").append(toIndentedString(comment)).append("\n");
    sb.append("    dryRun: ").append(toIndentedString(dryRun)).append("\n");
    sb.append("    env: ").append(toIndentedString(env)).append("\n");
    sb.append("    gateEvaluationId: ").append(toIndentedString(gateEvaluationId)).append("\n");
    sb.append("    gateId: ").append(toIndentedString(gateId)).append("\n");
    sb.append("    isOwn: ").append(toIndentedString(isOwn)).append("\n");
    sb.append("    notificationKind: ").append(toIndentedString(notificationKind)).append("\n");
    sb.append("    outcomeStatus: ").append(toIndentedString(outcomeStatus)).append("\n");
    sb.append("    respondedAt: ").append(toIndentedString(respondedAt)).append("\n");
    sb.append("    responderUuid: ").append(toIndentedString(responderUuid)).append("\n");
    sb.append("    ruleEvaluationId: ").append(toIndentedString(ruleEvaluationId)).append("\n");
    sb.append("    ruleId: ").append(toIndentedString(ruleId)).append("\n");
    sb.append("    ruleType: ").append(toIndentedString(ruleType)).append("\n");
    sb.append("    service: ").append(toIndentedString(service)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    verdict: ").append(toIndentedString(verdict)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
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

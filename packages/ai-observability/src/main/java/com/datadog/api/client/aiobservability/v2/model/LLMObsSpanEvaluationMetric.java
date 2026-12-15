/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.aiobservability.v2.model;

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

/** An evaluation metric associated with an Agent Observability span. */
@JsonPropertyOrder({
  LLMObsSpanEvaluationMetric.JSON_PROPERTY_ACTION,
  LLMObsSpanEvaluationMetric.JSON_PROPERTY_ASSESSMENT,
  LLMObsSpanEvaluationMetric.JSON_PROPERTY_ERROR,
  LLMObsSpanEvaluationMetric.JSON_PROPERTY_EVAL_METRIC_TYPE,
  LLMObsSpanEvaluationMetric.JSON_PROPERTY_EVAL_SCOPE,
  LLMObsSpanEvaluationMetric.JSON_PROPERTY_EVAL_VERSION,
  LLMObsSpanEvaluationMetric.JSON_PROPERTY_HIGHER_IS_BETTER,
  LLMObsSpanEvaluationMetric.JSON_PROPERTY_LLM_OUTPUT,
  LLMObsSpanEvaluationMetric.JSON_PROPERTY_METADATA,
  LLMObsSpanEvaluationMetric.JSON_PROPERTY_REASONING,
  LLMObsSpanEvaluationMetric.JSON_PROPERTY_STATUS,
  LLMObsSpanEvaluationMetric.JSON_PROPERTY_TAGS,
  LLMObsSpanEvaluationMetric.JSON_PROPERTY_VALUE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class LLMObsSpanEvaluationMetric {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACTION = "action";
  private String action;

  public static final String JSON_PROPERTY_ASSESSMENT = "assessment";
  private String assessment;

  public static final String JSON_PROPERTY_ERROR = "error";
  private LLMObsSpanEvaluationMetricError error;

  public static final String JSON_PROPERTY_EVAL_METRIC_TYPE = "eval_metric_type";
  private String evalMetricType;

  public static final String JSON_PROPERTY_EVAL_SCOPE = "eval_scope";
  private String evalScope;

  public static final String JSON_PROPERTY_EVAL_VERSION = "eval_version";
  private String evalVersion;

  public static final String JSON_PROPERTY_HIGHER_IS_BETTER = "higher_is_better";
  private Boolean higherIsBetter;

  public static final String JSON_PROPERTY_LLM_OUTPUT = "llm_output";
  private String llmOutput;

  public static final String JSON_PROPERTY_METADATA = "metadata";
  private Map<String, Object> metadata = null;

  public static final String JSON_PROPERTY_REASONING = "reasoning";
  private String reasoning;

  public static final String JSON_PROPERTY_STATUS = "status";
  private String status;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = null;

  public static final String JSON_PROPERTY_VALUE = "value";
  private Object value = null;

  public LLMObsSpanEvaluationMetric action(String action) {
    this.action = action;
    return this;
  }

  /**
   * Action taken based on the evaluation result.
   *
   * @return action
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ACTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAction() {
    return action;
  }

  public void setAction(String action) {
    this.action = action;
  }

  public LLMObsSpanEvaluationMetric assessment(String assessment) {
    this.assessment = assessment;
    return this;
  }

  /**
   * Assessment result (e.g., pass or fail).
   *
   * @return assessment
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ASSESSMENT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAssessment() {
    return assessment;
  }

  public void setAssessment(String assessment) {
    this.assessment = assessment;
  }

  public LLMObsSpanEvaluationMetric error(LLMObsSpanEvaluationMetricError error) {
    this.error = error;
    this.unparsed |= error.unparsed;
    return this;
  }

  /**
   * Error information for an evaluation that failed or was skipped.
   *
   * @return error
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ERROR)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public LLMObsSpanEvaluationMetricError getError() {
    return error;
  }

  public void setError(LLMObsSpanEvaluationMetricError error) {
    this.error = error;
    if (error != null) {
      this.unparsed |= error.unparsed;
    }
  }

  public LLMObsSpanEvaluationMetric evalMetricType(String evalMetricType) {
    this.evalMetricType = evalMetricType;
    return this;
  }

  /**
   * Type of the evaluation metric (e.g., score, categorical, boolean).
   *
   * @return evalMetricType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EVAL_METRIC_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEvalMetricType() {
    return evalMetricType;
  }

  public void setEvalMetricType(String evalMetricType) {
    this.evalMetricType = evalMetricType;
  }

  public LLMObsSpanEvaluationMetric evalScope(String evalScope) {
    this.evalScope = evalScope;
    return this;
  }

  /**
   * Granularity of the evaluation (e.g., span, trace, session).
   *
   * @return evalScope
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EVAL_SCOPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEvalScope() {
    return evalScope;
  }

  public void setEvalScope(String evalScope) {
    this.evalScope = evalScope;
  }

  public LLMObsSpanEvaluationMetric evalVersion(String evalVersion) {
    this.evalVersion = evalVersion;
    return this;
  }

  /**
   * Version of the custom evaluator configuration that produced this result.
   *
   * @return evalVersion
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EVAL_VERSION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEvalVersion() {
    return evalVersion;
  }

  public void setEvalVersion(String evalVersion) {
    this.evalVersion = evalVersion;
  }

  public LLMObsSpanEvaluationMetric higherIsBetter(Boolean higherIsBetter) {
    this.higherIsBetter = higherIsBetter;
    return this;
  }

  /**
   * Whether a higher numeric score is better. Absent when the metric has no score direction.
   *
   * @return higherIsBetter
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_HIGHER_IS_BETTER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getHigherIsBetter() {
    return higherIsBetter;
  }

  public void setHigherIsBetter(Boolean higherIsBetter) {
    this.higherIsBetter = higherIsBetter;
  }

  public LLMObsSpanEvaluationMetric llmOutput(String llmOutput) {
    this.llmOutput = llmOutput;
    return this;
  }

  /**
   * Raw output from the LLM call used to determine the evaluation result.
   *
   * @return llmOutput
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LLM_OUTPUT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getLlmOutput() {
    return llmOutput;
  }

  public void setLlmOutput(String llmOutput) {
    this.llmOutput = llmOutput;
  }

  public LLMObsSpanEvaluationMetric metadata(Map<String, Object> metadata) {
    this.metadata = metadata;
    return this;
  }

  public LLMObsSpanEvaluationMetric putMetadataItem(String key, Object metadataItem) {
    if (this.metadata == null) {
      this.metadata = new HashMap<>();
    }
    this.metadata.put(key, metadataItem);
    return this;
  }

  /**
   * Arbitrary JSON data associated with the evaluation.
   *
   * @return metadata
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_METADATA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, Object> getMetadata() {
    return metadata;
  }

  public void setMetadata(Map<String, Object> metadata) {
    this.metadata = metadata;
  }

  public LLMObsSpanEvaluationMetric reasoning(String reasoning) {
    this.reasoning = reasoning;
    return this;
  }

  /**
   * Human-readable reasoning for the evaluation result.
   *
   * @return reasoning
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REASONING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getReasoning() {
    return reasoning;
  }

  public void setReasoning(String reasoning) {
    this.reasoning = reasoning;
  }

  public LLMObsSpanEvaluationMetric status(String status) {
    this.status = status;
    return this;
  }

  /**
   * Status of the evaluation execution.
   *
   * @return status
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public LLMObsSpanEvaluationMetric tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public LLMObsSpanEvaluationMetric addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Tags associated with the evaluation metric.
   *
   * @return tags
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TAGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getTags() {
    return tags;
  }

  public void setTags(List<String> tags) {
    this.tags = tags;
  }

  public LLMObsSpanEvaluationMetric value(Object value) {
    this.value = value;
    return this;
  }

  /**
   * Value of the evaluation result.
   *
   * @return value
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VALUE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Object getValue() {
    return value;
  }

  public void setValue(Object value) {
    this.value = value;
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
   * @return LLMObsSpanEvaluationMetric
   */
  @JsonAnySetter
  public LLMObsSpanEvaluationMetric putAdditionalProperty(String key, Object value) {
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

  /** Return true if this LLMObsSpanEvaluationMetric object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LLMObsSpanEvaluationMetric llmObsSpanEvaluationMetric = (LLMObsSpanEvaluationMetric) o;
    return Objects.equals(this.action, llmObsSpanEvaluationMetric.action)
        && Objects.equals(this.assessment, llmObsSpanEvaluationMetric.assessment)
        && Objects.equals(this.error, llmObsSpanEvaluationMetric.error)
        && Objects.equals(this.evalMetricType, llmObsSpanEvaluationMetric.evalMetricType)
        && Objects.equals(this.evalScope, llmObsSpanEvaluationMetric.evalScope)
        && Objects.equals(this.evalVersion, llmObsSpanEvaluationMetric.evalVersion)
        && Objects.equals(this.higherIsBetter, llmObsSpanEvaluationMetric.higherIsBetter)
        && Objects.equals(this.llmOutput, llmObsSpanEvaluationMetric.llmOutput)
        && Objects.equals(this.metadata, llmObsSpanEvaluationMetric.metadata)
        && Objects.equals(this.reasoning, llmObsSpanEvaluationMetric.reasoning)
        && Objects.equals(this.status, llmObsSpanEvaluationMetric.status)
        && Objects.equals(this.tags, llmObsSpanEvaluationMetric.tags)
        && Objects.equals(this.value, llmObsSpanEvaluationMetric.value)
        && Objects.equals(
            this.additionalProperties, llmObsSpanEvaluationMetric.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        action,
        assessment,
        error,
        evalMetricType,
        evalScope,
        evalVersion,
        higherIsBetter,
        llmOutput,
        metadata,
        reasoning,
        status,
        tags,
        value,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LLMObsSpanEvaluationMetric {\n");
    sb.append("    action: ").append(toIndentedString(action)).append("\n");
    sb.append("    assessment: ").append(toIndentedString(assessment)).append("\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
    sb.append("    evalMetricType: ").append(toIndentedString(evalMetricType)).append("\n");
    sb.append("    evalScope: ").append(toIndentedString(evalScope)).append("\n");
    sb.append("    evalVersion: ").append(toIndentedString(evalVersion)).append("\n");
    sb.append("    higherIsBetter: ").append(toIndentedString(higherIsBetter)).append("\n");
    sb.append("    llmOutput: ").append(toIndentedString(llmOutput)).append("\n");
    sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
    sb.append("    reasoning: ").append(toIndentedString(reasoning)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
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

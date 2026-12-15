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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Error information for an evaluation that failed or was skipped. */
@JsonPropertyOrder({
  LLMObsSpanEvaluationMetricError.JSON_PROPERTY_MESSAGE,
  LLMObsSpanEvaluationMetricError.JSON_PROPERTY_RECOMMENDED_RESOLUTION,
  LLMObsSpanEvaluationMetricError.JSON_PROPERTY_STACK,
  LLMObsSpanEvaluationMetricError.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class LLMObsSpanEvaluationMetricError {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_MESSAGE = "message";
  private String message;

  public static final String JSON_PROPERTY_RECOMMENDED_RESOLUTION = "recommended_resolution";
  private String recommendedResolution;

  public static final String JSON_PROPERTY_STACK = "stack";
  private String stack;

  public static final String JSON_PROPERTY_TYPE = "type";
  private String type;

  public LLMObsSpanEvaluationMetricError message(String message) {
    this.message = message;
    return this;
  }

  /**
   * A description of the error. This may include reasons the evaluation was skipped or an error
   * message generated while running the evaluation.
   *
   * @return message
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MESSAGE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public LLMObsSpanEvaluationMetricError recommendedResolution(String recommendedResolution) {
    this.recommendedResolution = recommendedResolution;
    return this;
  }

  /**
   * The steps required to resolve the error.
   *
   * @return recommendedResolution
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RECOMMENDED_RESOLUTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRecommendedResolution() {
    return recommendedResolution;
  }

  public void setRecommendedResolution(String recommendedResolution) {
    this.recommendedResolution = recommendedResolution;
  }

  public LLMObsSpanEvaluationMetricError stack(String stack) {
    this.stack = stack;
    return this;
  }

  /**
   * The stack trace associated with the evaluation error.
   *
   * @return stack
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STACK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getStack() {
    return stack;
  }

  public void setStack(String stack) {
    this.stack = stack;
  }

  public LLMObsSpanEvaluationMetricError type(String type) {
    this.type = type;
    return this;
  }

  /**
   * The error category. One of a fixed set of reasons indicating why the evaluation was skipped or
   * failed.
   *
   * @return type
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getType() {
    return type;
  }

  public void setType(String type) {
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
   * @return LLMObsSpanEvaluationMetricError
   */
  @JsonAnySetter
  public LLMObsSpanEvaluationMetricError putAdditionalProperty(String key, Object value) {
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

  /** Return true if this LLMObsSpanEvaluationMetricError object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LLMObsSpanEvaluationMetricError llmObsSpanEvaluationMetricError =
        (LLMObsSpanEvaluationMetricError) o;
    return Objects.equals(this.message, llmObsSpanEvaluationMetricError.message)
        && Objects.equals(
            this.recommendedResolution, llmObsSpanEvaluationMetricError.recommendedResolution)
        && Objects.equals(this.stack, llmObsSpanEvaluationMetricError.stack)
        && Objects.equals(this.type, llmObsSpanEvaluationMetricError.type)
        && Objects.equals(
            this.additionalProperties, llmObsSpanEvaluationMetricError.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(message, recommendedResolution, stack, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LLMObsSpanEvaluationMetricError {\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    recommendedResolution: ")
        .append(toIndentedString(recommendedResolution))
        .append("\n");
    sb.append("    stack: ").append(toIndentedString(stack)).append("\n");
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

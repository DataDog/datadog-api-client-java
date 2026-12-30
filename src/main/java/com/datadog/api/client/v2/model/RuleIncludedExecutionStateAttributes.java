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

/** Attributes of a rule execution state. */
@JsonPropertyOrder({
  RuleIncludedExecutionStateAttributes.JSON_PROPERTY_EVALUATION,
  RuleIncludedExecutionStateAttributes.JSON_PROPERTY_INDEXING
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RuleIncludedExecutionStateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_EVALUATION = "evaluation";
  private RuleExecutionLifecycle evaluation;

  public static final String JSON_PROPERTY_INDEXING = "indexing";
  private RuleExecutionLifecycle indexing;

  public RuleIncludedExecutionStateAttributes evaluation(RuleExecutionLifecycle evaluation) {
    this.evaluation = evaluation;
    this.unparsed |= evaluation.unparsed;
    return this;
  }

  /**
   * The latest run of one step of a rule execution. <code>evaluation</code> computes the outcomes
   * of the rule; <code>indexing</code> makes them visible in scores and campaigns.
   *
   * @return evaluation
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EVALUATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RuleExecutionLifecycle getEvaluation() {
    return evaluation;
  }

  public void setEvaluation(RuleExecutionLifecycle evaluation) {
    this.evaluation = evaluation;
    if (evaluation != null) {
      this.unparsed |= evaluation.unparsed;
    }
  }

  public RuleIncludedExecutionStateAttributes indexing(RuleExecutionLifecycle indexing) {
    this.indexing = indexing;
    this.unparsed |= indexing.unparsed;
    return this;
  }

  /**
   * The latest run of one step of a rule execution. <code>evaluation</code> computes the outcomes
   * of the rule; <code>indexing</code> makes them visible in scores and campaigns.
   *
   * @return indexing
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INDEXING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RuleExecutionLifecycle getIndexing() {
    return indexing;
  }

  public void setIndexing(RuleExecutionLifecycle indexing) {
    this.indexing = indexing;
    if (indexing != null) {
      this.unparsed |= indexing.unparsed;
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
   * @return RuleIncludedExecutionStateAttributes
   */
  @JsonAnySetter
  public RuleIncludedExecutionStateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RuleIncludedExecutionStateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RuleIncludedExecutionStateAttributes ruleIncludedExecutionStateAttributes =
        (RuleIncludedExecutionStateAttributes) o;
    return Objects.equals(this.evaluation, ruleIncludedExecutionStateAttributes.evaluation)
        && Objects.equals(this.indexing, ruleIncludedExecutionStateAttributes.indexing)
        && Objects.equals(
            this.additionalProperties, ruleIncludedExecutionStateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(evaluation, indexing, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RuleIncludedExecutionStateAttributes {\n");
    sb.append("    evaluation: ").append(toIndentedString(evaluation)).append("\n");
    sb.append("    indexing: ").append(toIndentedString(indexing)).append("\n");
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

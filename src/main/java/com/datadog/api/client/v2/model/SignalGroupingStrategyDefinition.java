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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** The resolved strategy definition. */
@JsonPropertyOrder({
  SignalGroupingStrategyDefinition.JSON_PROPERTY_KEY_PARTS,
  SignalGroupingStrategyDefinition.JSON_PROPERTY_LOOKBACK,
  SignalGroupingStrategyDefinition.JSON_PROPERTY_MATCHING_EXPRESSION,
  SignalGroupingStrategyDefinition.JSON_PROPERTY_QUERY_TEMPLATE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SignalGroupingStrategyDefinition {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_KEY_PARTS = "key_parts";
  private List<SignalGroupingStrategyKeyPart> keyParts = new ArrayList<>();

  public static final String JSON_PROPERTY_LOOKBACK = "lookback";
  private Long lookback;

  public static final String JSON_PROPERTY_MATCHING_EXPRESSION = "matching_expression";
  private String matchingExpression;

  public static final String JSON_PROPERTY_QUERY_TEMPLATE = "query_template";
  private String queryTemplate;

  public SignalGroupingStrategyDefinition() {}

  @JsonCreator
  public SignalGroupingStrategyDefinition(
      @JsonProperty(required = true, value = JSON_PROPERTY_KEY_PARTS)
          List<SignalGroupingStrategyKeyPart> keyParts,
      @JsonProperty(required = true, value = JSON_PROPERTY_LOOKBACK) Long lookback,
      @JsonProperty(required = true, value = JSON_PROPERTY_MATCHING_EXPRESSION)
          String matchingExpression,
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY_TEMPLATE) String queryTemplate) {
    this.keyParts = keyParts;
    for (SignalGroupingStrategyKeyPart item : keyParts) {
      this.unparsed |= item.unparsed;
    }
    this.lookback = lookback;
    this.matchingExpression = matchingExpression;
    this.queryTemplate = queryTemplate;
  }

  public SignalGroupingStrategyDefinition keyParts(List<SignalGroupingStrategyKeyPart> keyParts) {
    this.keyParts = keyParts;
    for (SignalGroupingStrategyKeyPart item : keyParts) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public SignalGroupingStrategyDefinition addKeyPartsItem(
      SignalGroupingStrategyKeyPart keyPartsItem) {
    this.keyParts.add(keyPartsItem);
    this.unparsed |= keyPartsItem.unparsed;
    return this;
  }

  /**
   * Values extracted from a matching security signal for the query template.
   *
   * @return keyParts
   */
  @JsonProperty(JSON_PROPERTY_KEY_PARTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SignalGroupingStrategyKeyPart> getKeyParts() {
    return keyParts;
  }

  public void setKeyParts(List<SignalGroupingStrategyKeyPart> keyParts) {
    this.keyParts = keyParts;
    if (keyParts != null) {
      for (SignalGroupingStrategyKeyPart item : keyParts) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public SignalGroupingStrategyDefinition lookback(Long lookback) {
    this.lookback = lookback;
    return this;
  }

  /**
   * The period, in seconds, used to search for related security signals. minimum: 1
   *
   * @return lookback
   */
  @JsonProperty(JSON_PROPERTY_LOOKBACK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getLookback() {
    return lookback;
  }

  public void setLookback(Long lookback) {
    this.lookback = lookback;
  }

  public SignalGroupingStrategyDefinition matchingExpression(String matchingExpression) {
    this.matchingExpression = matchingExpression;
    return this;
  }

  /**
   * The Event Platform expression used to match a triggering security signal.
   *
   * @return matchingExpression
   */
  @JsonProperty(JSON_PROPERTY_MATCHING_EXPRESSION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getMatchingExpression() {
    return matchingExpression;
  }

  public void setMatchingExpression(String matchingExpression) {
    this.matchingExpression = matchingExpression;
  }

  public SignalGroupingStrategyDefinition queryTemplate(String queryTemplate) {
    this.queryTemplate = queryTemplate;
    return this;
  }

  /**
   * The Event Platform query template used to find related security signals.
   *
   * @return queryTemplate
   */
  @JsonProperty(JSON_PROPERTY_QUERY_TEMPLATE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getQueryTemplate() {
    return queryTemplate;
  }

  public void setQueryTemplate(String queryTemplate) {
    this.queryTemplate = queryTemplate;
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
   * @return SignalGroupingStrategyDefinition
   */
  @JsonAnySetter
  public SignalGroupingStrategyDefinition putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SignalGroupingStrategyDefinition object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SignalGroupingStrategyDefinition signalGroupingStrategyDefinition =
        (SignalGroupingStrategyDefinition) o;
    return Objects.equals(this.keyParts, signalGroupingStrategyDefinition.keyParts)
        && Objects.equals(this.lookback, signalGroupingStrategyDefinition.lookback)
        && Objects.equals(
            this.matchingExpression, signalGroupingStrategyDefinition.matchingExpression)
        && Objects.equals(this.queryTemplate, signalGroupingStrategyDefinition.queryTemplate)
        && Objects.equals(
            this.additionalProperties, signalGroupingStrategyDefinition.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        keyParts, lookback, matchingExpression, queryTemplate, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SignalGroupingStrategyDefinition {\n");
    sb.append("    keyParts: ").append(toIndentedString(keyParts)).append("\n");
    sb.append("    lookback: ").append(toIndentedString(lookback)).append("\n");
    sb.append("    matchingExpression: ").append(toIndentedString(matchingExpression)).append("\n");
    sb.append("    queryTemplate: ").append(toIndentedString(queryTemplate)).append("\n");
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

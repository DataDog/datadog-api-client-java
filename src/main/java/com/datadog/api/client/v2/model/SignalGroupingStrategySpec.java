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

/** The definition of a user-defined strategy, as written by the user. */
@JsonPropertyOrder({
  SignalGroupingStrategySpec.JSON_PROPERTY_CONDITION,
  SignalGroupingStrategySpec.JSON_PROPERTY_KEY_PARTS,
  SignalGroupingStrategySpec.JSON_PROPERTY_RELATED,
  SignalGroupingStrategySpec.JSON_PROPERTY_TRIGGERING
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SignalGroupingStrategySpec {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONDITION = "condition";
  private String condition;

  public static final String JSON_PROPERTY_KEY_PARTS = "key_parts";
  private List<SignalGroupingStrategySpecKeyPart> keyParts = new ArrayList<>();

  public static final String JSON_PROPERTY_RELATED = "related";
  private SignalGroupingRelatedSignals related;

  public static final String JSON_PROPERTY_TRIGGERING = "triggering";
  private SignalGroupingSignalSelection triggering;

  public SignalGroupingStrategySpec() {}

  @JsonCreator
  public SignalGroupingStrategySpec(
      @JsonProperty(required = true, value = JSON_PROPERTY_CONDITION) String condition,
      @JsonProperty(required = true, value = JSON_PROPERTY_KEY_PARTS)
          List<SignalGroupingStrategySpecKeyPart> keyParts,
      @JsonProperty(required = true, value = JSON_PROPERTY_RELATED)
          SignalGroupingRelatedSignals related,
      @JsonProperty(required = true, value = JSON_PROPERTY_TRIGGERING)
          SignalGroupingSignalSelection triggering) {
    this.condition = condition;
    this.keyParts = keyParts;
    for (SignalGroupingStrategySpecKeyPart item : keyParts) {
      this.unparsed |= item.unparsed;
    }
    this.related = related;
    this.unparsed |= related.unparsed;
    this.triggering = triggering;
    this.unparsed |= triggering.unparsed;
  }

  public SignalGroupingStrategySpec condition(String condition) {
    this.condition = condition;
    return this;
  }

  /**
   * The key parts that related security signals must share with the triggering security signal,
   * written as key part names joined with <code>AND</code> and <code>OR</code>, such as <code>
   * (user OR host) AND domain</code>. Operators are uppercase, and a space between two names means
   * <code>AND</code>. <code>AND</code> takes precedence over <code>OR</code>. Parentheses nest up
   * to 3 levels, with up to 20 terms in total. The condition must use every key part defined in
   * <code>key_parts</code>, and no others. Use up to 1000 characters.
   *
   * @return condition
   */
  @JsonProperty(JSON_PROPERTY_CONDITION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCondition() {
    return condition;
  }

  public void setCondition(String condition) {
    this.condition = condition;
  }

  public SignalGroupingStrategySpec keyParts(List<SignalGroupingStrategySpecKeyPart> keyParts) {
    this.keyParts = keyParts;
    for (SignalGroupingStrategySpecKeyPart item : keyParts) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public SignalGroupingStrategySpec addKeyPartsItem(
      SignalGroupingStrategySpecKeyPart keyPartsItem) {
    this.keyParts.add(keyPartsItem);
    this.unparsed |= keyPartsItem.unparsed;
    return this;
  }

  /**
   * Values extracted from security signals to group them. Each key part name must be unique.
   *
   * @return keyParts
   */
  @JsonProperty(JSON_PROPERTY_KEY_PARTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SignalGroupingStrategySpecKeyPart> getKeyParts() {
    return keyParts;
  }

  public void setKeyParts(List<SignalGroupingStrategySpecKeyPart> keyParts) {
    this.keyParts = keyParts;
    if (keyParts != null) {
      for (SignalGroupingStrategySpecKeyPart item : keyParts) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public SignalGroupingStrategySpec related(SignalGroupingRelatedSignals related) {
    this.related = related;
    this.unparsed |= related.unparsed;
    return this;
  }

  /**
   * The security signals that can join a group.
   *
   * @return related
   */
  @JsonProperty(JSON_PROPERTY_RELATED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SignalGroupingRelatedSignals getRelated() {
    return related;
  }

  public void setRelated(SignalGroupingRelatedSignals related) {
    this.related = related;
    if (related != null) {
      this.unparsed |= related.unparsed;
    }
  }

  public SignalGroupingStrategySpec triggering(SignalGroupingSignalSelection triggering) {
    this.triggering = triggering;
    this.unparsed |= triggering.unparsed;
    return this;
  }

  /**
   * The security signals that can start a group.
   *
   * @return triggering
   */
  @JsonProperty(JSON_PROPERTY_TRIGGERING)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SignalGroupingSignalSelection getTriggering() {
    return triggering;
  }

  public void setTriggering(SignalGroupingSignalSelection triggering) {
    this.triggering = triggering;
    if (triggering != null) {
      this.unparsed |= triggering.unparsed;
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
   * @return SignalGroupingStrategySpec
   */
  @JsonAnySetter
  public SignalGroupingStrategySpec putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SignalGroupingStrategySpec object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SignalGroupingStrategySpec signalGroupingStrategySpec = (SignalGroupingStrategySpec) o;
    return Objects.equals(this.condition, signalGroupingStrategySpec.condition)
        && Objects.equals(this.keyParts, signalGroupingStrategySpec.keyParts)
        && Objects.equals(this.related, signalGroupingStrategySpec.related)
        && Objects.equals(this.triggering, signalGroupingStrategySpec.triggering)
        && Objects.equals(
            this.additionalProperties, signalGroupingStrategySpec.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(condition, keyParts, related, triggering, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SignalGroupingStrategySpec {\n");
    sb.append("    condition: ").append(toIndentedString(condition)).append("\n");
    sb.append("    keyParts: ").append(toIndentedString(keyParts)).append("\n");
    sb.append("    related: ").append(toIndentedString(related)).append("\n");
    sb.append("    triggering: ").append(toIndentedString(triggering)).append("\n");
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

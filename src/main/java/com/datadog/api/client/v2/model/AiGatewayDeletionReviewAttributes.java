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

/** Selected resource and effects. */
@JsonPropertyOrder({
  AiGatewayDeletionReviewAttributes.JSON_PROPERTY_EFFECTS,
  AiGatewayDeletionReviewAttributes.JSON_PROPERTY_NAME
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AiGatewayDeletionReviewAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_EFFECTS = "effects";
  private List<AiGatewayDeletionEffect> effects = new ArrayList<>();

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public AiGatewayDeletionReviewAttributes() {}

  @JsonCreator
  public AiGatewayDeletionReviewAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_EFFECTS)
          List<AiGatewayDeletionEffect> effects,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name) {
    this.effects = effects;
    for (AiGatewayDeletionEffect item : effects) {
      this.unparsed |= item.unparsed;
    }
    this.name = name;
  }

  public AiGatewayDeletionReviewAttributes effects(List<AiGatewayDeletionEffect> effects) {
    this.effects = effects;
    for (AiGatewayDeletionEffect item : effects) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public AiGatewayDeletionReviewAttributes addEffectsItem(AiGatewayDeletionEffect effectsItem) {
    this.effects.add(effectsItem);
    this.unparsed |= effectsItem.unparsed;
    return this;
  }

  /**
   * All visible dependent changes.
   *
   * @return effects
   */
  @JsonProperty(JSON_PROPERTY_EFFECTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<AiGatewayDeletionEffect> getEffects() {
    return effects;
  }

  public void setEffects(List<AiGatewayDeletionEffect> effects) {
    this.effects = effects;
    if (effects != null) {
      for (AiGatewayDeletionEffect item : effects) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public AiGatewayDeletionReviewAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the selected provider or route.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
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
   * @return AiGatewayDeletionReviewAttributes
   */
  @JsonAnySetter
  public AiGatewayDeletionReviewAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this AiGatewayDeletionReviewAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiGatewayDeletionReviewAttributes aiGatewayDeletionReviewAttributes =
        (AiGatewayDeletionReviewAttributes) o;
    return Objects.equals(this.effects, aiGatewayDeletionReviewAttributes.effects)
        && Objects.equals(this.name, aiGatewayDeletionReviewAttributes.name)
        && Objects.equals(
            this.additionalProperties, aiGatewayDeletionReviewAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(effects, name, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiGatewayDeletionReviewAttributes {\n");
    sb.append("    effects: ").append(toIndentedString(effects)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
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

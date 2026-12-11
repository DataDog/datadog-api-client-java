/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.aigateway.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Attributes used to update an AI Gateway provider. */
@JsonPropertyOrder({
  AiGatewayProviderUpdateAttributes.JSON_PROPERTY_COST_MULTIPLIER,
  AiGatewayProviderUpdateAttributes.JSON_PROPERTY_NAME,
  AiGatewayProviderUpdateAttributes.JSON_PROPERTY_ZDR_ELIGIBLE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AiGatewayProviderUpdateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COST_MULTIPLIER = "cost_multiplier";
  private Double costMultiplier;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_ZDR_ELIGIBLE = "zdr_eligible";
  private Boolean zdrEligible;

  public AiGatewayProviderUpdateAttributes costMultiplier(Double costMultiplier) {
    this.costMultiplier = costMultiplier;
    return this;
  }

  /**
   * Multiplier applied to provider costs. Must be greater than 0 and at most 1000000. minimum: 0
   * maximum: 1000000
   *
   * @return costMultiplier
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COST_MULTIPLIER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getCostMultiplier() {
    return costMultiplier;
  }

  public void setCostMultiplier(Double costMultiplier) {
    this.costMultiplier = costMultiplier;
  }

  public AiGatewayProviderUpdateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Human-readable resource name.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public AiGatewayProviderUpdateAttributes zdrEligible(Boolean zdrEligible) {
    this.zdrEligible = zdrEligible;
    return this;
  }

  /**
   * Whether this provider connection is covered by a zero data retention agreement. Omit to leave
   * unchanged.
   *
   * @return zdrEligible
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ZDR_ELIGIBLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getZdrEligible() {
    return zdrEligible;
  }

  public void setZdrEligible(Boolean zdrEligible) {
    this.zdrEligible = zdrEligible;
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
   * @return AiGatewayProviderUpdateAttributes
   */
  @JsonAnySetter
  public AiGatewayProviderUpdateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this AiGatewayProviderUpdateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiGatewayProviderUpdateAttributes aiGatewayProviderUpdateAttributes =
        (AiGatewayProviderUpdateAttributes) o;
    return Objects.equals(this.costMultiplier, aiGatewayProviderUpdateAttributes.costMultiplier)
        && Objects.equals(this.name, aiGatewayProviderUpdateAttributes.name)
        && Objects.equals(this.zdrEligible, aiGatewayProviderUpdateAttributes.zdrEligible)
        && Objects.equals(
            this.additionalProperties, aiGatewayProviderUpdateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(costMultiplier, name, zdrEligible, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiGatewayProviderUpdateAttributes {\n");
    sb.append("    costMultiplier: ").append(toIndentedString(costMultiplier)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    zdrEligible: ").append(toIndentedString(zdrEligible)).append("\n");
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

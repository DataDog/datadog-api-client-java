/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.cloudcostmanagement.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Estimated daily savings if the recommendation is applied, the same amount as the <code>
 * @potential_daily_savings</code> attribute. Multiply by 30 for a monthly amount or by 365 for a
 * yearly amount. For the amount in the currency of the cloud bill, add <code>
 * @potential_daily_savings_details.bill.*</code> to the search <code>projection</code>.
 */
@JsonPropertyOrder({
  CostRecommendationDataAttributesPotentialDailySavings.JSON_PROPERTY_AMOUNT,
  CostRecommendationDataAttributesPotentialDailySavings.JSON_PROPERTY_CURRENCY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CostRecommendationDataAttributesPotentialDailySavings {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AMOUNT = "amount";
  private Double amount;

  public static final String JSON_PROPERTY_CURRENCY = "currency";
  private String currency;

  public CostRecommendationDataAttributesPotentialDailySavings amount(Double amount) {
    this.amount = amount;
    return this;
  }

  /**
   * Numeric amount of the potential daily savings.
   *
   * @return amount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_AMOUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getAmount() {
    return amount;
  }

  public void setAmount(Double amount) {
    this.amount = amount;
  }

  public CostRecommendationDataAttributesPotentialDailySavings currency(String currency) {
    this.currency = currency;
    return this;
  }

  /**
   * ISO 4217 currency code for the amount, the organization's Cloud Cost Management display
   * currency (the <code>@potential_daily_savings_currency</code> attribute). It is the same
   * currency as <code>daily_cost</code> and the monetary computes of <code>
   * AggregateCostRecommendations</code>.
   *
   * @return currency
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CURRENCY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String currency) {
    this.currency = currency;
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
   * @return CostRecommendationDataAttributesPotentialDailySavings
   */
  @JsonAnySetter
  public CostRecommendationDataAttributesPotentialDailySavings putAdditionalProperty(
      String key, Object value) {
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

  /**
   * Return true if this CostRecommendationDataAttributesPotentialDailySavings object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CostRecommendationDataAttributesPotentialDailySavings
        costRecommendationDataAttributesPotentialDailySavings =
            (CostRecommendationDataAttributesPotentialDailySavings) o;
    return Objects.equals(this.amount, costRecommendationDataAttributesPotentialDailySavings.amount)
        && Objects.equals(
            this.currency, costRecommendationDataAttributesPotentialDailySavings.currency)
        && Objects.equals(
            this.additionalProperties,
            costRecommendationDataAttributesPotentialDailySavings.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(amount, currency, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CostRecommendationDataAttributesPotentialDailySavings {\n");
    sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
    sb.append("    currency: ").append(toIndentedString(currency)).append("\n");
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

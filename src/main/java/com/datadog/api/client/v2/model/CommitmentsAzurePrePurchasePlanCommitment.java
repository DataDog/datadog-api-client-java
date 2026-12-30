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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Azure pre-purchase plan details. Costs are in the unit given by <code>meta.cost_unit</code>. */
@JsonPropertyOrder({
  CommitmentsAzurePrePurchasePlanCommitment.JSON_PROPERTY_COMMITMENT_ID,
  CommitmentsAzurePrePurchasePlanCommitment.JSON_PROPERTY_COST,
  CommitmentsAzurePrePurchasePlanCommitment.JSON_PROPERTY_DISCOUNT,
  CommitmentsAzurePrePurchasePlanCommitment.JSON_PROPERTY_EXPIRATION_DATE,
  CommitmentsAzurePrePurchasePlanCommitment.JSON_PROPERTY_NAME,
  CommitmentsAzurePrePurchasePlanCommitment.JSON_PROPERTY_PURCHASED_UNITS,
  CommitmentsAzurePrePurchasePlanCommitment.JSON_PROPERTY_REALIZED_SAVINGS_IN_PERIOD,
  CommitmentsAzurePrePurchasePlanCommitment.JSON_PROPERTY_REMAINING,
  CommitmentsAzurePrePurchasePlanCommitment.JSON_PROPERTY_REMAINING_PERCENT,
  CommitmentsAzurePrePurchasePlanCommitment.JSON_PROPERTY_START_DATE,
  CommitmentsAzurePrePurchasePlanCommitment.JSON_PROPERTY_STATUS,
  CommitmentsAzurePrePurchasePlanCommitment.JSON_PROPERTY_TERM_LENGTH_MONTHS,
  CommitmentsAzurePrePurchasePlanCommitment.JSON_PROPERTY_TYPE,
  CommitmentsAzurePrePurchasePlanCommitment.JSON_PROPERTY_UNIT_LABEL,
  CommitmentsAzurePrePurchasePlanCommitment.JSON_PROPERTY_USED,
  CommitmentsAzurePrePurchasePlanCommitment.JSON_PROPERTY_USED_IN_PERIOD,
  CommitmentsAzurePrePurchasePlanCommitment.JSON_PROPERTY_WASTED
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CommitmentsAzurePrePurchasePlanCommitment {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMMITMENT_ID = "commitment_id";
  private String commitmentId;

  public static final String JSON_PROPERTY_COST = "cost";
  private Double cost;

  public static final String JSON_PROPERTY_DISCOUNT = "discount";
  private Double discount;

  public static final String JSON_PROPERTY_EXPIRATION_DATE = "expiration_date";
  private String expirationDate;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_PURCHASED_UNITS = "purchased_units";
  private Double purchasedUnits;

  public static final String JSON_PROPERTY_REALIZED_SAVINGS_IN_PERIOD =
      "realized_savings_in_period";
  private Double realizedSavingsInPeriod;

  public static final String JSON_PROPERTY_REMAINING = "remaining";
  private Double remaining;

  public static final String JSON_PROPERTY_REMAINING_PERCENT = "remaining_percent";
  private Double remainingPercent;

  public static final String JSON_PROPERTY_START_DATE = "start_date";
  private String startDate;

  public static final String JSON_PROPERTY_STATUS = "status";
  private CommitmentsAzurePrePurchasePlanStatus status;

  public static final String JSON_PROPERTY_TERM_LENGTH_MONTHS = "term_length_months";
  private Long termLengthMonths;

  public static final String JSON_PROPERTY_TYPE = "type";
  private String type;

  public static final String JSON_PROPERTY_UNIT_LABEL = "unit_label";
  private String unitLabel;

  public static final String JSON_PROPERTY_USED = "used";
  private Double used;

  public static final String JSON_PROPERTY_USED_IN_PERIOD = "used_in_period";
  private Double usedInPeriod;

  public static final String JSON_PROPERTY_WASTED = "wasted";
  private Double wasted;

  public CommitmentsAzurePrePurchasePlanCommitment() {}

  @JsonCreator
  public CommitmentsAzurePrePurchasePlanCommitment(
      @JsonProperty(required = true, value = JSON_PROPERTY_COMMITMENT_ID) String commitmentId,
      @JsonProperty(required = true, value = JSON_PROPERTY_COST) Double cost,
      @JsonProperty(required = true, value = JSON_PROPERTY_DISCOUNT) Double discount,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_PURCHASED_UNITS) Double purchasedUnits,
      @JsonProperty(required = true, value = JSON_PROPERTY_REALIZED_SAVINGS_IN_PERIOD)
          Double realizedSavingsInPeriod,
      @JsonProperty(required = true, value = JSON_PROPERTY_REMAINING) Double remaining,
      @JsonProperty(required = true, value = JSON_PROPERTY_REMAINING_PERCENT)
          Double remainingPercent,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS)
          CommitmentsAzurePrePurchasePlanStatus status,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE) String type,
      @JsonProperty(required = true, value = JSON_PROPERTY_UNIT_LABEL) String unitLabel,
      @JsonProperty(required = true, value = JSON_PROPERTY_USED) Double used,
      @JsonProperty(required = true, value = JSON_PROPERTY_USED_IN_PERIOD) Double usedInPeriod,
      @JsonProperty(required = true, value = JSON_PROPERTY_WASTED) Double wasted) {
    this.commitmentId = commitmentId;
    this.cost = cost;
    if (cost != null) {}
    this.discount = discount;
    if (discount != null) {}
    this.name = name;
    this.purchasedUnits = purchasedUnits;
    if (purchasedUnits != null) {}
    this.realizedSavingsInPeriod = realizedSavingsInPeriod;
    if (realizedSavingsInPeriod != null) {}
    this.remaining = remaining;
    if (remaining != null) {}
    this.remainingPercent = remainingPercent;
    if (remainingPercent != null) {}
    this.status = status;
    if (status != null) {
      this.unparsed |= !status.isValid();
    }
    this.type = type;
    this.unitLabel = unitLabel;
    if (unitLabel != null) {}
    this.used = used;
    if (used != null) {}
    this.usedInPeriod = usedInPeriod;
    if (usedInPeriod != null) {}
    this.wasted = wasted;
    if (wasted != null) {}
  }

  public CommitmentsAzurePrePurchasePlanCommitment commitmentId(String commitmentId) {
    this.commitmentId = commitmentId;
    return this;
  }

  /**
   * The product order ID of the plan.
   *
   * @return commitmentId
   */
  @JsonProperty(JSON_PROPERTY_COMMITMENT_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCommitmentId() {
    return commitmentId;
  }

  public void setCommitmentId(String commitmentId) {
    this.commitmentId = commitmentId;
  }

  public CommitmentsAzurePrePurchasePlanCommitment cost(Double cost) {
    this.cost = cost;
    if (cost != null) {}
    return this;
  }

  /**
   * The purchase cost of the plan. <code>null</code> when unknown.
   *
   * @return cost
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COST)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getCost() {
    return cost;
  }

  public void setCost(Double cost) {
    this.cost = cost;
  }

  public CommitmentsAzurePrePurchasePlanCommitment discount(Double discount) {
    this.discount = discount;
    if (discount != null) {}
    return this;
  }

  /**
   * The discount on the list value of the purchased units, from 0 to 100. <code>null</code> when it
   * cannot be derived.
   *
   * @return discount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DISCOUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getDiscount() {
    return discount;
  }

  public void setDiscount(Double discount) {
    this.discount = discount;
  }

  public CommitmentsAzurePrePurchasePlanCommitment expirationDate(String expirationDate) {
    this.expirationDate = expirationDate;
    return this;
  }

  /**
   * The last day of the plan. Omitted when unknown.
   *
   * @return expirationDate
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXPIRATION_DATE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getExpirationDate() {
    return expirationDate;
  }

  public void setExpirationDate(String expirationDate) {
    this.expirationDate = expirationDate;
  }

  public CommitmentsAzurePrePurchasePlanCommitment name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The display name of the plan.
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

  public CommitmentsAzurePrePurchasePlanCommitment purchasedUnits(Double purchasedUnits) {
    this.purchasedUnits = purchasedUnits;
    if (purchasedUnits != null) {}
    return this;
  }

  /**
   * The number of units purchased. <code>null</code> when unknown.
   *
   * @return purchasedUnits
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PURCHASED_UNITS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getPurchasedUnits() {
    return purchasedUnits;
  }

  public void setPurchasedUnits(Double purchasedUnits) {
    this.purchasedUnits = purchasedUnits;
  }

  public CommitmentsAzurePrePurchasePlanCommitment realizedSavingsInPeriod(
      Double realizedSavingsInPeriod) {
    this.realizedSavingsInPeriod = realizedSavingsInPeriod;
    if (realizedSavingsInPeriod != null) {}
    return this;
  }

  /**
   * The savings realized during the requested time range. <code>null</code> when unknown.
   *
   * @return realizedSavingsInPeriod
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REALIZED_SAVINGS_IN_PERIOD)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getRealizedSavingsInPeriod() {
    return realizedSavingsInPeriod;
  }

  public void setRealizedSavingsInPeriod(Double realizedSavingsInPeriod) {
    this.realizedSavingsInPeriod = realizedSavingsInPeriod;
  }

  public CommitmentsAzurePrePurchasePlanCommitment remaining(Double remaining) {
    this.remaining = remaining;
    if (remaining != null) {}
    return this;
  }

  /**
   * The cost left to use at the end of the requested time range. <code>null</code> when unknown.
   *
   * @return remaining
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REMAINING)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getRemaining() {
    return remaining;
  }

  public void setRemaining(Double remaining) {
    this.remaining = remaining;
  }

  public CommitmentsAzurePrePurchasePlanCommitment remainingPercent(Double remainingPercent) {
    this.remainingPercent = remainingPercent;
    if (remainingPercent != null) {}
    return this;
  }

  /**
   * The percentage of the cost left to use, from 0 to 100. <code>null</code> when unknown.
   *
   * @return remainingPercent
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REMAINING_PERCENT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getRemainingPercent() {
    return remainingPercent;
  }

  public void setRemainingPercent(Double remainingPercent) {
    this.remainingPercent = remainingPercent;
  }

  public CommitmentsAzurePrePurchasePlanCommitment startDate(String startDate) {
    this.startDate = startDate;
    return this;
  }

  /**
   * The start date of the plan. Omitted when unknown.
   *
   * @return startDate
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_START_DATE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getStartDate() {
    return startDate;
  }

  public void setStartDate(String startDate) {
    this.startDate = startDate;
  }

  public CommitmentsAzurePrePurchasePlanCommitment status(
      CommitmentsAzurePrePurchasePlanStatus status) {
    this.status = status;
    if (status != null) {
      this.unparsed |= !status.isValid();
    }
    return this;
  }

  /**
   * Status of an Azure pre-purchase plan. <code>null</code> when the expiration date is unknown.
   *
   * @return status
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public CommitmentsAzurePrePurchasePlanStatus getStatus() {
    return status;
  }

  public void setStatus(CommitmentsAzurePrePurchasePlanStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public CommitmentsAzurePrePurchasePlanCommitment termLengthMonths(Long termLengthMonths) {
    this.termLengthMonths = termLengthMonths;
    return this;
  }

  /**
   * The plan term in whole months. Omitted when the term is unknown.
   *
   * @return termLengthMonths
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TERM_LENGTH_MONTHS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getTermLengthMonths() {
    return termLengthMonths;
  }

  public void setTermLengthMonths(Long termLengthMonths) {
    this.termLengthMonths = termLengthMonths;
  }

  public CommitmentsAzurePrePurchasePlanCommitment type(String type) {
    this.type = type;
    return this;
  }

  /**
   * The Azure meter category of the plan.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public CommitmentsAzurePrePurchasePlanCommitment unitLabel(String unitLabel) {
    this.unitLabel = unitLabel;
    if (unitLabel != null) {}
    return this;
  }

  /**
   * The label of the purchased units. <code>null</code> when unknown.
   *
   * @return unitLabel
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UNIT_LABEL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getUnitLabel() {
    return unitLabel;
  }

  public void setUnitLabel(String unitLabel) {
    this.unitLabel = unitLabel;
  }

  public CommitmentsAzurePrePurchasePlanCommitment used(Double used) {
    this.used = used;
    if (used != null) {}
    return this;
  }

  /**
   * The cost used from the purchase to the end of the requested time range. <code>null</code> when
   * unknown.
   *
   * @return used
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_USED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getUsed() {
    return used;
  }

  public void setUsed(Double used) {
    this.used = used;
  }

  public CommitmentsAzurePrePurchasePlanCommitment usedInPeriod(Double usedInPeriod) {
    this.usedInPeriod = usedInPeriod;
    if (usedInPeriod != null) {}
    return this;
  }

  /**
   * The cost used during the requested time range. <code>null</code> when unknown.
   *
   * @return usedInPeriod
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_USED_IN_PERIOD)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getUsedInPeriod() {
    return usedInPeriod;
  }

  public void setUsedInPeriod(Double usedInPeriod) {
    this.usedInPeriod = usedInPeriod;
  }

  public CommitmentsAzurePrePurchasePlanCommitment wasted(Double wasted) {
    this.wasted = wasted;
    if (wasted != null) {}
    return this;
  }

  /**
   * The cost an expired plan left unused. <code>0</code> for an active plan, and <code>null</code>
   * when unknown.
   *
   * @return wasted
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_WASTED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getWasted() {
    return wasted;
  }

  public void setWasted(Double wasted) {
    this.wasted = wasted;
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
   * @return CommitmentsAzurePrePurchasePlanCommitment
   */
  @JsonAnySetter
  public CommitmentsAzurePrePurchasePlanCommitment putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CommitmentsAzurePrePurchasePlanCommitment object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CommitmentsAzurePrePurchasePlanCommitment commitmentsAzurePrePurchasePlanCommitment =
        (CommitmentsAzurePrePurchasePlanCommitment) o;
    return Objects.equals(this.commitmentId, commitmentsAzurePrePurchasePlanCommitment.commitmentId)
        && Objects.equals(this.cost, commitmentsAzurePrePurchasePlanCommitment.cost)
        && Objects.equals(this.discount, commitmentsAzurePrePurchasePlanCommitment.discount)
        && Objects.equals(
            this.expirationDate, commitmentsAzurePrePurchasePlanCommitment.expirationDate)
        && Objects.equals(this.name, commitmentsAzurePrePurchasePlanCommitment.name)
        && Objects.equals(
            this.purchasedUnits, commitmentsAzurePrePurchasePlanCommitment.purchasedUnits)
        && Objects.equals(
            this.realizedSavingsInPeriod,
            commitmentsAzurePrePurchasePlanCommitment.realizedSavingsInPeriod)
        && Objects.equals(this.remaining, commitmentsAzurePrePurchasePlanCommitment.remaining)
        && Objects.equals(
            this.remainingPercent, commitmentsAzurePrePurchasePlanCommitment.remainingPercent)
        && Objects.equals(this.startDate, commitmentsAzurePrePurchasePlanCommitment.startDate)
        && Objects.equals(this.status, commitmentsAzurePrePurchasePlanCommitment.status)
        && Objects.equals(
            this.termLengthMonths, commitmentsAzurePrePurchasePlanCommitment.termLengthMonths)
        && Objects.equals(this.type, commitmentsAzurePrePurchasePlanCommitment.type)
        && Objects.equals(this.unitLabel, commitmentsAzurePrePurchasePlanCommitment.unitLabel)
        && Objects.equals(this.used, commitmentsAzurePrePurchasePlanCommitment.used)
        && Objects.equals(this.usedInPeriod, commitmentsAzurePrePurchasePlanCommitment.usedInPeriod)
        && Objects.equals(this.wasted, commitmentsAzurePrePurchasePlanCommitment.wasted)
        && Objects.equals(
            this.additionalProperties,
            commitmentsAzurePrePurchasePlanCommitment.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        commitmentId,
        cost,
        discount,
        expirationDate,
        name,
        purchasedUnits,
        realizedSavingsInPeriod,
        remaining,
        remainingPercent,
        startDate,
        status,
        termLengthMonths,
        type,
        unitLabel,
        used,
        usedInPeriod,
        wasted,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CommitmentsAzurePrePurchasePlanCommitment {\n");
    sb.append("    commitmentId: ").append(toIndentedString(commitmentId)).append("\n");
    sb.append("    cost: ").append(toIndentedString(cost)).append("\n");
    sb.append("    discount: ").append(toIndentedString(discount)).append("\n");
    sb.append("    expirationDate: ").append(toIndentedString(expirationDate)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    purchasedUnits: ").append(toIndentedString(purchasedUnits)).append("\n");
    sb.append("    realizedSavingsInPeriod: ")
        .append(toIndentedString(realizedSavingsInPeriod))
        .append("\n");
    sb.append("    remaining: ").append(toIndentedString(remaining)).append("\n");
    sb.append("    remainingPercent: ").append(toIndentedString(remainingPercent)).append("\n");
    sb.append("    startDate: ").append(toIndentedString(startDate)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    termLengthMonths: ").append(toIndentedString(termLengthMonths)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    unitLabel: ").append(toIndentedString(unitLabel)).append("\n");
    sb.append("    used: ").append(toIndentedString(used)).append("\n");
    sb.append("    usedInPeriod: ").append(toIndentedString(usedInPeriod)).append("\n");
    sb.append("    wasted: ").append(toIndentedString(wasted)).append("\n");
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

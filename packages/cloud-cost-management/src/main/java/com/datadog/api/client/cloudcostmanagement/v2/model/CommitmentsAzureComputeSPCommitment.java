/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.cloudcostmanagement.v2.model;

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

/** Azure Compute Savings Plan commitment details. */
@JsonPropertyOrder({
  CommitmentsAzureComputeSPCommitment.JSON_PROPERTY_BENEFIT_NAME,
  CommitmentsAzureComputeSPCommitment.JSON_PROPERTY_COMMITMENT_ID,
  CommitmentsAzureComputeSPCommitment.JSON_PROPERTY_COMMITTED_SPEND_PER_HOUR,
  CommitmentsAzureComputeSPCommitment.JSON_PROPERTY_EXPIRATION_DATE,
  CommitmentsAzureComputeSPCommitment.JSON_PROPERTY_SAVINGS_PLAN_TYPE,
  CommitmentsAzureComputeSPCommitment.JSON_PROPERTY_START_DATE,
  CommitmentsAzureComputeSPCommitment.JSON_PROPERTY_TERM_LENGTH_MONTHS,
  CommitmentsAzureComputeSPCommitment.JSON_PROPERTY_UTILIZATION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CommitmentsAzureComputeSPCommitment {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_BENEFIT_NAME = "benefit_name";
  private String benefitName;

  public static final String JSON_PROPERTY_COMMITMENT_ID = "commitment_id";
  private String commitmentId;

  public static final String JSON_PROPERTY_COMMITTED_SPEND_PER_HOUR = "committed_spend_per_hour";
  private Double committedSpendPerHour;

  public static final String JSON_PROPERTY_EXPIRATION_DATE = "expiration_date";
  private String expirationDate;

  public static final String JSON_PROPERTY_SAVINGS_PLAN_TYPE = "savings_plan_type";
  private String savingsPlanType;

  public static final String JSON_PROPERTY_START_DATE = "start_date";
  private String startDate;

  public static final String JSON_PROPERTY_TERM_LENGTH_MONTHS = "term_length_months";
  private Long termLengthMonths;

  public static final String JSON_PROPERTY_UTILIZATION = "utilization";
  private Double utilization;

  public CommitmentsAzureComputeSPCommitment() {}

  @JsonCreator
  public CommitmentsAzureComputeSPCommitment(
      @JsonProperty(required = true, value = JSON_PROPERTY_BENEFIT_NAME) String benefitName,
      @JsonProperty(required = true, value = JSON_PROPERTY_COMMITMENT_ID) String commitmentId) {
    this.benefitName = benefitName;
    this.commitmentId = commitmentId;
  }

  public CommitmentsAzureComputeSPCommitment benefitName(String benefitName) {
    this.benefitName = benefitName;
    return this;
  }

  /**
   * The display name of the Azure Savings Plan.
   *
   * @return benefitName
   */
  @JsonProperty(JSON_PROPERTY_BENEFIT_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getBenefitName() {
    return benefitName;
  }

  public void setBenefitName(String benefitName) {
    this.benefitName = benefitName;
  }

  public CommitmentsAzureComputeSPCommitment commitmentId(String commitmentId) {
    this.commitmentId = commitmentId;
    return this;
  }

  /**
   * The unique identifier of the Savings Plan.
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

  public CommitmentsAzureComputeSPCommitment committedSpendPerHour(Double committedSpendPerHour) {
    this.committedSpendPerHour = committedSpendPerHour;
    return this;
  }

  /**
   * The hourly committed spend for the Savings Plan.
   *
   * @return committedSpendPerHour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COMMITTED_SPEND_PER_HOUR)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getCommittedSpendPerHour() {
    return committedSpendPerHour;
  }

  public void setCommittedSpendPerHour(Double committedSpendPerHour) {
    this.committedSpendPerHour = committedSpendPerHour;
  }

  public CommitmentsAzureComputeSPCommitment expirationDate(String expirationDate) {
    this.expirationDate = expirationDate;
    return this;
  }

  /**
   * The expiration date of the commitment.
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

  public CommitmentsAzureComputeSPCommitment savingsPlanType(String savingsPlanType) {
    this.savingsPlanType = savingsPlanType;
    return this;
  }

  /**
   * The Azure Savings Plan type, <code>Compute</code> or <code>Database</code>, based on the
   * product order name. Omitted when the type can't be classified.
   *
   * @return savingsPlanType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SAVINGS_PLAN_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSavingsPlanType() {
    return savingsPlanType;
  }

  public void setSavingsPlanType(String savingsPlanType) {
    this.savingsPlanType = savingsPlanType;
  }

  public CommitmentsAzureComputeSPCommitment startDate(String startDate) {
    this.startDate = startDate;
    return this;
  }

  /**
   * The start date of the commitment.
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

  public CommitmentsAzureComputeSPCommitment termLengthMonths(Long termLengthMonths) {
    this.termLengthMonths = termLengthMonths;
    return this;
  }

  /**
   * The commitment term in whole months. Omitted when the term is unknown.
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

  public CommitmentsAzureComputeSPCommitment utilization(Double utilization) {
    this.utilization = utilization;
    return this;
  }

  /**
   * The utilization percentage of the commitment, from 0 to 100.
   *
   * @return utilization
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UTILIZATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getUtilization() {
    return utilization;
  }

  public void setUtilization(Double utilization) {
    this.utilization = utilization;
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
   * @return CommitmentsAzureComputeSPCommitment
   */
  @JsonAnySetter
  public CommitmentsAzureComputeSPCommitment putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CommitmentsAzureComputeSPCommitment object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CommitmentsAzureComputeSPCommitment commitmentsAzureComputeSpCommitment =
        (CommitmentsAzureComputeSPCommitment) o;
    return Objects.equals(this.benefitName, commitmentsAzureComputeSpCommitment.benefitName)
        && Objects.equals(this.commitmentId, commitmentsAzureComputeSpCommitment.commitmentId)
        && Objects.equals(
            this.committedSpendPerHour, commitmentsAzureComputeSpCommitment.committedSpendPerHour)
        && Objects.equals(this.expirationDate, commitmentsAzureComputeSpCommitment.expirationDate)
        && Objects.equals(this.savingsPlanType, commitmentsAzureComputeSpCommitment.savingsPlanType)
        && Objects.equals(this.startDate, commitmentsAzureComputeSpCommitment.startDate)
        && Objects.equals(
            this.termLengthMonths, commitmentsAzureComputeSpCommitment.termLengthMonths)
        && Objects.equals(this.utilization, commitmentsAzureComputeSpCommitment.utilization)
        && Objects.equals(
            this.additionalProperties, commitmentsAzureComputeSpCommitment.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        benefitName,
        commitmentId,
        committedSpendPerHour,
        expirationDate,
        savingsPlanType,
        startDate,
        termLengthMonths,
        utilization,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CommitmentsAzureComputeSPCommitment {\n");
    sb.append("    benefitName: ").append(toIndentedString(benefitName)).append("\n");
    sb.append("    commitmentId: ").append(toIndentedString(commitmentId)).append("\n");
    sb.append("    committedSpendPerHour: ")
        .append(toIndentedString(committedSpendPerHour))
        .append("\n");
    sb.append("    expirationDate: ").append(toIndentedString(expirationDate)).append("\n");
    sb.append("    savingsPlanType: ").append(toIndentedString(savingsPlanType)).append("\n");
    sb.append("    startDate: ").append(toIndentedString(startDate)).append("\n");
    sb.append("    termLengthMonths: ").append(toIndentedString(termLengthMonths)).append("\n");
    sb.append("    utilization: ").append(toIndentedString(utilization)).append("\n");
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

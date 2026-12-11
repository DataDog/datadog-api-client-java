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
import org.openapitools.jackson.nullable.JsonNullable;

/** AWS RDS Reserved Instance commitment details. */
@JsonPropertyOrder({
  CommitmentsAwsRDSRICommitment.JSON_PROPERTY_COMMITMENT_ID,
  CommitmentsAwsRDSRICommitment.JSON_PROPERTY_DATABASE_ENGINE,
  CommitmentsAwsRDSRICommitment.JSON_PROPERTY_EXPIRATION_DATE,
  CommitmentsAwsRDSRICommitment.JSON_PROPERTY_INSTANCE_TYPE,
  CommitmentsAwsRDSRICommitment.JSON_PROPERTY_IS_MULTI_AZ,
  CommitmentsAwsRDSRICommitment.JSON_PROPERTY_NUMBER_OF_NFUS,
  CommitmentsAwsRDSRICommitment.JSON_PROPERTY_NUMBER_OF_RESERVATIONS,
  CommitmentsAwsRDSRICommitment.JSON_PROPERTY_PURCHASE_OPTION,
  CommitmentsAwsRDSRICommitment.JSON_PROPERTY_REGION,
  CommitmentsAwsRDSRICommitment.JSON_PROPERTY_START_DATE,
  CommitmentsAwsRDSRICommitment.JSON_PROPERTY_TERM_LENGTH_MONTHS,
  CommitmentsAwsRDSRICommitment.JSON_PROPERTY_UTILIZATION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CommitmentsAwsRDSRICommitment {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMMITMENT_ID = "commitment_id";
  private String commitmentId;

  public static final String JSON_PROPERTY_DATABASE_ENGINE = "database_engine";
  private String databaseEngine;

  public static final String JSON_PROPERTY_EXPIRATION_DATE = "expiration_date";
  private String expirationDate;

  public static final String JSON_PROPERTY_INSTANCE_TYPE = "instance_type";
  private String instanceType;

  public static final String JSON_PROPERTY_IS_MULTI_AZ = "is_multi_az";
  private Boolean isMultiAz;

  public static final String JSON_PROPERTY_NUMBER_OF_NFUS = "number_of_nfus";
  private JsonNullable<Double> numberOfNfus = JsonNullable.<Double>undefined();

  public static final String JSON_PROPERTY_NUMBER_OF_RESERVATIONS = "number_of_reservations";
  private JsonNullable<Double> numberOfReservations = JsonNullable.<Double>undefined();

  public static final String JSON_PROPERTY_PURCHASE_OPTION = "purchase_option";
  private String purchaseOption;

  public static final String JSON_PROPERTY_REGION = "region";
  private String region;

  public static final String JSON_PROPERTY_START_DATE = "start_date";
  private String startDate;

  public static final String JSON_PROPERTY_TERM_LENGTH_MONTHS = "term_length_months";
  private Long termLengthMonths;

  public static final String JSON_PROPERTY_UTILIZATION = "utilization";
  private Double utilization;

  public CommitmentsAwsRDSRICommitment() {}

  @JsonCreator
  public CommitmentsAwsRDSRICommitment(
      @JsonProperty(required = true, value = JSON_PROPERTY_COMMITMENT_ID) String commitmentId,
      @JsonProperty(required = true, value = JSON_PROPERTY_DATABASE_ENGINE) String databaseEngine,
      @JsonProperty(required = true, value = JSON_PROPERTY_INSTANCE_TYPE) String instanceType,
      @JsonProperty(required = true, value = JSON_PROPERTY_PURCHASE_OPTION) String purchaseOption,
      @JsonProperty(required = true, value = JSON_PROPERTY_REGION) String region) {
    this.commitmentId = commitmentId;
    this.databaseEngine = databaseEngine;
    this.instanceType = instanceType;
    this.purchaseOption = purchaseOption;
    this.region = region;
  }

  public CommitmentsAwsRDSRICommitment commitmentId(String commitmentId) {
    this.commitmentId = commitmentId;
    return this;
  }

  /**
   * The unique identifier of the Reserved Instance.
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

  public CommitmentsAwsRDSRICommitment databaseEngine(String databaseEngine) {
    this.databaseEngine = databaseEngine;
    return this;
  }

  /**
   * The database engine of the Reserved Instance.
   *
   * @return databaseEngine
   */
  @JsonProperty(JSON_PROPERTY_DATABASE_ENGINE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDatabaseEngine() {
    return databaseEngine;
  }

  public void setDatabaseEngine(String databaseEngine) {
    this.databaseEngine = databaseEngine;
  }

  public CommitmentsAwsRDSRICommitment expirationDate(String expirationDate) {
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

  public CommitmentsAwsRDSRICommitment instanceType(String instanceType) {
    this.instanceType = instanceType;
    return this;
  }

  /**
   * The RDS instance type.
   *
   * @return instanceType
   */
  @JsonProperty(JSON_PROPERTY_INSTANCE_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getInstanceType() {
    return instanceType;
  }

  public void setInstanceType(String instanceType) {
    this.instanceType = instanceType;
  }

  public CommitmentsAwsRDSRICommitment isMultiAz(Boolean isMultiAz) {
    this.isMultiAz = isMultiAz;
    return this;
  }

  /**
   * Whether the Reserved Instance is Multi-AZ.
   *
   * @return isMultiAz
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IS_MULTI_AZ)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getIsMultiAz() {
    return isMultiAz;
  }

  public void setIsMultiAz(Boolean isMultiAz) {
    this.isMultiAz = isMultiAz;
  }

  public CommitmentsAwsRDSRICommitment numberOfNfus(Double numberOfNfus) {
    this.numberOfNfus = JsonNullable.<Double>of(numberOfNfus);
    return this;
  }

  /**
   * The number of Normalized Capacity Units.
   *
   * @return numberOfNfus
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Double getNumberOfNfus() {
    return numberOfNfus.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_NUMBER_OF_NFUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Double> getNumberOfNfus_JsonNullable() {
    return numberOfNfus;
  }

  @JsonProperty(JSON_PROPERTY_NUMBER_OF_NFUS)
  public void setNumberOfNfus_JsonNullable(JsonNullable<Double> numberOfNfus) {
    this.numberOfNfus = numberOfNfus;
  }

  public void setNumberOfNfus(Double numberOfNfus) {
    this.numberOfNfus = JsonNullable.<Double>of(numberOfNfus);
  }

  public CommitmentsAwsRDSRICommitment numberOfReservations(Double numberOfReservations) {
    this.numberOfReservations = JsonNullable.<Double>of(numberOfReservations);
    return this;
  }

  /**
   * The number of reserved instances.
   *
   * @return numberOfReservations
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Double getNumberOfReservations() {
    return numberOfReservations.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_NUMBER_OF_RESERVATIONS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Double> getNumberOfReservations_JsonNullable() {
    return numberOfReservations;
  }

  @JsonProperty(JSON_PROPERTY_NUMBER_OF_RESERVATIONS)
  public void setNumberOfReservations_JsonNullable(JsonNullable<Double> numberOfReservations) {
    this.numberOfReservations = numberOfReservations;
  }

  public void setNumberOfReservations(Double numberOfReservations) {
    this.numberOfReservations = JsonNullable.<Double>of(numberOfReservations);
  }

  public CommitmentsAwsRDSRICommitment purchaseOption(String purchaseOption) {
    this.purchaseOption = purchaseOption;
    return this;
  }

  /**
   * The payment option for the Reserved Instance.
   *
   * @return purchaseOption
   */
  @JsonProperty(JSON_PROPERTY_PURCHASE_OPTION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getPurchaseOption() {
    return purchaseOption;
  }

  public void setPurchaseOption(String purchaseOption) {
    this.purchaseOption = purchaseOption;
  }

  public CommitmentsAwsRDSRICommitment region(String region) {
    this.region = region;
    return this;
  }

  /**
   * The AWS region of the Reserved Instance.
   *
   * @return region
   */
  @JsonProperty(JSON_PROPERTY_REGION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRegion() {
    return region;
  }

  public void setRegion(String region) {
    this.region = region;
  }

  public CommitmentsAwsRDSRICommitment startDate(String startDate) {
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

  public CommitmentsAwsRDSRICommitment termLengthMonths(Long termLengthMonths) {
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

  public CommitmentsAwsRDSRICommitment utilization(Double utilization) {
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
   * @return CommitmentsAwsRDSRICommitment
   */
  @JsonAnySetter
  public CommitmentsAwsRDSRICommitment putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CommitmentsAwsRDSRICommitment object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CommitmentsAwsRDSRICommitment commitmentsAwsRdsriCommitment = (CommitmentsAwsRDSRICommitment) o;
    return Objects.equals(this.commitmentId, commitmentsAwsRdsriCommitment.commitmentId)
        && Objects.equals(this.databaseEngine, commitmentsAwsRdsriCommitment.databaseEngine)
        && Objects.equals(this.expirationDate, commitmentsAwsRdsriCommitment.expirationDate)
        && Objects.equals(this.instanceType, commitmentsAwsRdsriCommitment.instanceType)
        && Objects.equals(this.isMultiAz, commitmentsAwsRdsriCommitment.isMultiAz)
        && Objects.equals(this.numberOfNfus, commitmentsAwsRdsriCommitment.numberOfNfus)
        && Objects.equals(
            this.numberOfReservations, commitmentsAwsRdsriCommitment.numberOfReservations)
        && Objects.equals(this.purchaseOption, commitmentsAwsRdsriCommitment.purchaseOption)
        && Objects.equals(this.region, commitmentsAwsRdsriCommitment.region)
        && Objects.equals(this.startDate, commitmentsAwsRdsriCommitment.startDate)
        && Objects.equals(this.termLengthMonths, commitmentsAwsRdsriCommitment.termLengthMonths)
        && Objects.equals(this.utilization, commitmentsAwsRdsriCommitment.utilization)
        && Objects.equals(
            this.additionalProperties, commitmentsAwsRdsriCommitment.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        commitmentId,
        databaseEngine,
        expirationDate,
        instanceType,
        isMultiAz,
        numberOfNfus,
        numberOfReservations,
        purchaseOption,
        region,
        startDate,
        termLengthMonths,
        utilization,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CommitmentsAwsRDSRICommitment {\n");
    sb.append("    commitmentId: ").append(toIndentedString(commitmentId)).append("\n");
    sb.append("    databaseEngine: ").append(toIndentedString(databaseEngine)).append("\n");
    sb.append("    expirationDate: ").append(toIndentedString(expirationDate)).append("\n");
    sb.append("    instanceType: ").append(toIndentedString(instanceType)).append("\n");
    sb.append("    isMultiAz: ").append(toIndentedString(isMultiAz)).append("\n");
    sb.append("    numberOfNfus: ").append(toIndentedString(numberOfNfus)).append("\n");
    sb.append("    numberOfReservations: ")
        .append(toIndentedString(numberOfReservations))
        .append("\n");
    sb.append("    purchaseOption: ").append(toIndentedString(purchaseOption)).append("\n");
    sb.append("    region: ").append(toIndentedString(region)).append("\n");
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

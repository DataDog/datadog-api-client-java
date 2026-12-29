/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/** GCP Flex committed use discount details. */
@JsonPropertyOrder({
  CommitmentsGcpFlexCUDCommitment.JSON_PROPERTY_COMMITMENT_ID,
  CommitmentsGcpFlexCUDCommitment.JSON_PROPERTY_COMMITTED_SPEND_PER_HOUR,
  CommitmentsGcpFlexCUDCommitment.JSON_PROPERTY_DESCRIPTION,
  CommitmentsGcpFlexCUDCommitment.JSON_PROPERTY_EXPIRATION_DATE,
  CommitmentsGcpFlexCUDCommitment.JSON_PROPERTY_START_DATE,
  CommitmentsGcpFlexCUDCommitment.JSON_PROPERTY_TERM_LENGTH_MONTHS,
  CommitmentsGcpFlexCUDCommitment.JSON_PROPERTY_UTILIZATION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CommitmentsGcpFlexCUDCommitment {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMMITMENT_ID = "commitment_id";
  private String commitmentId;

  public static final String JSON_PROPERTY_COMMITTED_SPEND_PER_HOUR = "committed_spend_per_hour";
  private Double committedSpendPerHour;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_EXPIRATION_DATE = "expiration_date";
  private String expirationDate;

  public static final String JSON_PROPERTY_START_DATE = "start_date";
  private String startDate;

  public static final String JSON_PROPERTY_TERM_LENGTH_MONTHS = "term_length_months";
  private Long termLengthMonths;

  public static final String JSON_PROPERTY_UTILIZATION = "utilization";
  private Double utilization;

  public CommitmentsGcpFlexCUDCommitment() {}

  @JsonCreator
  public CommitmentsGcpFlexCUDCommitment(
      @JsonProperty(required = true, value = JSON_PROPERTY_COMMITMENT_ID) String commitmentId) {
    this.commitmentId = commitmentId;
  }

  public CommitmentsGcpFlexCUDCommitment commitmentId(String commitmentId) {
    this.commitmentId = commitmentId;
    return this;
  }

  /**
   * The unique identifier of the commitment.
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

  public CommitmentsGcpFlexCUDCommitment committedSpendPerHour(Double committedSpendPerHour) {
    this.committedSpendPerHour = committedSpendPerHour;
    return this;
  }

  /**
   * The hourly committed spend for the commitment. Omitted when the metadata export is unavailable.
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

  public CommitmentsGcpFlexCUDCommitment description(String description) {
    this.description = description;
    return this;
  }

  /**
   * The SKU description of the commitment. Omitted when the metadata export is unavailable.
   *
   * @return description
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public CommitmentsGcpFlexCUDCommitment expirationDate(String expirationDate) {
    this.expirationDate = expirationDate;
    return this;
  }

  /**
   * The expiration date of the commitment. Omitted when unknown.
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

  public CommitmentsGcpFlexCUDCommitment startDate(String startDate) {
    this.startDate = startDate;
    return this;
  }

  /**
   * The start date of the commitment. Omitted when unknown.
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

  public CommitmentsGcpFlexCUDCommitment termLengthMonths(Long termLengthMonths) {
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

  public CommitmentsGcpFlexCUDCommitment utilization(Double utilization) {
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

  /** Return true if this CommitmentsGcpFlexCUDCommitment object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CommitmentsGcpFlexCUDCommitment commitmentsGcpFlexCudCommitment =
        (CommitmentsGcpFlexCUDCommitment) o;
    return Objects.equals(this.commitmentId, commitmentsGcpFlexCudCommitment.commitmentId)
        && Objects.equals(
            this.committedSpendPerHour, commitmentsGcpFlexCudCommitment.committedSpendPerHour)
        && Objects.equals(this.description, commitmentsGcpFlexCudCommitment.description)
        && Objects.equals(this.expirationDate, commitmentsGcpFlexCudCommitment.expirationDate)
        && Objects.equals(this.startDate, commitmentsGcpFlexCudCommitment.startDate)
        && Objects.equals(this.termLengthMonths, commitmentsGcpFlexCudCommitment.termLengthMonths)
        && Objects.equals(this.utilization, commitmentsGcpFlexCudCommitment.utilization);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        commitmentId,
        committedSpendPerHour,
        description,
        expirationDate,
        startDate,
        termLengthMonths,
        utilization);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CommitmentsGcpFlexCUDCommitment {\n");
    sb.append("    commitmentId: ").append(toIndentedString(commitmentId)).append("\n");
    sb.append("    committedSpendPerHour: ")
        .append(toIndentedString(committedSpendPerHour))
        .append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    expirationDate: ").append(toIndentedString(expirationDate)).append("\n");
    sb.append("    startDate: ").append(toIndentedString(startDate)).append("\n");
    sb.append("    termLengthMonths: ").append(toIndentedString(termLengthMonths)).append("\n");
    sb.append("    utilization: ").append(toIndentedString(utilization)).append("\n");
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

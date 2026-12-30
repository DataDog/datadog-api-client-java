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

/** Health of the committed use discount metadata export of a GCP billing account. */
@JsonPropertyOrder({
  CommitmentsGcpMetadataExportStatus.JSON_PROPERTY_BILLING_ACCOUNT_ID,
  CommitmentsGcpMetadataExportStatus.JSON_PROPERTY_ERROR_CODES,
  CommitmentsGcpMetadataExportStatus.JSON_PROPERTY_STATUS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CommitmentsGcpMetadataExportStatus {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_BILLING_ACCOUNT_ID = "billing_account_id";
  private String billingAccountId;

  public static final String JSON_PROPERTY_ERROR_CODES = "error_codes";
  private List<Integer> errorCodes = null;

  public static final String JSON_PROPERTY_STATUS = "status";
  private CommitmentsGcpMetadataExportState status;

  public CommitmentsGcpMetadataExportStatus() {}

  @JsonCreator
  public CommitmentsGcpMetadataExportStatus(
      @JsonProperty(required = true, value = JSON_PROPERTY_BILLING_ACCOUNT_ID)
          String billingAccountId,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS)
          CommitmentsGcpMetadataExportState status) {
    this.billingAccountId = billingAccountId;
    this.status = status;
    this.unparsed |= !status.isValid();
  }

  public CommitmentsGcpMetadataExportStatus billingAccountId(String billingAccountId) {
    this.billingAccountId = billingAccountId;
    return this;
  }

  /**
   * The GCP billing account ID.
   *
   * @return billingAccountId
   */
  @JsonProperty(JSON_PROPERTY_BILLING_ACCOUNT_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getBillingAccountId() {
    return billingAccountId;
  }

  public void setBillingAccountId(String billingAccountId) {
    this.billingAccountId = billingAccountId;
  }

  public CommitmentsGcpMetadataExportStatus errorCodes(List<Integer> errorCodes) {
    this.errorCodes = errorCodes;
    return this;
  }

  public CommitmentsGcpMetadataExportStatus addErrorCodesItem(Integer errorCodesItem) {
    if (this.errorCodes == null) {
      this.errorCodes = new ArrayList<>();
    }
    this.errorCodes.add(errorCodesItem);
    return this;
  }

  /**
   * Error codes reported for the metadata export. Omitted when there are none.
   *
   * @return errorCodes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ERROR_CODES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<Integer> getErrorCodes() {
    return errorCodes;
  }

  public void setErrorCodes(List<Integer> errorCodes) {
    this.errorCodes = errorCodes;
  }

  public CommitmentsGcpMetadataExportStatus status(CommitmentsGcpMetadataExportState status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * State of the committed use discount metadata export of a GCP billing account.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public CommitmentsGcpMetadataExportState getStatus() {
    return status;
  }

  public void setStatus(CommitmentsGcpMetadataExportState status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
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
   * @return CommitmentsGcpMetadataExportStatus
   */
  @JsonAnySetter
  public CommitmentsGcpMetadataExportStatus putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CommitmentsGcpMetadataExportStatus object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CommitmentsGcpMetadataExportStatus commitmentsGcpMetadataExportStatus =
        (CommitmentsGcpMetadataExportStatus) o;
    return Objects.equals(
            this.billingAccountId, commitmentsGcpMetadataExportStatus.billingAccountId)
        && Objects.equals(this.errorCodes, commitmentsGcpMetadataExportStatus.errorCodes)
        && Objects.equals(this.status, commitmentsGcpMetadataExportStatus.status)
        && Objects.equals(
            this.additionalProperties, commitmentsGcpMetadataExportStatus.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(billingAccountId, errorCodes, status, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CommitmentsGcpMetadataExportStatus {\n");
    sb.append("    billingAccountId: ").append(toIndentedString(billingAccountId)).append("\n");
    sb.append("    errorCodes: ").append(toIndentedString(errorCodes)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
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

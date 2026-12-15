/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.cloudintegrations.v2.model;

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

/** Attributes for an AWS managed policy validation response. */
@JsonPropertyOrder({
  AWSManagedPolicyValidationResponseAttributes.JSON_PROPERTY_IAM_IDENTITY_NAME,
  AWSManagedPolicyValidationResponseAttributes.JSON_PROPERTY_STATUS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AWSManagedPolicyValidationResponseAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_IAM_IDENTITY_NAME = "iam_identity_name";
  private String iamIdentityName;

  public static final String JSON_PROPERTY_STATUS = "status";
  private AWSManagedPolicyValidationStatus status;

  public AWSManagedPolicyValidationResponseAttributes() {}

  @JsonCreator
  public AWSManagedPolicyValidationResponseAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS)
          AWSManagedPolicyValidationStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
  }

  public AWSManagedPolicyValidationResponseAttributes iamIdentityName(String iamIdentityName) {
    this.iamIdentityName = iamIdentityName;
    return this;
  }

  /**
   * Name of the IAM role or IAM user that was checked. Omitted when Datadog could not determine it.
   *
   * @return iamIdentityName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IAM_IDENTITY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getIamIdentityName() {
    return iamIdentityName;
  }

  public void setIamIdentityName(String iamIdentityName) {
    this.iamIdentityName = iamIdentityName;
  }

  public AWSManagedPolicyValidationResponseAttributes status(
      AWSManagedPolicyValidationStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * Result of the managed policy check. <code>VALIDATION_STATUS_OK</code> means the policy is
   * attached and <code>VALIDATION_STATUS_MISSING_POLICY</code> means it is not. <code>
   * VALIDATION_STATUS_CREDENTIAL_ERROR</code> and <code>VALIDATION_STATUS_PERMISSION_ERROR</code>
   * mean Datadog could not complete the check because it could not assume the integration's
   * credentials or was not allowed to list its attached policies. <code>
   * VALIDATION_STATUS_UNSPECIFIED</code> is the default value and is not returned for a completed
   * check; treat it as an unknown result.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public AWSManagedPolicyValidationStatus getStatus() {
    return status;
  }

  public void setStatus(AWSManagedPolicyValidationStatus status) {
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
   * @return AWSManagedPolicyValidationResponseAttributes
   */
  @JsonAnySetter
  public AWSManagedPolicyValidationResponseAttributes putAdditionalProperty(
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

  /** Return true if this AWSManagedPolicyValidationResponseAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AWSManagedPolicyValidationResponseAttributes awsManagedPolicyValidationResponseAttributes =
        (AWSManagedPolicyValidationResponseAttributes) o;
    return Objects.equals(
            this.iamIdentityName, awsManagedPolicyValidationResponseAttributes.iamIdentityName)
        && Objects.equals(this.status, awsManagedPolicyValidationResponseAttributes.status)
        && Objects.equals(
            this.additionalProperties,
            awsManagedPolicyValidationResponseAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(iamIdentityName, status, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AWSManagedPolicyValidationResponseAttributes {\n");
    sb.append("    iamIdentityName: ").append(toIndentedString(iamIdentityName)).append("\n");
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

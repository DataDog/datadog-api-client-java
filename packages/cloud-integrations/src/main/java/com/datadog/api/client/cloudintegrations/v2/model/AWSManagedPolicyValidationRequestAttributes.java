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

/** Attributes for an AWS managed policy validation request. */
@JsonPropertyOrder({
  AWSManagedPolicyValidationRequestAttributes.JSON_PROPERTY_ACCOUNT_ID,
  AWSManagedPolicyValidationRequestAttributes.JSON_PROPERTY_MANAGED_POLICY_NAME
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AWSManagedPolicyValidationRequestAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACCOUNT_ID = "account_id";
  private String accountId;

  public static final String JSON_PROPERTY_MANAGED_POLICY_NAME = "managed_policy_name";
  private String managedPolicyName;

  public AWSManagedPolicyValidationRequestAttributes() {}

  @JsonCreator
  public AWSManagedPolicyValidationRequestAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_ACCOUNT_ID) String accountId,
      @JsonProperty(required = true, value = JSON_PROPERTY_MANAGED_POLICY_NAME)
          String managedPolicyName) {
    this.accountId = accountId;
    this.managedPolicyName = managedPolicyName;
  }

  public AWSManagedPolicyValidationRequestAttributes accountId(String accountId) {
    this.accountId = accountId;
    return this;
  }

  /**
   * Your AWS Account ID without dashes.
   *
   * @return accountId
   */
  @JsonProperty(JSON_PROPERTY_ACCOUNT_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getAccountId() {
    return accountId;
  }

  public void setAccountId(String accountId) {
    this.accountId = accountId;
  }

  public AWSManagedPolicyValidationRequestAttributes managedPolicyName(String managedPolicyName) {
    this.managedPolicyName = managedPolicyName;
    return this;
  }

  /**
   * Name of the AWS managed IAM policy to check, without the ARN prefix. Include the policy's path
   * if it has one, for example <code>job-function/ViewOnlyAccess</code>.
   *
   * @return managedPolicyName
   */
  @JsonProperty(JSON_PROPERTY_MANAGED_POLICY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getManagedPolicyName() {
    return managedPolicyName;
  }

  public void setManagedPolicyName(String managedPolicyName) {
    this.managedPolicyName = managedPolicyName;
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
   * @return AWSManagedPolicyValidationRequestAttributes
   */
  @JsonAnySetter
  public AWSManagedPolicyValidationRequestAttributes putAdditionalProperty(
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

  /** Return true if this AWSManagedPolicyValidationRequestAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AWSManagedPolicyValidationRequestAttributes awsManagedPolicyValidationRequestAttributes =
        (AWSManagedPolicyValidationRequestAttributes) o;
    return Objects.equals(this.accountId, awsManagedPolicyValidationRequestAttributes.accountId)
        && Objects.equals(
            this.managedPolicyName, awsManagedPolicyValidationRequestAttributes.managedPolicyName)
        && Objects.equals(
            this.additionalProperties,
            awsManagedPolicyValidationRequestAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(accountId, managedPolicyName, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AWSManagedPolicyValidationRequestAttributes {\n");
    sb.append("    accountId: ").append(toIndentedString(accountId)).append("\n");
    sb.append("    managedPolicyName: ").append(toIndentedString(managedPolicyName)).append("\n");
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

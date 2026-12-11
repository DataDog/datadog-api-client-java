/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.accountmanagement.v2.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Attributes to update on an AWS cloud authentication intake mapping. At least one attribute must
 * be provided.
 */
@JsonPropertyOrder({
  AWSCloudAuthIntakeMappingUpdateAttributes.JSON_PROPERTY_ARN_PATTERN,
  AWSCloudAuthIntakeMappingUpdateAttributes.JSON_PROPERTY_CAPABILITIES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AWSCloudAuthIntakeMappingUpdateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ARN_PATTERN = "arn_pattern";
  private String arnPattern;

  public static final String JSON_PROPERTY_CAPABILITIES = "capabilities";
  private List<String> capabilities = null;

  public AWSCloudAuthIntakeMappingUpdateAttributes arnPattern(String arnPattern) {
    this.arnPattern = arnPattern;
    return this;
  }

  /**
   * AWS caller ARN pattern allowed to authenticate for telemetry submission. ARN syntax and AWS
   * integration membership are validated by the server. For an assumed role, use the STS
   * assumed-role ARN with a trailing /* wildcard to match its sessions.
   *
   * @return arnPattern
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ARN_PATTERN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getArnPattern() {
    return arnPattern;
  }

  public void setArnPattern(String arnPattern) {
    this.arnPattern = arnPattern;
  }

  public AWSCloudAuthIntakeMappingUpdateAttributes capabilities(List<String> capabilities) {
    this.capabilities = capabilities;
    return this;
  }

  public AWSCloudAuthIntakeMappingUpdateAttributes addCapabilitiesItem(String capabilitiesItem) {
    if (this.capabilities == null) {
      this.capabilities = new ArrayList<>();
    }
    this.capabilities.add(capabilitiesItem);
    return this;
  }

  /**
   * Workload capabilities enabled on the intake mapping. The only supported value is <code>
   * par_enrollment</code>, which allows Private Action Runner enrollment through this mapping.
   * Adding or removing it requires the <code>on_prem_runner_write</code> permission in addition to
   * the permission to edit the mapping. If you omit this field when you create a mapping, no
   * capabilities are enabled. The API rejects unknown and duplicate values.
   *
   * @return capabilities
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CAPABILITIES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getCapabilities() {
    return capabilities;
  }

  public void setCapabilities(List<String> capabilities) {
    this.capabilities = capabilities;
  }

  /** Return true if this AWSCloudAuthIntakeMappingUpdateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AWSCloudAuthIntakeMappingUpdateAttributes awsCloudAuthIntakeMappingUpdateAttributes =
        (AWSCloudAuthIntakeMappingUpdateAttributes) o;
    return Objects.equals(this.arnPattern, awsCloudAuthIntakeMappingUpdateAttributes.arnPattern)
        && Objects.equals(
            this.capabilities, awsCloudAuthIntakeMappingUpdateAttributes.capabilities);
  }

  @Override
  public int hashCode() {
    return Objects.hash(arnPattern, capabilities);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AWSCloudAuthIntakeMappingUpdateAttributes {\n");
    sb.append("    arnPattern: ").append(toIndentedString(arnPattern)).append("\n");
    sb.append("    capabilities: ").append(toIndentedString(capabilities)).append("\n");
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

/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.accountmanagement.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/** Data for creating an HCP Terraform persona mapping. */
@JsonPropertyOrder({
  TerraformCloudAuthPersonaMappingCreateData.JSON_PROPERTY_ATTRIBUTES,
  TerraformCloudAuthPersonaMappingCreateData.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class TerraformCloudAuthPersonaMappingCreateData {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ATTRIBUTES = "attributes";
  private TerraformCloudAuthPersonaMappingCreateAttributes attributes;

  public static final String JSON_PROPERTY_TYPE = "type";
  private TerraformCloudAuthPersonaMappingType type =
      TerraformCloudAuthPersonaMappingType.TERRAFORM_CLOUD_AUTH_CONFIG;

  public TerraformCloudAuthPersonaMappingCreateData() {}

  @JsonCreator
  public TerraformCloudAuthPersonaMappingCreateData(
      @JsonProperty(required = true, value = JSON_PROPERTY_ATTRIBUTES)
          TerraformCloudAuthPersonaMappingCreateAttributes attributes,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          TerraformCloudAuthPersonaMappingType type) {
    this.attributes = attributes;
    this.unparsed |= attributes.unparsed;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public TerraformCloudAuthPersonaMappingCreateData attributes(
      TerraformCloudAuthPersonaMappingCreateAttributes attributes) {
    this.attributes = attributes;
    this.unparsed |= attributes.unparsed;
    return this;
  }

  /**
   * Attributes for creating an HCP Terraform persona mapping.
   *
   * @return attributes
   */
  @JsonProperty(JSON_PROPERTY_ATTRIBUTES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TerraformCloudAuthPersonaMappingCreateAttributes getAttributes() {
    return attributes;
  }

  public void setAttributes(TerraformCloudAuthPersonaMappingCreateAttributes attributes) {
    this.attributes = attributes;
    if (attributes != null) {
      this.unparsed |= attributes.unparsed;
    }
  }

  public TerraformCloudAuthPersonaMappingCreateData type(
      TerraformCloudAuthPersonaMappingType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Type identifier for an HCP Terraform persona mapping.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TerraformCloudAuthPersonaMappingType getType() {
    return type;
  }

  public void setType(TerraformCloudAuthPersonaMappingType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  /** Return true if this TerraformCloudAuthPersonaMappingCreateData object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TerraformCloudAuthPersonaMappingCreateData terraformCloudAuthPersonaMappingCreateData =
        (TerraformCloudAuthPersonaMappingCreateData) o;
    return Objects.equals(this.attributes, terraformCloudAuthPersonaMappingCreateData.attributes)
        && Objects.equals(this.type, terraformCloudAuthPersonaMappingCreateData.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(attributes, type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TerraformCloudAuthPersonaMappingCreateData {\n");
    sb.append("    attributes: ").append(toIndentedString(attributes)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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

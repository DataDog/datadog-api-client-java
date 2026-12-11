/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.accountmanagement.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Attributes of the created role. */
@JsonPropertyOrder({
  RoleCreateAttributes.JSON_PROPERTY_CREATED_AT,
  RoleCreateAttributes.JSON_PROPERTY_DEFAULT_PERMISSIONS_OPT_OUT,
  RoleCreateAttributes.JSON_PROPERTY_MODIFIED_AT,
  RoleCreateAttributes.JSON_PROPERTY_NAME,
  RoleCreateAttributes.JSON_PROPERTY_RECEIVES_PERMISSIONS_FROM
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RoleCreateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_DEFAULT_PERMISSIONS_OPT_OUT =
      "default_permissions_opt_out";
  private Boolean defaultPermissionsOptOut;

  public static final String JSON_PROPERTY_MODIFIED_AT = "modified_at";
  private OffsetDateTime modifiedAt;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_RECEIVES_PERMISSIONS_FROM = "receives_permissions_from";
  private List<String> receivesPermissionsFrom = null;

  public RoleCreateAttributes() {}

  @JsonCreator
  public RoleCreateAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name) {
    this.name = name;
  }

  /**
   * Creation time of the role.
   *
   * @return createdAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public RoleCreateAttributes defaultPermissionsOptOut(Boolean defaultPermissionsOptOut) {
    this.defaultPermissionsOptOut = defaultPermissionsOptOut;
    return this;
  }

  /**
   * Whether to exclude restricted default permissions from this role. Restricted default
   * permissions are automatically assigned to every role by default. Set this field to <code>true
   * </code> to exclude them. Some of these permissions can only be excluded after Minimal Access
   * Roles is enabled for the organization.
   *
   * @return defaultPermissionsOptOut
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DEFAULT_PERMISSIONS_OPT_OUT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getDefaultPermissionsOptOut() {
    return defaultPermissionsOptOut;
  }

  public void setDefaultPermissionsOptOut(Boolean defaultPermissionsOptOut) {
    this.defaultPermissionsOptOut = defaultPermissionsOptOut;
  }

  /**
   * Time of last role modification.
   *
   * @return modifiedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MODIFIED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getModifiedAt() {
    return modifiedAt;
  }

  public RoleCreateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the role.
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

  public RoleCreateAttributes receivesPermissionsFrom(List<String> receivesPermissionsFrom) {
    this.receivesPermissionsFrom = receivesPermissionsFrom;
    return this;
  }

  public RoleCreateAttributes addReceivesPermissionsFromItem(String receivesPermissionsFromItem) {
    if (this.receivesPermissionsFrom == null) {
      this.receivesPermissionsFrom = new ArrayList<>();
    }
    this.receivesPermissionsFrom.add(receivesPermissionsFromItem);
    return this;
  }

  /**
   * The managed role from which this role automatically inherits new permissions. Specify one of
   * the following: "Datadog Admin Role", "Datadog Standard Role", or "Datadog Read Only Role". If
   * empty or not specified, the role does not automatically inherit permissions from any managed
   * role.
   *
   * @return receivesPermissionsFrom
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RECEIVES_PERMISSIONS_FROM)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getReceivesPermissionsFrom() {
    return receivesPermissionsFrom;
  }

  public void setReceivesPermissionsFrom(List<String> receivesPermissionsFrom) {
    this.receivesPermissionsFrom = receivesPermissionsFrom;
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
   * @return RoleCreateAttributes
   */
  @JsonAnySetter
  public RoleCreateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RoleCreateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RoleCreateAttributes roleCreateAttributes = (RoleCreateAttributes) o;
    return Objects.equals(this.createdAt, roleCreateAttributes.createdAt)
        && Objects.equals(
            this.defaultPermissionsOptOut, roleCreateAttributes.defaultPermissionsOptOut)
        && Objects.equals(this.modifiedAt, roleCreateAttributes.modifiedAt)
        && Objects.equals(this.name, roleCreateAttributes.name)
        && Objects.equals(
            this.receivesPermissionsFrom, roleCreateAttributes.receivesPermissionsFrom)
        && Objects.equals(this.additionalProperties, roleCreateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        createdAt,
        defaultPermissionsOptOut,
        modifiedAt,
        name,
        receivesPermissionsFrom,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RoleCreateAttributes {\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    defaultPermissionsOptOut: ")
        .append(toIndentedString(defaultPermissionsOptOut))
        .append("\n");
    sb.append("    modifiedAt: ").append(toIndentedString(modifiedAt)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    receivesPermissionsFrom: ")
        .append(toIndentedString(receivesPermissionsFrom))
        .append("\n");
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

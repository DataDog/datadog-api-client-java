/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.accountmanagement.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Resources related to the access token entry in the mixed list response. */
@JsonPropertyOrder({
  AccessTokenListItemRelationships.JSON_PROPERTY_LEAK_INFORMATION,
  AccessTokenListItemRelationships.JSON_PROPERTY_OWNED_BY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AccessTokenListItemRelationships {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_LEAK_INFORMATION = "leak_information";
  private RelationshipToLeakedKey leakInformation;

  public static final String JSON_PROPERTY_OWNED_BY = "owned_by";
  private RelationshipToAccessTokenOwner ownedBy;

  public AccessTokenListItemRelationships leakInformation(RelationshipToLeakedKey leakInformation) {
    this.leakInformation = leakInformation;
    this.unparsed |= leakInformation.unparsed;
    return this;
  }

  /**
   * Relationship to the leak the access token was found in. <code>data</code> is null when the
   * access token has not been detected as leaked.
   *
   * @return leakInformation
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LEAK_INFORMATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RelationshipToLeakedKey getLeakInformation() {
    return leakInformation;
  }

  public void setLeakInformation(RelationshipToLeakedKey leakInformation) {
    this.leakInformation = leakInformation;
    if (leakInformation != null) {
      this.unparsed |= leakInformation.unparsed;
    }
  }

  public AccessTokenListItemRelationships ownedBy(RelationshipToAccessTokenOwner ownedBy) {
    this.ownedBy = ownedBy;
    this.unparsed |= ownedBy.unparsed;
    return this;
  }

  /**
   * Relationship to the access token's owner.
   *
   * @return ownedBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OWNED_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RelationshipToAccessTokenOwner getOwnedBy() {
    return ownedBy;
  }

  public void setOwnedBy(RelationshipToAccessTokenOwner ownedBy) {
    this.ownedBy = ownedBy;
    if (ownedBy != null) {
      this.unparsed |= ownedBy.unparsed;
    }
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
   * @return AccessTokenListItemRelationships
   */
  @JsonAnySetter
  public AccessTokenListItemRelationships putAdditionalProperty(String key, Object value) {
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

  /** Return true if this AccessTokenListItemRelationships object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AccessTokenListItemRelationships accessTokenListItemRelationships =
        (AccessTokenListItemRelationships) o;
    return Objects.equals(this.leakInformation, accessTokenListItemRelationships.leakInformation)
        && Objects.equals(this.ownedBy, accessTokenListItemRelationships.ownedBy)
        && Objects.equals(
            this.additionalProperties, accessTokenListItemRelationships.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(leakInformation, ownedBy, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AccessTokenListItemRelationships {\n");
    sb.append("    leakInformation: ").append(toIndentedString(leakInformation)).append("\n");
    sb.append("    ownedBy: ").append(toIndentedString(ownedBy)).append("\n");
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

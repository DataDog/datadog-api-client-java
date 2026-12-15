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
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** Stored Custom OIDC intake mapping attributes. */
@JsonPropertyOrder({
  OIDCCloudAuthIntakeMappingAttributesResponse.JSON_PROPERTY_CAPABILITIES,
  OIDCCloudAuthIntakeMappingAttributesResponse.JSON_PROPERTY_CLAIM_MATCHERS,
  OIDCCloudAuthIntakeMappingAttributesResponse.JSON_PROPERTY_CREATED_AT,
  OIDCCloudAuthIntakeMappingAttributesResponse.JSON_PROPERTY_CREATED_BY,
  OIDCCloudAuthIntakeMappingAttributesResponse.JSON_PROPERTY_IDENTITY_PATTERN,
  OIDCCloudAuthIntakeMappingAttributesResponse.JSON_PROPERTY_PROVIDER_ID,
  OIDCCloudAuthIntakeMappingAttributesResponse.JSON_PROPERTY_UPDATED_AT,
  OIDCCloudAuthIntakeMappingAttributesResponse.JSON_PROPERTY_UPDATED_BY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class OIDCCloudAuthIntakeMappingAttributesResponse {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CAPABILITIES = "capabilities";
  private List<String> capabilities = null;

  public static final String JSON_PROPERTY_CLAIM_MATCHERS = "claim_matchers";
  private List<OIDCCloudAuthClaimMatcher> claimMatchers = null;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_CREATED_BY = "created_by";
  private UUID createdBy;

  public static final String JSON_PROPERTY_IDENTITY_PATTERN = "identity_pattern";
  private String identityPattern;

  public static final String JSON_PROPERTY_PROVIDER_ID = "provider_id";
  private UUID providerId;

  public static final String JSON_PROPERTY_UPDATED_AT = "updated_at";
  private OffsetDateTime updatedAt;

  public static final String JSON_PROPERTY_UPDATED_BY = "updated_by";
  private UUID updatedBy;

  public OIDCCloudAuthIntakeMappingAttributesResponse capabilities(List<String> capabilities) {
    this.capabilities = capabilities;
    return this;
  }

  public OIDCCloudAuthIntakeMappingAttributesResponse addCapabilitiesItem(String capabilitiesItem) {
    if (this.capabilities == null) {
      this.capabilities = new ArrayList<>();
    }
    this.capabilities.add(capabilitiesItem);
    return this;
  }

  /**
   * Workload capabilities enabled on the intake mapping. Supported values are <code>par_enrollment
   * </code> (Private Action Runner enrollment; adding or removing it requires the <code>
   * on_prem_runner_write</code> permission in addition to the permission to edit the mapping) and
   * <code>remote_config</code> (ordinary Agent Remote Configuration, distinct from Remote
   * Configuration Secrets; adding or removing it requires the permission to edit the mapping only).
   * Private Action Runner requires Remote Configuration, so include <code>remote_config</code> when
   * enabling <code>par_enrollment</code>. Removing a capability stops new workload token issuance
   * for that capability once observed, while already-issued workload tokens for that capability
   * remain valid until expiry (up to 5 minutes). If you omit this field when you create a mapping,
   * no capabilities are enabled. The API rejects unknown and duplicate values.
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

  public OIDCCloudAuthIntakeMappingAttributesResponse claimMatchers(
      List<OIDCCloudAuthClaimMatcher> claimMatchers) {
    this.claimMatchers = claimMatchers;
    if (claimMatchers != null) {
      for (OIDCCloudAuthClaimMatcher item : claimMatchers) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public OIDCCloudAuthIntakeMappingAttributesResponse addClaimMatchersItem(
      OIDCCloudAuthClaimMatcher claimMatchersItem) {
    if (this.claimMatchers == null) {
      this.claimMatchers = new ArrayList<>();
    }
    this.claimMatchers.add(claimMatchersItem);
    this.unparsed |= claimMatchersItem.unparsed;
    return this;
  }

  /**
   * Claim conditions that a token must match. A mapping uses either <code>claim_matchers</code> or
   * <code>identity_pattern</code>.
   *
   * @return claimMatchers
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CLAIM_MATCHERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<OIDCCloudAuthClaimMatcher> getClaimMatchers() {
    return claimMatchers;
  }

  public void setClaimMatchers(List<OIDCCloudAuthClaimMatcher> claimMatchers) {
    this.claimMatchers = claimMatchers;
    if (claimMatchers != null) {
      for (OIDCCloudAuthClaimMatcher item : claimMatchers) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  /**
   * Time the configuration was created.
   *
   * @return createdAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  /**
   * UUID of the user who created the configuration.
   *
   * @return createdBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getCreatedBy() {
    return createdBy;
  }

  public OIDCCloudAuthIntakeMappingAttributesResponse identityPattern(String identityPattern) {
    this.identityPattern = identityPattern;
    return this;
  }

  /**
   * Legacy glob pattern matched against the provider identity claim. A mapping uses either <code>
   * identity_pattern</code> or <code>claim_matchers</code>.
   *
   * @return identityPattern
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IDENTITY_PATTERN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getIdentityPattern() {
    return identityPattern;
  }

  public void setIdentityPattern(String identityPattern) {
    this.identityPattern = identityPattern;
  }

  public OIDCCloudAuthIntakeMappingAttributesResponse providerId(UUID providerId) {
    this.providerId = providerId;
    return this;
  }

  /**
   * UUID of the registered Custom OIDC provider.
   *
   * @return providerId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PROVIDER_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getProviderId() {
    return providerId;
  }

  public void setProviderId(UUID providerId) {
    this.providerId = providerId;
  }

  /**
   * Time the configuration was last updated.
   *
   * @return updatedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UPDATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }

  /**
   * UUID of the user who last updated the configuration.
   *
   * @return updatedBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UPDATED_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getUpdatedBy() {
    return updatedBy;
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
   * @return OIDCCloudAuthIntakeMappingAttributesResponse
   */
  @JsonAnySetter
  public OIDCCloudAuthIntakeMappingAttributesResponse putAdditionalProperty(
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

  /** Return true if this OIDCCloudAuthIntakeMappingAttributesResponse object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OIDCCloudAuthIntakeMappingAttributesResponse oidcCloudAuthIntakeMappingAttributesResponse =
        (OIDCCloudAuthIntakeMappingAttributesResponse) o;
    return Objects.equals(
            this.capabilities, oidcCloudAuthIntakeMappingAttributesResponse.capabilities)
        && Objects.equals(
            this.claimMatchers, oidcCloudAuthIntakeMappingAttributesResponse.claimMatchers)
        && Objects.equals(this.createdAt, oidcCloudAuthIntakeMappingAttributesResponse.createdAt)
        && Objects.equals(this.createdBy, oidcCloudAuthIntakeMappingAttributesResponse.createdBy)
        && Objects.equals(
            this.identityPattern, oidcCloudAuthIntakeMappingAttributesResponse.identityPattern)
        && Objects.equals(this.providerId, oidcCloudAuthIntakeMappingAttributesResponse.providerId)
        && Objects.equals(this.updatedAt, oidcCloudAuthIntakeMappingAttributesResponse.updatedAt)
        && Objects.equals(this.updatedBy, oidcCloudAuthIntakeMappingAttributesResponse.updatedBy)
        && Objects.equals(
            this.additionalProperties,
            oidcCloudAuthIntakeMappingAttributesResponse.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        capabilities,
        claimMatchers,
        createdAt,
        createdBy,
        identityPattern,
        providerId,
        updatedAt,
        updatedBy,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OIDCCloudAuthIntakeMappingAttributesResponse {\n");
    sb.append("    capabilities: ").append(toIndentedString(capabilities)).append("\n");
    sb.append("    claimMatchers: ").append(toIndentedString(claimMatchers)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
    sb.append("    identityPattern: ").append(toIndentedString(identityPattern)).append("\n");
    sb.append("    providerId: ").append(toIndentedString(providerId)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    updatedBy: ").append(toIndentedString(updatedBy)).append("\n");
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

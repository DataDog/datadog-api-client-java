/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Validation result of a package upgrade deployment dry run. Populated only when <code>dry_run
 * </code> is <code>true</code> on <code>POST /api/v2/fleet/deployments/upgrade</code>; absent on
 * real deployments and list responses.
 */
@JsonPropertyOrder({
  FleetDeploymentPackageUpgradeV2DryRunResult.JSON_PROPERTY_NON_UPGRADABLE_BY_REASON,
  FleetDeploymentPackageUpgradeV2DryRunResult.JSON_PROPERTY_NON_UPGRADABLE_HOSTS,
  FleetDeploymentPackageUpgradeV2DryRunResult.JSON_PROPERTY_PACKAGES_VALIDATED
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FleetDeploymentPackageUpgradeV2DryRunResult {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_NON_UPGRADABLE_BY_REASON = "non_upgradable_by_reason";
  private Map<String, Long> nonUpgradableByReason = null;

  public static final String JSON_PROPERTY_NON_UPGRADABLE_HOSTS = "non_upgradable_hosts";
  private Long nonUpgradableHosts;

  public static final String JSON_PROPERTY_PACKAGES_VALIDATED = "packages_validated";
  private Boolean packagesValidated;

  public FleetDeploymentPackageUpgradeV2DryRunResult nonUpgradableByReason(
      Map<String, Long> nonUpgradableByReason) {
    this.nonUpgradableByReason = nonUpgradableByReason;
    return this;
  }

  public FleetDeploymentPackageUpgradeV2DryRunResult putNonUpgradableByReasonItem(
      String key, Long nonUpgradableByReasonItem) {
    if (this.nonUpgradableByReason == null) {
      this.nonUpgradableByReason = new HashMap<>();
    }
    this.nonUpgradableByReason.put(key, nonUpgradableByReasonItem);
    return this;
  }

  /**
   * Breakdown of ineligible host counts by reason. Only includes reasons with a non-zero count.
   * Absent from the response when no targeted host is ineligible.
   *
   * @return nonUpgradableByReason
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NON_UPGRADABLE_BY_REASON)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, Long> getNonUpgradableByReason() {
    return nonUpgradableByReason;
  }

  public void setNonUpgradableByReason(Map<String, Long> nonUpgradableByReason) {
    this.nonUpgradableByReason = nonUpgradableByReason;
  }

  public FleetDeploymentPackageUpgradeV2DryRunResult nonUpgradableHosts(Long nonUpgradableHosts) {
    this.nonUpgradableHosts = nonUpgradableHosts;
    return this;
  }

  /**
   * Number of targeted hosts that are not eligible for this package upgrade.
   *
   * @return nonUpgradableHosts
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NON_UPGRADABLE_HOSTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getNonUpgradableHosts() {
    return nonUpgradableHosts;
  }

  public void setNonUpgradableHosts(Long nonUpgradableHosts) {
    this.nonUpgradableHosts = nonUpgradableHosts;
  }

  public FleetDeploymentPackageUpgradeV2DryRunResult packagesValidated(Boolean packagesValidated) {
    this.packagesValidated = packagesValidated;
    return this;
  }

  /**
   * Whether the target packages and versions passed catalog validation.
   *
   * @return packagesValidated
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PACKAGES_VALIDATED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getPackagesValidated() {
    return packagesValidated;
  }

  public void setPackagesValidated(Boolean packagesValidated) {
    this.packagesValidated = packagesValidated;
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
   * @return FleetDeploymentPackageUpgradeV2DryRunResult
   */
  @JsonAnySetter
  public FleetDeploymentPackageUpgradeV2DryRunResult putAdditionalProperty(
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

  /** Return true if this FleetDeploymentPackageUpgradeV2DryRunResult object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FleetDeploymentPackageUpgradeV2DryRunResult fleetDeploymentPackageUpgradeV2DryRunResult =
        (FleetDeploymentPackageUpgradeV2DryRunResult) o;
    return Objects.equals(
            this.nonUpgradableByReason,
            fleetDeploymentPackageUpgradeV2DryRunResult.nonUpgradableByReason)
        && Objects.equals(
            this.nonUpgradableHosts, fleetDeploymentPackageUpgradeV2DryRunResult.nonUpgradableHosts)
        && Objects.equals(
            this.packagesValidated, fleetDeploymentPackageUpgradeV2DryRunResult.packagesValidated)
        && Objects.equals(
            this.additionalProperties,
            fleetDeploymentPackageUpgradeV2DryRunResult.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        nonUpgradableByReason, nonUpgradableHosts, packagesValidated, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FleetDeploymentPackageUpgradeV2DryRunResult {\n");
    sb.append("    nonUpgradableByReason: ")
        .append(toIndentedString(nonUpgradableByReason))
        .append("\n");
    sb.append("    nonUpgradableHosts: ").append(toIndentedString(nonUpgradableHosts)).append("\n");
    sb.append("    packagesValidated: ").append(toIndentedString(packagesValidated)).append("\n");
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

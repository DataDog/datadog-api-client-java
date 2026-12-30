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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.openapitools.jackson.nullable.JsonNullable;

/** Metadata for a commitments list response. */
@JsonPropertyOrder({
  CommitmentsListMeta.JSON_PROPERTY_COMMITTED_SPEND_UNIT,
  CommitmentsListMeta.JSON_PROPERTY_COST_UNIT,
  CommitmentsListMeta.JSON_PROPERTY_METADATA_EXPORTS,
  CommitmentsListMeta.JSON_PROPERTY_UNUSED_COST_UNAVAILABLE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CommitmentsListMeta {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMMITTED_SPEND_UNIT = "committed_spend_unit";
  private JsonNullable<CommitmentsUnit> committedSpendUnit =
      JsonNullable.<CommitmentsUnit>undefined();

  public static final String JSON_PROPERTY_COST_UNIT = "cost_unit";
  private JsonNullable<CommitmentsUnit> costUnit = JsonNullable.<CommitmentsUnit>undefined();

  public static final String JSON_PROPERTY_METADATA_EXPORTS = "metadata_exports";
  private List<CommitmentsGcpMetadataExportStatus> metadataExports = null;

  public static final String JSON_PROPERTY_UNUSED_COST_UNAVAILABLE = "unused_cost_unavailable";
  private Boolean unusedCostUnavailable;

  public CommitmentsListMeta committedSpendUnit(CommitmentsUnit committedSpendUnit) {
    this.committedSpendUnit = JsonNullable.<CommitmentsUnit>of(committedSpendUnit);
    return this;
  }

  /**
   * Unit metadata for a numeric metric. Unset fields are omitted, and the unit is <code>null</code>
   * when it is unknown.
   *
   * @return committedSpendUnit
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public CommitmentsUnit getCommittedSpendUnit() {
    return committedSpendUnit.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_COMMITTED_SPEND_UNIT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<CommitmentsUnit> getCommittedSpendUnit_JsonNullable() {
    return committedSpendUnit;
  }

  @JsonProperty(JSON_PROPERTY_COMMITTED_SPEND_UNIT)
  public void setCommittedSpendUnit_JsonNullable(JsonNullable<CommitmentsUnit> committedSpendUnit) {
    this.committedSpendUnit = committedSpendUnit;
  }

  public void setCommittedSpendUnit(CommitmentsUnit committedSpendUnit) {
    this.committedSpendUnit = JsonNullable.<CommitmentsUnit>of(committedSpendUnit);
  }

  public CommitmentsListMeta costUnit(CommitmentsUnit costUnit) {
    this.costUnit = JsonNullable.<CommitmentsUnit>of(costUnit);
    return this;
  }

  /**
   * Unit metadata for a numeric metric. Unset fields are omitted, and the unit is <code>null</code>
   * when it is unknown.
   *
   * @return costUnit
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public CommitmentsUnit getCostUnit() {
    return costUnit.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_COST_UNIT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<CommitmentsUnit> getCostUnit_JsonNullable() {
    return costUnit;
  }

  @JsonProperty(JSON_PROPERTY_COST_UNIT)
  public void setCostUnit_JsonNullable(JsonNullable<CommitmentsUnit> costUnit) {
    this.costUnit = costUnit;
  }

  public void setCostUnit(CommitmentsUnit costUnit) {
    this.costUnit = JsonNullable.<CommitmentsUnit>of(costUnit);
  }

  public CommitmentsListMeta metadataExports(
      List<CommitmentsGcpMetadataExportStatus> metadataExports) {
    this.metadataExports = metadataExports;
    if (metadataExports != null) {
      for (CommitmentsGcpMetadataExportStatus item : metadataExports) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public CommitmentsListMeta addMetadataExportsItem(
      CommitmentsGcpMetadataExportStatus metadataExportsItem) {
    if (this.metadataExports == null) {
      this.metadataExports = new ArrayList<>();
    }
    this.metadataExports.add(metadataExportsItem);
    this.unparsed |= metadataExportsItem.unparsed;
    return this;
  }

  /**
   * Metadata export health of each GCP billing account tied to the returned commitments.
   *
   * @return metadataExports
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_METADATA_EXPORTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<CommitmentsGcpMetadataExportStatus> getMetadataExports() {
    return metadataExports;
  }

  public void setMetadataExports(List<CommitmentsGcpMetadataExportStatus> metadataExports) {
    this.metadataExports = metadataExports;
    if (metadataExports != null) {
      for (CommitmentsGcpMetadataExportStatus item : metadataExports) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public CommitmentsListMeta unusedCostUnavailable(Boolean unusedCostUnavailable) {
    this.unusedCostUnavailable = unusedCostUnavailable;
    return this;
  }

  /**
   * Whether Azure cost data lacks the unused cost of some commitments, for example when an export
   * is scoped below the billing profile. When <code>true</code>, utilization is overstated.
   *
   * @return unusedCostUnavailable
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UNUSED_COST_UNAVAILABLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getUnusedCostUnavailable() {
    return unusedCostUnavailable;
  }

  public void setUnusedCostUnavailable(Boolean unusedCostUnavailable) {
    this.unusedCostUnavailable = unusedCostUnavailable;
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
   * @return CommitmentsListMeta
   */
  @JsonAnySetter
  public CommitmentsListMeta putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CommitmentsListMeta object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CommitmentsListMeta commitmentsListMeta = (CommitmentsListMeta) o;
    return Objects.equals(this.committedSpendUnit, commitmentsListMeta.committedSpendUnit)
        && Objects.equals(this.costUnit, commitmentsListMeta.costUnit)
        && Objects.equals(this.metadataExports, commitmentsListMeta.metadataExports)
        && Objects.equals(this.unusedCostUnavailable, commitmentsListMeta.unusedCostUnavailable)
        && Objects.equals(this.additionalProperties, commitmentsListMeta.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        committedSpendUnit, costUnit, metadataExports, unusedCostUnavailable, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CommitmentsListMeta {\n");
    sb.append("    committedSpendUnit: ").append(toIndentedString(committedSpendUnit)).append("\n");
    sb.append("    costUnit: ").append(toIndentedString(costUnit)).append("\n");
    sb.append("    metadataExports: ").append(toIndentedString(metadataExports)).append("\n");
    sb.append("    unusedCostUnavailable: ")
        .append(toIndentedString(unusedCostUnavailable))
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

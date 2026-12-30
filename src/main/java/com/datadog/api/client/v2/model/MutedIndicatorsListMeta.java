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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Pagination metadata for the muted indicators list. */
@JsonPropertyOrder({
  MutedIndicatorsListMeta.JSON_PROPERTY_HAS_MORE,
  MutedIndicatorsListMeta.JSON_PROPERTY_TOTAL,
  MutedIndicatorsListMeta.JSON_PROPERTY_TOTALS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MutedIndicatorsListMeta {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_HAS_MORE = "has_more";
  private Boolean hasMore;

  public static final String JSON_PROPERTY_TOTAL = "total";
  private Long total;

  public static final String JSON_PROPERTY_TOTALS = "totals";
  private MutedIndicatorsTotals totals;

  public MutedIndicatorsListMeta() {}

  @JsonCreator
  public MutedIndicatorsListMeta(
      @JsonProperty(required = true, value = JSON_PROPERTY_HAS_MORE) Boolean hasMore,
      @JsonProperty(required = true, value = JSON_PROPERTY_TOTAL) Long total,
      @JsonProperty(required = true, value = JSON_PROPERTY_TOTALS) MutedIndicatorsTotals totals) {
    this.hasMore = hasMore;
    this.total = total;
    this.totals = totals;
    this.unparsed |= totals.unparsed;
  }

  public MutedIndicatorsListMeta hasMore(Boolean hasMore) {
    this.hasMore = hasMore;
    return this;
  }

  /**
   * Whether more results are available after this page.
   *
   * @return hasMore
   */
  @JsonProperty(JSON_PROPERTY_HAS_MORE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getHasMore() {
    return hasMore;
  }

  public void setHasMore(Boolean hasMore) {
    this.hasMore = hasMore;
  }

  public MutedIndicatorsListMeta total(Long total) {
    this.total = total;
    return this;
  }

  /**
   * Number of indicators matching the query.
   *
   * @return total
   */
  @JsonProperty(JSON_PROPERTY_TOTAL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getTotal() {
    return total;
  }

  public void setTotal(Long total) {
    this.total = total;
  }

  public MutedIndicatorsListMeta totals(MutedIndicatorsTotals totals) {
    this.totals = totals;
    this.unparsed |= totals.unparsed;
    return this;
  }

  /**
   * Number of muted indicators matching the query, broken down by scope. An indicator muted both
   * globally and by the organization counts toward <code>all</code>, <code>global</code>, and
   * <code>org</code>.
   *
   * @return totals
   */
  @JsonProperty(JSON_PROPERTY_TOTALS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public MutedIndicatorsTotals getTotals() {
    return totals;
  }

  public void setTotals(MutedIndicatorsTotals totals) {
    this.totals = totals;
    if (totals != null) {
      this.unparsed |= totals.unparsed;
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
   * @return MutedIndicatorsListMeta
   */
  @JsonAnySetter
  public MutedIndicatorsListMeta putAdditionalProperty(String key, Object value) {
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

  /** Return true if this MutedIndicatorsListMeta object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MutedIndicatorsListMeta mutedIndicatorsListMeta = (MutedIndicatorsListMeta) o;
    return Objects.equals(this.hasMore, mutedIndicatorsListMeta.hasMore)
        && Objects.equals(this.total, mutedIndicatorsListMeta.total)
        && Objects.equals(this.totals, mutedIndicatorsListMeta.totals)
        && Objects.equals(this.additionalProperties, mutedIndicatorsListMeta.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(hasMore, total, totals, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MutedIndicatorsListMeta {\n");
    sb.append("    hasMore: ").append(toIndentedString(hasMore)).append("\n");
    sb.append("    total: ").append(toIndentedString(total)).append("\n");
    sb.append("    totals: ").append(toIndentedString(totals)).append("\n");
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

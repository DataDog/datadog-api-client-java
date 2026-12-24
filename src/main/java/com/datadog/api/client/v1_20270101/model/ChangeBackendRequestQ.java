/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/** Change Backend Request Q. */
@JsonPropertyOrder({
  ChangeBackendRequestQ.JSON_PROPERTY_CHANGE_TYPE,
  ChangeBackendRequestQ.JSON_PROPERTY_COMPARE_TO,
  ChangeBackendRequestQ.JSON_PROPERTY_INCREASE_GOOD,
  ChangeBackendRequestQ.JSON_PROPERTY_LIMIT,
  ChangeBackendRequestQ.JSON_PROPERTY_ORDER_BY,
  ChangeBackendRequestQ.JSON_PROPERTY_ORDER_DIR,
  ChangeBackendRequestQ.JSON_PROPERTY_Q,
  ChangeBackendRequestQ.JSON_PROPERTY_SHOW_PRESENT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ChangeBackendRequestQ {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CHANGE_TYPE = "change_type";
  private ChangeTypeOptions changeType;

  public static final String JSON_PROPERTY_COMPARE_TO = "compare_to";
  private CompareToOptions compareTo;

  public static final String JSON_PROPERTY_INCREASE_GOOD = "increase_good";
  private Boolean increaseGood;

  public static final String JSON_PROPERTY_LIMIT = "limit";
  private Double limit;

  public static final String JSON_PROPERTY_ORDER_BY = "order_by";
  private OrderByOptions orderBy;

  public static final String JSON_PROPERTY_ORDER_DIR = "order_dir";
  private QuerySortOrder orderDir;

  public static final String JSON_PROPERTY_Q = "q";
  private String q;

  public static final String JSON_PROPERTY_SHOW_PRESENT = "show_present";
  private Boolean showPresent;

  public ChangeBackendRequestQ() {}

  @JsonCreator
  public ChangeBackendRequestQ(@JsonProperty(required = true, value = JSON_PROPERTY_Q) String q) {
    this.q = q;
  }

  public ChangeBackendRequestQ changeType(ChangeTypeOptions changeType) {
    this.changeType = changeType;
    this.unparsed |= !changeType.isValid();
    return this;
  }

  /**
   * Change Type Options.
   *
   * @return changeType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CHANGE_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ChangeTypeOptions getChangeType() {
    return changeType;
  }

  public void setChangeType(ChangeTypeOptions changeType) {
    if (!changeType.isValid()) {
      this.unparsed = true;
    }
    this.changeType = changeType;
  }

  public ChangeBackendRequestQ compareTo(CompareToOptions compareTo) {
    this.compareTo = compareTo;
    this.unparsed |= !compareTo.isValid();
    return this;
  }

  /**
   * Compare To Options.
   *
   * @return compareTo
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COMPARE_TO)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CompareToOptions getCompareTo() {
    return compareTo;
  }

  public void setCompareTo(CompareToOptions compareTo) {
    if (!compareTo.isValid()) {
      this.unparsed = true;
    }
    this.compareTo = compareTo;
  }

  public ChangeBackendRequestQ increaseGood(Boolean increaseGood) {
    this.increaseGood = increaseGood;
    return this;
  }

  /**
   * Increase good.
   *
   * @return increaseGood
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INCREASE_GOOD)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getIncreaseGood() {
    return increaseGood;
  }

  public void setIncreaseGood(Boolean increaseGood) {
    this.increaseGood = increaseGood;
  }

  public ChangeBackendRequestQ limit(Double limit) {
    this.limit = limit;
    return this;
  }

  /**
   * Limits the number of rows shown in the Change widget's table UI. This is applied after all the
   * change calculations done in the widget code unlike any query or request-level limits.
   *
   * @return limit
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LIMIT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getLimit() {
    return limit;
  }

  public void setLimit(Double limit) {
    this.limit = limit;
  }

  public ChangeBackendRequestQ orderBy(OrderByOptions orderBy) {
    this.orderBy = orderBy;
    this.unparsed |= !orderBy.isValid();
    return this;
  }

  /**
   * Order By Options.
   *
   * @return orderBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ORDER_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OrderByOptions getOrderBy() {
    return orderBy;
  }

  public void setOrderBy(OrderByOptions orderBy) {
    if (!orderBy.isValid()) {
      this.unparsed = true;
    }
    this.orderBy = orderBy;
  }

  public ChangeBackendRequestQ orderDir(QuerySortOrder orderDir) {
    this.orderDir = orderDir;
    this.unparsed |= !orderDir.isValid();
    return this;
  }

  /**
   * Query Sort Order.
   *
   * @return orderDir
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ORDER_DIR)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public QuerySortOrder getOrderDir() {
    return orderDir;
  }

  public void setOrderDir(QuerySortOrder orderDir) {
    if (!orderDir.isValid()) {
      this.unparsed = true;
    }
    this.orderDir = orderDir;
  }

  public ChangeBackendRequestQ q(String q) {
    this.q = q;
    return this;
  }

  /**
   * Query definition. Deprecated - Use <code>queries</code> and <code>formulas</code> instead.
   *
   * @return q
   */
  @JsonProperty(JSON_PROPERTY_Q)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getQ() {
    return q;
  }

  public void setQ(String q) {
    this.q = q;
  }

  public ChangeBackendRequestQ showPresent(Boolean showPresent) {
    this.showPresent = showPresent;
    return this;
  }

  /**
   * Show present.
   *
   * @return showPresent
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SHOW_PRESENT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getShowPresent() {
    return showPresent;
  }

  public void setShowPresent(Boolean showPresent) {
    this.showPresent = showPresent;
  }

  /** Return true if this ChangeBackendRequestQ object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ChangeBackendRequestQ changeBackendRequestQ = (ChangeBackendRequestQ) o;
    return Objects.equals(this.changeType, changeBackendRequestQ.changeType)
        && Objects.equals(this.compareTo, changeBackendRequestQ.compareTo)
        && Objects.equals(this.increaseGood, changeBackendRequestQ.increaseGood)
        && Objects.equals(this.limit, changeBackendRequestQ.limit)
        && Objects.equals(this.orderBy, changeBackendRequestQ.orderBy)
        && Objects.equals(this.orderDir, changeBackendRequestQ.orderDir)
        && Objects.equals(this.q, changeBackendRequestQ.q)
        && Objects.equals(this.showPresent, changeBackendRequestQ.showPresent);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        changeType, compareTo, increaseGood, limit, orderBy, orderDir, q, showPresent);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ChangeBackendRequestQ {\n");
    sb.append("    changeType: ").append(toIndentedString(changeType)).append("\n");
    sb.append("    compareTo: ").append(toIndentedString(compareTo)).append("\n");
    sb.append("    increaseGood: ").append(toIndentedString(increaseGood)).append("\n");
    sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
    sb.append("    orderBy: ").append(toIndentedString(orderBy)).append("\n");
    sb.append("    orderDir: ").append(toIndentedString(orderDir)).append("\n");
    sb.append("    q: ").append(toIndentedString(q)).append("\n");
    sb.append("    showPresent: ").append(toIndentedString(showPresent)).append("\n");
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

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

/** Flat Sort By Label. */
@JsonPropertyOrder({FlatSortByLabel.JSON_PROPERTY_ORDER, FlatSortByLabel.JSON_PROPERTY_PROPERTY})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FlatSortByLabel {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ORDER = "order";
  private QuerySortOrder order;

  public static final String JSON_PROPERTY_PROPERTY = "property";
  private FlatSortByLabelProperty property;

  public FlatSortByLabel() {}

  @JsonCreator
  public FlatSortByLabel(
      @JsonProperty(required = true, value = JSON_PROPERTY_ORDER) QuerySortOrder order,
      @JsonProperty(required = true, value = JSON_PROPERTY_PROPERTY)
          FlatSortByLabelProperty property) {
    this.order = order;
    this.unparsed |= !order.isValid();
    this.property = property;
    this.unparsed |= !property.isValid();
  }

  public FlatSortByLabel order(QuerySortOrder order) {
    this.order = order;
    this.unparsed |= !order.isValid();
    return this;
  }

  /**
   * Query Sort Order.
   *
   * @return order
   */
  @JsonProperty(JSON_PROPERTY_ORDER)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public QuerySortOrder getOrder() {
    return order;
  }

  public void setOrder(QuerySortOrder order) {
    if (!order.isValid()) {
      this.unparsed = true;
    }
    this.order = order;
  }

  public FlatSortByLabel property(FlatSortByLabelProperty property) {
    this.property = property;
    this.unparsed |= !property.isValid();
    return this;
  }

  /**
   * Flat Sort By Label Property.
   *
   * @return property
   */
  @JsonProperty(JSON_PROPERTY_PROPERTY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public FlatSortByLabelProperty getProperty() {
    return property;
  }

  public void setProperty(FlatSortByLabelProperty property) {
    if (!property.isValid()) {
      this.unparsed = true;
    }
    this.property = property;
  }

  /** Return true if this FlatSortByLabel object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FlatSortByLabel flatSortByLabel = (FlatSortByLabel) o;
    return Objects.equals(this.order, flatSortByLabel.order)
        && Objects.equals(this.property, flatSortByLabel.property);
  }

  @Override
  public int hashCode() {
    return Objects.hash(order, property);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FlatSortByLabel {\n");
    sb.append("    order: ").append(toIndentedString(order)).append("\n");
    sb.append("    property: ").append(toIndentedString(property)).append("\n");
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

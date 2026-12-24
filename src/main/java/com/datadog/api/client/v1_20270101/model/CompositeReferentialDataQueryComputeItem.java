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

/** Composite Referential Data Query Compute Item. */
@JsonPropertyOrder({
  CompositeReferentialDataQueryComputeItem.JSON_PROPERTY_AGGREGATION,
  CompositeReferentialDataQueryComputeItem.JSON_PROPERTY_COLUMN,
  CompositeReferentialDataQueryComputeItem.JSON_PROPERTY_NAME
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CompositeReferentialDataQueryComputeItem {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AGGREGATION = "aggregation";
  private CompositeReferentialDataQueryComputeItemAggregation aggregation;

  public static final String JSON_PROPERTY_COLUMN = "column";
  private String column;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public CompositeReferentialDataQueryComputeItem() {}

  @JsonCreator
  public CompositeReferentialDataQueryComputeItem(
      @JsonProperty(required = true, value = JSON_PROPERTY_AGGREGATION)
          CompositeReferentialDataQueryComputeItemAggregation aggregation,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name) {
    this.aggregation = aggregation;
    this.unparsed |= !aggregation.isValid();
    this.name = name;
  }

  public CompositeReferentialDataQueryComputeItem aggregation(
      CompositeReferentialDataQueryComputeItemAggregation aggregation) {
    this.aggregation = aggregation;
    this.unparsed |= !aggregation.isValid();
    return this;
  }

  /**
   * Composite Referential Data Query Compute Item Aggregation.
   *
   * @return aggregation
   */
  @JsonProperty(JSON_PROPERTY_AGGREGATION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public CompositeReferentialDataQueryComputeItemAggregation getAggregation() {
    return aggregation;
  }

  public void setAggregation(CompositeReferentialDataQueryComputeItemAggregation aggregation) {
    if (!aggregation.isValid()) {
      this.unparsed = true;
    }
    this.aggregation = aggregation;
  }

  public CompositeReferentialDataQueryComputeItem column(String column) {
    this.column = column;
    return this;
  }

  /**
   * Column configuration.
   *
   * @return column
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COLUMN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getColumn() {
    return column;
  }

  public void setColumn(String column) {
    this.column = column;
  }

  public CompositeReferentialDataQueryComputeItem name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name.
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

  /** Return true if this CompositeReferentialDataQueryComputeItem object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CompositeReferentialDataQueryComputeItem compositeReferentialDataQueryComputeItem =
        (CompositeReferentialDataQueryComputeItem) o;
    return Objects.equals(this.aggregation, compositeReferentialDataQueryComputeItem.aggregation)
        && Objects.equals(this.column, compositeReferentialDataQueryComputeItem.column)
        && Objects.equals(this.name, compositeReferentialDataQueryComputeItem.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(aggregation, column, name);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CompositeReferentialDataQueryComputeItem {\n");
    sb.append("    aggregation: ").append(toIndentedString(aggregation)).append("\n");
    sb.append("    column: ").append(toIndentedString(column)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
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

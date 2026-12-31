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

/** Scatterplot Requests Variant1. */
@JsonPropertyOrder({
  ScatterplotRequestsVariant1.JSON_PROPERTY_X,
  ScatterplotRequestsVariant1.JSON_PROPERTY_Y
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ScatterplotRequestsVariant1 {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_X = "x";
  private ScatterplotBackendAxisRequest x;

  public static final String JSON_PROPERTY_Y = "y";
  private ScatterplotBackendAxisRequest y;

  public ScatterplotRequestsVariant1() {}

  @JsonCreator
  public ScatterplotRequestsVariant1(
      @JsonProperty(required = true, value = JSON_PROPERTY_X) ScatterplotBackendAxisRequest x,
      @JsonProperty(required = true, value = JSON_PROPERTY_Y) ScatterplotBackendAxisRequest y) {
    this.x = x;
    this.unparsed |= x.unparsed;
    this.y = y;
    this.unparsed |= y.unparsed;
  }

  public ScatterplotRequestsVariant1 x(ScatterplotBackendAxisRequest x) {
    this.x = x;
    this.unparsed |= x.unparsed;
    return this;
  }

  /**
   * Scatterplot Backend Axis Request.
   *
   * @return x
   */
  @JsonProperty(JSON_PROPERTY_X)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ScatterplotBackendAxisRequest getX() {
    return x;
  }

  public void setX(ScatterplotBackendAxisRequest x) {
    this.x = x;
    if (x != null) {
      this.unparsed |= x.unparsed;
    }
  }

  public ScatterplotRequestsVariant1 y(ScatterplotBackendAxisRequest y) {
    this.y = y;
    this.unparsed |= y.unparsed;
    return this;
  }

  /**
   * Scatterplot Backend Axis Request.
   *
   * @return y
   */
  @JsonProperty(JSON_PROPERTY_Y)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ScatterplotBackendAxisRequest getY() {
    return y;
  }

  public void setY(ScatterplotBackendAxisRequest y) {
    this.y = y;
    if (y != null) {
      this.unparsed |= y.unparsed;
    }
  }

  /** Return true if this ScatterplotRequestsVariant1 object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ScatterplotRequestsVariant1 scatterplotRequestsVariant1 = (ScatterplotRequestsVariant1) o;
    return Objects.equals(this.x, scatterplotRequestsVariant1.x)
        && Objects.equals(this.y, scatterplotRequestsVariant1.y);
  }

  @Override
  public int hashCode() {
    return Objects.hash(x, y);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ScatterplotRequestsVariant1 {\n");
    sb.append("    x: ").append(toIndentedString(x)).append("\n");
    sb.append("    y: ").append(toIndentedString(y)).append("\n");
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

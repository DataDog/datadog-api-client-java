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

/** Composite Stream Request Column. */
@JsonPropertyOrder({
  CompositeStreamRequestColumn.JSON_PROPERTY_ALIAS,
  CompositeStreamRequestColumn.JSON_PROPERTY_FIELD,
  CompositeStreamRequestColumn.JSON_PROPERTY_SOURCE,
  CompositeStreamRequestColumn.JSON_PROPERTY_WIDTH
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CompositeStreamRequestColumn {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ALIAS = "alias";
  private String alias;

  public static final String JSON_PROPERTY_FIELD = "field";
  private String field;

  public static final String JSON_PROPERTY_SOURCE = "source";
  private String source;

  public static final String JSON_PROPERTY_WIDTH = "width";
  private ListStreamColumnWidth width;

  public CompositeStreamRequestColumn() {}

  @JsonCreator
  public CompositeStreamRequestColumn(
      @JsonProperty(required = true, value = JSON_PROPERTY_FIELD) String field,
      @JsonProperty(required = true, value = JSON_PROPERTY_WIDTH) ListStreamColumnWidth width) {
    this.field = field;
    this.width = width;
    this.unparsed |= width.unparsed;
  }

  public CompositeStreamRequestColumn alias(String alias) {
    this.alias = alias;
    return this;
  }

  /**
   * Optional human-readable display alias.
   *
   * @return alias
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ALIAS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAlias() {
    return alias;
  }

  public void setAlias(String alias) {
    this.alias = alias;
  }

  public CompositeStreamRequestColumn field(String field) {
    this.field = field;
    return this;
  }

  /**
   * Field.
   *
   * @return field
   */
  @JsonProperty(JSON_PROPERTY_FIELD)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getField() {
    return field;
  }

  public void setField(String field) {
    this.field = field;
  }

  public CompositeStreamRequestColumn source(String source) {
    this.source = source;
    return this;
  }

  /**
   * Source.
   *
   * @return source
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SOURCE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSource() {
    return source;
  }

  public void setSource(String source) {
    this.source = source;
  }

  public CompositeStreamRequestColumn width(ListStreamColumnWidth width) {
    this.width = width;
    this.unparsed |= width.unparsed;
    return this;
  }

  /**
   * Column width configuration for list stream widgets.
   *
   * @return width
   */
  @JsonProperty(JSON_PROPERTY_WIDTH)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ListStreamColumnWidth getWidth() {
    return width;
  }

  public void setWidth(ListStreamColumnWidth width) {
    this.width = width;
    if (width != null) {
      this.unparsed |= width.unparsed;
    }
  }

  /** Return true if this CompositeStreamRequestColumn object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CompositeStreamRequestColumn compositeStreamRequestColumn = (CompositeStreamRequestColumn) o;
    return Objects.equals(this.alias, compositeStreamRequestColumn.alias)
        && Objects.equals(this.field, compositeStreamRequestColumn.field)
        && Objects.equals(this.source, compositeStreamRequestColumn.source)
        && Objects.equals(this.width, compositeStreamRequestColumn.width);
  }

  @Override
  public int hashCode() {
    return Objects.hash(alias, field, source, width);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CompositeStreamRequestColumn {\n");
    sb.append("    alias: ").append(toIndentedString(alias)).append("\n");
    sb.append("    field: ").append(toIndentedString(field)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
    sb.append("    width: ").append(toIndentedString(width)).append("\n");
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

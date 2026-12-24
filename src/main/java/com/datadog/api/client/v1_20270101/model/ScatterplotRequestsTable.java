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

/** Scatterplot Requests Table. */
@JsonPropertyOrder({ScatterplotRequestsTable.JSON_PROPERTY_TABLE})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ScatterplotRequestsTable {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_TABLE = "table";
  private ScatterplotBackendTableRequest table;

  public ScatterplotRequestsTable() {}

  @JsonCreator
  public ScatterplotRequestsTable(
      @JsonProperty(required = true, value = JSON_PROPERTY_TABLE)
          ScatterplotBackendTableRequest table) {
    this.table = table;
    this.unparsed |= table.unparsed;
  }

  public ScatterplotRequestsTable table(ScatterplotBackendTableRequest table) {
    this.table = table;
    this.unparsed |= table.unparsed;
    return this;
  }

  /**
   * Scatterplot Backend Table Request.
   *
   * @return table
   */
  @JsonProperty(JSON_PROPERTY_TABLE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ScatterplotBackendTableRequest getTable() {
    return table;
  }

  public void setTable(ScatterplotBackendTableRequest table) {
    this.table = table;
    if (table != null) {
      this.unparsed |= table.unparsed;
    }
  }

  /** Return true if this ScatterplotRequestsTable object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ScatterplotRequestsTable scatterplotRequestsTable = (ScatterplotRequestsTable) o;
    return Objects.equals(this.table, scatterplotRequestsTable.table);
  }

  @Override
  public int hashCode() {
    return Objects.hash(table);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ScatterplotRequestsTable {\n");
    sb.append("    table: ").append(toIndentedString(table)).append("\n");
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

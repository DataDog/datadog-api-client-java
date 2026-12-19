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

/** How the query runs and where it resumes between executions. */
@JsonPropertyOrder({
  ObservabilityPipelineDatabaseSourceQueryExecution.JSON_PROPERTY_COLUMN,
  ObservabilityPipelineDatabaseSourceQueryExecution.JSON_PROPERTY_MODE,
  ObservabilityPipelineDatabaseSourceQueryExecution.JSON_PROPERTY_START_VALUE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ObservabilityPipelineDatabaseSourceQueryExecution {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COLUMN = "column";
  private String column;

  public static final String JSON_PROPERTY_MODE = "mode";
  private ObservabilityPipelineDatabaseSourceQueryExecutionMode mode;

  public static final String JSON_PROPERTY_START_VALUE = "start_value";
  private String startValue;

  public ObservabilityPipelineDatabaseSourceQueryExecution() {}

  @JsonCreator
  public ObservabilityPipelineDatabaseSourceQueryExecution(
      @JsonProperty(required = true, value = JSON_PROPERTY_MODE)
          ObservabilityPipelineDatabaseSourceQueryExecutionMode mode) {
    this.mode = mode;
    this.unparsed |= !mode.isValid();
  }

  public ObservabilityPipelineDatabaseSourceQueryExecution column(String column) {
    this.column = column;
    return this;
  }

  /**
   * Column used to track new rows, such as an auto-incrementing ID or a timestamp. Required when
   * <code>mode</code> is <code>incremental</code>. Sort rows by this column in the direction of the
   * comparison: <code>&gt;</code> or <code>&gt;=</code> with <code>ORDER BY &lt;column&gt;</code>,
   * <code>&lt;</code> or <code>&lt;=</code> with <code>ORDER BY &lt;column&gt; DESC</code>.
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

  public ObservabilityPipelineDatabaseSourceQueryExecution mode(
      ObservabilityPipelineDatabaseSourceQueryExecutionMode mode) {
    this.mode = mode;
    this.unparsed |= !mode.isValid();
    return this;
  }

  /**
   * The execution mode. - <code>batch</code>: Runs the same query on each execution and returns all
   * results. Ignores end-to-end acknowledgments. - <code>incremental</code>: Runs a parameterized
   * query that returns only rows past a stored checkpoint. The query must include a placeholder for
   * the checkpoint value (<code>?</code> for MySQL, <code>@P1</code> for Microsoft SQL Server) and
   * an <code>ORDER BY</code> clause on <code>column</code>.
   *
   * @return mode
   */
  @JsonProperty(JSON_PROPERTY_MODE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ObservabilityPipelineDatabaseSourceQueryExecutionMode getMode() {
    return mode;
  }

  public void setMode(ObservabilityPipelineDatabaseSourceQueryExecutionMode mode) {
    if (!mode.isValid()) {
      this.unparsed = true;
    }
    this.mode = mode;
  }

  public ObservabilityPipelineDatabaseSourceQueryExecution startValue(String startValue) {
    this.startValue = startValue;
    return this;
  }

  /**
   * Checkpoint value to start querying from when no checkpoint is stored. Required when <code>mode
   * </code> is <code>incremental</code>. Changing <code>start_value</code> or <code>column</code>
   * discards the stored checkpoint.
   *
   * @return startValue
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_START_VALUE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getStartValue() {
    return startValue;
  }

  public void setStartValue(String startValue) {
    this.startValue = startValue;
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
   * @return ObservabilityPipelineDatabaseSourceQueryExecution
   */
  @JsonAnySetter
  public ObservabilityPipelineDatabaseSourceQueryExecution putAdditionalProperty(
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

  /** Return true if this ObservabilityPipelineDatabaseSourceQueryExecution object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ObservabilityPipelineDatabaseSourceQueryExecution
        observabilityPipelineDatabaseSourceQueryExecution =
            (ObservabilityPipelineDatabaseSourceQueryExecution) o;
    return Objects.equals(this.column, observabilityPipelineDatabaseSourceQueryExecution.column)
        && Objects.equals(this.mode, observabilityPipelineDatabaseSourceQueryExecution.mode)
        && Objects.equals(
            this.startValue, observabilityPipelineDatabaseSourceQueryExecution.startValue)
        && Objects.equals(
            this.additionalProperties,
            observabilityPipelineDatabaseSourceQueryExecution.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(column, mode, startValue, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ObservabilityPipelineDatabaseSourceQueryExecution {\n");
    sb.append("    column: ").append(toIndentedString(column)).append("\n");
    sb.append("    mode: ").append(toIndentedString(mode)).append("\n");
    sb.append("    startValue: ").append(toIndentedString(startValue)).append("\n");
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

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

/** A SQL query that the source runs on a schedule. */
@JsonPropertyOrder({
  ObservabilityPipelineDatabaseSourceQuery.JSON_PROPERTY_EXECUTION,
  ObservabilityPipelineDatabaseSourceQuery.JSON_PROPERTY_FILE_PATH,
  ObservabilityPipelineDatabaseSourceQuery.JSON_PROPERTY_NAME,
  ObservabilityPipelineDatabaseSourceQuery.JSON_PROPERTY_SCHEDULE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ObservabilityPipelineDatabaseSourceQuery {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_EXECUTION = "execution";
  private ObservabilityPipelineDatabaseSourceQueryExecution execution;

  public static final String JSON_PROPERTY_FILE_PATH = "file_path";
  private String filePath;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SCHEDULE = "schedule";
  private String schedule;

  public ObservabilityPipelineDatabaseSourceQuery() {}

  @JsonCreator
  public ObservabilityPipelineDatabaseSourceQuery(
      @JsonProperty(required = true, value = JSON_PROPERTY_EXECUTION)
          ObservabilityPipelineDatabaseSourceQueryExecution execution,
      @JsonProperty(required = true, value = JSON_PROPERTY_FILE_PATH) String filePath,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_SCHEDULE) String schedule) {
    this.execution = execution;
    this.unparsed |= execution.unparsed;
    this.filePath = filePath;
    this.name = name;
    this.schedule = schedule;
  }

  public ObservabilityPipelineDatabaseSourceQuery execution(
      ObservabilityPipelineDatabaseSourceQueryExecution execution) {
    this.execution = execution;
    this.unparsed |= execution.unparsed;
    return this;
  }

  /**
   * How the query runs and where it resumes between executions.
   *
   * @return execution
   */
  @JsonProperty(JSON_PROPERTY_EXECUTION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ObservabilityPipelineDatabaseSourceQueryExecution getExecution() {
    return execution;
  }

  public void setExecution(ObservabilityPipelineDatabaseSourceQueryExecution execution) {
    this.execution = execution;
    if (execution != null) {
      this.unparsed |= execution.unparsed;
    }
  }

  public ObservabilityPipelineDatabaseSourceQuery filePath(String filePath) {
    this.filePath = filePath;
    return this;
  }

  /**
   * Relative path to the <code>.sql</code> file that holds the query, resolved under the Worker's
   * configuration directory.
   *
   * @return filePath
   */
  @JsonProperty(JSON_PROPERTY_FILE_PATH)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getFilePath() {
    return filePath;
  }

  public void setFilePath(String filePath) {
    this.filePath = filePath;
  }

  public ObservabilityPipelineDatabaseSourceQuery name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the query. Only alphanumeric characters, underscores, and hyphens are allowed.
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

  public ObservabilityPipelineDatabaseSourceQuery schedule(String schedule) {
    this.schedule = schedule;
    return this;
  }

  /**
   * A 5-field cron expression (minute hour day month weekday), in UTC, for when to run the query.
   *
   * @return schedule
   */
  @JsonProperty(JSON_PROPERTY_SCHEDULE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getSchedule() {
    return schedule;
  }

  public void setSchedule(String schedule) {
    this.schedule = schedule;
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
   * @return ObservabilityPipelineDatabaseSourceQuery
   */
  @JsonAnySetter
  public ObservabilityPipelineDatabaseSourceQuery putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ObservabilityPipelineDatabaseSourceQuery object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ObservabilityPipelineDatabaseSourceQuery observabilityPipelineDatabaseSourceQuery =
        (ObservabilityPipelineDatabaseSourceQuery) o;
    return Objects.equals(this.execution, observabilityPipelineDatabaseSourceQuery.execution)
        && Objects.equals(this.filePath, observabilityPipelineDatabaseSourceQuery.filePath)
        && Objects.equals(this.name, observabilityPipelineDatabaseSourceQuery.name)
        && Objects.equals(this.schedule, observabilityPipelineDatabaseSourceQuery.schedule)
        && Objects.equals(
            this.additionalProperties,
            observabilityPipelineDatabaseSourceQuery.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(execution, filePath, name, schedule, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ObservabilityPipelineDatabaseSourceQuery {\n");
    sb.append("    execution: ").append(toIndentedString(execution)).append("\n");
    sb.append("    filePath: ").append(toIndentedString(filePath)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    schedule: ").append(toIndentedString(schedule)).append("\n");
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

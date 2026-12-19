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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The <code>database</code> source runs SQL queries against a MySQL or Microsoft SQL Server
 * database on a schedule and emits each result row as a log event. Queries run in parallel over a
 * connection pool shared by the whole source.
 *
 * <p><strong>Supported pipeline types:</strong> logs
 */
@JsonPropertyOrder({
  ObservabilityPipelineDatabaseSource.JSON_PROPERTY_ENGINE,
  ObservabilityPipelineDatabaseSource.JSON_PROPERTY_ID,
  ObservabilityPipelineDatabaseSource.JSON_PROPERTY_MAX_CONNECTIONS,
  ObservabilityPipelineDatabaseSource.JSON_PROPERTY_QUERIES,
  ObservabilityPipelineDatabaseSource.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ObservabilityPipelineDatabaseSource {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ENGINE = "engine";
  private ObservabilityPipelineDatabaseSourceEngine engine;

  public static final String JSON_PROPERTY_ID = "id";
  private String id;

  public static final String JSON_PROPERTY_MAX_CONNECTIONS = "max_connections";
  private Long maxConnections;

  public static final String JSON_PROPERTY_QUERIES = "queries";
  private List<ObservabilityPipelineDatabaseSourceQuery> queries = new ArrayList<>();

  public static final String JSON_PROPERTY_TYPE = "type";
  private ObservabilityPipelineDatabaseSourceType type =
      ObservabilityPipelineDatabaseSourceType.DATABASE;

  public ObservabilityPipelineDatabaseSource() {}

  @JsonCreator
  public ObservabilityPipelineDatabaseSource(
      @JsonProperty(required = true, value = JSON_PROPERTY_ENGINE)
          ObservabilityPipelineDatabaseSourceEngine engine,
      @JsonProperty(required = true, value = JSON_PROPERTY_ID) String id,
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERIES)
          List<ObservabilityPipelineDatabaseSourceQuery> queries,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          ObservabilityPipelineDatabaseSourceType type) {
    this.engine = engine;
    this.unparsed |= engine.unparsed;
    this.id = id;
    this.queries = queries;
    for (ObservabilityPipelineDatabaseSourceQuery item : queries) {
      this.unparsed |= item.unparsed;
    }
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public ObservabilityPipelineDatabaseSource engine(
      ObservabilityPipelineDatabaseSourceEngine engine) {
    this.engine = engine;
    this.unparsed |= engine.unparsed;
    return this;
  }

  /**
   * The database to connect to.
   *
   * @return engine
   */
  @JsonProperty(JSON_PROPERTY_ENGINE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ObservabilityPipelineDatabaseSourceEngine getEngine() {
    return engine;
  }

  public void setEngine(ObservabilityPipelineDatabaseSourceEngine engine) {
    this.engine = engine;
    if (engine != null) {
      this.unparsed |= engine.unparsed;
    }
  }

  public ObservabilityPipelineDatabaseSource id(String id) {
    this.id = id;
    return this;
  }

  /**
   * The unique identifier for this component. Used in other parts of the pipeline to reference this
   * component (for example, as the <code>input</code> to downstream components).
   *
   * @return id
   */
  @JsonProperty(JSON_PROPERTY_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public ObservabilityPipelineDatabaseSource maxConnections(Long maxConnections) {
    this.maxConnections = maxConnections;
    return this;
  }

  /**
   * Size of the connection pool shared by all queries. Defaults to the number of queries, up to 50.
   * Requires Worker version 2.27 or later. minimum: 1 maximum: 50
   *
   * @return maxConnections
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MAX_CONNECTIONS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getMaxConnections() {
    return maxConnections;
  }

  public void setMaxConnections(Long maxConnections) {
    this.maxConnections = maxConnections;
  }

  public ObservabilityPipelineDatabaseSource queries(
      List<ObservabilityPipelineDatabaseSourceQuery> queries) {
    this.queries = queries;
    for (ObservabilityPipelineDatabaseSourceQuery item : queries) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public ObservabilityPipelineDatabaseSource addQueriesItem(
      ObservabilityPipelineDatabaseSourceQuery queriesItem) {
    this.queries.add(queriesItem);
    this.unparsed |= queriesItem.unparsed;
    return this;
  }

  /**
   * The queries to run. Query names must be unique within the source. More than one query requires
   * Worker version 2.27 or later.
   *
   * @return queries
   */
  @JsonProperty(JSON_PROPERTY_QUERIES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<ObservabilityPipelineDatabaseSourceQuery> getQueries() {
    return queries;
  }

  public void setQueries(List<ObservabilityPipelineDatabaseSourceQuery> queries) {
    this.queries = queries;
    if (queries != null) {
      for (ObservabilityPipelineDatabaseSourceQuery item : queries) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ObservabilityPipelineDatabaseSource type(ObservabilityPipelineDatabaseSourceType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The source type. Always <code>database</code>.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ObservabilityPipelineDatabaseSourceType getType() {
    return type;
  }

  public void setType(ObservabilityPipelineDatabaseSourceType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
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
   * @return ObservabilityPipelineDatabaseSource
   */
  @JsonAnySetter
  public ObservabilityPipelineDatabaseSource putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ObservabilityPipelineDatabaseSource object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ObservabilityPipelineDatabaseSource observabilityPipelineDatabaseSource =
        (ObservabilityPipelineDatabaseSource) o;
    return Objects.equals(this.engine, observabilityPipelineDatabaseSource.engine)
        && Objects.equals(this.id, observabilityPipelineDatabaseSource.id)
        && Objects.equals(this.maxConnections, observabilityPipelineDatabaseSource.maxConnections)
        && Objects.equals(this.queries, observabilityPipelineDatabaseSource.queries)
        && Objects.equals(this.type, observabilityPipelineDatabaseSource.type)
        && Objects.equals(
            this.additionalProperties, observabilityPipelineDatabaseSource.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(engine, id, maxConnections, queries, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ObservabilityPipelineDatabaseSource {\n");
    sb.append("    engine: ").append(toIndentedString(engine)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    maxConnections: ").append(toIndentedString(maxConnections)).append("\n");
    sb.append("    queries: ").append(toIndentedString(queries)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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

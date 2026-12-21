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

/** The database to connect to. */
@JsonPropertyOrder({
  ObservabilityPipelineDatabaseSourceEngine.JSON_PROPERTY_AUTH,
  ObservabilityPipelineDatabaseSourceEngine.JSON_PROPERTY_CONNECTION_STRING_KEY,
  ObservabilityPipelineDatabaseSourceEngine.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ObservabilityPipelineDatabaseSourceEngine {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AUTH = "auth";
  private ObservabilityPipelineDatabaseSourceEngineAuth auth;

  public static final String JSON_PROPERTY_CONNECTION_STRING_KEY = "connection_string_key";
  private String connectionStringKey;

  public static final String JSON_PROPERTY_TYPE = "type";
  private ObservabilityPipelineDatabaseSourceEngineType type;

  public ObservabilityPipelineDatabaseSourceEngine() {}

  @JsonCreator
  public ObservabilityPipelineDatabaseSourceEngine(
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          ObservabilityPipelineDatabaseSourceEngineType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public ObservabilityPipelineDatabaseSourceEngine auth(
      ObservabilityPipelineDatabaseSourceEngineAuth auth) {
    this.auth = auth;
    this.unparsed |= auth.unparsed;
    return this;
  }

  /**
   * How the source authenticates to Microsoft SQL Server. Required when <code>type</code> is <code>
   * mssql</code>, and not allowed for other engines.
   *
   * @return auth
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_AUTH)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ObservabilityPipelineDatabaseSourceEngineAuth getAuth() {
    return auth;
  }

  public void setAuth(ObservabilityPipelineDatabaseSourceEngineAuth auth) {
    this.auth = auth;
    if (auth != null) {
      this.unparsed |= auth.unparsed;
    }
  }

  public ObservabilityPipelineDatabaseSourceEngine connectionStringKey(String connectionStringKey) {
    this.connectionStringKey = connectionStringKey;
    return this;
  }

  /**
   * Name of the environment variable or secret that holds the database connection string. For
   * <code>mssql</code>, use an ADO.NET connection string. Defaults to <code>
   * SOURCE_DATABASE_CONNECTION_STRING</code>.
   *
   * @return connectionStringKey
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONNECTION_STRING_KEY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getConnectionStringKey() {
    return connectionStringKey;
  }

  public void setConnectionStringKey(String connectionStringKey) {
    this.connectionStringKey = connectionStringKey;
  }

  public ObservabilityPipelineDatabaseSourceEngine type(
      ObservabilityPipelineDatabaseSourceEngineType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The database engine. <code>mssql</code> covers Microsoft SQL Server, Azure SQL Database, and
   * Azure SQL Managed Instance, and requires Worker version 2.27 or later.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ObservabilityPipelineDatabaseSourceEngineType getType() {
    return type;
  }

  public void setType(ObservabilityPipelineDatabaseSourceEngineType type) {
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
   * @return ObservabilityPipelineDatabaseSourceEngine
   */
  @JsonAnySetter
  public ObservabilityPipelineDatabaseSourceEngine putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ObservabilityPipelineDatabaseSourceEngine object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ObservabilityPipelineDatabaseSourceEngine observabilityPipelineDatabaseSourceEngine =
        (ObservabilityPipelineDatabaseSourceEngine) o;
    return Objects.equals(this.auth, observabilityPipelineDatabaseSourceEngine.auth)
        && Objects.equals(
            this.connectionStringKey, observabilityPipelineDatabaseSourceEngine.connectionStringKey)
        && Objects.equals(this.type, observabilityPipelineDatabaseSourceEngine.type)
        && Objects.equals(
            this.additionalProperties,
            observabilityPipelineDatabaseSourceEngine.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(auth, connectionStringKey, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ObservabilityPipelineDatabaseSourceEngine {\n");
    sb.append("    auth: ").append(toIndentedString(auth)).append("\n");
    sb.append("    connectionStringKey: ")
        .append(toIndentedString(connectionStringKey))
        .append("\n");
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

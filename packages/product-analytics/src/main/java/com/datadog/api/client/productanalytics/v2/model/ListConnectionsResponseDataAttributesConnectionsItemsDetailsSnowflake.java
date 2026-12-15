/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.productanalytics.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Configuration of a Snowflake connection. */
@JsonPropertyOrder({
  ListConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake.JSON_PROPERTY_ACCOUNT_ID,
  ListConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake.JSON_PROPERTY_DATABASE_NAME,
  ListConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake.JSON_PROPERTY_SCHEMA,
  ListConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake.JSON_PROPERTY_TABLE_NAME
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ListConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACCOUNT_ID = "account_id";
  private String accountId;

  public static final String JSON_PROPERTY_DATABASE_NAME = "database_name";
  private String databaseName;

  public static final String JSON_PROPERTY_SCHEMA = "schema";
  private String schema;

  public static final String JSON_PROPERTY_TABLE_NAME = "table_name";
  private String tableName;

  public ListConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake accountId(
      String accountId) {
    this.accountId = accountId;
    return this;
  }

  /**
   * Identifier of the Snowflake account.
   *
   * @return accountId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ACCOUNT_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAccountId() {
    return accountId;
  }

  public void setAccountId(String accountId) {
    this.accountId = accountId;
  }

  public ListConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake databaseName(
      String databaseName) {
    this.databaseName = databaseName;
    return this;
  }

  /**
   * Name of the Snowflake database.
   *
   * @return databaseName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DATABASE_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDatabaseName() {
    return databaseName;
  }

  public void setDatabaseName(String databaseName) {
    this.databaseName = databaseName;
  }

  public ListConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake schema(
      String schema) {
    this.schema = schema;
    return this;
  }

  /**
   * Name of the Snowflake schema.
   *
   * @return schema
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCHEMA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSchema() {
    return schema;
  }

  public void setSchema(String schema) {
    this.schema = schema;
  }

  public ListConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake tableName(
      String tableName) {
    this.tableName = tableName;
    return this;
  }

  /**
   * Name of the Snowflake table.
   *
   * @return tableName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TABLE_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTableName() {
    return tableName;
  }

  public void setTableName(String tableName) {
    this.tableName = tableName;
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
   * @return ListConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake
   */
  @JsonAnySetter
  public ListConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake
      putAdditionalProperty(String key, Object value) {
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

  /**
   * Return true if this ListConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake
   * object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ListConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake
        listConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake =
            (ListConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake) o;
    return Objects.equals(
            this.accountId,
            listConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake.accountId)
        && Objects.equals(
            this.databaseName,
            listConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake.databaseName)
        && Objects.equals(
            this.schema,
            listConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake.schema)
        && Objects.equals(
            this.tableName,
            listConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake.tableName)
        && Objects.equals(
            this.additionalProperties,
            listConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake
                .additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(accountId, databaseName, schema, tableName, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ListConnectionsResponseDataAttributesConnectionsItemsDetailsSnowflake {\n");
    sb.append("    accountId: ").append(toIndentedString(accountId)).append("\n");
    sb.append("    databaseName: ").append(toIndentedString(databaseName)).append("\n");
    sb.append("    schema: ").append(toIndentedString(schema)).append("\n");
    sb.append("    tableName: ").append(toIndentedString(tableName)).append("\n");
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

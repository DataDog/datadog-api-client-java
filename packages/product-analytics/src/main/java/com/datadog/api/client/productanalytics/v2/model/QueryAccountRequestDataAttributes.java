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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Attributes for filtering and shaping the account query results. */
@JsonPropertyOrder({
  QueryAccountRequestDataAttributes.JSON_PROPERTY_LIMIT,
  QueryAccountRequestDataAttributes.JSON_PROPERTY_QUERY,
  QueryAccountRequestDataAttributes.JSON_PROPERTY_SELECT_COLUMNS,
  QueryAccountRequestDataAttributes.JSON_PROPERTY_SORT,
  QueryAccountRequestDataAttributes.JSON_PROPERTY_WILDCARD_SEARCH_TERM
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class QueryAccountRequestDataAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_LIMIT = "limit";
  private Long limit;

  public static final String JSON_PROPERTY_QUERY = "query";
  private String query;

  public static final String JSON_PROPERTY_SELECT_COLUMNS = "select_columns";
  private List<String> selectColumns = null;

  public static final String JSON_PROPERTY_SORT = "sort";
  private QueryAccountRequestDataAttributesSort sort;

  public static final String JSON_PROPERTY_WILDCARD_SEARCH_TERM = "wildcard_search_term";
  private String wildcardSearchTerm;

  public QueryAccountRequestDataAttributes limit(Long limit) {
    this.limit = limit;
    return this;
  }

  /**
   * Maximum number of account records to return in the response.
   *
   * @return limit
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LIMIT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getLimit() {
    return limit;
  }

  public void setLimit(Long limit) {
    this.limit = limit;
  }

  public QueryAccountRequestDataAttributes query(String query) {
    this.query = query;
    return this;
  }

  /**
   * Filter expression using account attribute conditions to narrow results. To filter timestamp
   * attributes such as <code>first_seen</code>, use Unix timestamps in milliseconds, such as <code>
   * first_seen:&gt;=1793750400000</code> or <code>first_seen:[1793750400000 TO 1794355200000]
   * </code>. You can also use offsets in milliseconds relative to now, such as <code>
   * first_seen:[-604800000 TO 0]</code> for the last 7 days. A range needs an upper bound. Date
   * strings such as <code>2026-10-26T00:00:00Z</code> are not supported because their colons break
   * the query syntax.
   *
   * @return query
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_QUERY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getQuery() {
    return query;
  }

  public void setQuery(String query) {
    this.query = query;
  }

  public QueryAccountRequestDataAttributes selectColumns(List<String> selectColumns) {
    this.selectColumns = selectColumns;
    return this;
  }

  public QueryAccountRequestDataAttributes addSelectColumnsItem(String selectColumnsItem) {
    if (this.selectColumns == null) {
      this.selectColumns = new ArrayList<>();
    }
    this.selectColumns.add(selectColumnsItem);
    return this;
  }

  /**
   * List of account attribute column names to include in the response.
   *
   * @return selectColumns
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SELECT_COLUMNS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getSelectColumns() {
    return selectColumns;
  }

  public void setSelectColumns(List<String> selectColumns) {
    this.selectColumns = selectColumns;
  }

  public QueryAccountRequestDataAttributes sort(QueryAccountRequestDataAttributesSort sort) {
    this.sort = sort;
    this.unparsed |= sort.unparsed;
    return this;
  }

  /**
   * Sorting configuration specifying the field and direction for ordering query results.
   *
   * @return sort
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SORT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public QueryAccountRequestDataAttributesSort getSort() {
    return sort;
  }

  public void setSort(QueryAccountRequestDataAttributesSort sort) {
    this.sort = sort;
    if (sort != null) {
      this.unparsed |= sort.unparsed;
    }
  }

  public QueryAccountRequestDataAttributes wildcardSearchTerm(String wildcardSearchTerm) {
    this.wildcardSearchTerm = wildcardSearchTerm;
    return this;
  }

  /**
   * Free-text term used for wildcard search across account attribute values.
   *
   * @return wildcardSearchTerm
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_WILDCARD_SEARCH_TERM)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getWildcardSearchTerm() {
    return wildcardSearchTerm;
  }

  public void setWildcardSearchTerm(String wildcardSearchTerm) {
    this.wildcardSearchTerm = wildcardSearchTerm;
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
   * @return QueryAccountRequestDataAttributes
   */
  @JsonAnySetter
  public QueryAccountRequestDataAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this QueryAccountRequestDataAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    QueryAccountRequestDataAttributes queryAccountRequestDataAttributes =
        (QueryAccountRequestDataAttributes) o;
    return Objects.equals(this.limit, queryAccountRequestDataAttributes.limit)
        && Objects.equals(this.query, queryAccountRequestDataAttributes.query)
        && Objects.equals(this.selectColumns, queryAccountRequestDataAttributes.selectColumns)
        && Objects.equals(this.sort, queryAccountRequestDataAttributes.sort)
        && Objects.equals(
            this.wildcardSearchTerm, queryAccountRequestDataAttributes.wildcardSearchTerm)
        && Objects.equals(
            this.additionalProperties, queryAccountRequestDataAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        limit, query, selectColumns, sort, wildcardSearchTerm, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class QueryAccountRequestDataAttributes {\n");
    sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
    sb.append("    selectColumns: ").append(toIndentedString(selectColumns)).append("\n");
    sb.append("    sort: ").append(toIndentedString(sort)).append("\n");
    sb.append("    wildcardSearchTerm: ").append(toIndentedString(wildcardSearchTerm)).append("\n");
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

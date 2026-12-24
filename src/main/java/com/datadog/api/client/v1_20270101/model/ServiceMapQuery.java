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
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Service Map Query. */
@JsonPropertyOrder({
  ServiceMapQuery.JSON_PROPERTY_DATA_SOURCE,
  ServiceMapQuery.JSON_PROPERTY_FILTERS,
  ServiceMapQuery.JSON_PROPERTY_QUERY_STRING,
  ServiceMapQuery.JSON_PROPERTY_SERVICE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ServiceMapQuery {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DATA_SOURCE = "data_source";
  private ServiceMapQueryDataSource dataSource;

  public static final String JSON_PROPERTY_FILTERS = "filters";
  private List<String> filters = new ArrayList<>();

  public static final String JSON_PROPERTY_QUERY_STRING = "query_string";
  private String queryString;

  public static final String JSON_PROPERTY_SERVICE = "service";
  private String service;

  public ServiceMapQuery() {}

  @JsonCreator
  public ServiceMapQuery(
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA_SOURCE)
          ServiceMapQueryDataSource dataSource,
      @JsonProperty(required = true, value = JSON_PROPERTY_FILTERS) List<String> filters) {
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    this.filters = filters;
  }

  public ServiceMapQuery dataSource(ServiceMapQueryDataSource dataSource) {
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    return this;
  }

  /**
   * Data source for the query.
   *
   * @return dataSource
   */
  @JsonProperty(JSON_PROPERTY_DATA_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ServiceMapQueryDataSource getDataSource() {
    return dataSource;
  }

  public void setDataSource(ServiceMapQueryDataSource dataSource) {
    if (!dataSource.isValid()) {
      this.unparsed = true;
    }
    this.dataSource = dataSource;
  }

  public ServiceMapQuery filters(List<String> filters) {
    this.filters = filters;
    return this;
  }

  public ServiceMapQuery addFiltersItem(String filtersItem) {
    this.filters.add(filtersItem);
    return this;
  }

  /**
   * Env and hostGroup selections (supports single selection only).
   *
   * @return filters
   */
  @JsonProperty(JSON_PROPERTY_FILTERS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getFilters() {
    return filters;
  }

  public void setFilters(List<String> filters) {
    this.filters = filters;
  }

  public ServiceMapQuery queryString(String queryString) {
    this.queryString = queryString;
    return this;
  }

  /**
   * Query string used to filter results. An empty string matches all entries; <code>service_map
   * </code> only supports <code>service</code>.
   *
   * @return queryString
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_QUERY_STRING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getQueryString() {
    return queryString;
  }

  public void setQueryString(String queryString) {
    this.queryString = queryString;
  }

  public ServiceMapQuery service(String service) {
    this.service = service;
    return this;
  }

  /**
   * APM service name.
   *
   * @return service
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SERVICE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getService() {
    return service;
  }

  public void setService(String service) {
    this.service = service;
  }

  /** Return true if this ServiceMapQuery object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ServiceMapQuery serviceMapQuery = (ServiceMapQuery) o;
    return Objects.equals(this.dataSource, serviceMapQuery.dataSource)
        && Objects.equals(this.filters, serviceMapQuery.filters)
        && Objects.equals(this.queryString, serviceMapQuery.queryString)
        && Objects.equals(this.service, serviceMapQuery.service);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dataSource, filters, queryString, service);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ServiceMapQuery {\n");
    sb.append("    dataSource: ").append(toIndentedString(dataSource)).append("\n");
    sb.append("    filters: ").append(toIndentedString(filters)).append("\n");
    sb.append("    queryString: ").append(toIndentedString(queryString)).append("\n");
    sb.append("    service: ").append(toIndentedString(service)).append("\n");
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

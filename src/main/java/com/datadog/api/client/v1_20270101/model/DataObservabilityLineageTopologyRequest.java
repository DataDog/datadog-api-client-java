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

/** Data Observability Lineage Topology Request. */
@JsonPropertyOrder({
  DataObservabilityLineageTopologyRequest.JSON_PROPERTY_QUERY,
  DataObservabilityLineageTopologyRequest.JSON_PROPERTY_REQUEST_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class DataObservabilityLineageTopologyRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_QUERY = "query";
  private TopologyMapDataObservabilityLineageQuery query;

  public static final String JSON_PROPERTY_REQUEST_TYPE = "request_type";
  private DataObservabilityLineageTopologyRequestRequestType requestType;

  public DataObservabilityLineageTopologyRequest() {}

  @JsonCreator
  public DataObservabilityLineageTopologyRequest(
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY)
          TopologyMapDataObservabilityLineageQuery query,
      @JsonProperty(required = true, value = JSON_PROPERTY_REQUEST_TYPE)
          DataObservabilityLineageTopologyRequestRequestType requestType) {
    this.query = query;
    this.unparsed |= query.unparsed;
    this.requestType = requestType;
    this.unparsed |= !requestType.isValid();
  }

  public DataObservabilityLineageTopologyRequest query(
      TopologyMapDataObservabilityLineageQuery query) {
    this.query = query;
    this.unparsed |= query.unparsed;
    return this;
  }

  /**
   * Topology Map Data Observability Lineage Query.
   *
   * @return query
   */
  @JsonProperty(JSON_PROPERTY_QUERY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TopologyMapDataObservabilityLineageQuery getQuery() {
    return query;
  }

  public void setQuery(TopologyMapDataObservabilityLineageQuery query) {
    this.query = query;
    if (query != null) {
      this.unparsed |= query.unparsed;
    }
  }

  public DataObservabilityLineageTopologyRequest requestType(
      DataObservabilityLineageTopologyRequestRequestType requestType) {
    this.requestType = requestType;
    this.unparsed |= !requestType.isValid();
    return this;
  }

  /**
   * Request type discriminator.
   *
   * @return requestType
   */
  @JsonProperty(JSON_PROPERTY_REQUEST_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public DataObservabilityLineageTopologyRequestRequestType getRequestType() {
    return requestType;
  }

  public void setRequestType(DataObservabilityLineageTopologyRequestRequestType requestType) {
    if (!requestType.isValid()) {
      this.unparsed = true;
    }
    this.requestType = requestType;
  }

  /** Return true if this DataObservabilityLineageTopologyRequest object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DataObservabilityLineageTopologyRequest dataObservabilityLineageTopologyRequest =
        (DataObservabilityLineageTopologyRequest) o;
    return Objects.equals(this.query, dataObservabilityLineageTopologyRequest.query)
        && Objects.equals(this.requestType, dataObservabilityLineageTopologyRequest.requestType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(query, requestType);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DataObservabilityLineageTopologyRequest {\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
    sb.append("    requestType: ").append(toIndentedString(requestType)).append("\n");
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

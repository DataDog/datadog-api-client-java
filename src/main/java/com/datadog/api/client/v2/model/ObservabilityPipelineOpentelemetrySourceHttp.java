/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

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

/**
 * Settings for the HTTP listener of the <code>opentelemetry</code> source. Only supported in logs
 * pipelines; does not apply to OTLP over gRPC. Requires Observability Pipelines Worker 2.27.0 or
 * later.
 */
@JsonPropertyOrder({ObservabilityPipelineOpentelemetrySourceHttp.JSON_PROPERTY_HEADERS})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ObservabilityPipelineOpentelemetrySourceHttp {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_HEADERS = "headers";
  private List<String> headers = null;

  public ObservabilityPipelineOpentelemetrySourceHttp headers(List<String> headers) {
    this.headers = headers;
    return this;
  }

  public ObservabilityPipelineOpentelemetrySourceHttp addHeadersItem(String headersItem) {
    if (this.headers == null) {
      this.headers = new ArrayList<>();
    }
    this.headers.add(headersItem);
    return this;
  }

  /**
   * Exact HTTP request header names whose values are copied onto each log event, as top-level
   * fields named after the header. Names are matched case-insensitively. A field that already
   * exists on the event is kept, and a header missing from the request sets its field to <code>null
   * </code>.
   *
   * <p>Header values become event data: they are sent to downstream destinations and appear in Live
   * Capture samples. Credential headers, such as <code>Authorization</code> and the source's own
   * token headers, are rejected.
   *
   * @return headers
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_HEADERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getHeaders() {
    return headers;
  }

  public void setHeaders(List<String> headers) {
    this.headers = headers;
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
   * @return ObservabilityPipelineOpentelemetrySourceHttp
   */
  @JsonAnySetter
  public ObservabilityPipelineOpentelemetrySourceHttp putAdditionalProperty(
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

  /** Return true if this ObservabilityPipelineOpentelemetrySourceHttp object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ObservabilityPipelineOpentelemetrySourceHttp observabilityPipelineOpentelemetrySourceHttp =
        (ObservabilityPipelineOpentelemetrySourceHttp) o;
    return Objects.equals(this.headers, observabilityPipelineOpentelemetrySourceHttp.headers)
        && Objects.equals(
            this.additionalProperties,
            observabilityPipelineOpentelemetrySourceHttp.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(headers, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ObservabilityPipelineOpentelemetrySourceHttp {\n");
    sb.append("    headers: ").append(toIndentedString(headers)).append("\n");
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

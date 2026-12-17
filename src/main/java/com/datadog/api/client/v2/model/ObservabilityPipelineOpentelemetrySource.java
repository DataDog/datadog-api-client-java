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

/**
 * The <code>opentelemetry</code> source receives telemetry data using the OpenTelemetry Protocol
 * (OTLP) over gRPC and HTTP.
 *
 * <p><strong>Supported pipeline types:</strong> logs, metrics, traces
 */
@JsonPropertyOrder({
  ObservabilityPipelineOpentelemetrySource.JSON_PROPERTY_GRPC_ADDRESS_KEY,
  ObservabilityPipelineOpentelemetrySource.JSON_PROPERTY_HTTP,
  ObservabilityPipelineOpentelemetrySource.JSON_PROPERTY_HTTP_ADDRESS_KEY,
  ObservabilityPipelineOpentelemetrySource.JSON_PROPERTY_ID,
  ObservabilityPipelineOpentelemetrySource.JSON_PROPERTY_TLS,
  ObservabilityPipelineOpentelemetrySource.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ObservabilityPipelineOpentelemetrySource {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_GRPC_ADDRESS_KEY = "grpc_address_key";
  private String grpcAddressKey;

  public static final String JSON_PROPERTY_HTTP = "http";
  private ObservabilityPipelineOpentelemetrySourceHttp http;

  public static final String JSON_PROPERTY_HTTP_ADDRESS_KEY = "http_address_key";
  private String httpAddressKey;

  public static final String JSON_PROPERTY_ID = "id";
  private String id;

  public static final String JSON_PROPERTY_TLS = "tls";
  private ObservabilityPipelineMtlsServerTlsWithClientIdentity tls;

  public static final String JSON_PROPERTY_TYPE = "type";
  private ObservabilityPipelineOpentelemetrySourceType type =
      ObservabilityPipelineOpentelemetrySourceType.OPENTELEMETRY;

  public ObservabilityPipelineOpentelemetrySource() {}

  @JsonCreator
  public ObservabilityPipelineOpentelemetrySource(
      @JsonProperty(required = true, value = JSON_PROPERTY_ID) String id,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          ObservabilityPipelineOpentelemetrySourceType type) {
    this.id = id;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public ObservabilityPipelineOpentelemetrySource grpcAddressKey(String grpcAddressKey) {
    this.grpcAddressKey = grpcAddressKey;
    return this;
  }

  /**
   * Environment variable name containing the gRPC server address for receiving OTLP data. Must be a
   * valid environment variable name (alphanumeric characters and underscores only).
   *
   * @return grpcAddressKey
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_GRPC_ADDRESS_KEY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getGrpcAddressKey() {
    return grpcAddressKey;
  }

  public void setGrpcAddressKey(String grpcAddressKey) {
    this.grpcAddressKey = grpcAddressKey;
  }

  public ObservabilityPipelineOpentelemetrySource http(
      ObservabilityPipelineOpentelemetrySourceHttp http) {
    this.http = http;
    this.unparsed |= http.unparsed;
    return this;
  }

  /**
   * Settings for the HTTP listener of the <code>opentelemetry</code> source. Only supported in logs
   * pipelines; does not apply to OTLP over gRPC. Requires Observability Pipelines Worker 2.27.0 or
   * later.
   *
   * @return http
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_HTTP)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ObservabilityPipelineOpentelemetrySourceHttp getHttp() {
    return http;
  }

  public void setHttp(ObservabilityPipelineOpentelemetrySourceHttp http) {
    this.http = http;
    if (http != null) {
      this.unparsed |= http.unparsed;
    }
  }

  public ObservabilityPipelineOpentelemetrySource httpAddressKey(String httpAddressKey) {
    this.httpAddressKey = httpAddressKey;
    return this;
  }

  /**
   * Environment variable name containing the HTTP server address for receiving OTLP data. Must be a
   * valid environment variable name (alphanumeric characters and underscores only).
   *
   * @return httpAddressKey
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_HTTP_ADDRESS_KEY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getHttpAddressKey() {
    return httpAddressKey;
  }

  public void setHttpAddressKey(String httpAddressKey) {
    this.httpAddressKey = httpAddressKey;
  }

  public ObservabilityPipelineOpentelemetrySource id(String id) {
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

  public ObservabilityPipelineOpentelemetrySource tls(
      ObservabilityPipelineMtlsServerTlsWithClientIdentity tls) {
    this.tls = tls;
    this.unparsed |= tls.unparsed;
    return this;
  }

  /**
   * Configuration for enabling TLS encryption between the pipeline component and external
   * connecting clients, or mutual TLS when <code>verify_certificate</code> is <code>true</code>.
   * Mutual TLS also enables an optional allowlist of client certificate identities.
   *
   * @return tls
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TLS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ObservabilityPipelineMtlsServerTlsWithClientIdentity getTls() {
    return tls;
  }

  public void setTls(ObservabilityPipelineMtlsServerTlsWithClientIdentity tls) {
    this.tls = tls;
    if (tls != null) {
      this.unparsed |= tls.unparsed;
    }
  }

  public ObservabilityPipelineOpentelemetrySource type(
      ObservabilityPipelineOpentelemetrySourceType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The source type. The value should always be <code>opentelemetry</code>.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ObservabilityPipelineOpentelemetrySourceType getType() {
    return type;
  }

  public void setType(ObservabilityPipelineOpentelemetrySourceType type) {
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
   * @return ObservabilityPipelineOpentelemetrySource
   */
  @JsonAnySetter
  public ObservabilityPipelineOpentelemetrySource putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ObservabilityPipelineOpentelemetrySource object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ObservabilityPipelineOpentelemetrySource observabilityPipelineOpentelemetrySource =
        (ObservabilityPipelineOpentelemetrySource) o;
    return Objects.equals(
            this.grpcAddressKey, observabilityPipelineOpentelemetrySource.grpcAddressKey)
        && Objects.equals(this.http, observabilityPipelineOpentelemetrySource.http)
        && Objects.equals(
            this.httpAddressKey, observabilityPipelineOpentelemetrySource.httpAddressKey)
        && Objects.equals(this.id, observabilityPipelineOpentelemetrySource.id)
        && Objects.equals(this.tls, observabilityPipelineOpentelemetrySource.tls)
        && Objects.equals(this.type, observabilityPipelineOpentelemetrySource.type)
        && Objects.equals(
            this.additionalProperties,
            observabilityPipelineOpentelemetrySource.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(grpcAddressKey, http, httpAddressKey, id, tls, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ObservabilityPipelineOpentelemetrySource {\n");
    sb.append("    grpcAddressKey: ").append(toIndentedString(grpcAddressKey)).append("\n");
    sb.append("    http: ").append(toIndentedString(http)).append("\n");
    sb.append("    httpAddressKey: ").append(toIndentedString(httpAddressKey)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    tls: ").append(toIndentedString(tls)).append("\n");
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

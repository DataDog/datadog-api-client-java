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

/** What one test request to the endpoint got back. */
@JsonPropertyOrder({
  GpuBenchmarkConnectionTestAttributes.JSON_PROPERTY_ENDPOINT,
  GpuBenchmarkConnectionTestAttributes.JSON_PROPERTY_ERROR,
  GpuBenchmarkConnectionTestAttributes.JSON_PROPERTY_HTTP_STATUS,
  GpuBenchmarkConnectionTestAttributes.JSON_PROPERTY_LATENCY_MS,
  GpuBenchmarkConnectionTestAttributes.JSON_PROPERTY_MODEL_LISTED,
  GpuBenchmarkConnectionTestAttributes.JSON_PROPERTY_OK,
  GpuBenchmarkConnectionTestAttributes.JSON_PROPERTY_OUTPUT_TOKENS,
  GpuBenchmarkConnectionTestAttributes.JSON_PROPERTY_STREAMED,
  GpuBenchmarkConnectionTestAttributes.JSON_PROPERTY_TTFT_MS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkConnectionTestAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ENDPOINT = "endpoint";
  private GpuBenchmarkEndpoint endpoint;

  public static final String JSON_PROPERTY_ERROR = "error";
  private String error;

  public static final String JSON_PROPERTY_HTTP_STATUS = "http_status";
  private Long httpStatus;

  public static final String JSON_PROPERTY_LATENCY_MS = "latency_ms";
  private Double latencyMs;

  public static final String JSON_PROPERTY_MODEL_LISTED = "model_listed";
  private Boolean modelListed;

  public static final String JSON_PROPERTY_OK = "ok";
  private Boolean ok;

  public static final String JSON_PROPERTY_OUTPUT_TOKENS = "output_tokens";
  private Long outputTokens;

  public static final String JSON_PROPERTY_STREAMED = "streamed";
  private Boolean streamed;

  public static final String JSON_PROPERTY_TTFT_MS = "ttft_ms";
  private Double ttftMs;

  public GpuBenchmarkConnectionTestAttributes() {}

  @JsonCreator
  public GpuBenchmarkConnectionTestAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_ENDPOINT) GpuBenchmarkEndpoint endpoint,
      @JsonProperty(required = true, value = JSON_PROPERTY_LATENCY_MS) Double latencyMs,
      @JsonProperty(required = true, value = JSON_PROPERTY_OK) Boolean ok,
      @JsonProperty(required = true, value = JSON_PROPERTY_OUTPUT_TOKENS) Long outputTokens,
      @JsonProperty(required = true, value = JSON_PROPERTY_STREAMED) Boolean streamed,
      @JsonProperty(required = true, value = JSON_PROPERTY_TTFT_MS) Double ttftMs) {
    this.endpoint = endpoint;
    this.unparsed |= endpoint.unparsed;
    this.latencyMs = latencyMs;
    this.ok = ok;
    this.outputTokens = outputTokens;
    this.streamed = streamed;
    this.ttftMs = ttftMs;
  }

  public GpuBenchmarkConnectionTestAttributes endpoint(GpuBenchmarkEndpoint endpoint) {
    this.endpoint = endpoint;
    this.unparsed |= endpoint.unparsed;
    return this;
  }

  /**
   * The OpenAI-compatible chat completions endpoint under test.
   *
   * @return endpoint
   */
  @JsonProperty(JSON_PROPERTY_ENDPOINT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkEndpoint getEndpoint() {
    return endpoint;
  }

  public void setEndpoint(GpuBenchmarkEndpoint endpoint) {
    this.endpoint = endpoint;
    if (endpoint != null) {
      this.unparsed |= endpoint.unparsed;
    }
  }

  public GpuBenchmarkConnectionTestAttributes error(String error) {
    this.error = error;
    return this;
  }

  /**
   * Why the request failed.
   *
   * @return error
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ERROR)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getError() {
    return error;
  }

  public void setError(String error) {
    this.error = error;
  }

  public GpuBenchmarkConnectionTestAttributes httpStatus(Long httpStatus) {
    this.httpStatus = httpStatus;
    return this;
  }

  /**
   * Status code of the chat completion response. Omitted when there was none.
   *
   * @return httpStatus
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_HTTP_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getHttpStatus() {
    return httpStatus;
  }

  public void setHttpStatus(Long httpStatus) {
    this.httpStatus = httpStatus;
  }

  public GpuBenchmarkConnectionTestAttributes latencyMs(Double latencyMs) {
    this.latencyMs = latencyMs;
    return this;
  }

  /**
   * Time to the whole response, in milliseconds.
   *
   * @return latencyMs
   */
  @JsonProperty(JSON_PROPERTY_LATENCY_MS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getLatencyMs() {
    return latencyMs;
  }

  public void setLatencyMs(Double latencyMs) {
    this.latencyMs = latencyMs;
  }

  public GpuBenchmarkConnectionTestAttributes modelListed(Boolean modelListed) {
    this.modelListed = modelListed;
    return this;
  }

  /**
   * Whether <code>GET /v1/models</code> lists the model. Omitted when the endpoint doesn't serve
   * it.
   *
   * @return modelListed
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MODEL_LISTED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getModelListed() {
    return modelListed;
  }

  public void setModelListed(Boolean modelListed) {
    this.modelListed = modelListed;
  }

  public GpuBenchmarkConnectionTestAttributes ok(Boolean ok) {
    this.ok = ok;
    return this;
  }

  /**
   * Whether the endpoint answered with a success status and at least one token.
   *
   * @return ok
   */
  @JsonProperty(JSON_PROPERTY_OK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getOk() {
    return ok;
  }

  public void setOk(Boolean ok) {
    this.ok = ok;
  }

  public GpuBenchmarkConnectionTestAttributes outputTokens(Long outputTokens) {
    this.outputTokens = outputTokens;
    return this;
  }

  /**
   * Number of output tokens received.
   *
   * @return outputTokens
   */
  @JsonProperty(JSON_PROPERTY_OUTPUT_TOKENS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getOutputTokens() {
    return outputTokens;
  }

  public void setOutputTokens(Long outputTokens) {
    this.outputTokens = outputTokens;
  }

  public GpuBenchmarkConnectionTestAttributes streamed(Boolean streamed) {
    this.streamed = streamed;
    return this;
  }

  /**
   * Whether the content arrived in more than one chunk.
   *
   * @return streamed
   */
  @JsonProperty(JSON_PROPERTY_STREAMED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getStreamed() {
    return streamed;
  }

  public void setStreamed(Boolean streamed) {
    this.streamed = streamed;
  }

  public GpuBenchmarkConnectionTestAttributes ttftMs(Double ttftMs) {
    this.ttftMs = ttftMs;
    return this;
  }

  /**
   * Time to the first content token, or to the whole response when not streaming, in milliseconds.
   *
   * @return ttftMs
   */
  @JsonProperty(JSON_PROPERTY_TTFT_MS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getTtftMs() {
    return ttftMs;
  }

  public void setTtftMs(Double ttftMs) {
    this.ttftMs = ttftMs;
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
   * @return GpuBenchmarkConnectionTestAttributes
   */
  @JsonAnySetter
  public GpuBenchmarkConnectionTestAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkConnectionTestAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkConnectionTestAttributes gpuBenchmarkConnectionTestAttributes =
        (GpuBenchmarkConnectionTestAttributes) o;
    return Objects.equals(this.endpoint, gpuBenchmarkConnectionTestAttributes.endpoint)
        && Objects.equals(this.error, gpuBenchmarkConnectionTestAttributes.error)
        && Objects.equals(this.httpStatus, gpuBenchmarkConnectionTestAttributes.httpStatus)
        && Objects.equals(this.latencyMs, gpuBenchmarkConnectionTestAttributes.latencyMs)
        && Objects.equals(this.modelListed, gpuBenchmarkConnectionTestAttributes.modelListed)
        && Objects.equals(this.ok, gpuBenchmarkConnectionTestAttributes.ok)
        && Objects.equals(this.outputTokens, gpuBenchmarkConnectionTestAttributes.outputTokens)
        && Objects.equals(this.streamed, gpuBenchmarkConnectionTestAttributes.streamed)
        && Objects.equals(this.ttftMs, gpuBenchmarkConnectionTestAttributes.ttftMs)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkConnectionTestAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        endpoint,
        error,
        httpStatus,
        latencyMs,
        modelListed,
        ok,
        outputTokens,
        streamed,
        ttftMs,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkConnectionTestAttributes {\n");
    sb.append("    endpoint: ").append(toIndentedString(endpoint)).append("\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
    sb.append("    httpStatus: ").append(toIndentedString(httpStatus)).append("\n");
    sb.append("    latencyMs: ").append(toIndentedString(latencyMs)).append("\n");
    sb.append("    modelListed: ").append(toIndentedString(modelListed)).append("\n");
    sb.append("    ok: ").append(toIndentedString(ok)).append("\n");
    sb.append("    outputTokens: ").append(toIndentedString(outputTokens)).append("\n");
    sb.append("    streamed: ").append(toIndentedString(streamed)).append("\n");
    sb.append("    ttftMs: ").append(toIndentedString(ttftMs)).append("\n");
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

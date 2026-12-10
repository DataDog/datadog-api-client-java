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

/** The OpenAI-compatible chat completions endpoint under test. */
@JsonPropertyOrder({
  GpuBenchmarkEndpoint.JSON_PROPERTY_EXTRA_BODY,
  GpuBenchmarkEndpoint.JSON_PROPERTY_HEADERS,
  GpuBenchmarkEndpoint.JSON_PROPERTY_MODEL,
  GpuBenchmarkEndpoint.JSON_PROPERTY_SERVER_METRICS_URLS,
  GpuBenchmarkEndpoint.JSON_PROPERTY_STREAMING,
  GpuBenchmarkEndpoint.JSON_PROPERTY_URL
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkEndpoint {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_EXTRA_BODY = "extra_body";
  private Map<String, Object> extraBody = null;

  public static final String JSON_PROPERTY_HEADERS = "headers";
  private List<GpuBenchmarkHeaderName> headers = null;

  public static final String JSON_PROPERTY_MODEL = "model";
  private String model;

  public static final String JSON_PROPERTY_SERVER_METRICS_URLS = "server_metrics_urls";
  private List<String> serverMetricsUrls = null;

  public static final String JSON_PROPERTY_STREAMING = "streaming";
  private Boolean streaming;

  public static final String JSON_PROPERTY_URL = "url";
  private String url;

  public GpuBenchmarkEndpoint() {}

  @JsonCreator
  public GpuBenchmarkEndpoint(
      @JsonProperty(required = true, value = JSON_PROPERTY_MODEL) String model,
      @JsonProperty(required = true, value = JSON_PROPERTY_STREAMING) Boolean streaming,
      @JsonProperty(required = true, value = JSON_PROPERTY_URL) String url) {
    this.model = model;
    this.streaming = streaming;
    this.url = url;
  }

  public GpuBenchmarkEndpoint extraBody(Map<String, Object> extraBody) {
    this.extraBody = extraBody;
    return this;
  }

  public GpuBenchmarkEndpoint putExtraBodyItem(String key, Object extraBodyItem) {
    if (this.extraBody == null) {
      this.extraBody = new HashMap<>();
    }
    this.extraBody.put(key, extraBodyItem);
    return this;
  }

  /**
   * Fields merged into the body of every request, such as sampling parameters. At most 32 fields
   * and 4096 bytes encoded. Fields that runs set themselves are rejected: <code>model</code>,
   * <code>messages</code>, <code>prompt</code>, <code>stream</code>, <code>stream_options</code>,
   * <code>n</code>, <code>max_tokens</code>, <code>max_completion_tokens</code>, <code>min_tokens
   * </code> (see <code>workload.force_min_tokens</code>) and <code>ignore_eos</code>. Part of the
   * run definition. Stored and returned as is, so not for secrets: use headers. On update, it
   * replaces the stored extra body as a whole, and <code>{}</code> removes it.
   *
   * @return extraBody
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXTRA_BODY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, Object> getExtraBody() {
    return extraBody;
  }

  public void setExtraBody(Map<String, Object> extraBody) {
    this.extraBody = extraBody;
  }

  public GpuBenchmarkEndpoint headers(List<GpuBenchmarkHeaderName> headers) {
    this.headers = headers;
    if (headers != null) {
      for (GpuBenchmarkHeaderName item : headers) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public GpuBenchmarkEndpoint addHeadersItem(GpuBenchmarkHeaderName headersItem) {
    if (this.headers == null) {
      this.headers = new ArrayList<>();
    }
    this.headers.add(headersItem);
    this.unparsed |= headersItem.unparsed;
    return this;
  }

  /**
   * Custom headers sent with every request, by name.
   *
   * @return headers
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_HEADERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<GpuBenchmarkHeaderName> getHeaders() {
    return headers;
  }

  public void setHeaders(List<GpuBenchmarkHeaderName> headers) {
    this.headers = headers;
    if (headers != null) {
      for (GpuBenchmarkHeaderName item : headers) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public GpuBenchmarkEndpoint model(String model) {
    this.model = model;
    return this;
  }

  /**
   * Model name sent in requests.
   *
   * @return model
   */
  @JsonProperty(JSON_PROPERTY_MODEL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getModel() {
    return model;
  }

  public void setModel(String model) {
    this.model = model;
  }

  public GpuBenchmarkEndpoint serverMetricsUrls(List<String> serverMetricsUrls) {
    this.serverMetricsUrls = serverMetricsUrls;
    return this;
  }

  public GpuBenchmarkEndpoint addServerMetricsUrlsItem(String serverMetricsUrlsItem) {
    if (this.serverMetricsUrls == null) {
      this.serverMetricsUrls = new ArrayList<>();
    }
    this.serverMetricsUrls.add(serverMetricsUrlsItem);
    return this;
  }

  /**
   * Prometheus endpoints scraped during runs in addition to the endpoint's own, such as an engine
   * worker's <code>/metrics</code> behind a frontend. Each follows the same host rules as <code>
   * endpoint.url</code> for the benchmark's location, and appears once. Not part of the run
   * definition. On update, they replace the stored URLs as a whole, and <code>[]</code> removes
   * them.
   *
   * @return serverMetricsUrls
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SERVER_METRICS_URLS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getServerMetricsUrls() {
    return serverMetricsUrls;
  }

  public void setServerMetricsUrls(List<String> serverMetricsUrls) {
    this.serverMetricsUrls = serverMetricsUrls;
  }

  public GpuBenchmarkEndpoint streaming(Boolean streaming) {
    this.streaming = streaming;
    return this;
  }

  /**
   * Whether requests stream their responses.
   *
   * @return streaming
   */
  @JsonProperty(JSON_PROPERTY_STREAMING)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getStreaming() {
    return streaming;
  }

  public void setStreaming(Boolean streaming) {
    this.streaming = streaming;
  }

  public GpuBenchmarkEndpoint url(String url) {
    this.url = url;
    return this;
  }

  /**
   * Base URL of the endpoint.
   *
   * @return url
   */
  @JsonProperty(JSON_PROPERTY_URL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getUrl() {
    return url;
  }

  public void setUrl(String url) {
    this.url = url;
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
   * @return GpuBenchmarkEndpoint
   */
  @JsonAnySetter
  public GpuBenchmarkEndpoint putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkEndpoint object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkEndpoint gpuBenchmarkEndpoint = (GpuBenchmarkEndpoint) o;
    return Objects.equals(this.extraBody, gpuBenchmarkEndpoint.extraBody)
        && Objects.equals(this.headers, gpuBenchmarkEndpoint.headers)
        && Objects.equals(this.model, gpuBenchmarkEndpoint.model)
        && Objects.equals(this.serverMetricsUrls, gpuBenchmarkEndpoint.serverMetricsUrls)
        && Objects.equals(this.streaming, gpuBenchmarkEndpoint.streaming)
        && Objects.equals(this.url, gpuBenchmarkEndpoint.url)
        && Objects.equals(this.additionalProperties, gpuBenchmarkEndpoint.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        extraBody, headers, model, serverMetricsUrls, streaming, url, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkEndpoint {\n");
    sb.append("    extraBody: ").append(toIndentedString(extraBody)).append("\n");
    sb.append("    headers: ").append(toIndentedString(headers)).append("\n");
    sb.append("    model: ").append(toIndentedString(model)).append("\n");
    sb.append("    serverMetricsUrls: ").append(toIndentedString(serverMetricsUrls)).append("\n");
    sb.append("    streaming: ").append(toIndentedString(streaming)).append("\n");
    sb.append("    url: ").append(toIndentedString(url)).append("\n");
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

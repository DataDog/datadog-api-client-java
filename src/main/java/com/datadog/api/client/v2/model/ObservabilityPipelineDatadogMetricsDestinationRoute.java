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
 * Defines how the <code>datadog_metrics</code> destination routes matching metrics to a Datadog
 * organization using a specific API key.
 */
@JsonPropertyOrder({
  ObservabilityPipelineDatadogMetricsDestinationRoute.JSON_PROPERTY_API_KEY_KEY,
  ObservabilityPipelineDatadogMetricsDestinationRoute.JSON_PROPERTY_INCLUDE,
  ObservabilityPipelineDatadogMetricsDestinationRoute.JSON_PROPERTY_NAME,
  ObservabilityPipelineDatadogMetricsDestinationRoute.JSON_PROPERTY_ROUTE_ID,
  ObservabilityPipelineDatadogMetricsDestinationRoute.JSON_PROPERTY_SITE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ObservabilityPipelineDatadogMetricsDestinationRoute {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_API_KEY_KEY = "api_key_key";
  private String apiKeyKey;

  public static final String JSON_PROPERTY_INCLUDE = "include";
  private String include;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_ROUTE_ID = "route_id";
  private String routeId;

  public static final String JSON_PROPERTY_SITE = "site";
  private String site;

  public ObservabilityPipelineDatadogMetricsDestinationRoute() {}

  @JsonCreator
  public ObservabilityPipelineDatadogMetricsDestinationRoute(
      @JsonProperty(required = true, value = JSON_PROPERTY_API_KEY_KEY) String apiKeyKey,
      @JsonProperty(required = true, value = JSON_PROPERTY_INCLUDE) String include,
      @JsonProperty(required = true, value = JSON_PROPERTY_ROUTE_ID) String routeId,
      @JsonProperty(required = true, value = JSON_PROPERTY_SITE) String site) {
    this.apiKeyKey = apiKeyKey;
    this.include = include;
    this.routeId = routeId;
    this.site = site;
  }

  public ObservabilityPipelineDatadogMetricsDestinationRoute apiKeyKey(String apiKeyKey) {
    this.apiKeyKey = apiKeyKey;
    return this;
  }

  /**
   * Name of the environment variable or secret that stores the Datadog API key used by this route.
   *
   * @return apiKeyKey
   */
  @JsonProperty(JSON_PROPERTY_API_KEY_KEY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getApiKeyKey() {
    return apiKeyKey;
  }

  public void setApiKeyKey(String apiKeyKey) {
    this.apiKeyKey = apiKeyKey;
  }

  public ObservabilityPipelineDatadogMetricsDestinationRoute include(String include) {
    this.include = include;
    return this;
  }

  /**
   * A Datadog metrics search query on metric name and tags that determines which metrics are
   * forwarded using this route. Query the <code>name</code> and <code>tags</code> fields, for
   * example <code>name:checkout.*</code> or <code>tags:(env\:prod)</code>. A bare tag query such as
   * <code>env:prod</code> matches no metrics. This destination can also receive metrics from a
   * Generate Metrics processor in <code>logs</code> and <code>traces</code> pipelines. The query
   * uses metrics search syntax there too, even in a <code>logs</code> pipeline that uses the legacy
   * search syntax.
   *
   * @return include
   */
  @JsonProperty(JSON_PROPERTY_INCLUDE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getInclude() {
    return include;
  }

  public void setInclude(String include) {
    this.include = include;
  }

  public ObservabilityPipelineDatadogMetricsDestinationRoute name(String name) {
    this.name = name;
    return this;
  }

  /**
   * A human-readable name for this route.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public ObservabilityPipelineDatadogMetricsDestinationRoute routeId(String routeId) {
    this.routeId = routeId;
    return this;
  }

  /**
   * Unique identifier for this route. It must be unique across the pipeline, including other
   * component IDs and route IDs.
   *
   * @return routeId
   */
  @JsonProperty(JSON_PROPERTY_ROUTE_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRouteId() {
    return routeId;
  }

  public void setRouteId(String routeId) {
    this.routeId = routeId;
  }

  public ObservabilityPipelineDatadogMetricsDestinationRoute site(String site) {
    this.site = site;
    return this;
  }

  /**
   * Datadog site key where matching metrics are sent, for example <code>us1</code> or <code>eu
   * </code> (case-insensitive). See <a
   * href="https://docs.datadoghq.com/getting_started/site/">Datadog Sites</a>.
   *
   * @return site
   */
  @JsonProperty(JSON_PROPERTY_SITE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getSite() {
    return site;
  }

  public void setSite(String site) {
    this.site = site;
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
   * @return ObservabilityPipelineDatadogMetricsDestinationRoute
   */
  @JsonAnySetter
  public ObservabilityPipelineDatadogMetricsDestinationRoute putAdditionalProperty(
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

  /**
   * Return true if this ObservabilityPipelineDatadogMetricsDestinationRoute object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ObservabilityPipelineDatadogMetricsDestinationRoute
        observabilityPipelineDatadogMetricsDestinationRoute =
            (ObservabilityPipelineDatadogMetricsDestinationRoute) o;
    return Objects.equals(
            this.apiKeyKey, observabilityPipelineDatadogMetricsDestinationRoute.apiKeyKey)
        && Objects.equals(this.include, observabilityPipelineDatadogMetricsDestinationRoute.include)
        && Objects.equals(this.name, observabilityPipelineDatadogMetricsDestinationRoute.name)
        && Objects.equals(this.routeId, observabilityPipelineDatadogMetricsDestinationRoute.routeId)
        && Objects.equals(this.site, observabilityPipelineDatadogMetricsDestinationRoute.site)
        && Objects.equals(
            this.additionalProperties,
            observabilityPipelineDatadogMetricsDestinationRoute.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(apiKeyKey, include, name, routeId, site, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ObservabilityPipelineDatadogMetricsDestinationRoute {\n");
    sb.append("    apiKeyKey: ").append(toIndentedString(apiKeyKey)).append("\n");
    sb.append("    include: ").append(toIndentedString(include)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    routeId: ").append(toIndentedString(routeId)).append("\n");
    sb.append("    site: ").append(toIndentedString(site)).append("\n");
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

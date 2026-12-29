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

/**
 * The <code>datadog_metrics</code> destination forwards metrics to Datadog.
 *
 * <p><strong>Supported pipeline types:</strong> metrics
 */
@JsonPropertyOrder({
  ObservabilityPipelineDatadogMetricsDestination.JSON_PROPERTY_BUFFER,
  ObservabilityPipelineDatadogMetricsDestination.JSON_PROPERTY_ID,
  ObservabilityPipelineDatadogMetricsDestination.JSON_PROPERTY_INPUTS,
  ObservabilityPipelineDatadogMetricsDestination.JSON_PROPERTY_ROUTES,
  ObservabilityPipelineDatadogMetricsDestination.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ObservabilityPipelineDatadogMetricsDestination {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_BUFFER = "buffer";
  private ObservabilityPipelineBufferOptions buffer;

  public static final String JSON_PROPERTY_ID = "id";
  private String id;

  public static final String JSON_PROPERTY_INPUTS = "inputs";
  private List<String> inputs = new ArrayList<>();

  public static final String JSON_PROPERTY_ROUTES = "routes";
  private List<ObservabilityPipelineDatadogMetricsDestinationRoute> routes = null;

  public static final String JSON_PROPERTY_TYPE = "type";
  private ObservabilityPipelineDatadogMetricsDestinationType type =
      ObservabilityPipelineDatadogMetricsDestinationType.DATADOG_METRICS;

  public ObservabilityPipelineDatadogMetricsDestination() {}

  @JsonCreator
  public ObservabilityPipelineDatadogMetricsDestination(
      @JsonProperty(required = true, value = JSON_PROPERTY_ID) String id,
      @JsonProperty(required = true, value = JSON_PROPERTY_INPUTS) List<String> inputs,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          ObservabilityPipelineDatadogMetricsDestinationType type) {
    this.id = id;
    this.inputs = inputs;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public ObservabilityPipelineDatadogMetricsDestination buffer(
      ObservabilityPipelineBufferOptions buffer) {
    this.buffer = buffer;
    this.unparsed |= buffer.unparsed;
    return this;
  }

  /**
   * Configuration for buffer settings on destination components.
   *
   * @return buffer
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_BUFFER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ObservabilityPipelineBufferOptions getBuffer() {
    return buffer;
  }

  public void setBuffer(ObservabilityPipelineBufferOptions buffer) {
    this.buffer = buffer;
    if (buffer != null) {
      this.unparsed |= buffer.unparsed;
    }
  }

  public ObservabilityPipelineDatadogMetricsDestination id(String id) {
    this.id = id;
    return this;
  }

  /**
   * The unique identifier for this component.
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

  public ObservabilityPipelineDatadogMetricsDestination inputs(List<String> inputs) {
    this.inputs = inputs;
    return this;
  }

  public ObservabilityPipelineDatadogMetricsDestination addInputsItem(String inputsItem) {
    this.inputs.add(inputsItem);
    return this;
  }

  /**
   * A list of component IDs whose output is used as the input for this component.
   *
   * @return inputs
   */
  @JsonProperty(JSON_PROPERTY_INPUTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getInputs() {
    return inputs;
  }

  public void setInputs(List<String> inputs) {
    this.inputs = inputs;
  }

  public ObservabilityPipelineDatadogMetricsDestination routes(
      List<ObservabilityPipelineDatadogMetricsDestinationRoute> routes) {
    this.routes = routes;
    if (routes != null) {
      for (ObservabilityPipelineDatadogMetricsDestinationRoute item : routes) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public ObservabilityPipelineDatadogMetricsDestination addRoutesItem(
      ObservabilityPipelineDatadogMetricsDestinationRoute routesItem) {
    if (this.routes == null) {
      this.routes = new ArrayList<>();
    }
    this.routes.add(routesItem);
    this.unparsed |= routesItem.unparsed;
    return this;
  }

  /**
   * A list of routing rules that forward matching metrics to Datadog organizations using dedicated
   * API keys. Each metric is sent to every route whose <code>include</code> query it matches. When
   * one or more routes are configured, metrics that match no route are dropped and are not sent to
   * the Worker's own organization. Requires Observability Pipelines Worker 2.27.0 or later.
   *
   * @return routes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ROUTES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<ObservabilityPipelineDatadogMetricsDestinationRoute> getRoutes() {
    return routes;
  }

  public void setRoutes(List<ObservabilityPipelineDatadogMetricsDestinationRoute> routes) {
    this.routes = routes;
    if (routes != null) {
      for (ObservabilityPipelineDatadogMetricsDestinationRoute item : routes) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ObservabilityPipelineDatadogMetricsDestination type(
      ObservabilityPipelineDatadogMetricsDestinationType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The destination type. The value should always be <code>datadog_metrics</code>.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ObservabilityPipelineDatadogMetricsDestinationType getType() {
    return type;
  }

  public void setType(ObservabilityPipelineDatadogMetricsDestinationType type) {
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
   * @return ObservabilityPipelineDatadogMetricsDestination
   */
  @JsonAnySetter
  public ObservabilityPipelineDatadogMetricsDestination putAdditionalProperty(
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

  /** Return true if this ObservabilityPipelineDatadogMetricsDestination object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ObservabilityPipelineDatadogMetricsDestination observabilityPipelineDatadogMetricsDestination =
        (ObservabilityPipelineDatadogMetricsDestination) o;
    return Objects.equals(this.buffer, observabilityPipelineDatadogMetricsDestination.buffer)
        && Objects.equals(this.id, observabilityPipelineDatadogMetricsDestination.id)
        && Objects.equals(this.inputs, observabilityPipelineDatadogMetricsDestination.inputs)
        && Objects.equals(this.routes, observabilityPipelineDatadogMetricsDestination.routes)
        && Objects.equals(this.type, observabilityPipelineDatadogMetricsDestination.type)
        && Objects.equals(
            this.additionalProperties,
            observabilityPipelineDatadogMetricsDestination.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(buffer, id, inputs, routes, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ObservabilityPipelineDatadogMetricsDestination {\n");
    sb.append("    buffer: ").append(toIndentedString(buffer)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    inputs: ").append(toIndentedString(inputs)).append("\n");
    sb.append("    routes: ").append(toIndentedString(routes)).append("\n");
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

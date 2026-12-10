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
 * The model deployment behind the endpoint, as GPU Monitoring identifies it. Runs record it, so
 * runs of different benchmarks can be compared by deployment. Not part of the run definition.
 */
@JsonPropertyOrder({
  GpuBenchmarkDeployment.JSON_PROPERTY_DATACENTER,
  GpuBenchmarkDeployment.JSON_PROPERTY_ENV,
  GpuBenchmarkDeployment.JSON_PROPERTY_NAME,
  GpuBenchmarkDeployment.JSON_PROPERTY_NAMESPACE,
  GpuBenchmarkDeployment.JSON_PROPERTY_SOURCE,
  GpuBenchmarkDeployment.JSON_PROPERTY_TAG_KEY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkDeployment {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DATACENTER = "datacenter";
  private String datacenter;

  public static final String JSON_PROPERTY_ENV = "env";
  private String env;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_NAMESPACE = "namespace";
  private String namespace;

  public static final String JSON_PROPERTY_SOURCE = "source";
  private GpuBenchmarkDeploymentSource source;

  public static final String JSON_PROPERTY_TAG_KEY = "tag_key";
  private GpuBenchmarkDeploymentTagKey tagKey;

  public GpuBenchmarkDeployment() {}

  @JsonCreator
  public GpuBenchmarkDeployment(
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE)
          GpuBenchmarkDeploymentSource source,
      @JsonProperty(required = true, value = JSON_PROPERTY_TAG_KEY)
          GpuBenchmarkDeploymentTagKey tagKey) {
    this.name = name;
    this.source = source;
    this.unparsed |= !source.isValid();
    this.tagKey = tagKey;
    this.unparsed |= !tagKey.isValid();
  }

  public GpuBenchmarkDeployment datacenter(String datacenter) {
    this.datacenter = datacenter;
    return this;
  }

  /**
   * Datacenter of the deployment.
   *
   * @return datacenter
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DATACENTER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDatacenter() {
    return datacenter;
  }

  public void setDatacenter(String datacenter) {
    this.datacenter = datacenter;
  }

  public GpuBenchmarkDeployment env(String env) {
    this.env = env;
    return this;
  }

  /**
   * Environment of the deployment.
   *
   * @return env
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENV)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEnv() {
    return env;
  }

  public void setEnv(String env) {
    this.env = env;
  }

  public GpuBenchmarkDeployment name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Value of the tag that names the deployment.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public GpuBenchmarkDeployment namespace(String namespace) {
    this.namespace = namespace;
    return this;
  }

  /**
   * Kubernetes namespace of the deployment.
   *
   * @return namespace
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAMESPACE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getNamespace() {
    return namespace;
  }

  public void setNamespace(String namespace) {
    this.namespace = namespace;
  }

  public GpuBenchmarkDeployment source(GpuBenchmarkDeploymentSource source) {
    this.source = source;
    this.unparsed |= !source.isValid();
    return this;
  }

  /**
   * The metrics a model deployment is read from.
   *
   * @return source
   */
  @JsonProperty(JSON_PROPERTY_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkDeploymentSource getSource() {
    return source;
  }

  public void setSource(GpuBenchmarkDeploymentSource source) {
    if (!source.isValid()) {
      this.unparsed = true;
    }
    this.source = source;
  }

  public GpuBenchmarkDeployment tagKey(GpuBenchmarkDeploymentTagKey tagKey) {
    this.tagKey = tagKey;
    this.unparsed |= !tagKey.isValid();
    return this;
  }

  /**
   * The tag that names a model deployment.
   *
   * @return tagKey
   */
  @JsonProperty(JSON_PROPERTY_TAG_KEY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkDeploymentTagKey getTagKey() {
    return tagKey;
  }

  public void setTagKey(GpuBenchmarkDeploymentTagKey tagKey) {
    if (!tagKey.isValid()) {
      this.unparsed = true;
    }
    this.tagKey = tagKey;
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
   * @return GpuBenchmarkDeployment
   */
  @JsonAnySetter
  public GpuBenchmarkDeployment putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkDeployment object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkDeployment gpuBenchmarkDeployment = (GpuBenchmarkDeployment) o;
    return Objects.equals(this.datacenter, gpuBenchmarkDeployment.datacenter)
        && Objects.equals(this.env, gpuBenchmarkDeployment.env)
        && Objects.equals(this.name, gpuBenchmarkDeployment.name)
        && Objects.equals(this.namespace, gpuBenchmarkDeployment.namespace)
        && Objects.equals(this.source, gpuBenchmarkDeployment.source)
        && Objects.equals(this.tagKey, gpuBenchmarkDeployment.tagKey)
        && Objects.equals(this.additionalProperties, gpuBenchmarkDeployment.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(datacenter, env, name, namespace, source, tagKey, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkDeployment {\n");
    sb.append("    datacenter: ").append(toIndentedString(datacenter)).append("\n");
    sb.append("    env: ").append(toIndentedString(env)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    namespace: ").append(toIndentedString(namespace)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
    sb.append("    tagKey: ").append(toIndentedString(tagKey)).append("\n");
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

/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.rum.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** Attributes for the service repository info request. */
@JsonPropertyOrder({
  ServiceRepositoryInfoRequestAttributes.JSON_PROPERTY_DEBUG_ID,
  ServiceRepositoryInfoRequestAttributes.JSON_PROPERTY_SERVICE,
  ServiceRepositoryInfoRequestAttributes.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ServiceRepositoryInfoRequestAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DEBUG_ID = "debug_id";
  private UUID debugId;

  public static final String JSON_PROPERTY_SERVICE = "service";
  private String service;

  public static final String JSON_PROPERTY_VERSION = "version";
  private String version;

  public ServiceRepositoryInfoRequestAttributes debugId(UUID debugId) {
    this.debugId = debugId;
    return this;
  }

  /**
   * The debug ID of a JavaScript source map, in UUID format. Alternative to <code>service</code>
   * and <code>version</code>.
   *
   * @return debugId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DEBUG_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getDebugId() {
    return debugId;
  }

  public void setDebugId(UUID debugId) {
    this.debugId = debugId;
  }

  public ServiceRepositoryInfoRequestAttributes service(String service) {
    this.service = service;
    return this;
  }

  /**
   * The name of the service. Required with <code>version</code> when <code>debug_id</code> is not
   * set.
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

  public ServiceRepositoryInfoRequestAttributes version(String version) {
    this.version = version;
    return this;
  }

  /**
   * The version of the service. Required with <code>service</code> when <code>debug_id</code> is
   * not set.
   *
   * @return version
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VERSION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getVersion() {
    return version;
  }

  public void setVersion(String version) {
    this.version = version;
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
   * @return ServiceRepositoryInfoRequestAttributes
   */
  @JsonAnySetter
  public ServiceRepositoryInfoRequestAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ServiceRepositoryInfoRequestAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ServiceRepositoryInfoRequestAttributes serviceRepositoryInfoRequestAttributes =
        (ServiceRepositoryInfoRequestAttributes) o;
    return Objects.equals(this.debugId, serviceRepositoryInfoRequestAttributes.debugId)
        && Objects.equals(this.service, serviceRepositoryInfoRequestAttributes.service)
        && Objects.equals(this.version, serviceRepositoryInfoRequestAttributes.version)
        && Objects.equals(
            this.additionalProperties, serviceRepositoryInfoRequestAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(debugId, service, version, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ServiceRepositoryInfoRequestAttributes {\n");
    sb.append("    debugId: ").append(toIndentedString(debugId)).append("\n");
    sb.append("    service: ").append(toIndentedString(service)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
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

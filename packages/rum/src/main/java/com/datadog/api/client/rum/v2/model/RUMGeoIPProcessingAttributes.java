/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.rum.v2.model;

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

/** The GeoIP processing configuration of a RUM application. */
@JsonPropertyOrder({
  RUMGeoIPProcessingAttributes.JSON_PROPERTY_REMOVE_GEO,
  RUMGeoIPProcessingAttributes.JSON_PROPERTY_REMOVE_IP
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RUMGeoIPProcessingAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_REMOVE_GEO = "remove_geo";
  private Boolean removeGeo;

  public static final String JSON_PROPERTY_REMOVE_IP = "remove_ip";
  private Boolean removeIp;

  public RUMGeoIPProcessingAttributes() {}

  @JsonCreator
  public RUMGeoIPProcessingAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_REMOVE_GEO) Boolean removeGeo,
      @JsonProperty(required = true, value = JSON_PROPERTY_REMOVE_IP) Boolean removeIp) {
    this.removeGeo = removeGeo;
    this.removeIp = removeIp;
  }

  public RUMGeoIPProcessingAttributes removeGeo(Boolean removeGeo) {
    this.removeGeo = removeGeo;
    return this;
  }

  /**
   * If <code>true</code>, the geolocation attributes derived from the client IP are dropped from
   * collected events.
   *
   * @return removeGeo
   */
  @JsonProperty(JSON_PROPERTY_REMOVE_GEO)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getRemoveGeo() {
    return removeGeo;
  }

  public void setRemoveGeo(Boolean removeGeo) {
    this.removeGeo = removeGeo;
  }

  public RUMGeoIPProcessingAttributes removeIp(Boolean removeIp) {
    this.removeIp = removeIp;
    return this;
  }

  /**
   * If <code>true</code>, the client IP is dropped from collected events.
   *
   * @return removeIp
   */
  @JsonProperty(JSON_PROPERTY_REMOVE_IP)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getRemoveIp() {
    return removeIp;
  }

  public void setRemoveIp(Boolean removeIp) {
    this.removeIp = removeIp;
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
   * @return RUMGeoIPProcessingAttributes
   */
  @JsonAnySetter
  public RUMGeoIPProcessingAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RUMGeoIPProcessingAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RUMGeoIPProcessingAttributes rumGeoIpProcessingAttributes = (RUMGeoIPProcessingAttributes) o;
    return Objects.equals(this.removeGeo, rumGeoIpProcessingAttributes.removeGeo)
        && Objects.equals(this.removeIp, rumGeoIpProcessingAttributes.removeIp)
        && Objects.equals(
            this.additionalProperties, rumGeoIpProcessingAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(removeGeo, removeIp, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RUMGeoIPProcessingAttributes {\n");
    sb.append("    removeGeo: ").append(toIndentedString(removeGeo)).append("\n");
    sb.append("    removeIp: ").append(toIndentedString(removeIp)).append("\n");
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

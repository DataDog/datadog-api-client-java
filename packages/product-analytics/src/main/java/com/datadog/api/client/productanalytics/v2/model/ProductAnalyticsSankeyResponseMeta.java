/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.productanalytics.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Metadata for a Sankey diagram response. */
@JsonPropertyOrder({
  ProductAnalyticsSankeyResponseMeta.JSON_PROPERTY_AUTO_SAMPLED,
  ProductAnalyticsSankeyResponseMeta.JSON_PROPERTY_REQUEST_ID,
  ProductAnalyticsSankeyResponseMeta.JSON_PROPERTY_STATUS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ProductAnalyticsSankeyResponseMeta {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AUTO_SAMPLED = "auto_sampled";
  private Boolean autoSampled;

  public static final String JSON_PROPERTY_REQUEST_ID = "request_id";
  private String requestId;

  public static final String JSON_PROPERTY_STATUS = "status";
  private ProductAnalyticsResponseMetaStatus status;

  public ProductAnalyticsSankeyResponseMeta autoSampled(Boolean autoSampled) {
    this.autoSampled = autoSampled;
    return this;
  }

  /**
   * Present and <code>true</code> when the service sampled the sessions and scaled up the counts.
   * Treat the counts as estimates when it is set.
   *
   * @return autoSampled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_AUTO_SAMPLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getAutoSampled() {
    return autoSampled;
  }

  public void setAutoSampled(Boolean autoSampled) {
    this.autoSampled = autoSampled;
  }

  public ProductAnalyticsSankeyResponseMeta requestId(String requestId) {
    this.requestId = requestId;
    return this;
  }

  /**
   * Unique identifier of the query.
   *
   * @return requestId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REQUEST_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRequestId() {
    return requestId;
  }

  public void setRequestId(String requestId) {
    this.requestId = requestId;
  }

  public ProductAnalyticsSankeyResponseMeta status(ProductAnalyticsResponseMetaStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * The execution status of a Product Analytics query.
   *
   * @return status
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ProductAnalyticsResponseMetaStatus getStatus() {
    return status;
  }

  public void setStatus(ProductAnalyticsResponseMetaStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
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
   * @return ProductAnalyticsSankeyResponseMeta
   */
  @JsonAnySetter
  public ProductAnalyticsSankeyResponseMeta putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ProductAnalyticsSankeyResponseMeta object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ProductAnalyticsSankeyResponseMeta productAnalyticsSankeyResponseMeta =
        (ProductAnalyticsSankeyResponseMeta) o;
    return Objects.equals(this.autoSampled, productAnalyticsSankeyResponseMeta.autoSampled)
        && Objects.equals(this.requestId, productAnalyticsSankeyResponseMeta.requestId)
        && Objects.equals(this.status, productAnalyticsSankeyResponseMeta.status)
        && Objects.equals(
            this.additionalProperties, productAnalyticsSankeyResponseMeta.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(autoSampled, requestId, status, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ProductAnalyticsSankeyResponseMeta {\n");
    sb.append("    autoSampled: ").append(toIndentedString(autoSampled)).append("\n");
    sb.append("    requestId: ").append(toIndentedString(requestId)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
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

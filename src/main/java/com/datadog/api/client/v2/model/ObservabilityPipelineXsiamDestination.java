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
 * The <code>xsiam</code> destination sends logs to Palo Alto Cortex XSIAM through its HTTP
 * collector.
 *
 * <p><strong>Supported pipeline types:</strong> logs
 */
@JsonPropertyOrder({
  ObservabilityPipelineXsiamDestination.JSON_PROPERTY_BUFFER,
  ObservabilityPipelineXsiamDestination.JSON_PROPERTY_COMPRESSION,
  ObservabilityPipelineXsiamDestination.JSON_PROPERTY_DEFAULT_SOURCE_IDENTIFIER,
  ObservabilityPipelineXsiamDestination.JSON_PROPERTY_ENCODING,
  ObservabilityPipelineXsiamDestination.JSON_PROPERTY_ENDPOINT_URL_KEY,
  ObservabilityPipelineXsiamDestination.JSON_PROPERTY_ID,
  ObservabilityPipelineXsiamDestination.JSON_PROPERTY_INPUTS,
  ObservabilityPipelineXsiamDestination.JSON_PROPERTY_SOURCE_IDENTIFIER_FIELD,
  ObservabilityPipelineXsiamDestination.JSON_PROPERTY_TLS,
  ObservabilityPipelineXsiamDestination.JSON_PROPERTY_TOKEN_KEY,
  ObservabilityPipelineXsiamDestination.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ObservabilityPipelineXsiamDestination {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_BUFFER = "buffer";
  private ObservabilityPipelineBufferOptions buffer;

  public static final String JSON_PROPERTY_COMPRESSION = "compression";
  private ObservabilityPipelineXsiamDestinationCompression compression;

  public static final String JSON_PROPERTY_DEFAULT_SOURCE_IDENTIFIER = "default_source_identifier";
  private String defaultSourceIdentifier;

  public static final String JSON_PROPERTY_ENCODING = "encoding";
  private ObservabilityPipelineXsiamDestinationEncoding encoding;

  public static final String JSON_PROPERTY_ENDPOINT_URL_KEY = "endpoint_url_key";
  private String endpointUrlKey;

  public static final String JSON_PROPERTY_ID = "id";
  private String id;

  public static final String JSON_PROPERTY_INPUTS = "inputs";
  private List<String> inputs = new ArrayList<>();

  public static final String JSON_PROPERTY_SOURCE_IDENTIFIER_FIELD = "source_identifier_field";
  private String sourceIdentifierField;

  public static final String JSON_PROPERTY_TLS = "tls";
  private ObservabilityPipelineTls tls;

  public static final String JSON_PROPERTY_TOKEN_KEY = "token_key";
  private String tokenKey;

  public static final String JSON_PROPERTY_TYPE = "type";
  private ObservabilityPipelineXsiamDestinationType type =
      ObservabilityPipelineXsiamDestinationType.XSIAM;

  public ObservabilityPipelineXsiamDestination() {}

  @JsonCreator
  public ObservabilityPipelineXsiamDestination(
      @JsonProperty(required = true, value = JSON_PROPERTY_ENCODING)
          ObservabilityPipelineXsiamDestinationEncoding encoding,
      @JsonProperty(required = true, value = JSON_PROPERTY_ID) String id,
      @JsonProperty(required = true, value = JSON_PROPERTY_INPUTS) List<String> inputs,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE_IDENTIFIER_FIELD)
          String sourceIdentifierField,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          ObservabilityPipelineXsiamDestinationType type) {
    this.encoding = encoding;
    this.unparsed |= !encoding.isValid();
    this.id = id;
    this.inputs = inputs;
    this.sourceIdentifierField = sourceIdentifierField;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public ObservabilityPipelineXsiamDestination buffer(ObservabilityPipelineBufferOptions buffer) {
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

  public ObservabilityPipelineXsiamDestination compression(
      ObservabilityPipelineXsiamDestinationCompression compression) {
    this.compression = compression;
    this.unparsed |= compression.unparsed;
    return this;
  }

  /**
   * Compression configuration for log events. Supports <code>gzip</code> and <code>zlib</code>.
   *
   * @return compression
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COMPRESSION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ObservabilityPipelineXsiamDestinationCompression getCompression() {
    return compression;
  }

  public void setCompression(ObservabilityPipelineXsiamDestinationCompression compression) {
    this.compression = compression;
    if (compression != null) {
      this.unparsed |= compression.unparsed;
    }
  }

  public ObservabilityPipelineXsiamDestination defaultSourceIdentifier(
      String defaultSourceIdentifier) {
    this.defaultSourceIdentifier = defaultSourceIdentifier;
    return this;
  }

  /**
   * XSIAM source identifier used when the event field set in <code>source_identifier_field</code>
   * is absent. Use it when the incoming logs belong to one known source type.
   *
   * @return defaultSourceIdentifier
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DEFAULT_SOURCE_IDENTIFIER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDefaultSourceIdentifier() {
    return defaultSourceIdentifier;
  }

  public void setDefaultSourceIdentifier(String defaultSourceIdentifier) {
    this.defaultSourceIdentifier = defaultSourceIdentifier;
  }

  public ObservabilityPipelineXsiamDestination encoding(
      ObservabilityPipelineXsiamDestinationEncoding encoding) {
    this.encoding = encoding;
    this.unparsed |= !encoding.isValid();
    return this;
  }

  /**
   * Encoding format for log events.
   *
   * @return encoding
   */
  @JsonProperty(JSON_PROPERTY_ENCODING)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ObservabilityPipelineXsiamDestinationEncoding getEncoding() {
    return encoding;
  }

  public void setEncoding(ObservabilityPipelineXsiamDestinationEncoding encoding) {
    if (!encoding.isValid()) {
      this.unparsed = true;
    }
    this.encoding = encoding;
  }

  public ObservabilityPipelineXsiamDestination endpointUrlKey(String endpointUrlKey) {
    this.endpointUrlKey = endpointUrlKey;
    return this;
  }

  /**
   * Name of the environment variable or secret that holds the XSIAM HTTP collector endpoint URL.
   *
   * @return endpointUrlKey
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENDPOINT_URL_KEY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEndpointUrlKey() {
    return endpointUrlKey;
  }

  public void setEndpointUrlKey(String endpointUrlKey) {
    this.endpointUrlKey = endpointUrlKey;
  }

  public ObservabilityPipelineXsiamDestination id(String id) {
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

  public ObservabilityPipelineXsiamDestination inputs(List<String> inputs) {
    this.inputs = inputs;
    return this;
  }

  public ObservabilityPipelineXsiamDestination addInputsItem(String inputsItem) {
    this.inputs.add(inputsItem);
    return this;
  }

  /**
   * A list of component IDs whose output is used as the <code>input</code> for this component.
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

  public ObservabilityPipelineXsiamDestination sourceIdentifierField(String sourceIdentifierField) {
    this.sourceIdentifierField = sourceIdentifierField;
    return this;
  }

  /**
   * The name of the event field that holds the XSIAM source identifier. Its value is sent in the
   * <code>Source-Identifier</code> HTTP header of each request.
   *
   * @return sourceIdentifierField
   */
  @JsonProperty(JSON_PROPERTY_SOURCE_IDENTIFIER_FIELD)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getSourceIdentifierField() {
    return sourceIdentifierField;
  }

  public void setSourceIdentifierField(String sourceIdentifierField) {
    this.sourceIdentifierField = sourceIdentifierField;
  }

  public ObservabilityPipelineXsiamDestination tls(ObservabilityPipelineTls tls) {
    this.tls = tls;
    this.unparsed |= tls.unparsed;
    return this;
  }

  /**
   * Configuration for enabling TLS encryption between the pipeline component and external services.
   *
   * @return tls
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TLS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ObservabilityPipelineTls getTls() {
    return tls;
  }

  public void setTls(ObservabilityPipelineTls tls) {
    this.tls = tls;
    if (tls != null) {
      this.unparsed |= tls.unparsed;
    }
  }

  public ObservabilityPipelineXsiamDestination tokenKey(String tokenKey) {
    this.tokenKey = tokenKey;
    return this;
  }

  /**
   * Name of the environment variable or secret that holds the XSIAM authentication token.
   *
   * @return tokenKey
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TOKEN_KEY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTokenKey() {
    return tokenKey;
  }

  public void setTokenKey(String tokenKey) {
    this.tokenKey = tokenKey;
  }

  public ObservabilityPipelineXsiamDestination type(
      ObservabilityPipelineXsiamDestinationType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The destination type. The value should always be <code>xsiam</code>.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ObservabilityPipelineXsiamDestinationType getType() {
    return type;
  }

  public void setType(ObservabilityPipelineXsiamDestinationType type) {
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
   * @return ObservabilityPipelineXsiamDestination
   */
  @JsonAnySetter
  public ObservabilityPipelineXsiamDestination putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ObservabilityPipelineXsiamDestination object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ObservabilityPipelineXsiamDestination observabilityPipelineXsiamDestination =
        (ObservabilityPipelineXsiamDestination) o;
    return Objects.equals(this.buffer, observabilityPipelineXsiamDestination.buffer)
        && Objects.equals(this.compression, observabilityPipelineXsiamDestination.compression)
        && Objects.equals(
            this.defaultSourceIdentifier,
            observabilityPipelineXsiamDestination.defaultSourceIdentifier)
        && Objects.equals(this.encoding, observabilityPipelineXsiamDestination.encoding)
        && Objects.equals(this.endpointUrlKey, observabilityPipelineXsiamDestination.endpointUrlKey)
        && Objects.equals(this.id, observabilityPipelineXsiamDestination.id)
        && Objects.equals(this.inputs, observabilityPipelineXsiamDestination.inputs)
        && Objects.equals(
            this.sourceIdentifierField, observabilityPipelineXsiamDestination.sourceIdentifierField)
        && Objects.equals(this.tls, observabilityPipelineXsiamDestination.tls)
        && Objects.equals(this.tokenKey, observabilityPipelineXsiamDestination.tokenKey)
        && Objects.equals(this.type, observabilityPipelineXsiamDestination.type)
        && Objects.equals(
            this.additionalProperties, observabilityPipelineXsiamDestination.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        buffer,
        compression,
        defaultSourceIdentifier,
        encoding,
        endpointUrlKey,
        id,
        inputs,
        sourceIdentifierField,
        tls,
        tokenKey,
        type,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ObservabilityPipelineXsiamDestination {\n");
    sb.append("    buffer: ").append(toIndentedString(buffer)).append("\n");
    sb.append("    compression: ").append(toIndentedString(compression)).append("\n");
    sb.append("    defaultSourceIdentifier: ")
        .append(toIndentedString(defaultSourceIdentifier))
        .append("\n");
    sb.append("    encoding: ").append(toIndentedString(encoding)).append("\n");
    sb.append("    endpointUrlKey: ").append(toIndentedString(endpointUrlKey)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    inputs: ").append(toIndentedString(inputs)).append("\n");
    sb.append("    sourceIdentifierField: ")
        .append(toIndentedString(sourceIdentifierField))
        .append("\n");
    sb.append("    tls: ").append(toIndentedString(tls)).append("\n");
    sb.append("    tokenKey: ").append(toIndentedString(tokenKey)).append("\n");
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

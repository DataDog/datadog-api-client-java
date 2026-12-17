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
 * The <code>http_server</code> source collects logs over HTTP POST from external services.
 *
 * <p><strong>Supported pipeline types:</strong> logs
 */
@JsonPropertyOrder({
  ObservabilityPipelineHttpServerSource.JSON_PROPERTY_ADDRESS_KEY,
  ObservabilityPipelineHttpServerSource.JSON_PROPERTY_AUTH_STRATEGY,
  ObservabilityPipelineHttpServerSource.JSON_PROPERTY_CUSTOM_KEY,
  ObservabilityPipelineHttpServerSource.JSON_PROPERTY_DECODING,
  ObservabilityPipelineHttpServerSource.JSON_PROPERTY_HEADERS,
  ObservabilityPipelineHttpServerSource.JSON_PROPERTY_ID,
  ObservabilityPipelineHttpServerSource.JSON_PROPERTY_PASSWORD_KEY,
  ObservabilityPipelineHttpServerSource.JSON_PROPERTY_TLS,
  ObservabilityPipelineHttpServerSource.JSON_PROPERTY_TYPE,
  ObservabilityPipelineHttpServerSource.JSON_PROPERTY_USERNAME_KEY,
  ObservabilityPipelineHttpServerSource.JSON_PROPERTY_VALID_TOKENS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ObservabilityPipelineHttpServerSource {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ADDRESS_KEY = "address_key";
  private String addressKey;

  public static final String JSON_PROPERTY_AUTH_STRATEGY = "auth_strategy";
  private ObservabilityPipelineHttpServerSourceAuthStrategy authStrategy;

  public static final String JSON_PROPERTY_CUSTOM_KEY = "custom_key";
  private String customKey;

  public static final String JSON_PROPERTY_DECODING = "decoding";
  private ObservabilityPipelineDecoding decoding;

  public static final String JSON_PROPERTY_HEADERS = "headers";
  private List<String> headers = null;

  public static final String JSON_PROPERTY_ID = "id";
  private String id;

  public static final String JSON_PROPERTY_PASSWORD_KEY = "password_key";
  private String passwordKey;

  public static final String JSON_PROPERTY_TLS = "tls";
  private ObservabilityPipelineMtlsServerTlsWithClientIdentity tls;

  public static final String JSON_PROPERTY_TYPE = "type";
  private ObservabilityPipelineHttpServerSourceType type =
      ObservabilityPipelineHttpServerSourceType.HTTP_SERVER;

  public static final String JSON_PROPERTY_USERNAME_KEY = "username_key";
  private String usernameKey;

  public static final String JSON_PROPERTY_VALID_TOKENS = "valid_tokens";
  private List<ObservabilityPipelineHttpServerSourceValidToken> validTokens = null;

  public ObservabilityPipelineHttpServerSource() {}

  @JsonCreator
  public ObservabilityPipelineHttpServerSource(
      @JsonProperty(required = true, value = JSON_PROPERTY_AUTH_STRATEGY)
          ObservabilityPipelineHttpServerSourceAuthStrategy authStrategy,
      @JsonProperty(required = true, value = JSON_PROPERTY_DECODING)
          ObservabilityPipelineDecoding decoding,
      @JsonProperty(required = true, value = JSON_PROPERTY_ID) String id,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          ObservabilityPipelineHttpServerSourceType type) {
    this.authStrategy = authStrategy;
    this.unparsed |= !authStrategy.isValid();
    this.decoding = decoding;
    this.unparsed |= !decoding.isValid();
    this.id = id;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public ObservabilityPipelineHttpServerSource addressKey(String addressKey) {
    this.addressKey = addressKey;
    return this;
  }

  /**
   * Name of the environment variable or secret that holds the listen address for the HTTP server.
   *
   * @return addressKey
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ADDRESS_KEY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAddressKey() {
    return addressKey;
  }

  public void setAddressKey(String addressKey) {
    this.addressKey = addressKey;
  }

  public ObservabilityPipelineHttpServerSource authStrategy(
      ObservabilityPipelineHttpServerSourceAuthStrategy authStrategy) {
    this.authStrategy = authStrategy;
    this.unparsed |= !authStrategy.isValid();
    return this;
  }

  /**
   * HTTP authentication method.
   *
   * @return authStrategy
   */
  @JsonProperty(JSON_PROPERTY_AUTH_STRATEGY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ObservabilityPipelineHttpServerSourceAuthStrategy getAuthStrategy() {
    return authStrategy;
  }

  public void setAuthStrategy(ObservabilityPipelineHttpServerSourceAuthStrategy authStrategy) {
    if (!authStrategy.isValid()) {
      this.unparsed = true;
    }
    this.authStrategy = authStrategy;
  }

  public ObservabilityPipelineHttpServerSource customKey(String customKey) {
    this.customKey = customKey;
    return this;
  }

  /**
   * Name of the environment variable or secret that holds a custom header value (used with custom
   * auth strategies).
   *
   * @return customKey
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CUSTOM_KEY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCustomKey() {
    return customKey;
  }

  public void setCustomKey(String customKey) {
    this.customKey = customKey;
  }

  public ObservabilityPipelineHttpServerSource decoding(ObservabilityPipelineDecoding decoding) {
    this.decoding = decoding;
    this.unparsed |= !decoding.isValid();
    return this;
  }

  /**
   * The decoding format used to interpret incoming logs.
   *
   * @return decoding
   */
  @JsonProperty(JSON_PROPERTY_DECODING)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ObservabilityPipelineDecoding getDecoding() {
    return decoding;
  }

  public void setDecoding(ObservabilityPipelineDecoding decoding) {
    if (!decoding.isValid()) {
      this.unparsed = true;
    }
    this.decoding = decoding;
  }

  public ObservabilityPipelineHttpServerSource headers(List<String> headers) {
    this.headers = headers;
    return this;
  }

  public ObservabilityPipelineHttpServerSource addHeadersItem(String headersItem) {
    if (this.headers == null) {
      this.headers = new ArrayList<>();
    }
    this.headers.add(headersItem);
    return this;
  }

  /**
   * Exact HTTP request header names whose values are copied onto each log event, as top-level
   * fields named after the header. Names are matched case-insensitively. A field that already
   * exists on the event is kept, and a header missing from the request sets its field to <code>null
   * </code>.
   *
   * <p>Header values become event data: they are sent to downstream destinations and appear in Live
   * Capture samples. Credential headers, such as <code>Authorization</code> and the source's own
   * token headers, are rejected.
   *
   * @return headers
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_HEADERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getHeaders() {
    return headers;
  }

  public void setHeaders(List<String> headers) {
    this.headers = headers;
  }

  public ObservabilityPipelineHttpServerSource id(String id) {
    this.id = id;
    return this;
  }

  /**
   * Unique ID for the HTTP server source.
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

  public ObservabilityPipelineHttpServerSource passwordKey(String passwordKey) {
    this.passwordKey = passwordKey;
    return this;
  }

  /**
   * Name of the environment variable or secret that holds the password (used when <code>
   * auth_strategy</code> is <code>plain</code>).
   *
   * @return passwordKey
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PASSWORD_KEY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getPasswordKey() {
    return passwordKey;
  }

  public void setPasswordKey(String passwordKey) {
    this.passwordKey = passwordKey;
  }

  public ObservabilityPipelineHttpServerSource tls(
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

  public ObservabilityPipelineHttpServerSource type(
      ObservabilityPipelineHttpServerSourceType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The source type. The value should always be <code>http_server</code>.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ObservabilityPipelineHttpServerSourceType getType() {
    return type;
  }

  public void setType(ObservabilityPipelineHttpServerSourceType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  public ObservabilityPipelineHttpServerSource usernameKey(String usernameKey) {
    this.usernameKey = usernameKey;
    return this;
  }

  /**
   * Name of the environment variable or secret that holds the username (used when <code>
   * auth_strategy</code> is <code>plain</code>).
   *
   * @return usernameKey
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_USERNAME_KEY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getUsernameKey() {
    return usernameKey;
  }

  public void setUsernameKey(String usernameKey) {
    this.usernameKey = usernameKey;
  }

  public ObservabilityPipelineHttpServerSource validTokens(
      List<ObservabilityPipelineHttpServerSourceValidToken> validTokens) {
    this.validTokens = validTokens;
    if (validTokens != null) {
      for (ObservabilityPipelineHttpServerSourceValidToken item : validTokens) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public ObservabilityPipelineHttpServerSource addValidTokensItem(
      ObservabilityPipelineHttpServerSourceValidToken validTokensItem) {
    if (this.validTokens == null) {
      this.validTokens = new ArrayList<>();
    }
    this.validTokens.add(validTokensItem);
    this.unparsed |= validTokensItem.unparsed;
    return this;
  }

  /**
   * A list of tokens that are accepted for authenticating incoming HTTP requests. When set, the
   * source rejects any request whose token does not match an enabled entry in this list. Cannot be
   * combined with the <code>plain</code> auth strategy.
   *
   * @return validTokens
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VALID_TOKENS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<ObservabilityPipelineHttpServerSourceValidToken> getValidTokens() {
    return validTokens;
  }

  public void setValidTokens(List<ObservabilityPipelineHttpServerSourceValidToken> validTokens) {
    this.validTokens = validTokens;
    if (validTokens != null) {
      for (ObservabilityPipelineHttpServerSourceValidToken item : validTokens) {
        this.unparsed |= item.unparsed;
      }
    }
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
   * @return ObservabilityPipelineHttpServerSource
   */
  @JsonAnySetter
  public ObservabilityPipelineHttpServerSource putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ObservabilityPipelineHttpServerSource object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ObservabilityPipelineHttpServerSource observabilityPipelineHttpServerSource =
        (ObservabilityPipelineHttpServerSource) o;
    return Objects.equals(this.addressKey, observabilityPipelineHttpServerSource.addressKey)
        && Objects.equals(this.authStrategy, observabilityPipelineHttpServerSource.authStrategy)
        && Objects.equals(this.customKey, observabilityPipelineHttpServerSource.customKey)
        && Objects.equals(this.decoding, observabilityPipelineHttpServerSource.decoding)
        && Objects.equals(this.headers, observabilityPipelineHttpServerSource.headers)
        && Objects.equals(this.id, observabilityPipelineHttpServerSource.id)
        && Objects.equals(this.passwordKey, observabilityPipelineHttpServerSource.passwordKey)
        && Objects.equals(this.tls, observabilityPipelineHttpServerSource.tls)
        && Objects.equals(this.type, observabilityPipelineHttpServerSource.type)
        && Objects.equals(this.usernameKey, observabilityPipelineHttpServerSource.usernameKey)
        && Objects.equals(this.validTokens, observabilityPipelineHttpServerSource.validTokens)
        && Objects.equals(
            this.additionalProperties, observabilityPipelineHttpServerSource.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        addressKey,
        authStrategy,
        customKey,
        decoding,
        headers,
        id,
        passwordKey,
        tls,
        type,
        usernameKey,
        validTokens,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ObservabilityPipelineHttpServerSource {\n");
    sb.append("    addressKey: ").append(toIndentedString(addressKey)).append("\n");
    sb.append("    authStrategy: ").append(toIndentedString(authStrategy)).append("\n");
    sb.append("    customKey: ").append(toIndentedString(customKey)).append("\n");
    sb.append("    decoding: ").append(toIndentedString(decoding)).append("\n");
    sb.append("    headers: ").append(toIndentedString(headers)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    passwordKey: ").append(toIndentedString(passwordKey)).append("\n");
    sb.append("    tls: ").append(toIndentedString(tls)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    usernameKey: ").append(toIndentedString(usernameKey)).append("\n");
    sb.append("    validTokens: ").append(toIndentedString(validTokens)).append("\n");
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

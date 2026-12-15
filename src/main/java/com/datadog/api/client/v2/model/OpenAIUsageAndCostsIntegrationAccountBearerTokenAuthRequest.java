/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/**
 * Bearer token authentication. Use an admin-scoped OpenAI API key. Project-scoped and standard keys
 * cannot read organization usage or costs. Requests with an invalid key, or with a key that is not
 * an admin key, return a <code>422</code> response.
 */
@JsonPropertyOrder({
  OpenAIUsageAndCostsIntegrationAccountBearerTokenAuthRequest.JSON_PROPERTY_AUTH_TYPE,
  OpenAIUsageAndCostsIntegrationAccountBearerTokenAuthRequest.JSON_PROPERTY_TOKEN
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class OpenAIUsageAndCostsIntegrationAccountBearerTokenAuthRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AUTH_TYPE = "auth_type";
  private OpenAIUsageAndCostsIntegrationAccountBearerTokenAuthType authType =
      OpenAIUsageAndCostsIntegrationAccountBearerTokenAuthType.BEARER_TOKEN;

  public static final String JSON_PROPERTY_TOKEN = "token";
  private String token;

  public OpenAIUsageAndCostsIntegrationAccountBearerTokenAuthRequest() {}

  @JsonCreator
  public OpenAIUsageAndCostsIntegrationAccountBearerTokenAuthRequest(
      @JsonProperty(required = true, value = JSON_PROPERTY_AUTH_TYPE)
          OpenAIUsageAndCostsIntegrationAccountBearerTokenAuthType authType,
      @JsonProperty(required = true, value = JSON_PROPERTY_TOKEN) String token) {
    this.authType = authType;
    this.unparsed |= !authType.isValid();
    this.token = token;
  }

  public OpenAIUsageAndCostsIntegrationAccountBearerTokenAuthRequest authType(
      OpenAIUsageAndCostsIntegrationAccountBearerTokenAuthType authType) {
    this.authType = authType;
    this.unparsed |= !authType.isValid();
    return this;
  }

  /**
   * The authentication method type.
   *
   * @return authType
   */
  @JsonProperty(JSON_PROPERTY_AUTH_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OpenAIUsageAndCostsIntegrationAccountBearerTokenAuthType getAuthType() {
    return authType;
  }

  public void setAuthType(OpenAIUsageAndCostsIntegrationAccountBearerTokenAuthType authType) {
    if (!authType.isValid()) {
      this.unparsed = true;
    }
    this.authType = authType;
  }

  public OpenAIUsageAndCostsIntegrationAccountBearerTokenAuthRequest token(String token) {
    this.token = token;
    return this;
  }

  /**
   * An admin-scoped OpenAI API key. Create it on the <a
   * href="https://platform.openai.com/settings/organization/admin-keys">Admin keys page</a> of your
   * OpenAI organization settings. Project-scoped and standard keys cannot read organization usage
   * or costs. Admin keys cannot call model endpoints; to run evaluations in LLM Observability, use
   * the OpenAI Model Inference integration.
   *
   * @return token
   */
  @JsonProperty(JSON_PROPERTY_TOKEN)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getToken() {
    return token;
  }

  public void setToken(String token) {
    this.token = token;
  }

  /**
   * Return true if this OpenAIUsageAndCostsIntegrationAccountBearerTokenAuthRequest object is equal
   * to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OpenAIUsageAndCostsIntegrationAccountBearerTokenAuthRequest
        openAiUsageAndCostsIntegrationAccountBearerTokenAuthRequest =
            (OpenAIUsageAndCostsIntegrationAccountBearerTokenAuthRequest) o;
    return Objects.equals(
            this.authType, openAiUsageAndCostsIntegrationAccountBearerTokenAuthRequest.authType)
        && Objects.equals(
            this.token, openAiUsageAndCostsIntegrationAccountBearerTokenAuthRequest.token);
  }

  @Override
  public int hashCode() {
    return Objects.hash(authType, token);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OpenAIUsageAndCostsIntegrationAccountBearerTokenAuthRequest {\n");
    sb.append("    authType: ").append(toIndentedString(authType)).append("\n");
    sb.append("    token: ").append(toIndentedString(token)).append("\n");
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

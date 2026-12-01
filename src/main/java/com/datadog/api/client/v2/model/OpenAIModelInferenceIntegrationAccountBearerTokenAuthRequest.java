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
 * Bearer token authentication. Use a standard or project-scoped OpenAI API key with Write
 * permission for model capabilities. While <code>openai-llm-completions</code> is enabled, the API
 * returns a <code>422</code> response for a key that cannot call the OpenAI chat completions
 * endpoint.
 */
@JsonPropertyOrder({
  OpenAIModelInferenceIntegrationAccountBearerTokenAuthRequest.JSON_PROPERTY_AUTH_TYPE,
  OpenAIModelInferenceIntegrationAccountBearerTokenAuthRequest.JSON_PROPERTY_TOKEN
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class OpenAIModelInferenceIntegrationAccountBearerTokenAuthRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AUTH_TYPE = "auth_type";
  private OpenAIModelInferenceIntegrationAccountBearerTokenAuthType authType =
      OpenAIModelInferenceIntegrationAccountBearerTokenAuthType.BEARER_TOKEN;

  public static final String JSON_PROPERTY_TOKEN = "token";
  private String token;

  public OpenAIModelInferenceIntegrationAccountBearerTokenAuthRequest() {}

  @JsonCreator
  public OpenAIModelInferenceIntegrationAccountBearerTokenAuthRequest(
      @JsonProperty(required = true, value = JSON_PROPERTY_AUTH_TYPE)
          OpenAIModelInferenceIntegrationAccountBearerTokenAuthType authType,
      @JsonProperty(required = true, value = JSON_PROPERTY_TOKEN) String token) {
    this.authType = authType;
    this.unparsed |= !authType.isValid();
    this.token = token;
  }

  public OpenAIModelInferenceIntegrationAccountBearerTokenAuthRequest authType(
      OpenAIModelInferenceIntegrationAccountBearerTokenAuthType authType) {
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
  public OpenAIModelInferenceIntegrationAccountBearerTokenAuthType getAuthType() {
    return authType;
  }

  public void setAuthType(OpenAIModelInferenceIntegrationAccountBearerTokenAuthType authType) {
    if (!authType.isValid()) {
      this.unparsed = true;
    }
    this.authType = authType;
  }

  public OpenAIModelInferenceIntegrationAccountBearerTokenAuthRequest token(String token) {
    this.token = token;
    return this;
  }

  /**
   * A standard or project-scoped OpenAI API key with Write permission for model capabilities, so it
   * can call the OpenAI chat completions endpoint. Create it under <strong>API keys</strong> in the
   * <a href="https://platform.openai.com/">OpenAI platform</a>. Admin keys cannot call model
   * endpoints; to collect organization usage and cost data, use the OpenAI Usage and Costs
   * integration with an admin key.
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
   * Return true if this OpenAIModelInferenceIntegrationAccountBearerTokenAuthRequest object is
   * equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OpenAIModelInferenceIntegrationAccountBearerTokenAuthRequest
        openAiModelInferenceIntegrationAccountBearerTokenAuthRequest =
            (OpenAIModelInferenceIntegrationAccountBearerTokenAuthRequest) o;
    return Objects.equals(
            this.authType, openAiModelInferenceIntegrationAccountBearerTokenAuthRequest.authType)
        && Objects.equals(
            this.token, openAiModelInferenceIntegrationAccountBearerTokenAuthRequest.token);
  }

  @Override
  public int hashCode() {
    return Objects.hash(authType, token);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OpenAIModelInferenceIntegrationAccountBearerTokenAuthRequest {\n");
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

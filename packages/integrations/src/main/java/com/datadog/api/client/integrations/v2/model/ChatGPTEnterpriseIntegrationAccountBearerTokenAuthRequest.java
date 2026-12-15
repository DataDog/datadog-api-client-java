/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.integrations.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/**
 * Bearer token authentication. Use an admin key with the <strong>Costs</strong> permission set to
 * <strong>Read</strong>. Create the key in the OpenAI Admin Console of your ChatGPT Enterprise
 * workspace, not in the API Platform admin-key console.
 */
@JsonPropertyOrder({
  ChatGPTEnterpriseIntegrationAccountBearerTokenAuthRequest.JSON_PROPERTY_AUTH_TYPE,
  ChatGPTEnterpriseIntegrationAccountBearerTokenAuthRequest.JSON_PROPERTY_TOKEN
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ChatGPTEnterpriseIntegrationAccountBearerTokenAuthRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AUTH_TYPE = "auth_type";
  private ChatGPTEnterpriseIntegrationAccountBearerTokenAuthType authType =
      ChatGPTEnterpriseIntegrationAccountBearerTokenAuthType.BEARER_TOKEN;

  public static final String JSON_PROPERTY_TOKEN = "token";
  private String token;

  public ChatGPTEnterpriseIntegrationAccountBearerTokenAuthRequest() {}

  @JsonCreator
  public ChatGPTEnterpriseIntegrationAccountBearerTokenAuthRequest(
      @JsonProperty(required = true, value = JSON_PROPERTY_AUTH_TYPE)
          ChatGPTEnterpriseIntegrationAccountBearerTokenAuthType authType,
      @JsonProperty(required = true, value = JSON_PROPERTY_TOKEN) String token) {
    this.authType = authType;
    this.unparsed |= !authType.isValid();
    this.token = token;
  }

  public ChatGPTEnterpriseIntegrationAccountBearerTokenAuthRequest authType(
      ChatGPTEnterpriseIntegrationAccountBearerTokenAuthType authType) {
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
  public ChatGPTEnterpriseIntegrationAccountBearerTokenAuthType getAuthType() {
    return authType;
  }

  public void setAuthType(ChatGPTEnterpriseIntegrationAccountBearerTokenAuthType authType) {
    if (!authType.isValid()) {
      this.unparsed = true;
    }
    this.authType = authType;
  }

  public ChatGPTEnterpriseIntegrationAccountBearerTokenAuthRequest token(String token) {
    this.token = token;
    return this;
  }

  /**
   * ChatGPT Enterprise admin API key with the <strong>Costs</strong> permission set to
   * <strong>Read</strong> and every other permission category set to <strong>None</strong>. Create
   * it in the <a href="https://admin.openai.com/credentials?tab=admin-keys">OpenAI Admin
   * Console</a> of your ChatGPT Enterprise workspace, not in the API Platform admin-key console.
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
   * Return true if this ChatGPTEnterpriseIntegrationAccountBearerTokenAuthRequest object is equal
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
    ChatGPTEnterpriseIntegrationAccountBearerTokenAuthRequest
        chatGptEnterpriseIntegrationAccountBearerTokenAuthRequest =
            (ChatGPTEnterpriseIntegrationAccountBearerTokenAuthRequest) o;
    return Objects.equals(
            this.authType, chatGptEnterpriseIntegrationAccountBearerTokenAuthRequest.authType)
        && Objects.equals(
            this.token, chatGptEnterpriseIntegrationAccountBearerTokenAuthRequest.token);
  }

  @Override
  public int hashCode() {
    return Objects.hash(authType, token);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ChatGPTEnterpriseIntegrationAccountBearerTokenAuthRequest {\n");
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

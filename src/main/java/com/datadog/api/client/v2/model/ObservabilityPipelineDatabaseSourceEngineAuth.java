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
 * How the source authenticates to Microsoft SQL Server. Required when <code>type</code> is <code>
 * mssql</code>, and not allowed for other engines.
 */
@JsonPropertyOrder({
  ObservabilityPipelineDatabaseSourceEngineAuth.JSON_PROPERTY_CREDENTIAL,
  ObservabilityPipelineDatabaseSourceEngineAuth.JSON_PROPERTY_STRATEGY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ObservabilityPipelineDatabaseSourceEngineAuth {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CREDENTIAL = "credential";
  private ObservabilityPipelineDatabaseSourceEngineAuthCredential credential;

  public static final String JSON_PROPERTY_STRATEGY = "strategy";
  private ObservabilityPipelineDatabaseSourceEngineAuthStrategy strategy;

  public ObservabilityPipelineDatabaseSourceEngineAuth() {}

  @JsonCreator
  public ObservabilityPipelineDatabaseSourceEngineAuth(
      @JsonProperty(required = true, value = JSON_PROPERTY_STRATEGY)
          ObservabilityPipelineDatabaseSourceEngineAuthStrategy strategy) {
    this.strategy = strategy;
    this.unparsed |= !strategy.isValid();
  }

  public ObservabilityPipelineDatabaseSourceEngineAuth credential(
      ObservabilityPipelineDatabaseSourceEngineAuthCredential credential) {
    this.credential = credential;
    this.unparsed |= credential.unparsed;
    return this;
  }

  /**
   * Azure credential used to get Microsoft Entra ID tokens. Required when <code>strategy</code> is
   * <code>entra_id</code>, and not allowed when <code>strategy</code> is <code>sql</code>. The
   * <code>azure_credential_kind</code> field selects the credential type.
   *
   * @return credential
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREDENTIAL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ObservabilityPipelineDatabaseSourceEngineAuthCredential getCredential() {
    return credential;
  }

  public void setCredential(ObservabilityPipelineDatabaseSourceEngineAuthCredential credential) {
    this.credential = credential;
    if (credential != null) {
      this.unparsed |= credential.unparsed;
    }
  }

  public ObservabilityPipelineDatabaseSourceEngineAuth strategy(
      ObservabilityPipelineDatabaseSourceEngineAuthStrategy strategy) {
    this.strategy = strategy;
    this.unparsed |= !strategy.isValid();
    return this;
  }

  /**
   * The authentication strategy. - <code>sql</code>: SQL Server authentication, with <code>User ID
   * </code> and <code>Password</code> in the connection string. - <code>entra_id</code>: Microsoft
   * Entra ID authentication with <code>credential</code>. The connection string must not contain
   * <code>User ID</code> or <code>Password</code>.
   *
   * @return strategy
   */
  @JsonProperty(JSON_PROPERTY_STRATEGY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ObservabilityPipelineDatabaseSourceEngineAuthStrategy getStrategy() {
    return strategy;
  }

  public void setStrategy(ObservabilityPipelineDatabaseSourceEngineAuthStrategy strategy) {
    if (!strategy.isValid()) {
      this.unparsed = true;
    }
    this.strategy = strategy;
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
   * @return ObservabilityPipelineDatabaseSourceEngineAuth
   */
  @JsonAnySetter
  public ObservabilityPipelineDatabaseSourceEngineAuth putAdditionalProperty(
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

  /** Return true if this ObservabilityPipelineDatabaseSourceEngineAuth object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ObservabilityPipelineDatabaseSourceEngineAuth observabilityPipelineDatabaseSourceEngineAuth =
        (ObservabilityPipelineDatabaseSourceEngineAuth) o;
    return Objects.equals(this.credential, observabilityPipelineDatabaseSourceEngineAuth.credential)
        && Objects.equals(this.strategy, observabilityPipelineDatabaseSourceEngineAuth.strategy)
        && Objects.equals(
            this.additionalProperties,
            observabilityPipelineDatabaseSourceEngineAuth.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(credential, strategy, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ObservabilityPipelineDatabaseSourceEngineAuth {\n");
    sb.append("    credential: ").append(toIndentedString(credential)).append("\n");
    sb.append("    strategy: ").append(toIndentedString(strategy)).append("\n");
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

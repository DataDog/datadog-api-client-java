/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Reusable action configuration. */
@JsonPropertyOrder({
  ActionPlatformSavedActionSnippet.JSON_PROPERTY_ACTION_INPUTS,
  ActionPlatformSavedActionSnippet.JSON_PROPERTY_COMPLETION_GATE,
  ActionPlatformSavedActionSnippet.JSON_PROPERTY_CONNECTION_ID,
  ActionPlatformSavedActionSnippet.JSON_PROPERTY_CONNECTION_INTEGRATION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ActionPlatformSavedActionSnippet {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACTION_INPUTS = "actionInputs";
  private List<ActionPlatformSavedActionInput> actionInputs = null;

  public static final String JSON_PROPERTY_COMPLETION_GATE = "completionGate";
  private Map<String, Object> completionGate = null;

  public static final String JSON_PROPERTY_CONNECTION_ID = "connectionId";
  private String connectionId;

  public static final String JSON_PROPERTY_CONNECTION_INTEGRATION = "connectionIntegration";
  private Long connectionIntegration;

  public ActionPlatformSavedActionSnippet actionInputs(
      List<ActionPlatformSavedActionInput> actionInputs) {
    this.actionInputs = actionInputs;
    if (actionInputs != null) {
      for (ActionPlatformSavedActionInput item : actionInputs) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public ActionPlatformSavedActionSnippet addActionInputsItem(
      ActionPlatformSavedActionInput actionInputsItem) {
    if (this.actionInputs == null) {
      this.actionInputs = new ArrayList<>();
    }
    this.actionInputs.add(actionInputsItem);
    this.unparsed |= actionInputsItem.unparsed;
    return this;
  }

  /**
   * Action inputs.
   *
   * @return actionInputs
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ACTION_INPUTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<ActionPlatformSavedActionInput> getActionInputs() {
    return actionInputs;
  }

  public void setActionInputs(List<ActionPlatformSavedActionInput> actionInputs) {
    this.actionInputs = actionInputs;
    if (actionInputs != null) {
      for (ActionPlatformSavedActionInput item : actionInputs) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ActionPlatformSavedActionSnippet completionGate(Map<String, Object> completionGate) {
    this.completionGate = completionGate;
    return this;
  }

  public ActionPlatformSavedActionSnippet putCompletionGateItem(
      String key, Object completionGateItem) {
    if (this.completionGate == null) {
      this.completionGate = new HashMap<>();
    }
    this.completionGate.put(key, completionGateItem);
    return this;
  }

  /**
   * Completion condition and retry strategy.
   *
   * @return completionGate
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COMPLETION_GATE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, Object> getCompletionGate() {
    return completionGate;
  }

  public void setCompletionGate(Map<String, Object> completionGate) {
    this.completionGate = completionGate;
  }

  public ActionPlatformSavedActionSnippet connectionId(String connectionId) {
    this.connectionId = connectionId;
    return this;
  }

  /**
   * Connection identifier.
   *
   * @return connectionId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONNECTION_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getConnectionId() {
    return connectionId;
  }

  public void setConnectionId(String connectionId) {
    this.connectionId = connectionId;
  }

  public ActionPlatformSavedActionSnippet connectionIntegration(Long connectionIntegration) {
    this.connectionIntegration = connectionIntegration;
    return this;
  }

  /**
   * Integration enum value.
   *
   * @return connectionIntegration
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONNECTION_INTEGRATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getConnectionIntegration() {
    return connectionIntegration;
  }

  public void setConnectionIntegration(Long connectionIntegration) {
    this.connectionIntegration = connectionIntegration;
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
   * @return ActionPlatformSavedActionSnippet
   */
  @JsonAnySetter
  public ActionPlatformSavedActionSnippet putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ActionPlatformSavedActionSnippet object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ActionPlatformSavedActionSnippet actionPlatformSavedActionSnippet =
        (ActionPlatformSavedActionSnippet) o;
    return Objects.equals(this.actionInputs, actionPlatformSavedActionSnippet.actionInputs)
        && Objects.equals(this.completionGate, actionPlatformSavedActionSnippet.completionGate)
        && Objects.equals(this.connectionId, actionPlatformSavedActionSnippet.connectionId)
        && Objects.equals(
            this.connectionIntegration, actionPlatformSavedActionSnippet.connectionIntegration)
        && Objects.equals(
            this.additionalProperties, actionPlatformSavedActionSnippet.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        actionInputs, completionGate, connectionId, connectionIntegration, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ActionPlatformSavedActionSnippet {\n");
    sb.append("    actionInputs: ").append(toIndentedString(actionInputs)).append("\n");
    sb.append("    completionGate: ").append(toIndentedString(completionGate)).append("\n");
    sb.append("    connectionId: ").append(toIndentedString(connectionId)).append("\n");
    sb.append("    connectionIntegration: ")
        .append(toIndentedString(connectionIntegration))
        .append("\n");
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

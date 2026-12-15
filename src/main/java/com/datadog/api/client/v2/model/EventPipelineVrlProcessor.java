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
 * Use the VRL processor to transform events with a <a
 * href="https://vector.dev/docs/reference/vrl/">Vector Remap Language (VRL)</a> program. The script
 * runs against each event that matches the pipeline filter and can read, add, modify, or remove
 * event attributes.
 *
 * <p><strong>Notes</strong>:
 *
 * <ul>
 *   <li>The VRL processor is available only to organizations that have it enabled. Other
 *       organizations receive a <code>400</code> response when they send a pipeline that contains
 *       it.
 *   <li>The script is compiled when the pipeline is saved. The API returns a <code>400</code>
 *       response if the script does not compile, or if it writes to or deletes reserved event
 *       fields.
 * </ul>
 */
@JsonPropertyOrder({
  EventPipelineVrlProcessor.JSON_PROPERTY_IS_ENABLED,
  EventPipelineVrlProcessor.JSON_PROPERTY_NAME,
  EventPipelineVrlProcessor.JSON_PROPERTY_SCRIPT,
  EventPipelineVrlProcessor.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class EventPipelineVrlProcessor {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_IS_ENABLED = "is_enabled";
  private Boolean isEnabled = false;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SCRIPT = "script";
  private String script;

  public static final String JSON_PROPERTY_TYPE = "type";
  private EventPipelineVrlProcessorType type = EventPipelineVrlProcessorType.VRL_PROCESSOR;

  public EventPipelineVrlProcessor() {}

  @JsonCreator
  public EventPipelineVrlProcessor(
      @JsonProperty(required = true, value = JSON_PROPERTY_SCRIPT) String script,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          EventPipelineVrlProcessorType type) {
    this.script = script;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public EventPipelineVrlProcessor isEnabled(Boolean isEnabled) {
    this.isEnabled = isEnabled;
    return this;
  }

  /**
   * Whether or not the processor is enabled.
   *
   * @return isEnabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IS_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getIsEnabled() {
    return isEnabled;
  }

  public void setIsEnabled(Boolean isEnabled) {
    this.isEnabled = isEnabled;
  }

  public EventPipelineVrlProcessor name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the processor.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public EventPipelineVrlProcessor script(String script) {
    this.script = script;
    return this;
  }

  /**
   * The Vector Remap Language (VRL) program to run against each matching event. The script must
   * contain at least one non-blank character and can be at most 9,997 bytes when UTF-8 encoded.
   *
   * @return script
   */
  @JsonProperty(JSON_PROPERTY_SCRIPT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getScript() {
    return script;
  }

  public void setScript(String script) {
    this.script = script;
  }

  public EventPipelineVrlProcessor type(EventPipelineVrlProcessorType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Type of VRL processor.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public EventPipelineVrlProcessorType getType() {
    return type;
  }

  public void setType(EventPipelineVrlProcessorType type) {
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
   * @return EventPipelineVrlProcessor
   */
  @JsonAnySetter
  public EventPipelineVrlProcessor putAdditionalProperty(String key, Object value) {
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

  /** Return true if this EventPipelineVrlProcessor object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EventPipelineVrlProcessor eventPipelineVrlProcessor = (EventPipelineVrlProcessor) o;
    return Objects.equals(this.isEnabled, eventPipelineVrlProcessor.isEnabled)
        && Objects.equals(this.name, eventPipelineVrlProcessor.name)
        && Objects.equals(this.script, eventPipelineVrlProcessor.script)
        && Objects.equals(this.type, eventPipelineVrlProcessor.type)
        && Objects.equals(
            this.additionalProperties, eventPipelineVrlProcessor.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(isEnabled, name, script, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EventPipelineVrlProcessor {\n");
    sb.append("    isEnabled: ").append(toIndentedString(isEnabled)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    script: ").append(toIndentedString(script)).append("\n");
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

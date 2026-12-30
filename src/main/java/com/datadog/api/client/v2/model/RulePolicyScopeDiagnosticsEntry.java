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

/** The parts of the scope of one entity kind that the policy scope cannot express. */
@JsonPropertyOrder({
  RulePolicyScopeDiagnosticsEntry.JSON_PROPERTY_DROPPED_FIELDS,
  RulePolicyScopeDiagnosticsEntry.JSON_PROPERTY_KIND,
  RulePolicyScopeDiagnosticsEntry.JSON_PROPERTY_UNSUPPORTED_NODES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RulePolicyScopeDiagnosticsEntry {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DROPPED_FIELDS = "dropped_fields";
  private List<RulePolicyScopeDiagnosticsTerm> droppedFields = new ArrayList<>();

  public static final String JSON_PROPERTY_KIND = "kind";
  private String kind;

  public static final String JSON_PROPERTY_UNSUPPORTED_NODES = "unsupported_nodes";
  private List<RulePolicyScopeDiagnosticsTerm> unsupportedNodes = null;

  public RulePolicyScopeDiagnosticsEntry() {}

  @JsonCreator
  public RulePolicyScopeDiagnosticsEntry(
      @JsonProperty(required = true, value = JSON_PROPERTY_DROPPED_FIELDS)
          List<RulePolicyScopeDiagnosticsTerm> droppedFields,
      @JsonProperty(required = true, value = JSON_PROPERTY_KIND) String kind) {
    this.droppedFields = droppedFields;
    for (RulePolicyScopeDiagnosticsTerm item : droppedFields) {
      this.unparsed |= item.unparsed;
    }
    this.kind = kind;
  }

  public RulePolicyScopeDiagnosticsEntry droppedFields(
      List<RulePolicyScopeDiagnosticsTerm> droppedFields) {
    this.droppedFields = droppedFields;
    for (RulePolicyScopeDiagnosticsTerm item : droppedFields) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public RulePolicyScopeDiagnosticsEntry addDroppedFieldsItem(
      RulePolicyScopeDiagnosticsTerm droppedFieldsItem) {
    this.droppedFields.add(droppedFieldsItem);
    this.unparsed |= droppedFieldsItem.unparsed;
    return this;
  }

  /**
   * Query terms that the policy scope drops.
   *
   * @return droppedFields
   */
  @JsonProperty(JSON_PROPERTY_DROPPED_FIELDS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<RulePolicyScopeDiagnosticsTerm> getDroppedFields() {
    return droppedFields;
  }

  public void setDroppedFields(List<RulePolicyScopeDiagnosticsTerm> droppedFields) {
    this.droppedFields = droppedFields;
    if (droppedFields != null) {
      for (RulePolicyScopeDiagnosticsTerm item : droppedFields) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public RulePolicyScopeDiagnosticsEntry kind(String kind) {
    this.kind = kind;
    return this;
  }

  /**
   * The entity kind.
   *
   * @return kind
   */
  @JsonProperty(JSON_PROPERTY_KIND)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getKind() {
    return kind;
  }

  public void setKind(String kind) {
    this.kind = kind;
  }

  public RulePolicyScopeDiagnosticsEntry unsupportedNodes(
      List<RulePolicyScopeDiagnosticsTerm> unsupportedNodes) {
    this.unsupportedNodes = unsupportedNodes;
    if (unsupportedNodes != null) {
      for (RulePolicyScopeDiagnosticsTerm item : unsupportedNodes) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public RulePolicyScopeDiagnosticsEntry addUnsupportedNodesItem(
      RulePolicyScopeDiagnosticsTerm unsupportedNodesItem) {
    if (this.unsupportedNodes == null) {
      this.unsupportedNodes = new ArrayList<>();
    }
    this.unsupportedNodes.add(unsupportedNodesItem);
    this.unparsed |= unsupportedNodesItem.unparsed;
    return this;
  }

  /**
   * Query terms that the policy scope cannot model, such as comparisons or ranges.
   *
   * @return unsupportedNodes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UNSUPPORTED_NODES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<RulePolicyScopeDiagnosticsTerm> getUnsupportedNodes() {
    return unsupportedNodes;
  }

  public void setUnsupportedNodes(List<RulePolicyScopeDiagnosticsTerm> unsupportedNodes) {
    this.unsupportedNodes = unsupportedNodes;
    if (unsupportedNodes != null) {
      for (RulePolicyScopeDiagnosticsTerm item : unsupportedNodes) {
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
   * @return RulePolicyScopeDiagnosticsEntry
   */
  @JsonAnySetter
  public RulePolicyScopeDiagnosticsEntry putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RulePolicyScopeDiagnosticsEntry object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RulePolicyScopeDiagnosticsEntry rulePolicyScopeDiagnosticsEntry =
        (RulePolicyScopeDiagnosticsEntry) o;
    return Objects.equals(this.droppedFields, rulePolicyScopeDiagnosticsEntry.droppedFields)
        && Objects.equals(this.kind, rulePolicyScopeDiagnosticsEntry.kind)
        && Objects.equals(this.unsupportedNodes, rulePolicyScopeDiagnosticsEntry.unsupportedNodes)
        && Objects.equals(
            this.additionalProperties, rulePolicyScopeDiagnosticsEntry.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(droppedFields, kind, unsupportedNodes, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RulePolicyScopeDiagnosticsEntry {\n");
    sb.append("    droppedFields: ").append(toIndentedString(droppedFields)).append("\n");
    sb.append("    kind: ").append(toIndentedString(kind)).append("\n");
    sb.append("    unsupportedNodes: ").append(toIndentedString(unsupportedNodes)).append("\n");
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

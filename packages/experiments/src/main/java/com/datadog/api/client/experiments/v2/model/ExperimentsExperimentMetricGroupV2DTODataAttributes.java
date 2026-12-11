/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.experiments.v2.model;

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

/** Name, purpose, and selected metrics of an experiment metric group. */
@JsonPropertyOrder({
  ExperimentsExperimentMetricGroupV2DTODataAttributes.JSON_PROPERTY_IS_DECISION,
  ExperimentsExperimentMetricGroupV2DTODataAttributes.JSON_PROPERTY_METRICS,
  ExperimentsExperimentMetricGroupV2DTODataAttributes.JSON_PROPERTY_MIGRATION_METADATA,
  ExperimentsExperimentMetricGroupV2DTODataAttributes.JSON_PROPERTY_NAME
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ExperimentsExperimentMetricGroupV2DTODataAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_IS_DECISION = "is_decision";
  private Boolean isDecision;

  public static final String JSON_PROPERTY_METRICS = "metrics";
  private List<ExperimentsExperimentMetricGroupMutationV2DataAttributesMetricsItems> metrics = null;

  public static final String JSON_PROPERTY_MIGRATION_METADATA = "migration_metadata";
  private Object migrationMetadata = null;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public ExperimentsExperimentMetricGroupV2DTODataAttributes isDecision(Boolean isDecision) {
    this.isDecision = isDecision;
    return this;
  }

  /**
   * Whether this group contains the experiment decision metrics.
   *
   * @return isDecision
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IS_DECISION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getIsDecision() {
    return isDecision;
  }

  public void setIsDecision(Boolean isDecision) {
    this.isDecision = isDecision;
  }

  public ExperimentsExperimentMetricGroupV2DTODataAttributes metrics(
      List<ExperimentsExperimentMetricGroupMutationV2DataAttributesMetricsItems> metrics) {
    this.metrics = metrics;
    if (metrics != null) {
      for (ExperimentsExperimentMetricGroupMutationV2DataAttributesMetricsItems item : metrics) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public ExperimentsExperimentMetricGroupV2DTODataAttributes addMetricsItem(
      ExperimentsExperimentMetricGroupMutationV2DataAttributesMetricsItems metricsItem) {
    if (this.metrics == null) {
      this.metrics = new ArrayList<>();
    }
    this.metrics.add(metricsItem);
    this.unparsed |= metricsItem.unparsed;
    return this;
  }

  /**
   * Metrics selected for this experiment metric group.
   *
   * @return metrics
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_METRICS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<ExperimentsExperimentMetricGroupMutationV2DataAttributesMetricsItems> getMetrics() {
    return metrics;
  }

  public void setMetrics(
      List<ExperimentsExperimentMetricGroupMutationV2DataAttributesMetricsItems> metrics) {
    this.metrics = metrics;
    if (metrics != null) {
      for (ExperimentsExperimentMetricGroupMutationV2DataAttributesMetricsItems item : metrics) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ExperimentsExperimentMetricGroupV2DTODataAttributes migrationMetadata(
      Object migrationMetadata) {
    this.migrationMetadata = migrationMetadata;
    return this;
  }

  /**
   * Metadata associated with migration of this resource.
   *
   * @return migrationMetadata
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MIGRATION_METADATA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Object getMigrationMetadata() {
    return migrationMetadata;
  }

  public void setMigrationMetadata(Object migrationMetadata) {
    this.migrationMetadata = migrationMetadata;
  }

  public ExperimentsExperimentMetricGroupV2DTODataAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Display name of the experiment metric group.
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
   * @return ExperimentsExperimentMetricGroupV2DTODataAttributes
   */
  @JsonAnySetter
  public ExperimentsExperimentMetricGroupV2DTODataAttributes putAdditionalProperty(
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

  /**
   * Return true if this ExperimentsExperimentMetricGroupV2DTODataAttributes object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ExperimentsExperimentMetricGroupV2DTODataAttributes
        experimentsExperimentMetricGroupV2DtoDataAttributes =
            (ExperimentsExperimentMetricGroupV2DTODataAttributes) o;
    return Objects.equals(
            this.isDecision, experimentsExperimentMetricGroupV2DtoDataAttributes.isDecision)
        && Objects.equals(this.metrics, experimentsExperimentMetricGroupV2DtoDataAttributes.metrics)
        && Objects.equals(
            this.migrationMetadata,
            experimentsExperimentMetricGroupV2DtoDataAttributes.migrationMetadata)
        && Objects.equals(this.name, experimentsExperimentMetricGroupV2DtoDataAttributes.name)
        && Objects.equals(
            this.additionalProperties,
            experimentsExperimentMetricGroupV2DtoDataAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(isDecision, metrics, migrationMetadata, name, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ExperimentsExperimentMetricGroupV2DTODataAttributes {\n");
    sb.append("    isDecision: ").append(toIndentedString(isDecision)).append("\n");
    sb.append("    metrics: ").append(toIndentedString(metrics)).append("\n");
    sb.append("    migrationMetadata: ").append(toIndentedString(migrationMetadata)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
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

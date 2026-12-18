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

/**
 * Fields to update on a holdout. Omitted fields do not change; supplied lists replace their
 * contents.
 */
@JsonPropertyOrder({
  ExperimentsUpdateHoldoutV2RequestDataAttributes.JSON_PROPERTY_ADDITIONAL_METRIC_GROUPS,
  ExperimentsUpdateHoldoutV2RequestDataAttributes.JSON_PROPERTY_DECISION_METRICS,
  ExperimentsUpdateHoldoutV2RequestDataAttributes.JSON_PROPERTY_NAME,
  ExperimentsUpdateHoldoutV2RequestDataAttributes.JSON_PROPERTY_SPLIT_BY_PROPERTIES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ExperimentsUpdateHoldoutV2RequestDataAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ADDITIONAL_METRIC_GROUPS = "additional_metric_groups";
  private List<ExperimentsHoldoutMetricGroupV2> additionalMetricGroups = null;

  public static final String JSON_PROPERTY_DECISION_METRICS = "decision_metrics";
  private List<ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems>
      decisionMetrics = null;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SPLIT_BY_PROPERTIES = "split_by_properties";
  private List<ExperimentsCreateExperimentV2RequestDataAttributesSplitByPropertiesItems>
      splitByProperties = null;

  public ExperimentsUpdateHoldoutV2RequestDataAttributes additionalMetricGroups(
      List<ExperimentsHoldoutMetricGroupV2> additionalMetricGroups) {
    this.additionalMetricGroups = additionalMetricGroups;
    if (additionalMetricGroups != null) {
      for (ExperimentsHoldoutMetricGroupV2 item : additionalMetricGroups) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public ExperimentsUpdateHoldoutV2RequestDataAttributes addAdditionalMetricGroupsItem(
      ExperimentsHoldoutMetricGroupV2 additionalMetricGroupsItem) {
    if (this.additionalMetricGroups == null) {
      this.additionalMetricGroups = new ArrayList<>();
    }
    this.additionalMetricGroups.add(additionalMetricGroupsItem);
    this.unparsed |= additionalMetricGroupsItem.unparsed;
    return this;
  }

  /**
   * Non-decision metric groups to set on the holdout.
   *
   * @return additionalMetricGroups
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ADDITIONAL_METRIC_GROUPS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<ExperimentsHoldoutMetricGroupV2> getAdditionalMetricGroups() {
    return additionalMetricGroups;
  }

  public void setAdditionalMetricGroups(
      List<ExperimentsHoldoutMetricGroupV2> additionalMetricGroups) {
    this.additionalMetricGroups = additionalMetricGroups;
    if (additionalMetricGroups != null) {
      for (ExperimentsHoldoutMetricGroupV2 item : additionalMetricGroups) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ExperimentsUpdateHoldoutV2RequestDataAttributes decisionMetrics(
      List<ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems>
          decisionMetrics) {
    this.decisionMetrics = decisionMetrics;
    if (decisionMetrics != null) {
      for (ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems item :
          decisionMetrics) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public ExperimentsUpdateHoldoutV2RequestDataAttributes addDecisionMetricsItem(
      ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems decisionMetricsItem) {
    if (this.decisionMetrics == null) {
      this.decisionMetrics = new ArrayList<>();
    }
    this.decisionMetrics.add(decisionMetricsItem);
    this.unparsed |= decisionMetricsItem.unparsed;
    return this;
  }

  /**
   * Primary and secondary decision metrics. Exactly one entry must have <code>is_primary</code> set
   * to <code>true</code>.
   *
   * @return decisionMetrics
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DECISION_METRICS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems>
      getDecisionMetrics() {
    return decisionMetrics;
  }

  public void setDecisionMetrics(
      List<ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems>
          decisionMetrics) {
    this.decisionMetrics = decisionMetrics;
    if (decisionMetrics != null) {
      for (ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems item :
          decisionMetrics) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ExperimentsUpdateHoldoutV2RequestDataAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Display name of the holdout.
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

  public ExperimentsUpdateHoldoutV2RequestDataAttributes splitByProperties(
      List<ExperimentsCreateExperimentV2RequestDataAttributesSplitByPropertiesItems>
          splitByProperties) {
    this.splitByProperties = splitByProperties;
    if (splitByProperties != null) {
      for (ExperimentsCreateExperimentV2RequestDataAttributesSplitByPropertiesItems item :
          splitByProperties) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public ExperimentsUpdateHoldoutV2RequestDataAttributes addSplitByPropertiesItem(
      ExperimentsCreateExperimentV2RequestDataAttributesSplitByPropertiesItems
          splitByPropertiesItem) {
    if (this.splitByProperties == null) {
      this.splitByProperties = new ArrayList<>();
    }
    this.splitByProperties.add(splitByPropertiesItem);
    this.unparsed |= splitByPropertiesItem.unparsed;
    return this;
  }

  /**
   * Datadog split-by properties. Omit or supply an empty list for warehouse-backed holdouts.
   *
   * @return splitByProperties
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SPLIT_BY_PROPERTIES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<ExperimentsCreateExperimentV2RequestDataAttributesSplitByPropertiesItems>
      getSplitByProperties() {
    return splitByProperties;
  }

  public void setSplitByProperties(
      List<ExperimentsCreateExperimentV2RequestDataAttributesSplitByPropertiesItems>
          splitByProperties) {
    this.splitByProperties = splitByProperties;
    if (splitByProperties != null) {
      for (ExperimentsCreateExperimentV2RequestDataAttributesSplitByPropertiesItems item :
          splitByProperties) {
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
   * @return ExperimentsUpdateHoldoutV2RequestDataAttributes
   */
  @JsonAnySetter
  public ExperimentsUpdateHoldoutV2RequestDataAttributes putAdditionalProperty(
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

  /** Return true if this ExperimentsUpdateHoldoutV2RequestDataAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ExperimentsUpdateHoldoutV2RequestDataAttributes
        experimentsUpdateHoldoutV2RequestDataAttributes =
            (ExperimentsUpdateHoldoutV2RequestDataAttributes) o;
    return Objects.equals(
            this.additionalMetricGroups,
            experimentsUpdateHoldoutV2RequestDataAttributes.additionalMetricGroups)
        && Objects.equals(
            this.decisionMetrics, experimentsUpdateHoldoutV2RequestDataAttributes.decisionMetrics)
        && Objects.equals(this.name, experimentsUpdateHoldoutV2RequestDataAttributes.name)
        && Objects.equals(
            this.splitByProperties,
            experimentsUpdateHoldoutV2RequestDataAttributes.splitByProperties)
        && Objects.equals(
            this.additionalProperties,
            experimentsUpdateHoldoutV2RequestDataAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        additionalMetricGroups, decisionMetrics, name, splitByProperties, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ExperimentsUpdateHoldoutV2RequestDataAttributes {\n");
    sb.append("    additionalMetricGroups: ")
        .append(toIndentedString(additionalMetricGroups))
        .append("\n");
    sb.append("    decisionMetrics: ").append(toIndentedString(decisionMetrics)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    splitByProperties: ").append(toIndentedString(splitByProperties)).append("\n");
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

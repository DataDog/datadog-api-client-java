/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.cloudintegrations.v2.model;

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

/** AWS Metrics Collection config. */
@JsonPropertyOrder({
  AWSMetricsConfig.JSON_PROPERTY_AUTOMUTE_ENABLED,
  AWSMetricsConfig.JSON_PROPERTY_COLLECT_CLOUDWATCH_ALARMS,
  AWSMetricsConfig.JSON_PROPERTY_COLLECT_CUSTOM_METRICS,
  AWSMetricsConfig.JSON_PROPERTY_COLLECT_SERVICE_QUOTAS,
  AWSMetricsConfig.JSON_PROPERTY_ENABLED,
  AWSMetricsConfig.JSON_PROPERTY_METRIC_NAME_FILTERS,
  AWSMetricsConfig.JSON_PROPERTY_NAMESPACE_FILTERS,
  AWSMetricsConfig.JSON_PROPERTY_RESOURCE_TYPE_TAG_FILTERS,
  AWSMetricsConfig.JSON_PROPERTY_TAG_FILTERS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AWSMetricsConfig {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AUTOMUTE_ENABLED = "automute_enabled";
  private Boolean automuteEnabled;

  public static final String JSON_PROPERTY_COLLECT_CLOUDWATCH_ALARMS = "collect_cloudwatch_alarms";
  private Boolean collectCloudwatchAlarms;

  public static final String JSON_PROPERTY_COLLECT_CUSTOM_METRICS = "collect_custom_metrics";
  private Boolean collectCustomMetrics;

  public static final String JSON_PROPERTY_COLLECT_SERVICE_QUOTAS = "collect_service_quotas";
  private Boolean collectServiceQuotas;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_METRIC_NAME_FILTERS = "metric_name_filters";
  private List<AWSMetricNameFilters> metricNameFilters = null;

  public static final String JSON_PROPERTY_NAMESPACE_FILTERS = "namespace_filters";
  private AWSNamespaceFilters namespaceFilters;

  public static final String JSON_PROPERTY_RESOURCE_TYPE_TAG_FILTERS = "resource_type_tag_filters";
  private List<AWSResourceTypeTagFilter> resourceTypeTagFilters = null;

  public static final String JSON_PROPERTY_TAG_FILTERS = "tag_filters";
  private List<AWSNamespaceTagFilter> tagFilters = null;

  public AWSMetricsConfig automuteEnabled(Boolean automuteEnabled) {
    this.automuteEnabled = automuteEnabled;
    return this;
  }

  /**
   * Enable EC2 automute for AWS metrics. Defaults to <code>true</code>.
   *
   * @return automuteEnabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_AUTOMUTE_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getAutomuteEnabled() {
    return automuteEnabled;
  }

  public void setAutomuteEnabled(Boolean automuteEnabled) {
    this.automuteEnabled = automuteEnabled;
  }

  public AWSMetricsConfig collectCloudwatchAlarms(Boolean collectCloudwatchAlarms) {
    this.collectCloudwatchAlarms = collectCloudwatchAlarms;
    return this;
  }

  /**
   * Enable CloudWatch alarms collection. Defaults to <code>false</code>.
   *
   * @return collectCloudwatchAlarms
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COLLECT_CLOUDWATCH_ALARMS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getCollectCloudwatchAlarms() {
    return collectCloudwatchAlarms;
  }

  public void setCollectCloudwatchAlarms(Boolean collectCloudwatchAlarms) {
    this.collectCloudwatchAlarms = collectCloudwatchAlarms;
  }

  public AWSMetricsConfig collectCustomMetrics(Boolean collectCustomMetrics) {
    this.collectCustomMetrics = collectCustomMetrics;
    return this;
  }

  /**
   * Enable custom metrics collection. Defaults to <code>false</code>.
   *
   * @return collectCustomMetrics
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COLLECT_CUSTOM_METRICS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getCollectCustomMetrics() {
    return collectCustomMetrics;
  }

  public void setCollectCustomMetrics(Boolean collectCustomMetrics) {
    this.collectCustomMetrics = collectCustomMetrics;
  }

  public AWSMetricsConfig collectServiceQuotas(Boolean collectServiceQuotas) {
    this.collectServiceQuotas = collectServiceQuotas;
    return this;
  }

  /**
   * Enable Service Quotas collection. Defaults to <code>false</code>.
   *
   * @return collectServiceQuotas
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COLLECT_SERVICE_QUOTAS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getCollectServiceQuotas() {
    return collectServiceQuotas;
  }

  public void setCollectServiceQuotas(Boolean collectServiceQuotas) {
    this.collectServiceQuotas = collectServiceQuotas;
  }

  public AWSMetricsConfig enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Enable AWS metrics collection. Defaults to <code>true</code>.
   *
   * @return enabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getEnabled() {
    return enabled;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  public AWSMetricsConfig metricNameFilters(List<AWSMetricNameFilters> metricNameFilters) {
    this.metricNameFilters = metricNameFilters;
    if (metricNameFilters != null) {
      for (AWSMetricNameFilters item : metricNameFilters) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public AWSMetricsConfig addMetricNameFiltersItem(AWSMetricNameFilters metricNameFiltersItem) {
    if (this.metricNameFilters == null) {
      this.metricNameFilters = new ArrayList<>();
    }
    this.metricNameFilters.add(metricNameFiltersItem);
    this.unparsed |= metricNameFiltersItem.unparsed;
    return this;
  }

  /**
   * AWS CloudWatch metric name filters. Each filter applies to a single namespace. Exactly one of
   * <code>include_only</code> or <code>exclude_only</code> must be set on each filter.
   *
   * @return metricNameFilters
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_METRIC_NAME_FILTERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<AWSMetricNameFilters> getMetricNameFilters() {
    return metricNameFilters;
  }

  public void setMetricNameFilters(List<AWSMetricNameFilters> metricNameFilters) {
    this.metricNameFilters = metricNameFilters;
    if (metricNameFilters != null) {
      for (AWSMetricNameFilters item : metricNameFilters) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public AWSMetricsConfig namespaceFilters(AWSNamespaceFilters namespaceFilters) {
    this.namespaceFilters = namespaceFilters;
    this.unparsed |= namespaceFilters.unparsed;
    return this;
  }

  /**
   * AWS Metrics namespace filters. Defaults to <code>exclude_only</code>.
   *
   * @return namespaceFilters
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAMESPACE_FILTERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AWSNamespaceFilters getNamespaceFilters() {
    return namespaceFilters;
  }

  public void setNamespaceFilters(AWSNamespaceFilters namespaceFilters) {
    this.namespaceFilters = namespaceFilters;
    if (namespaceFilters != null) {
      this.unparsed |= namespaceFilters.unparsed;
    }
  }

  public AWSMetricsConfig resourceTypeTagFilters(
      List<AWSResourceTypeTagFilter> resourceTypeTagFilters) {
    this.resourceTypeTagFilters = resourceTypeTagFilters;
    if (resourceTypeTagFilters != null) {
      for (AWSResourceTypeTagFilter item : resourceTypeTagFilters) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public AWSMetricsConfig addResourceTypeTagFiltersItem(
      AWSResourceTypeTagFilter resourceTypeTagFiltersItem) {
    if (this.resourceTypeTagFilters == null) {
      this.resourceTypeTagFilters = new ArrayList<>();
    }
    this.resourceTypeTagFilters.add(resourceTypeTagFiltersItem);
    this.unparsed |= resourceTypeTagFiltersItem.unparsed;
    return this;
  }

  /**
   * AWS Metrics collection resource type tag filters list. Defaults to <code>[]</code>.
   *
   * @return resourceTypeTagFilters
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RESOURCE_TYPE_TAG_FILTERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<AWSResourceTypeTagFilter> getResourceTypeTagFilters() {
    return resourceTypeTagFilters;
  }

  public void setResourceTypeTagFilters(List<AWSResourceTypeTagFilter> resourceTypeTagFilters) {
    this.resourceTypeTagFilters = resourceTypeTagFilters;
    if (resourceTypeTagFilters != null) {
      for (AWSResourceTypeTagFilter item : resourceTypeTagFilters) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public AWSMetricsConfig tagFilters(List<AWSNamespaceTagFilter> tagFilters) {
    this.tagFilters = tagFilters;
    if (tagFilters != null) {
      for (AWSNamespaceTagFilter item : tagFilters) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public AWSMetricsConfig addTagFiltersItem(AWSNamespaceTagFilter tagFiltersItem) {
    if (this.tagFilters == null) {
      this.tagFilters = new ArrayList<>();
    }
    this.tagFilters.add(tagFiltersItem);
    this.unparsed |= tagFiltersItem.unparsed;
    return this;
  }

  /**
   * AWS Metrics collection tag filters list. Defaults to <code>[]</code>. Deprecated in favor of
   * <code>resource_type_tag_filters</code>. The two fields are mutually exclusive on an account.
   *
   * @return tagFilters
   * @deprecated
   */
  @Deprecated
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TAG_FILTERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<AWSNamespaceTagFilter> getTagFilters() {
    return tagFilters;
  }

  @Deprecated
  public void setTagFilters(List<AWSNamespaceTagFilter> tagFilters) {
    this.tagFilters = tagFilters;
    if (tagFilters != null) {
      for (AWSNamespaceTagFilter item : tagFilters) {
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
   * @return AWSMetricsConfig
   */
  @JsonAnySetter
  public AWSMetricsConfig putAdditionalProperty(String key, Object value) {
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

  /** Return true if this AWSMetricsConfig object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AWSMetricsConfig awsMetricsConfig = (AWSMetricsConfig) o;
    return Objects.equals(this.automuteEnabled, awsMetricsConfig.automuteEnabled)
        && Objects.equals(this.collectCloudwatchAlarms, awsMetricsConfig.collectCloudwatchAlarms)
        && Objects.equals(this.collectCustomMetrics, awsMetricsConfig.collectCustomMetrics)
        && Objects.equals(this.collectServiceQuotas, awsMetricsConfig.collectServiceQuotas)
        && Objects.equals(this.enabled, awsMetricsConfig.enabled)
        && Objects.equals(this.metricNameFilters, awsMetricsConfig.metricNameFilters)
        && Objects.equals(this.namespaceFilters, awsMetricsConfig.namespaceFilters)
        && Objects.equals(this.resourceTypeTagFilters, awsMetricsConfig.resourceTypeTagFilters)
        && Objects.equals(this.tagFilters, awsMetricsConfig.tagFilters)
        && Objects.equals(this.additionalProperties, awsMetricsConfig.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        automuteEnabled,
        collectCloudwatchAlarms,
        collectCustomMetrics,
        collectServiceQuotas,
        enabled,
        metricNameFilters,
        namespaceFilters,
        resourceTypeTagFilters,
        tagFilters,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AWSMetricsConfig {\n");
    sb.append("    automuteEnabled: ").append(toIndentedString(automuteEnabled)).append("\n");
    sb.append("    collectCloudwatchAlarms: ")
        .append(toIndentedString(collectCloudwatchAlarms))
        .append("\n");
    sb.append("    collectCustomMetrics: ")
        .append(toIndentedString(collectCustomMetrics))
        .append("\n");
    sb.append("    collectServiceQuotas: ")
        .append(toIndentedString(collectServiceQuotas))
        .append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    metricNameFilters: ").append(toIndentedString(metricNameFilters)).append("\n");
    sb.append("    namespaceFilters: ").append(toIndentedString(namespaceFilters)).append("\n");
    sb.append("    resourceTypeTagFilters: ")
        .append(toIndentedString(resourceTypeTagFilters))
        .append("\n");
    sb.append("    tagFilters: ").append(toIndentedString(tagFilters)).append("\n");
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

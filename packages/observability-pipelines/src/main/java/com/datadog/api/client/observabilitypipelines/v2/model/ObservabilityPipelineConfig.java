/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.observabilitypipelines.v2.model;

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

/** Specifies the pipeline's configuration, including its sources, processors, and destinations. */
@JsonPropertyOrder({
  ObservabilityPipelineConfig.JSON_PROPERTY_ANOMALY_DETECTION,
  ObservabilityPipelineConfig.JSON_PROPERTY_DESTINATIONS,
  ObservabilityPipelineConfig.JSON_PROPERTY_END_TO_END_ACKNOWLEDGEMENTS,
  ObservabilityPipelineConfig.JSON_PROPERTY_PIPELINE_TYPE,
  ObservabilityPipelineConfig.JSON_PROPERTY_PROCESSOR_GROUPS,
  ObservabilityPipelineConfig.JSON_PROPERTY_PROCESSORS,
  ObservabilityPipelineConfig.JSON_PROPERTY_SOURCES,
  ObservabilityPipelineConfig.JSON_PROPERTY_UI_METADATA,
  ObservabilityPipelineConfig.JSON_PROPERTY_USE_LEGACY_SEARCH_SYNTAX
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ObservabilityPipelineConfig {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ANOMALY_DETECTION = "anomaly_detection";
  private ObservabilityPipelineAnomalyDetection anomalyDetection;

  public static final String JSON_PROPERTY_DESTINATIONS = "destinations";
  private List<ObservabilityPipelineConfigDestinationItem> destinations = new ArrayList<>();

  public static final String JSON_PROPERTY_END_TO_END_ACKNOWLEDGEMENTS =
      "end_to_end_acknowledgements";
  private Boolean endToEndAcknowledgements;

  public static final String JSON_PROPERTY_PIPELINE_TYPE = "pipeline_type";
  private ObservabilityPipelineConfigPipelineType pipelineType =
      ObservabilityPipelineConfigPipelineType.LOGS;

  public static final String JSON_PROPERTY_PROCESSOR_GROUPS = "processor_groups";
  private List<ObservabilityPipelineConfigProcessorGroup> processorGroups = null;

  public static final String JSON_PROPERTY_PROCESSORS = "processors";
  private List<ObservabilityPipelineConfigProcessorGroup> processors = null;

  public static final String JSON_PROPERTY_SOURCES = "sources";
  private List<ObservabilityPipelineConfigSourceItem> sources = new ArrayList<>();

  public static final String JSON_PROPERTY_UI_METADATA = "ui_metadata";
  private String uiMetadata;

  public static final String JSON_PROPERTY_USE_LEGACY_SEARCH_SYNTAX = "use_legacy_search_syntax";
  private Boolean useLegacySearchSyntax;

  public ObservabilityPipelineConfig() {}

  @JsonCreator
  public ObservabilityPipelineConfig(
      @JsonProperty(required = true, value = JSON_PROPERTY_DESTINATIONS)
          List<ObservabilityPipelineConfigDestinationItem> destinations,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCES)
          List<ObservabilityPipelineConfigSourceItem> sources) {
    this.destinations = destinations;
    for (ObservabilityPipelineConfigDestinationItem item : destinations) {
      this.unparsed |= item.unparsed;
    }
    this.sources = sources;
    for (ObservabilityPipelineConfigSourceItem item : sources) {
      this.unparsed |= item.unparsed;
    }
  }

  public ObservabilityPipelineConfig anomalyDetection(
      ObservabilityPipelineAnomalyDetection anomalyDetection) {
    this.anomalyDetection = anomalyDetection;
    this.unparsed |= anomalyDetection.unparsed;
    return this;
  }

  /**
   * Anomaly detection settings for the pipeline. Only applies to <code>logs</code> pipelines.
   * Requires Observability Pipelines Worker 2.25 or later.
   *
   * @return anomalyDetection
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ANOMALY_DETECTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ObservabilityPipelineAnomalyDetection getAnomalyDetection() {
    return anomalyDetection;
  }

  public void setAnomalyDetection(ObservabilityPipelineAnomalyDetection anomalyDetection) {
    this.anomalyDetection = anomalyDetection;
    if (anomalyDetection != null) {
      this.unparsed |= anomalyDetection.unparsed;
    }
  }

  public ObservabilityPipelineConfig destinations(
      List<ObservabilityPipelineConfigDestinationItem> destinations) {
    this.destinations = destinations;
    for (ObservabilityPipelineConfigDestinationItem item : destinations) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public ObservabilityPipelineConfig addDestinationsItem(
      ObservabilityPipelineConfigDestinationItem destinationsItem) {
    this.destinations.add(destinationsItem);
    this.unparsed |= destinationsItem.unparsed;
    return this;
  }

  /**
   * A list of destination components where processed logs are sent.
   *
   * @return destinations
   */
  @JsonProperty(JSON_PROPERTY_DESTINATIONS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<ObservabilityPipelineConfigDestinationItem> getDestinations() {
    return destinations;
  }

  public void setDestinations(List<ObservabilityPipelineConfigDestinationItem> destinations) {
    this.destinations = destinations;
    if (destinations != null) {
      for (ObservabilityPipelineConfigDestinationItem item : destinations) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ObservabilityPipelineConfig endToEndAcknowledgements(Boolean endToEndAcknowledgements) {
    this.endToEndAcknowledgements = endToEndAcknowledgements;
    return this;
  }

  /**
   * Set to <code>true</code> to enable end-to-end acknowledgments for the pipeline. Requires
   * Observability Pipelines Worker 2.14 or later.
   *
   * @return endToEndAcknowledgements
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_END_TO_END_ACKNOWLEDGEMENTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getEndToEndAcknowledgements() {
    return endToEndAcknowledgements;
  }

  public void setEndToEndAcknowledgements(Boolean endToEndAcknowledgements) {
    this.endToEndAcknowledgements = endToEndAcknowledgements;
  }

  public ObservabilityPipelineConfig pipelineType(
      ObservabilityPipelineConfigPipelineType pipelineType) {
    this.pipelineType = pipelineType;
    this.unparsed |= !pipelineType.isValid();
    return this;
  }

  /**
   * The type of data being ingested. Defaults to <code>logs</code> if not specified.
   *
   * @return pipelineType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PIPELINE_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ObservabilityPipelineConfigPipelineType getPipelineType() {
    return pipelineType;
  }

  public void setPipelineType(ObservabilityPipelineConfigPipelineType pipelineType) {
    if (!pipelineType.isValid()) {
      this.unparsed = true;
    }
    this.pipelineType = pipelineType;
  }

  public ObservabilityPipelineConfig processorGroups(
      List<ObservabilityPipelineConfigProcessorGroup> processorGroups) {
    this.processorGroups = processorGroups;
    if (processorGroups != null) {
      for (ObservabilityPipelineConfigProcessorGroup item : processorGroups) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public ObservabilityPipelineConfig addProcessorGroupsItem(
      ObservabilityPipelineConfigProcessorGroup processorGroupsItem) {
    if (this.processorGroups == null) {
      this.processorGroups = new ArrayList<>();
    }
    this.processorGroups.add(processorGroupsItem);
    this.unparsed |= processorGroupsItem.unparsed;
    return this;
  }

  /**
   * A list of processor groups that transform or enrich log data.
   *
   * @return processorGroups
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PROCESSOR_GROUPS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<ObservabilityPipelineConfigProcessorGroup> getProcessorGroups() {
    return processorGroups;
  }

  public void setProcessorGroups(List<ObservabilityPipelineConfigProcessorGroup> processorGroups) {
    this.processorGroups = processorGroups;
    if (processorGroups != null) {
      for (ObservabilityPipelineConfigProcessorGroup item : processorGroups) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ObservabilityPipelineConfig processors(
      List<ObservabilityPipelineConfigProcessorGroup> processors) {
    this.processors = processors;
    if (processors != null) {
      for (ObservabilityPipelineConfigProcessorGroup item : processors) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public ObservabilityPipelineConfig addProcessorsItem(
      ObservabilityPipelineConfigProcessorGroup processorsItem) {
    if (this.processors == null) {
      this.processors = new ArrayList<>();
    }
    this.processors.add(processorsItem);
    this.unparsed |= processorsItem.unparsed;
    return this;
  }

  /**
   * A list of processor groups that transform or enrich log data.
   *
   * <p><strong>Deprecated:</strong> This field is deprecated, you should now use the
   * processor_groups field.
   *
   * @return processors
   * @deprecated
   */
  @Deprecated
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PROCESSORS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<ObservabilityPipelineConfigProcessorGroup> getProcessors() {
    return processors;
  }

  @Deprecated
  public void setProcessors(List<ObservabilityPipelineConfigProcessorGroup> processors) {
    this.processors = processors;
    if (processors != null) {
      for (ObservabilityPipelineConfigProcessorGroup item : processors) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ObservabilityPipelineConfig sources(List<ObservabilityPipelineConfigSourceItem> sources) {
    this.sources = sources;
    for (ObservabilityPipelineConfigSourceItem item : sources) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public ObservabilityPipelineConfig addSourcesItem(
      ObservabilityPipelineConfigSourceItem sourcesItem) {
    this.sources.add(sourcesItem);
    this.unparsed |= sourcesItem.unparsed;
    return this;
  }

  /**
   * A list of configured data sources for the pipeline.
   *
   * @return sources
   */
  @JsonProperty(JSON_PROPERTY_SOURCES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<ObservabilityPipelineConfigSourceItem> getSources() {
    return sources;
  }

  public void setSources(List<ObservabilityPipelineConfigSourceItem> sources) {
    this.sources = sources;
    if (sources != null) {
      for (ObservabilityPipelineConfigSourceItem item : sources) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ObservabilityPipelineConfig uiMetadata(String uiMetadata) {
    this.uiMetadata = uiMetadata;
    return this;
  }

  /**
   * Optional base64-encoded metadata used for UI rendering. Treat this value as opaque and do not
   * edit it manually. Preserve the exact value returned by the API when updating a pipeline. Omit
   * it to remove the UI rendering hints. The decoded JSON object must not exceed 10,240 bytes.
   * Invalid metadata is discarded without rejecting an otherwise valid pipeline.
   *
   * @return uiMetadata
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UI_METADATA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getUiMetadata() {
    return uiMetadata;
  }

  public void setUiMetadata(String uiMetadata) {
    this.uiMetadata = uiMetadata;
  }

  public ObservabilityPipelineConfig useLegacySearchSyntax(Boolean useLegacySearchSyntax) {
    this.useLegacySearchSyntax = useLegacySearchSyntax;
    return this;
  }

  /**
   * Set to <code>true</code> to continue using the legacy search syntax while migrating filter
   * queries. After migrating all queries to the new syntax, set to <code>false</code>. The legacy
   * syntax is deprecated and will eventually be removed. Requires Observability Pipelines Worker
   * 2.11 or later. Only applies to <code>logs</code> pipelines. This field is ignored for <code>
   * metrics</code> and <code>traces</code> pipelines. See <a
   * href="https://docs.datadoghq.com/observability_pipelines/guide/upgrade_your_filter_queries_to_the_new_search_syntax/">Upgrade
   * Your Filter Queries to the New Search Syntax</a> for more information.
   *
   * @return useLegacySearchSyntax
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_USE_LEGACY_SEARCH_SYNTAX)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getUseLegacySearchSyntax() {
    return useLegacySearchSyntax;
  }

  public void setUseLegacySearchSyntax(Boolean useLegacySearchSyntax) {
    this.useLegacySearchSyntax = useLegacySearchSyntax;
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
   * @return ObservabilityPipelineConfig
   */
  @JsonAnySetter
  public ObservabilityPipelineConfig putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ObservabilityPipelineConfig object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ObservabilityPipelineConfig observabilityPipelineConfig = (ObservabilityPipelineConfig) o;
    return Objects.equals(this.anomalyDetection, observabilityPipelineConfig.anomalyDetection)
        && Objects.equals(this.destinations, observabilityPipelineConfig.destinations)
        && Objects.equals(
            this.endToEndAcknowledgements, observabilityPipelineConfig.endToEndAcknowledgements)
        && Objects.equals(this.pipelineType, observabilityPipelineConfig.pipelineType)
        && Objects.equals(this.processorGroups, observabilityPipelineConfig.processorGroups)
        && Objects.equals(this.processors, observabilityPipelineConfig.processors)
        && Objects.equals(this.sources, observabilityPipelineConfig.sources)
        && Objects.equals(this.uiMetadata, observabilityPipelineConfig.uiMetadata)
        && Objects.equals(
            this.useLegacySearchSyntax, observabilityPipelineConfig.useLegacySearchSyntax)
        && Objects.equals(
            this.additionalProperties, observabilityPipelineConfig.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        anomalyDetection,
        destinations,
        endToEndAcknowledgements,
        pipelineType,
        processorGroups,
        processors,
        sources,
        uiMetadata,
        useLegacySearchSyntax,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ObservabilityPipelineConfig {\n");
    sb.append("    anomalyDetection: ").append(toIndentedString(anomalyDetection)).append("\n");
    sb.append("    destinations: ").append(toIndentedString(destinations)).append("\n");
    sb.append("    endToEndAcknowledgements: ")
        .append(toIndentedString(endToEndAcknowledgements))
        .append("\n");
    sb.append("    pipelineType: ").append(toIndentedString(pipelineType)).append("\n");
    sb.append("    processorGroups: ").append(toIndentedString(processorGroups)).append("\n");
    sb.append("    processors: ").append(toIndentedString(processors)).append("\n");
    sb.append("    sources: ").append(toIndentedString(sources)).append("\n");
    sb.append("    uiMetadata: ").append(toIndentedString(uiMetadata)).append("\n");
    sb.append("    useLegacySearchSyntax: ")
        .append(toIndentedString(useLegacySearchSyntax))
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

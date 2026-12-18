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
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.openapitools.jackson.nullable.JsonNullable;

/** Attributes of a holdout record. */
@JsonPropertyOrder({
  ExperimentsHoldoutV2DTODataAttributes.JSON_PROPERTY_ANALYSIS_END,
  ExperimentsHoldoutV2DTODataAttributes.JSON_PROPERTY_ANALYSIS_START,
  ExperimentsHoldoutV2DTODataAttributes.JSON_PROPERTY_CONFIGURATION,
  ExperimentsHoldoutV2DTODataAttributes.JSON_PROPERTY_EXPERIMENT_INCLUSION_END,
  ExperimentsHoldoutV2DTODataAttributes.JSON_PROPERTY_EXPERIMENT_INCLUSION_START,
  ExperimentsHoldoutV2DTODataAttributes.JSON_PROPERTY_EXPOSURE_SQL_MODEL_ID,
  ExperimentsHoldoutV2DTODataAttributes.JSON_PROPERTY_HOLDOUT_TYPE,
  ExperimentsHoldoutV2DTODataAttributes.JSON_PROPERTY_KEY,
  ExperimentsHoldoutV2DTODataAttributes.JSON_PROPERTY_NAME,
  ExperimentsHoldoutV2DTODataAttributes.JSON_PROPERTY_STATE,
  ExperimentsHoldoutV2DTODataAttributes.JSON_PROPERTY_STATUS_QUO_WEIGHT,
  ExperimentsHoldoutV2DTODataAttributes.JSON_PROPERTY_SUBJECT_TYPE_ID,
  ExperimentsHoldoutV2DTODataAttributes.JSON_PROPERTY_TRAFFIC_ALLOCATION,
  ExperimentsHoldoutV2DTODataAttributes.JSON_PROPERTY_USES_DATADOG_FEATURE_FLAGS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ExperimentsHoldoutV2DTODataAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ANALYSIS_END = "analysis_end";
  private OffsetDateTime analysisEnd;

  public static final String JSON_PROPERTY_ANALYSIS_START = "analysis_start";
  private OffsetDateTime analysisStart;

  public static final String JSON_PROPERTY_CONFIGURATION = "configuration";
  private ExperimentsHoldoutConfigurationV2 configuration;

  public static final String JSON_PROPERTY_EXPERIMENT_INCLUSION_END = "experiment_inclusion_end";
  private OffsetDateTime experimentInclusionEnd;

  public static final String JSON_PROPERTY_EXPERIMENT_INCLUSION_START =
      "experiment_inclusion_start";
  private OffsetDateTime experimentInclusionStart;

  public static final String JSON_PROPERTY_EXPOSURE_SQL_MODEL_ID = "exposure_sql_model_id";
  private JsonNullable<UUID> exposureSqlModelId = JsonNullable.<UUID>undefined();

  public static final String JSON_PROPERTY_HOLDOUT_TYPE = "holdout_type";
  private JsonNullable<ExperimentsExperimentHoldoutV2DTODataAttributesHoldoutType> holdoutType =
      JsonNullable.<ExperimentsExperimentHoldoutV2DTODataAttributesHoldoutType>undefined();

  public static final String JSON_PROPERTY_KEY = "key";
  private String key;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_STATE = "state";
  private ExperimentsHoldoutV2DTODataAttributesState state;

  public static final String JSON_PROPERTY_STATUS_QUO_WEIGHT = "status_quo_weight";
  private Double statusQuoWeight;

  public static final String JSON_PROPERTY_SUBJECT_TYPE_ID = "subject_type_id";
  private UUID subjectTypeId;

  public static final String JSON_PROPERTY_TRAFFIC_ALLOCATION = "traffic_allocation";
  private Double trafficAllocation;

  public static final String JSON_PROPERTY_USES_DATADOG_FEATURE_FLAGS =
      "uses_datadog_feature_flags";
  private Boolean usesDatadogFeatureFlags;

  public ExperimentsHoldoutV2DTODataAttributes analysisEnd(OffsetDateTime analysisEnd) {
    this.analysisEnd = analysisEnd;
    return this;
  }

  /**
   * End of the holdout analysis window.
   *
   * @return analysisEnd
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ANALYSIS_END)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getAnalysisEnd() {
    return analysisEnd;
  }

  public void setAnalysisEnd(OffsetDateTime analysisEnd) {
    this.analysisEnd = analysisEnd;
  }

  public ExperimentsHoldoutV2DTODataAttributes analysisStart(OffsetDateTime analysisStart) {
    this.analysisStart = analysisStart;
    return this;
  }

  /**
   * Start of the holdout analysis window.
   *
   * @return analysisStart
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ANALYSIS_START)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getAnalysisStart() {
    return analysisStart;
  }

  public void setAnalysisStart(OffsetDateTime analysisStart) {
    this.analysisStart = analysisStart;
  }

  public ExperimentsHoldoutV2DTODataAttributes configuration(
      ExperimentsHoldoutConfigurationV2 configuration) {
    this.configuration = configuration;
    this.unparsed |= configuration.unparsed;
    return this;
  }

  /**
   * Writable metric groups and split properties returned when <code>include=configuration</code> is
   * requested.
   *
   * @return configuration
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONFIGURATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ExperimentsHoldoutConfigurationV2 getConfiguration() {
    return configuration;
  }

  public void setConfiguration(ExperimentsHoldoutConfigurationV2 configuration) {
    this.configuration = configuration;
    if (configuration != null) {
      this.unparsed |= configuration.unparsed;
    }
  }

  public ExperimentsHoldoutV2DTODataAttributes experimentInclusionEnd(
      OffsetDateTime experimentInclusionEnd) {
    this.experimentInclusionEnd = experimentInclusionEnd;
    return this;
  }

  /**
   * End of the experiment inclusion window.
   *
   * @return experimentInclusionEnd
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXPERIMENT_INCLUSION_END)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getExperimentInclusionEnd() {
    return experimentInclusionEnd;
  }

  public void setExperimentInclusionEnd(OffsetDateTime experimentInclusionEnd) {
    this.experimentInclusionEnd = experimentInclusionEnd;
  }

  public ExperimentsHoldoutV2DTODataAttributes experimentInclusionStart(
      OffsetDateTime experimentInclusionStart) {
    this.experimentInclusionStart = experimentInclusionStart;
    return this;
  }

  /**
   * Start of the experiment inclusion window.
   *
   * @return experimentInclusionStart
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXPERIMENT_INCLUSION_START)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getExperimentInclusionStart() {
    return experimentInclusionStart;
  }

  public void setExperimentInclusionStart(OffsetDateTime experimentInclusionStart) {
    this.experimentInclusionStart = experimentInclusionStart;
  }

  public ExperimentsHoldoutV2DTODataAttributes exposureSqlModelId(UUID exposureSqlModelId) {
    this.exposureSqlModelId = JsonNullable.<UUID>of(exposureSqlModelId);
    return this;
  }

  /**
   * Exposure SQL model UUID for warehouse-backed holdouts. Null for Datadog-logged holdouts.
   *
   * @return exposureSqlModelId
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public UUID getExposureSqlModelId() {
    return exposureSqlModelId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_EXPOSURE_SQL_MODEL_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<UUID> getExposureSqlModelId_JsonNullable() {
    return exposureSqlModelId;
  }

  @JsonProperty(JSON_PROPERTY_EXPOSURE_SQL_MODEL_ID)
  public void setExposureSqlModelId_JsonNullable(JsonNullable<UUID> exposureSqlModelId) {
    this.exposureSqlModelId = exposureSqlModelId;
  }

  public void setExposureSqlModelId(UUID exposureSqlModelId) {
    this.exposureSqlModelId = JsonNullable.<UUID>of(exposureSqlModelId);
  }

  public ExperimentsHoldoutV2DTODataAttributes holdoutType(
      ExperimentsExperimentHoldoutV2DTODataAttributesHoldoutType holdoutType) {
    this.holdoutType =
        JsonNullable.<ExperimentsExperimentHoldoutV2DTODataAttributesHoldoutType>of(holdoutType);
    return this;
  }

  /**
   * How Datadog serves a MANAGED holdout. GLOBAL holdouts apply to every eligible experiment of a
   * subject type. SELECTIVE holdouts apply only to the experiments attached to them. Null for
   * EXTERNAL holdouts.
   *
   * @return holdoutType
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public ExperimentsExperimentHoldoutV2DTODataAttributesHoldoutType getHoldoutType() {
    return holdoutType.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_HOLDOUT_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<ExperimentsExperimentHoldoutV2DTODataAttributesHoldoutType>
      getHoldoutType_JsonNullable() {
    return holdoutType;
  }

  @JsonProperty(JSON_PROPERTY_HOLDOUT_TYPE)
  public void setHoldoutType_JsonNullable(
      JsonNullable<ExperimentsExperimentHoldoutV2DTODataAttributesHoldoutType> holdoutType) {
    this.holdoutType = holdoutType;
  }

  public void setHoldoutType(
      ExperimentsExperimentHoldoutV2DTODataAttributesHoldoutType holdoutType) {
    if (!holdoutType.isValid()) {
      this.unparsed = true;
    }
    this.holdoutType =
        JsonNullable.<ExperimentsExperimentHoldoutV2DTODataAttributesHoldoutType>of(holdoutType);
  }

  public ExperimentsHoldoutV2DTODataAttributes key(String key) {
    this.key = key;
    return this;
  }

  /**
   * Unique key of the holdout.
   *
   * @return key
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_KEY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getKey() {
    return key;
  }

  public void setKey(String key) {
    this.key = key;
  }

  public ExperimentsHoldoutV2DTODataAttributes name(String name) {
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

  public ExperimentsHoldoutV2DTODataAttributes state(
      ExperimentsHoldoutV2DTODataAttributesState state) {
    this.state = state;
    this.unparsed |= !state.isValid();
    return this;
  }

  /**
   * Lifecycle phase of the holdout.
   *
   * @return state
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ExperimentsHoldoutV2DTODataAttributesState getState() {
    return state;
  }

  public void setState(ExperimentsHoldoutV2DTODataAttributesState state) {
    if (!state.isValid()) {
      this.unparsed = true;
    }
    this.state = state;
  }

  public ExperimentsHoldoutV2DTODataAttributes statusQuoWeight(Double statusQuoWeight) {
    this.statusQuoWeight = statusQuoWeight;
    return this;
  }

  /**
   * Read-only after creation. Fraction of traffic in the status quo variant of an <code>EXTERNAL
   * </code> holdout. Returned only when <code>include=configuration</code> is requested.
   *
   * @return statusQuoWeight
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS_QUO_WEIGHT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getStatusQuoWeight() {
    return statusQuoWeight;
  }

  public void setStatusQuoWeight(Double statusQuoWeight) {
    this.statusQuoWeight = statusQuoWeight;
  }

  public ExperimentsHoldoutV2DTODataAttributes subjectTypeId(UUID subjectTypeId) {
    this.subjectTypeId = subjectTypeId;
    return this;
  }

  /**
   * UUID of the holdout's subject type.
   *
   * @return subjectTypeId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SUBJECT_TYPE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getSubjectTypeId() {
    return subjectTypeId;
  }

  public void setSubjectTypeId(UUID subjectTypeId) {
    this.subjectTypeId = subjectTypeId;
  }

  public ExperimentsHoldoutV2DTODataAttributes trafficAllocation(Double trafficAllocation) {
    this.trafficAllocation = trafficAllocation;
    return this;
  }

  /**
   * Fraction of eligible subjects enrolled in the holdout, from 0 to 1.
   *
   * @return trafficAllocation
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TRAFFIC_ALLOCATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getTrafficAllocation() {
    return trafficAllocation;
  }

  public void setTrafficAllocation(Double trafficAllocation) {
    this.trafficAllocation = trafficAllocation;
  }

  public ExperimentsHoldoutV2DTODataAttributes usesDatadogFeatureFlags(
      Boolean usesDatadogFeatureFlags) {
    this.usesDatadogFeatureFlags = usesDatadogFeatureFlags;
    return this;
  }

  /**
   * Whether Datadog serves this holdout through its feature flags. When false, your flagging system
   * serves the holdout and Datadog analyzes its exposures.
   *
   * @return usesDatadogFeatureFlags
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_USES_DATADOG_FEATURE_FLAGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getUsesDatadogFeatureFlags() {
    return usesDatadogFeatureFlags;
  }

  public void setUsesDatadogFeatureFlags(Boolean usesDatadogFeatureFlags) {
    this.usesDatadogFeatureFlags = usesDatadogFeatureFlags;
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
   * @return ExperimentsHoldoutV2DTODataAttributes
   */
  @JsonAnySetter
  public ExperimentsHoldoutV2DTODataAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ExperimentsHoldoutV2DTODataAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ExperimentsHoldoutV2DTODataAttributes experimentsHoldoutV2DtoDataAttributes =
        (ExperimentsHoldoutV2DTODataAttributes) o;
    return Objects.equals(this.analysisEnd, experimentsHoldoutV2DtoDataAttributes.analysisEnd)
        && Objects.equals(this.analysisStart, experimentsHoldoutV2DtoDataAttributes.analysisStart)
        && Objects.equals(this.configuration, experimentsHoldoutV2DtoDataAttributes.configuration)
        && Objects.equals(
            this.experimentInclusionEnd,
            experimentsHoldoutV2DtoDataAttributes.experimentInclusionEnd)
        && Objects.equals(
            this.experimentInclusionStart,
            experimentsHoldoutV2DtoDataAttributes.experimentInclusionStart)
        && Objects.equals(
            this.exposureSqlModelId, experimentsHoldoutV2DtoDataAttributes.exposureSqlModelId)
        && Objects.equals(this.holdoutType, experimentsHoldoutV2DtoDataAttributes.holdoutType)
        && Objects.equals(this.key, experimentsHoldoutV2DtoDataAttributes.key)
        && Objects.equals(this.name, experimentsHoldoutV2DtoDataAttributes.name)
        && Objects.equals(this.state, experimentsHoldoutV2DtoDataAttributes.state)
        && Objects.equals(
            this.statusQuoWeight, experimentsHoldoutV2DtoDataAttributes.statusQuoWeight)
        && Objects.equals(this.subjectTypeId, experimentsHoldoutV2DtoDataAttributes.subjectTypeId)
        && Objects.equals(
            this.trafficAllocation, experimentsHoldoutV2DtoDataAttributes.trafficAllocation)
        && Objects.equals(
            this.usesDatadogFeatureFlags,
            experimentsHoldoutV2DtoDataAttributes.usesDatadogFeatureFlags)
        && Objects.equals(
            this.additionalProperties, experimentsHoldoutV2DtoDataAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        analysisEnd,
        analysisStart,
        configuration,
        experimentInclusionEnd,
        experimentInclusionStart,
        exposureSqlModelId,
        holdoutType,
        key,
        name,
        state,
        statusQuoWeight,
        subjectTypeId,
        trafficAllocation,
        usesDatadogFeatureFlags,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ExperimentsHoldoutV2DTODataAttributes {\n");
    sb.append("    analysisEnd: ").append(toIndentedString(analysisEnd)).append("\n");
    sb.append("    analysisStart: ").append(toIndentedString(analysisStart)).append("\n");
    sb.append("    configuration: ").append(toIndentedString(configuration)).append("\n");
    sb.append("    experimentInclusionEnd: ")
        .append(toIndentedString(experimentInclusionEnd))
        .append("\n");
    sb.append("    experimentInclusionStart: ")
        .append(toIndentedString(experimentInclusionStart))
        .append("\n");
    sb.append("    exposureSqlModelId: ").append(toIndentedString(exposureSqlModelId)).append("\n");
    sb.append("    holdoutType: ").append(toIndentedString(holdoutType)).append("\n");
    sb.append("    key: ").append(toIndentedString(key)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    statusQuoWeight: ").append(toIndentedString(statusQuoWeight)).append("\n");
    sb.append("    subjectTypeId: ").append(toIndentedString(subjectTypeId)).append("\n");
    sb.append("    trafficAllocation: ").append(toIndentedString(trafficAllocation)).append("\n");
    sb.append("    usesDatadogFeatureFlags: ")
        .append(toIndentedString(usesDatadogFeatureFlags))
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

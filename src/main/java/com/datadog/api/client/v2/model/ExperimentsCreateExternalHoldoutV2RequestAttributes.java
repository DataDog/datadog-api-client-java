/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/** Attributes for creating an external holdout served by your own flagging system. */
@JsonPropertyOrder({
  ExperimentsCreateExternalHoldoutV2RequestAttributes.JSON_PROPERTY_ANALYSIS_END,
  ExperimentsCreateExternalHoldoutV2RequestAttributes.JSON_PROPERTY_ANALYSIS_PLAN,
  ExperimentsCreateExternalHoldoutV2RequestAttributes.JSON_PROPERTY_ANALYSIS_START,
  ExperimentsCreateExternalHoldoutV2RequestAttributes.JSON_PROPERTY_COVERED_EXPERIMENT_IDS,
  ExperimentsCreateExternalHoldoutV2RequestAttributes.JSON_PROPERTY_DECISION_METRICS,
  ExperimentsCreateExternalHoldoutV2RequestAttributes.JSON_PROPERTY_EXPERIMENT_INCLUSION_END,
  ExperimentsCreateExternalHoldoutV2RequestAttributes.JSON_PROPERTY_EXPERIMENT_INCLUSION_START,
  ExperimentsCreateExternalHoldoutV2RequestAttributes.JSON_PROPERTY_EXPOSURE_SQL_MODEL_ID,
  ExperimentsCreateExternalHoldoutV2RequestAttributes.JSON_PROPERTY_KEY,
  ExperimentsCreateExternalHoldoutV2RequestAttributes.JSON_PROPERTY_NAME,
  ExperimentsCreateExternalHoldoutV2RequestAttributes.JSON_PROPERTY_SPLIT_BY_PROPERTIES,
  ExperimentsCreateExternalHoldoutV2RequestAttributes.JSON_PROPERTY_STATUS_QUO_WEIGHT,
  ExperimentsCreateExternalHoldoutV2RequestAttributes.JSON_PROPERTY_SUBJECT_TYPE_ID,
  ExperimentsCreateExternalHoldoutV2RequestAttributes.JSON_PROPERTY_TRAFFIC_ALLOCATION,
  ExperimentsCreateExternalHoldoutV2RequestAttributes.JSON_PROPERTY_USES_DATADOG_FEATURE_FLAGS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ExperimentsCreateExternalHoldoutV2RequestAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ANALYSIS_END = "analysis_end";
  private OffsetDateTime analysisEnd;

  public static final String JSON_PROPERTY_ANALYSIS_PLAN = "analysis_plan";
  private ExperimentsHoldoutAnalysisPlanV2Attributes analysisPlan;

  public static final String JSON_PROPERTY_ANALYSIS_START = "analysis_start";
  private OffsetDateTime analysisStart;

  public static final String JSON_PROPERTY_COVERED_EXPERIMENT_IDS = "covered_experiment_ids";
  private List<UUID> coveredExperimentIds = null;

  public static final String JSON_PROPERTY_DECISION_METRICS = "decision_metrics";
  private List<ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems>
      decisionMetrics = new ArrayList<>();

  public static final String JSON_PROPERTY_EXPERIMENT_INCLUSION_END = "experiment_inclusion_end";
  private OffsetDateTime experimentInclusionEnd;

  public static final String JSON_PROPERTY_EXPERIMENT_INCLUSION_START =
      "experiment_inclusion_start";
  private OffsetDateTime experimentInclusionStart;

  public static final String JSON_PROPERTY_EXPOSURE_SQL_MODEL_ID = "exposure_sql_model_id";
  private UUID exposureSqlModelId;

  public static final String JSON_PROPERTY_KEY = "key";
  private String key;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SPLIT_BY_PROPERTIES = "split_by_properties";
  private List<ExperimentsCreateExperimentV2RequestDataAttributesSplitByPropertiesItems>
      splitByProperties = null;

  public static final String JSON_PROPERTY_STATUS_QUO_WEIGHT = "status_quo_weight";
  private Double statusQuoWeight;

  public static final String JSON_PROPERTY_SUBJECT_TYPE_ID = "subject_type_id";
  private UUID subjectTypeId;

  public static final String JSON_PROPERTY_TRAFFIC_ALLOCATION = "traffic_allocation";
  private Double trafficAllocation;

  public static final String JSON_PROPERTY_USES_DATADOG_FEATURE_FLAGS =
      "uses_datadog_feature_flags";
  private Boolean usesDatadogFeatureFlags;

  public ExperimentsCreateExternalHoldoutV2RequestAttributes() {}

  @JsonCreator
  public ExperimentsCreateExternalHoldoutV2RequestAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_ANALYSIS_END) OffsetDateTime analysisEnd,
      @JsonProperty(required = true, value = JSON_PROPERTY_ANALYSIS_START)
          OffsetDateTime analysisStart,
      @JsonProperty(required = true, value = JSON_PROPERTY_DECISION_METRICS)
          List<ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems>
              decisionMetrics,
      @JsonProperty(required = true, value = JSON_PROPERTY_EXPERIMENT_INCLUSION_END)
          OffsetDateTime experimentInclusionEnd,
      @JsonProperty(required = true, value = JSON_PROPERTY_EXPERIMENT_INCLUSION_START)
          OffsetDateTime experimentInclusionStart,
      @JsonProperty(required = true, value = JSON_PROPERTY_EXPOSURE_SQL_MODEL_ID)
          UUID exposureSqlModelId,
      @JsonProperty(required = true, value = JSON_PROPERTY_KEY) String key,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS_QUO_WEIGHT)
          Double statusQuoWeight,
      @JsonProperty(required = true, value = JSON_PROPERTY_SUBJECT_TYPE_ID) UUID subjectTypeId,
      @JsonProperty(required = true, value = JSON_PROPERTY_TRAFFIC_ALLOCATION)
          Double trafficAllocation,
      @JsonProperty(required = true, value = JSON_PROPERTY_USES_DATADOG_FEATURE_FLAGS)
          Boolean usesDatadogFeatureFlags) {
    this.analysisEnd = analysisEnd;
    this.analysisStart = analysisStart;
    this.decisionMetrics = decisionMetrics;
    for (ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems item :
        decisionMetrics) {
      this.unparsed |= item.unparsed;
    }
    this.experimentInclusionEnd = experimentInclusionEnd;
    this.experimentInclusionStart = experimentInclusionStart;
    this.exposureSqlModelId = exposureSqlModelId;
    this.key = key;
    this.name = name;
    this.statusQuoWeight = statusQuoWeight;
    this.subjectTypeId = subjectTypeId;
    this.trafficAllocation = trafficAllocation;
    this.usesDatadogFeatureFlags = usesDatadogFeatureFlags;
  }

  public ExperimentsCreateExternalHoldoutV2RequestAttributes analysisEnd(
      OffsetDateTime analysisEnd) {
    this.analysisEnd = analysisEnd;
    return this;
  }

  /**
   * End of the holdout analysis window (RFC 3339). Must be after <code>analysis_start</code>.
   *
   * @return analysisEnd
   */
  @JsonProperty(JSON_PROPERTY_ANALYSIS_END)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getAnalysisEnd() {
    return analysisEnd;
  }

  public void setAnalysisEnd(OffsetDateTime analysisEnd) {
    this.analysisEnd = analysisEnd;
  }

  public ExperimentsCreateExternalHoldoutV2RequestAttributes analysisPlan(
      ExperimentsHoldoutAnalysisPlanV2Attributes analysisPlan) {
    this.analysisPlan = analysisPlan;
    this.unparsed |= analysisPlan.unparsed;
    return this;
  }

  /**
   * Shared statistical analysis settings for both holdout phases.
   *
   * @return analysisPlan
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ANALYSIS_PLAN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ExperimentsHoldoutAnalysisPlanV2Attributes getAnalysisPlan() {
    return analysisPlan;
  }

  public void setAnalysisPlan(ExperimentsHoldoutAnalysisPlanV2Attributes analysisPlan) {
    this.analysisPlan = analysisPlan;
    if (analysisPlan != null) {
      this.unparsed |= analysisPlan.unparsed;
    }
  }

  public ExperimentsCreateExternalHoldoutV2RequestAttributes analysisStart(
      OffsetDateTime analysisStart) {
    this.analysisStart = analysisStart;
    return this;
  }

  /**
   * Start of the holdout analysis window (RFC 3339). Must be at or after <code>
   * experiment_inclusion_end</code>.
   *
   * @return analysisStart
   */
  @JsonProperty(JSON_PROPERTY_ANALYSIS_START)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getAnalysisStart() {
    return analysisStart;
  }

  public void setAnalysisStart(OffsetDateTime analysisStart) {
    this.analysisStart = analysisStart;
  }

  public ExperimentsCreateExternalHoldoutV2RequestAttributes coveredExperimentIds(
      List<UUID> coveredExperimentIds) {
    this.coveredExperimentIds = coveredExperimentIds;
    return this;
  }

  public ExperimentsCreateExternalHoldoutV2RequestAttributes addCoveredExperimentIdsItem(
      UUID coveredExperimentIdsItem) {
    if (this.coveredExperimentIds == null) {
      this.coveredExperimentIds = new ArrayList<>();
    }
    this.coveredExperimentIds.add(coveredExperimentIdsItem);
    return this;
  }

  /**
   * Optional experiment UUIDs to seed on this <code>EXTERNAL</code> holdout.
   *
   * @return coveredExperimentIds
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COVERED_EXPERIMENT_IDS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<UUID> getCoveredExperimentIds() {
    return coveredExperimentIds;
  }

  public void setCoveredExperimentIds(List<UUID> coveredExperimentIds) {
    this.coveredExperimentIds = coveredExperimentIds;
  }

  public ExperimentsCreateExternalHoldoutV2RequestAttributes decisionMetrics(
      List<ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems>
          decisionMetrics) {
    this.decisionMetrics = decisionMetrics;
    for (ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems item :
        decisionMetrics) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public ExperimentsCreateExternalHoldoutV2RequestAttributes addDecisionMetricsItem(
      ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems decisionMetricsItem) {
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
  @JsonProperty(JSON_PROPERTY_DECISION_METRICS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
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

  public ExperimentsCreateExternalHoldoutV2RequestAttributes experimentInclusionEnd(
      OffsetDateTime experimentInclusionEnd) {
    this.experimentInclusionEnd = experimentInclusionEnd;
    return this;
  }

  /**
   * End of the experiment inclusion window (RFC 3339). Must be after <code>
   * experiment_inclusion_start</code>.
   *
   * @return experimentInclusionEnd
   */
  @JsonProperty(JSON_PROPERTY_EXPERIMENT_INCLUSION_END)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getExperimentInclusionEnd() {
    return experimentInclusionEnd;
  }

  public void setExperimentInclusionEnd(OffsetDateTime experimentInclusionEnd) {
    this.experimentInclusionEnd = experimentInclusionEnd;
  }

  public ExperimentsCreateExternalHoldoutV2RequestAttributes experimentInclusionStart(
      OffsetDateTime experimentInclusionStart) {
    this.experimentInclusionStart = experimentInclusionStart;
    return this;
  }

  /**
   * Start of the experiment inclusion window (RFC 3339). May be in the past for an <code>EXTERNAL
   * </code> holdout.
   *
   * @return experimentInclusionStart
   */
  @JsonProperty(JSON_PROPERTY_EXPERIMENT_INCLUSION_START)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getExperimentInclusionStart() {
    return experimentInclusionStart;
  }

  public void setExperimentInclusionStart(OffsetDateTime experimentInclusionStart) {
    this.experimentInclusionStart = experimentInclusionStart;
  }

  public ExperimentsCreateExternalHoldoutV2RequestAttributes exposureSqlModelId(
      UUID exposureSqlModelId) {
    this.exposureSqlModelId = exposureSqlModelId;
    return this;
  }

  /**
   * Exposure SQL model UUID that provides holdout exposures.
   *
   * @return exposureSqlModelId
   */
  @JsonProperty(JSON_PROPERTY_EXPOSURE_SQL_MODEL_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getExposureSqlModelId() {
    return exposureSqlModelId;
  }

  public void setExposureSqlModelId(UUID exposureSqlModelId) {
    this.exposureSqlModelId = exposureSqlModelId;
  }

  public ExperimentsCreateExternalHoldoutV2RequestAttributes key(String key) {
    this.key = key;
    return this;
  }

  /**
   * Holdout key logged in the exposure SQL model.
   *
   * @return key
   */
  @JsonProperty(JSON_PROPERTY_KEY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getKey() {
    return key;
  }

  public void setKey(String key) {
    this.key = key;
  }

  public ExperimentsCreateExternalHoldoutV2RequestAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Display name of the holdout.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public ExperimentsCreateExternalHoldoutV2RequestAttributes splitByProperties(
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

  public ExperimentsCreateExternalHoldoutV2RequestAttributes addSplitByPropertiesItem(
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
   * Split properties for warehouse-backed holdouts. If provided, the list must be empty.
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

  public ExperimentsCreateExternalHoldoutV2RequestAttributes statusQuoWeight(
      Double statusQuoWeight) {
    this.statusQuoWeight = statusQuoWeight;
    return this;
  }

  /**
   * Fraction of traffic in the status quo variant of an <code>EXTERNAL</code> holdout. Must be
   * greater than 0 and less than 1. minimum: 0 maximum: 1
   *
   * @return statusQuoWeight
   */
  @JsonProperty(JSON_PROPERTY_STATUS_QUO_WEIGHT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getStatusQuoWeight() {
    return statusQuoWeight;
  }

  public void setStatusQuoWeight(Double statusQuoWeight) {
    this.statusQuoWeight = statusQuoWeight;
  }

  public ExperimentsCreateExternalHoldoutV2RequestAttributes subjectTypeId(UUID subjectTypeId) {
    this.subjectTypeId = subjectTypeId;
    return this;
  }

  /**
   * UUID of the holdout's subject type.
   *
   * @return subjectTypeId
   */
  @JsonProperty(JSON_PROPERTY_SUBJECT_TYPE_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getSubjectTypeId() {
    return subjectTypeId;
  }

  public void setSubjectTypeId(UUID subjectTypeId) {
    this.subjectTypeId = subjectTypeId;
  }

  public ExperimentsCreateExternalHoldoutV2RequestAttributes trafficAllocation(
      Double trafficAllocation) {
    this.trafficAllocation = trafficAllocation;
    return this;
  }

  /**
   * Fraction of eligible subjects enrolled in the holdout, greater than 0 and at most 1. minimum: 0
   * maximum: 1
   *
   * @return trafficAllocation
   */
  @JsonProperty(JSON_PROPERTY_TRAFFIC_ALLOCATION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getTrafficAllocation() {
    return trafficAllocation;
  }

  public void setTrafficAllocation(Double trafficAllocation) {
    this.trafficAllocation = trafficAllocation;
  }

  public ExperimentsCreateExternalHoldoutV2RequestAttributes usesDatadogFeatureFlags(
      Boolean usesDatadogFeatureFlags) {
    this.usesDatadogFeatureFlags = usesDatadogFeatureFlags;
    return this;
  }

  /**
   * Set to <code>false</code> when your own flagging system serves traffic and Datadog only
   * analyzes exposures.
   *
   * @return usesDatadogFeatureFlags
   */
  @JsonProperty(JSON_PROPERTY_USES_DATADOG_FEATURE_FLAGS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getUsesDatadogFeatureFlags() {
    return usesDatadogFeatureFlags;
  }

  public void setUsesDatadogFeatureFlags(Boolean usesDatadogFeatureFlags) {
    this.usesDatadogFeatureFlags = usesDatadogFeatureFlags;
  }

  /**
   * Return true if this ExperimentsCreateExternalHoldoutV2RequestAttributes object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ExperimentsCreateExternalHoldoutV2RequestAttributes
        experimentsCreateExternalHoldoutV2RequestAttributes =
            (ExperimentsCreateExternalHoldoutV2RequestAttributes) o;
    return Objects.equals(
            this.analysisEnd, experimentsCreateExternalHoldoutV2RequestAttributes.analysisEnd)
        && Objects.equals(
            this.analysisPlan, experimentsCreateExternalHoldoutV2RequestAttributes.analysisPlan)
        && Objects.equals(
            this.analysisStart, experimentsCreateExternalHoldoutV2RequestAttributes.analysisStart)
        && Objects.equals(
            this.coveredExperimentIds,
            experimentsCreateExternalHoldoutV2RequestAttributes.coveredExperimentIds)
        && Objects.equals(
            this.decisionMetrics,
            experimentsCreateExternalHoldoutV2RequestAttributes.decisionMetrics)
        && Objects.equals(
            this.experimentInclusionEnd,
            experimentsCreateExternalHoldoutV2RequestAttributes.experimentInclusionEnd)
        && Objects.equals(
            this.experimentInclusionStart,
            experimentsCreateExternalHoldoutV2RequestAttributes.experimentInclusionStart)
        && Objects.equals(
            this.exposureSqlModelId,
            experimentsCreateExternalHoldoutV2RequestAttributes.exposureSqlModelId)
        && Objects.equals(this.key, experimentsCreateExternalHoldoutV2RequestAttributes.key)
        && Objects.equals(this.name, experimentsCreateExternalHoldoutV2RequestAttributes.name)
        && Objects.equals(
            this.splitByProperties,
            experimentsCreateExternalHoldoutV2RequestAttributes.splitByProperties)
        && Objects.equals(
            this.statusQuoWeight,
            experimentsCreateExternalHoldoutV2RequestAttributes.statusQuoWeight)
        && Objects.equals(
            this.subjectTypeId, experimentsCreateExternalHoldoutV2RequestAttributes.subjectTypeId)
        && Objects.equals(
            this.trafficAllocation,
            experimentsCreateExternalHoldoutV2RequestAttributes.trafficAllocation)
        && Objects.equals(
            this.usesDatadogFeatureFlags,
            experimentsCreateExternalHoldoutV2RequestAttributes.usesDatadogFeatureFlags);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        analysisEnd,
        analysisPlan,
        analysisStart,
        coveredExperimentIds,
        decisionMetrics,
        experimentInclusionEnd,
        experimentInclusionStart,
        exposureSqlModelId,
        key,
        name,
        splitByProperties,
        statusQuoWeight,
        subjectTypeId,
        trafficAllocation,
        usesDatadogFeatureFlags);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ExperimentsCreateExternalHoldoutV2RequestAttributes {\n");
    sb.append("    analysisEnd: ").append(toIndentedString(analysisEnd)).append("\n");
    sb.append("    analysisPlan: ").append(toIndentedString(analysisPlan)).append("\n");
    sb.append("    analysisStart: ").append(toIndentedString(analysisStart)).append("\n");
    sb.append("    coveredExperimentIds: ")
        .append(toIndentedString(coveredExperimentIds))
        .append("\n");
    sb.append("    decisionMetrics: ").append(toIndentedString(decisionMetrics)).append("\n");
    sb.append("    experimentInclusionEnd: ")
        .append(toIndentedString(experimentInclusionEnd))
        .append("\n");
    sb.append("    experimentInclusionStart: ")
        .append(toIndentedString(experimentInclusionStart))
        .append("\n");
    sb.append("    exposureSqlModelId: ").append(toIndentedString(exposureSqlModelId)).append("\n");
    sb.append("    key: ").append(toIndentedString(key)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    splitByProperties: ").append(toIndentedString(splitByProperties)).append("\n");
    sb.append("    statusQuoWeight: ").append(toIndentedString(statusQuoWeight)).append("\n");
    sb.append("    subjectTypeId: ").append(toIndentedString(subjectTypeId)).append("\n");
    sb.append("    trafficAllocation: ").append(toIndentedString(trafficAllocation)).append("\n");
    sb.append("    usesDatadogFeatureFlags: ")
        .append(toIndentedString(usesDatadogFeatureFlags))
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

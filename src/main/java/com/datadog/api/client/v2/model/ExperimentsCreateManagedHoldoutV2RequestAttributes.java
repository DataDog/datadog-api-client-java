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

/**
 * Attributes for creating a holdout served by Datadog feature flags. <code>
 * uses_datadog_feature_flags</code> defaults to <code>true</code> when omitted.
 */
@JsonPropertyOrder({
  ExperimentsCreateManagedHoldoutV2RequestAttributes.JSON_PROPERTY_ANALYSIS_END,
  ExperimentsCreateManagedHoldoutV2RequestAttributes.JSON_PROPERTY_ANALYSIS_PLAN,
  ExperimentsCreateManagedHoldoutV2RequestAttributes.JSON_PROPERTY_ANALYSIS_START,
  ExperimentsCreateManagedHoldoutV2RequestAttributes.JSON_PROPERTY_COVERED_EXPERIMENT_IDS,
  ExperimentsCreateManagedHoldoutV2RequestAttributes.JSON_PROPERTY_DECISION_METRICS,
  ExperimentsCreateManagedHoldoutV2RequestAttributes.JSON_PROPERTY_EXPERIMENT_INCLUSION_END,
  ExperimentsCreateManagedHoldoutV2RequestAttributes.JSON_PROPERTY_EXPERIMENT_INCLUSION_START,
  ExperimentsCreateManagedHoldoutV2RequestAttributes.JSON_PROPERTY_EXPOSURE_SQL_MODEL_ID,
  ExperimentsCreateManagedHoldoutV2RequestAttributes.JSON_PROPERTY_HOLDOUT_TYPE,
  ExperimentsCreateManagedHoldoutV2RequestAttributes.JSON_PROPERTY_NAME,
  ExperimentsCreateManagedHoldoutV2RequestAttributes.JSON_PROPERTY_SPLIT_BY_PROPERTIES,
  ExperimentsCreateManagedHoldoutV2RequestAttributes.JSON_PROPERTY_SUBJECT_TYPE_ID,
  ExperimentsCreateManagedHoldoutV2RequestAttributes.JSON_PROPERTY_TRAFFIC_ALLOCATION,
  ExperimentsCreateManagedHoldoutV2RequestAttributes.JSON_PROPERTY_USES_DATADOG_FEATURE_FLAGS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ExperimentsCreateManagedHoldoutV2RequestAttributes {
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

  public static final String JSON_PROPERTY_HOLDOUT_TYPE = "holdout_type";
  private ExperimentsHoldoutFilterType holdoutType;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SPLIT_BY_PROPERTIES = "split_by_properties";
  private List<ExperimentsCreateExperimentV2RequestDataAttributesSplitByPropertiesItems>
      splitByProperties = null;

  public static final String JSON_PROPERTY_SUBJECT_TYPE_ID = "subject_type_id";
  private UUID subjectTypeId;

  public static final String JSON_PROPERTY_TRAFFIC_ALLOCATION = "traffic_allocation";
  private Double trafficAllocation;

  public static final String JSON_PROPERTY_USES_DATADOG_FEATURE_FLAGS =
      "uses_datadog_feature_flags";
  private Boolean usesDatadogFeatureFlags = true;

  public ExperimentsCreateManagedHoldoutV2RequestAttributes() {}

  @JsonCreator
  public ExperimentsCreateManagedHoldoutV2RequestAttributes(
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
      @JsonProperty(required = true, value = JSON_PROPERTY_HOLDOUT_TYPE)
          ExperimentsHoldoutFilterType holdoutType,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_SUBJECT_TYPE_ID) UUID subjectTypeId,
      @JsonProperty(required = true, value = JSON_PROPERTY_TRAFFIC_ALLOCATION)
          Double trafficAllocation) {
    this.analysisEnd = analysisEnd;
    this.analysisStart = analysisStart;
    this.decisionMetrics = decisionMetrics;
    for (ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems item :
        decisionMetrics) {
      this.unparsed |= item.unparsed;
    }
    this.experimentInclusionEnd = experimentInclusionEnd;
    this.experimentInclusionStart = experimentInclusionStart;
    this.holdoutType = holdoutType;
    this.unparsed |= !holdoutType.isValid();
    this.name = name;
    this.subjectTypeId = subjectTypeId;
    this.trafficAllocation = trafficAllocation;
  }

  public ExperimentsCreateManagedHoldoutV2RequestAttributes analysisEnd(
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

  public ExperimentsCreateManagedHoldoutV2RequestAttributes analysisPlan(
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

  public ExperimentsCreateManagedHoldoutV2RequestAttributes analysisStart(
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

  public ExperimentsCreateManagedHoldoutV2RequestAttributes coveredExperimentIds(
      List<UUID> coveredExperimentIds) {
    this.coveredExperimentIds = coveredExperimentIds;
    return this;
  }

  public ExperimentsCreateManagedHoldoutV2RequestAttributes addCoveredExperimentIdsItem(
      UUID coveredExperimentIdsItem) {
    if (this.coveredExperimentIds == null) {
      this.coveredExperimentIds = new ArrayList<>();
    }
    this.coveredExperimentIds.add(coveredExperimentIdsItem);
    return this;
  }

  /**
   * Optional experiment UUIDs to seed on a <code>SELECTIVE</code> holdout. Not valid for <code>
   * GLOBAL</code>.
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

  public ExperimentsCreateManagedHoldoutV2RequestAttributes decisionMetrics(
      List<ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems>
          decisionMetrics) {
    this.decisionMetrics = decisionMetrics;
    for (ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems item :
        decisionMetrics) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public ExperimentsCreateManagedHoldoutV2RequestAttributes addDecisionMetricsItem(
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

  public ExperimentsCreateManagedHoldoutV2RequestAttributes experimentInclusionEnd(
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

  public ExperimentsCreateManagedHoldoutV2RequestAttributes experimentInclusionStart(
      OffsetDateTime experimentInclusionStart) {
    this.experimentInclusionStart = experimentInclusionStart;
    return this;
  }

  /**
   * Start of the experiment inclusion window (RFC 3339). Cannot be in the past for a <code>MANAGED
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

  public ExperimentsCreateManagedHoldoutV2RequestAttributes exposureSqlModelId(
      UUID exposureSqlModelId) {
    this.exposureSqlModelId = exposureSqlModelId;
    return this;
  }

  /**
   * Optional exposure SQL model UUID for customer-logged <code>MANAGED</code> holdouts.
   *
   * @return exposureSqlModelId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXPOSURE_SQL_MODEL_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getExposureSqlModelId() {
    return exposureSqlModelId;
  }

  public void setExposureSqlModelId(UUID exposureSqlModelId) {
    this.exposureSqlModelId = exposureSqlModelId;
  }

  public ExperimentsCreateManagedHoldoutV2RequestAttributes holdoutType(
      ExperimentsHoldoutFilterType holdoutType) {
    this.holdoutType = holdoutType;
    this.unparsed |= !holdoutType.isValid();
    return this;
  }

  /**
   * Coverage type for a <code>MANAGED</code> holdout.
   *
   * @return holdoutType
   */
  @JsonProperty(JSON_PROPERTY_HOLDOUT_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ExperimentsHoldoutFilterType getHoldoutType() {
    return holdoutType;
  }

  public void setHoldoutType(ExperimentsHoldoutFilterType holdoutType) {
    if (!holdoutType.isValid()) {
      this.unparsed = true;
    }
    this.holdoutType = holdoutType;
  }

  public ExperimentsCreateManagedHoldoutV2RequestAttributes name(String name) {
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

  public ExperimentsCreateManagedHoldoutV2RequestAttributes splitByProperties(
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

  public ExperimentsCreateManagedHoldoutV2RequestAttributes addSplitByPropertiesItem(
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

  public ExperimentsCreateManagedHoldoutV2RequestAttributes subjectTypeId(UUID subjectTypeId) {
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

  public ExperimentsCreateManagedHoldoutV2RequestAttributes trafficAllocation(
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

  public ExperimentsCreateManagedHoldoutV2RequestAttributes usesDatadogFeatureFlags(
      Boolean usesDatadogFeatureFlags) {
    this.usesDatadogFeatureFlags = usesDatadogFeatureFlags;
    return this;
  }

  /**
   * Whether Datadog serves this holdout through its feature flags. Defaults to <code>true</code>
   * when omitted.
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
   * Return true if this ExperimentsCreateManagedHoldoutV2RequestAttributes object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ExperimentsCreateManagedHoldoutV2RequestAttributes
        experimentsCreateManagedHoldoutV2RequestAttributes =
            (ExperimentsCreateManagedHoldoutV2RequestAttributes) o;
    return Objects.equals(
            this.analysisEnd, experimentsCreateManagedHoldoutV2RequestAttributes.analysisEnd)
        && Objects.equals(
            this.analysisPlan, experimentsCreateManagedHoldoutV2RequestAttributes.analysisPlan)
        && Objects.equals(
            this.analysisStart, experimentsCreateManagedHoldoutV2RequestAttributes.analysisStart)
        && Objects.equals(
            this.coveredExperimentIds,
            experimentsCreateManagedHoldoutV2RequestAttributes.coveredExperimentIds)
        && Objects.equals(
            this.decisionMetrics,
            experimentsCreateManagedHoldoutV2RequestAttributes.decisionMetrics)
        && Objects.equals(
            this.experimentInclusionEnd,
            experimentsCreateManagedHoldoutV2RequestAttributes.experimentInclusionEnd)
        && Objects.equals(
            this.experimentInclusionStart,
            experimentsCreateManagedHoldoutV2RequestAttributes.experimentInclusionStart)
        && Objects.equals(
            this.exposureSqlModelId,
            experimentsCreateManagedHoldoutV2RequestAttributes.exposureSqlModelId)
        && Objects.equals(
            this.holdoutType, experimentsCreateManagedHoldoutV2RequestAttributes.holdoutType)
        && Objects.equals(this.name, experimentsCreateManagedHoldoutV2RequestAttributes.name)
        && Objects.equals(
            this.splitByProperties,
            experimentsCreateManagedHoldoutV2RequestAttributes.splitByProperties)
        && Objects.equals(
            this.subjectTypeId, experimentsCreateManagedHoldoutV2RequestAttributes.subjectTypeId)
        && Objects.equals(
            this.trafficAllocation,
            experimentsCreateManagedHoldoutV2RequestAttributes.trafficAllocation)
        && Objects.equals(
            this.usesDatadogFeatureFlags,
            experimentsCreateManagedHoldoutV2RequestAttributes.usesDatadogFeatureFlags);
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
        holdoutType,
        name,
        splitByProperties,
        subjectTypeId,
        trafficAllocation,
        usesDatadogFeatureFlags);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ExperimentsCreateManagedHoldoutV2RequestAttributes {\n");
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
    sb.append("    holdoutType: ").append(toIndentedString(holdoutType)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    splitByProperties: ").append(toIndentedString(splitByProperties)).append("\n");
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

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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Shared statistical analysis settings for both holdout phases. */
@JsonPropertyOrder({
  ExperimentsHoldoutAnalysisPlanV2Attributes.JSON_PROPERTY_BAYESIAN_PRIOR,
  ExperimentsHoldoutAnalysisPlanV2Attributes.JSON_PROPERTY_CONFIDENCE_INTERVAL_METHOD,
  ExperimentsHoldoutAnalysisPlanV2Attributes.JSON_PROPERTY_CONFIDENCE_LEVEL,
  ExperimentsHoldoutAnalysisPlanV2Attributes.JSON_PROPERTY_IS_CUPED_ENABLED,
  ExperimentsHoldoutAnalysisPlanV2Attributes.JSON_PROPERTY_IS_MULTIPLE_TESTING_CORRECTION_ENABLED,
  ExperimentsHoldoutAnalysisPlanV2Attributes
      .JSON_PROPERTY_PREFERENTIAL_BONFERRONI_PRIMARY_METRIC_WEIGHT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ExperimentsHoldoutAnalysisPlanV2Attributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_BAYESIAN_PRIOR = "bayesian_prior";
  private ExperimentsAnalysisPlanWriteV2RequestDataAttributesBayesianPrior bayesianPrior;

  public static final String JSON_PROPERTY_CONFIDENCE_INTERVAL_METHOD =
      "confidence_interval_method";
  private ExperimentsAnalysisPlanV2DTODataAttributesConfidenceIntervalMethod
      confidenceIntervalMethod;

  public static final String JSON_PROPERTY_CONFIDENCE_LEVEL = "confidence_level";
  private Double confidenceLevel;

  public static final String JSON_PROPERTY_IS_CUPED_ENABLED = "is_cuped_enabled";
  private Boolean isCupedEnabled;

  public static final String JSON_PROPERTY_IS_MULTIPLE_TESTING_CORRECTION_ENABLED =
      "is_multiple_testing_correction_enabled";
  private Boolean isMultipleTestingCorrectionEnabled;

  public static final String JSON_PROPERTY_PREFERENTIAL_BONFERRONI_PRIMARY_METRIC_WEIGHT =
      "preferential_bonferroni_primary_metric_weight";
  private Double preferentialBonferroniPrimaryMetricWeight;

  public ExperimentsHoldoutAnalysisPlanV2Attributes bayesianPrior(
      ExperimentsAnalysisPlanWriteV2RequestDataAttributesBayesianPrior bayesianPrior) {
    this.bayesianPrior = bayesianPrior;
    this.unparsed |= bayesianPrior.unparsed;
    return this;
  }

  /**
   * Parameters of the prior distribution to use for Bayesian analysis.
   *
   * @return bayesianPrior
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_BAYESIAN_PRIOR)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ExperimentsAnalysisPlanWriteV2RequestDataAttributesBayesianPrior getBayesianPrior() {
    return bayesianPrior;
  }

  public void setBayesianPrior(
      ExperimentsAnalysisPlanWriteV2RequestDataAttributesBayesianPrior bayesianPrior) {
    this.bayesianPrior = bayesianPrior;
    if (bayesianPrior != null) {
      this.unparsed |= bayesianPrior.unparsed;
    }
  }

  public ExperimentsHoldoutAnalysisPlanV2Attributes confidenceIntervalMethod(
      ExperimentsAnalysisPlanV2DTODataAttributesConfidenceIntervalMethod confidenceIntervalMethod) {
    this.confidenceIntervalMethod = confidenceIntervalMethod;
    this.unparsed |= !confidenceIntervalMethod.isValid();
    return this;
  }

  /**
   * Statistical method used to calculate the experiment results.
   *
   * @return confidenceIntervalMethod
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONFIDENCE_INTERVAL_METHOD)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ExperimentsAnalysisPlanV2DTODataAttributesConfidenceIntervalMethod
      getConfidenceIntervalMethod() {
    return confidenceIntervalMethod;
  }

  public void setConfidenceIntervalMethod(
      ExperimentsAnalysisPlanV2DTODataAttributesConfidenceIntervalMethod confidenceIntervalMethod) {
    if (!confidenceIntervalMethod.isValid()) {
      this.unparsed = true;
    }
    this.confidenceIntervalMethod = confidenceIntervalMethod;
  }

  public ExperimentsHoldoutAnalysisPlanV2Attributes confidenceLevel(Double confidenceLevel) {
    this.confidenceLevel = confidenceLevel;
    return this;
  }

  /**
   * Statistical confidence level, greater than 0.5 and less than 1. minimum: 0.5 maximum: 1
   *
   * @return confidenceLevel
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONFIDENCE_LEVEL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getConfidenceLevel() {
    return confidenceLevel;
  }

  public void setConfidenceLevel(Double confidenceLevel) {
    this.confidenceLevel = confidenceLevel;
  }

  public ExperimentsHoldoutAnalysisPlanV2Attributes isCupedEnabled(Boolean isCupedEnabled) {
    this.isCupedEnabled = isCupedEnabled;
    return this;
  }

  /**
   * Whether CUPED variance reduction is enabled.
   *
   * @return isCupedEnabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IS_CUPED_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getIsCupedEnabled() {
    return isCupedEnabled;
  }

  public void setIsCupedEnabled(Boolean isCupedEnabled) {
    this.isCupedEnabled = isCupedEnabled;
  }

  public ExperimentsHoldoutAnalysisPlanV2Attributes isMultipleTestingCorrectionEnabled(
      Boolean isMultipleTestingCorrectionEnabled) {
    this.isMultipleTestingCorrectionEnabled = isMultipleTestingCorrectionEnabled;
    return this;
  }

  /**
   * Whether preferential Bonferroni multiple testing correction is enabled.
   *
   * @return isMultipleTestingCorrectionEnabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IS_MULTIPLE_TESTING_CORRECTION_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getIsMultipleTestingCorrectionEnabled() {
    return isMultipleTestingCorrectionEnabled;
  }

  public void setIsMultipleTestingCorrectionEnabled(Boolean isMultipleTestingCorrectionEnabled) {
    this.isMultipleTestingCorrectionEnabled = isMultipleTestingCorrectionEnabled;
  }

  public ExperimentsHoldoutAnalysisPlanV2Attributes preferentialBonferroniPrimaryMetricWeight(
      Double preferentialBonferroniPrimaryMetricWeight) {
    this.preferentialBonferroniPrimaryMetricWeight = preferentialBonferroniPrimaryMetricWeight;
    return this;
  }

  /**
   * Weight assigned to the primary metric for preferential Bonferroni correction, greater than 0
   * and less than 1. minimum: 0 maximum: 1
   *
   * @return preferentialBonferroniPrimaryMetricWeight
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PREFERENTIAL_BONFERRONI_PRIMARY_METRIC_WEIGHT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getPreferentialBonferroniPrimaryMetricWeight() {
    return preferentialBonferroniPrimaryMetricWeight;
  }

  public void setPreferentialBonferroniPrimaryMetricWeight(
      Double preferentialBonferroniPrimaryMetricWeight) {
    this.preferentialBonferroniPrimaryMetricWeight = preferentialBonferroniPrimaryMetricWeight;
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
   * @return ExperimentsHoldoutAnalysisPlanV2Attributes
   */
  @JsonAnySetter
  public ExperimentsHoldoutAnalysisPlanV2Attributes putAdditionalProperty(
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

  /** Return true if this ExperimentsHoldoutAnalysisPlanV2Attributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ExperimentsHoldoutAnalysisPlanV2Attributes experimentsHoldoutAnalysisPlanV2Attributes =
        (ExperimentsHoldoutAnalysisPlanV2Attributes) o;
    return Objects.equals(
            this.bayesianPrior, experimentsHoldoutAnalysisPlanV2Attributes.bayesianPrior)
        && Objects.equals(
            this.confidenceIntervalMethod,
            experimentsHoldoutAnalysisPlanV2Attributes.confidenceIntervalMethod)
        && Objects.equals(
            this.confidenceLevel, experimentsHoldoutAnalysisPlanV2Attributes.confidenceLevel)
        && Objects.equals(
            this.isCupedEnabled, experimentsHoldoutAnalysisPlanV2Attributes.isCupedEnabled)
        && Objects.equals(
            this.isMultipleTestingCorrectionEnabled,
            experimentsHoldoutAnalysisPlanV2Attributes.isMultipleTestingCorrectionEnabled)
        && Objects.equals(
            this.preferentialBonferroniPrimaryMetricWeight,
            experimentsHoldoutAnalysisPlanV2Attributes.preferentialBonferroniPrimaryMetricWeight)
        && Objects.equals(
            this.additionalProperties,
            experimentsHoldoutAnalysisPlanV2Attributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        bayesianPrior,
        confidenceIntervalMethod,
        confidenceLevel,
        isCupedEnabled,
        isMultipleTestingCorrectionEnabled,
        preferentialBonferroniPrimaryMetricWeight,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ExperimentsHoldoutAnalysisPlanV2Attributes {\n");
    sb.append("    bayesianPrior: ").append(toIndentedString(bayesianPrior)).append("\n");
    sb.append("    confidenceIntervalMethod: ")
        .append(toIndentedString(confidenceIntervalMethod))
        .append("\n");
    sb.append("    confidenceLevel: ").append(toIndentedString(confidenceLevel)).append("\n");
    sb.append("    isCupedEnabled: ").append(toIndentedString(isCupedEnabled)).append("\n");
    sb.append("    isMultipleTestingCorrectionEnabled: ")
        .append(toIndentedString(isMultipleTestingCorrectionEnabled))
        .append("\n");
    sb.append("    preferentialBonferroniPrimaryMetricWeight: ")
        .append(toIndentedString(preferentialBonferroniPrimaryMetricWeight))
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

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
 * The drift gates evaluated on the field, each <code>true</code> when the gate fired. Only present
 * when <code>includeFieldGates</code> is <code>true</code>.
 */
@JsonPropertyOrder({
  SecurityMonitoringRuleHealthFieldGates.JSON_PROPERTY_ALL_ZERO,
  SecurityMonitoringRuleHealthFieldGates.JSON_PROPERTY_DOW_MISALIGNED,
  SecurityMonitoringRuleHealthFieldGates.JSON_PROPERTY_DRIFT,
  SecurityMonitoringRuleHealthFieldGates.JSON_PROPERTY_FIELD_TOO_NEW,
  SecurityMonitoringRuleHealthFieldGates.JSON_PROPERTY_INSUFFICIENT_ACTIVITY,
  SecurityMonitoringRuleHealthFieldGates.JSON_PROPERTY_NO_BASELINE,
  SecurityMonitoringRuleHealthFieldGates.JSON_PROPERTY_SCOPE_SELF_DRIFT,
  SecurityMonitoringRuleHealthFieldGates.JSON_PROPERTY_SCOPE_SELF_TOO_NEW,
  SecurityMonitoringRuleHealthFieldGates.JSON_PROPERTY_SCOPE_ZERO_TRAILING,
  SecurityMonitoringRuleHealthFieldGates.JSON_PROPERTY_TRAILING_SILENCE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityMonitoringRuleHealthFieldGates {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ALL_ZERO = "allZero";
  private Boolean allZero;

  public static final String JSON_PROPERTY_DOW_MISALIGNED = "dowMisaligned";
  private Boolean dowMisaligned;

  public static final String JSON_PROPERTY_DRIFT = "drift";
  private Boolean drift;

  public static final String JSON_PROPERTY_FIELD_TOO_NEW = "fieldTooNew";
  private Boolean fieldTooNew;

  public static final String JSON_PROPERTY_INSUFFICIENT_ACTIVITY = "insufficientActivity";
  private Boolean insufficientActivity;

  public static final String JSON_PROPERTY_NO_BASELINE = "noBaseline";
  private Boolean noBaseline;

  public static final String JSON_PROPERTY_SCOPE_SELF_DRIFT = "scopeSelfDrift";
  private Boolean scopeSelfDrift;

  public static final String JSON_PROPERTY_SCOPE_SELF_TOO_NEW = "scopeSelfTooNew";
  private Boolean scopeSelfTooNew;

  public static final String JSON_PROPERTY_SCOPE_ZERO_TRAILING = "scopeZeroTrailing";
  private Boolean scopeZeroTrailing;

  public static final String JSON_PROPERTY_TRAILING_SILENCE = "trailingSilence";
  private Boolean trailingSilence;

  public SecurityMonitoringRuleHealthFieldGates() {}

  @JsonCreator
  public SecurityMonitoringRuleHealthFieldGates(
      @JsonProperty(required = true, value = JSON_PROPERTY_ALL_ZERO) Boolean allZero,
      @JsonProperty(required = true, value = JSON_PROPERTY_DOW_MISALIGNED) Boolean dowMisaligned,
      @JsonProperty(required = true, value = JSON_PROPERTY_DRIFT) Boolean drift,
      @JsonProperty(required = true, value = JSON_PROPERTY_FIELD_TOO_NEW) Boolean fieldTooNew,
      @JsonProperty(required = true, value = JSON_PROPERTY_INSUFFICIENT_ACTIVITY)
          Boolean insufficientActivity,
      @JsonProperty(required = true, value = JSON_PROPERTY_NO_BASELINE) Boolean noBaseline,
      @JsonProperty(required = true, value = JSON_PROPERTY_SCOPE_SELF_DRIFT) Boolean scopeSelfDrift,
      @JsonProperty(required = true, value = JSON_PROPERTY_SCOPE_SELF_TOO_NEW)
          Boolean scopeSelfTooNew,
      @JsonProperty(required = true, value = JSON_PROPERTY_SCOPE_ZERO_TRAILING)
          Boolean scopeZeroTrailing,
      @JsonProperty(required = true, value = JSON_PROPERTY_TRAILING_SILENCE)
          Boolean trailingSilence) {
    this.allZero = allZero;
    this.dowMisaligned = dowMisaligned;
    this.drift = drift;
    this.fieldTooNew = fieldTooNew;
    this.insufficientActivity = insufficientActivity;
    this.noBaseline = noBaseline;
    this.scopeSelfDrift = scopeSelfDrift;
    this.scopeSelfTooNew = scopeSelfTooNew;
    this.scopeZeroTrailing = scopeZeroTrailing;
    this.trailingSilence = trailingSilence;
  }

  public SecurityMonitoringRuleHealthFieldGates allZero(Boolean allZero) {
    this.allZero = allZero;
    return this;
  }

  /**
   * The field did not appear in any log of the period.
   *
   * @return allZero
   */
  @JsonProperty(JSON_PROPERTY_ALL_ZERO)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getAllZero() {
    return allZero;
  }

  public void setAllZero(Boolean allZero) {
    this.allZero = allZero;
  }

  public SecurityMonitoringRuleHealthFieldGates dowMisaligned(Boolean dowMisaligned) {
    this.dowMisaligned = dowMisaligned;
    return this;
  }

  /**
   * The drift is explained by a day-of-week pattern.
   *
   * @return dowMisaligned
   */
  @JsonProperty(JSON_PROPERTY_DOW_MISALIGNED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getDowMisaligned() {
    return dowMisaligned;
  }

  public void setDowMisaligned(Boolean dowMisaligned) {
    this.dowMisaligned = dowMisaligned;
  }

  public SecurityMonitoringRuleHealthFieldGates drift(Boolean drift) {
    this.drift = drift;
    return this;
  }

  /**
   * The field's log volume drifted from its baseline.
   *
   * @return drift
   */
  @JsonProperty(JSON_PROPERTY_DRIFT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getDrift() {
    return drift;
  }

  public void setDrift(Boolean drift) {
    this.drift = drift;
  }

  public SecurityMonitoringRuleHealthFieldGates fieldTooNew(Boolean fieldTooNew) {
    this.fieldTooNew = fieldTooNew;
    return this;
  }

  /**
   * The field is too new to have a baseline.
   *
   * @return fieldTooNew
   */
  @JsonProperty(JSON_PROPERTY_FIELD_TOO_NEW)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getFieldTooNew() {
    return fieldTooNew;
  }

  public void setFieldTooNew(Boolean fieldTooNew) {
    this.fieldTooNew = fieldTooNew;
  }

  public SecurityMonitoringRuleHealthFieldGates insufficientActivity(Boolean insufficientActivity) {
    this.insufficientActivity = insufficientActivity;
    return this;
  }

  /**
   * The field has too little activity to detect drift.
   *
   * @return insufficientActivity
   */
  @JsonProperty(JSON_PROPERTY_INSUFFICIENT_ACTIVITY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getInsufficientActivity() {
    return insufficientActivity;
  }

  public void setInsufficientActivity(Boolean insufficientActivity) {
    this.insufficientActivity = insufficientActivity;
  }

  public SecurityMonitoringRuleHealthFieldGates noBaseline(Boolean noBaseline) {
    this.noBaseline = noBaseline;
    return this;
  }

  /**
   * The field has no baseline to compare against.
   *
   * @return noBaseline
   */
  @JsonProperty(JSON_PROPERTY_NO_BASELINE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getNoBaseline() {
    return noBaseline;
  }

  public void setNoBaseline(Boolean noBaseline) {
    this.noBaseline = noBaseline;
  }

  public SecurityMonitoringRuleHealthFieldGates scopeSelfDrift(Boolean scopeSelfDrift) {
    this.scopeSelfDrift = scopeSelfDrift;
    return this;
  }

  /**
   * The whole scope's log volume drifted from its baseline.
   *
   * @return scopeSelfDrift
   */
  @JsonProperty(JSON_PROPERTY_SCOPE_SELF_DRIFT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getScopeSelfDrift() {
    return scopeSelfDrift;
  }

  public void setScopeSelfDrift(Boolean scopeSelfDrift) {
    this.scopeSelfDrift = scopeSelfDrift;
  }

  public SecurityMonitoringRuleHealthFieldGates scopeSelfTooNew(Boolean scopeSelfTooNew) {
    this.scopeSelfTooNew = scopeSelfTooNew;
    return this;
  }

  /**
   * The scope is too new to have a baseline.
   *
   * @return scopeSelfTooNew
   */
  @JsonProperty(JSON_PROPERTY_SCOPE_SELF_TOO_NEW)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getScopeSelfTooNew() {
    return scopeSelfTooNew;
  }

  public void setScopeSelfTooNew(Boolean scopeSelfTooNew) {
    this.scopeSelfTooNew = scopeSelfTooNew;
  }

  public SecurityMonitoringRuleHealthFieldGates scopeZeroTrailing(Boolean scopeZeroTrailing) {
    this.scopeZeroTrailing = scopeZeroTrailing;
    return this;
  }

  /**
   * The whole scope stopped receiving logs recently.
   *
   * @return scopeZeroTrailing
   */
  @JsonProperty(JSON_PROPERTY_SCOPE_ZERO_TRAILING)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getScopeZeroTrailing() {
    return scopeZeroTrailing;
  }

  public void setScopeZeroTrailing(Boolean scopeZeroTrailing) {
    this.scopeZeroTrailing = scopeZeroTrailing;
  }

  public SecurityMonitoringRuleHealthFieldGates trailingSilence(Boolean trailingSilence) {
    this.trailingSilence = trailingSilence;
    return this;
  }

  /**
   * The field stopped appearing in recent logs.
   *
   * @return trailingSilence
   */
  @JsonProperty(JSON_PROPERTY_TRAILING_SILENCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getTrailingSilence() {
    return trailingSilence;
  }

  public void setTrailingSilence(Boolean trailingSilence) {
    this.trailingSilence = trailingSilence;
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
   * @return SecurityMonitoringRuleHealthFieldGates
   */
  @JsonAnySetter
  public SecurityMonitoringRuleHealthFieldGates putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityMonitoringRuleHealthFieldGates object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityMonitoringRuleHealthFieldGates securityMonitoringRuleHealthFieldGates =
        (SecurityMonitoringRuleHealthFieldGates) o;
    return Objects.equals(this.allZero, securityMonitoringRuleHealthFieldGates.allZero)
        && Objects.equals(this.dowMisaligned, securityMonitoringRuleHealthFieldGates.dowMisaligned)
        && Objects.equals(this.drift, securityMonitoringRuleHealthFieldGates.drift)
        && Objects.equals(this.fieldTooNew, securityMonitoringRuleHealthFieldGates.fieldTooNew)
        && Objects.equals(
            this.insufficientActivity, securityMonitoringRuleHealthFieldGates.insufficientActivity)
        && Objects.equals(this.noBaseline, securityMonitoringRuleHealthFieldGates.noBaseline)
        && Objects.equals(
            this.scopeSelfDrift, securityMonitoringRuleHealthFieldGates.scopeSelfDrift)
        && Objects.equals(
            this.scopeSelfTooNew, securityMonitoringRuleHealthFieldGates.scopeSelfTooNew)
        && Objects.equals(
            this.scopeZeroTrailing, securityMonitoringRuleHealthFieldGates.scopeZeroTrailing)
        && Objects.equals(
            this.trailingSilence, securityMonitoringRuleHealthFieldGates.trailingSilence)
        && Objects.equals(
            this.additionalProperties, securityMonitoringRuleHealthFieldGates.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        allZero,
        dowMisaligned,
        drift,
        fieldTooNew,
        insufficientActivity,
        noBaseline,
        scopeSelfDrift,
        scopeSelfTooNew,
        scopeZeroTrailing,
        trailingSilence,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityMonitoringRuleHealthFieldGates {\n");
    sb.append("    allZero: ").append(toIndentedString(allZero)).append("\n");
    sb.append("    dowMisaligned: ").append(toIndentedString(dowMisaligned)).append("\n");
    sb.append("    drift: ").append(toIndentedString(drift)).append("\n");
    sb.append("    fieldTooNew: ").append(toIndentedString(fieldTooNew)).append("\n");
    sb.append("    insufficientActivity: ")
        .append(toIndentedString(insufficientActivity))
        .append("\n");
    sb.append("    noBaseline: ").append(toIndentedString(noBaseline)).append("\n");
    sb.append("    scopeSelfDrift: ").append(toIndentedString(scopeSelfDrift)).append("\n");
    sb.append("    scopeSelfTooNew: ").append(toIndentedString(scopeSelfTooNew)).append("\n");
    sb.append("    scopeZeroTrailing: ").append(toIndentedString(scopeZeroTrailing)).append("\n");
    sb.append("    trailingSilence: ").append(toIndentedString(trailingSilence)).append("\n");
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

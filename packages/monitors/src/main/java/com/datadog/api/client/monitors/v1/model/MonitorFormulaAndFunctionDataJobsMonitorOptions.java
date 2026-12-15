/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.monitors.v1.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Monitor configuration options for data jobs queries. */
@JsonPropertyOrder({
  MonitorFormulaAndFunctionDataJobsMonitorOptions.JSON_PROPERTY_ALERT_ON_EVERY_FAILURE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MonitorFormulaAndFunctionDataJobsMonitorOptions {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ALERT_ON_EVERY_FAILURE = "alert_on_every_failure";
  private Boolean alertOnEveryFailure;

  public MonitorFormulaAndFunctionDataJobsMonitorOptions alertOnEveryFailure(
      Boolean alertOnEveryFailure) {
    this.alertOnEveryFailure = alertOnEveryFailure;
    return this;
  }

  /**
   * Deprecated compatibility option retained for existing configurations. Has no effect without
   * organization-level enablement; contact Datadog Support before new use. Preserve existing values
   * until a coordinated migration is available. Alert separately for each failed run instead of on
   * the count of trailing failures. Only supported for <code>failed_runs</code> monitors with the
   * <code>aastra</code> query dialect. It requires a <code>&gt; 0</code> threshold with no warning
   * threshold, an evaluation window of at most two days, and renotification disabled.
   *
   * @return alertOnEveryFailure
   * @deprecated
   */
  @Deprecated
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ALERT_ON_EVERY_FAILURE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getAlertOnEveryFailure() {
    return alertOnEveryFailure;
  }

  @Deprecated
  public void setAlertOnEveryFailure(Boolean alertOnEveryFailure) {
    this.alertOnEveryFailure = alertOnEveryFailure;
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
   * @return MonitorFormulaAndFunctionDataJobsMonitorOptions
   */
  @JsonAnySetter
  public MonitorFormulaAndFunctionDataJobsMonitorOptions putAdditionalProperty(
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

  /** Return true if this MonitorFormulaAndFunctionDataJobsMonitorOptions object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MonitorFormulaAndFunctionDataJobsMonitorOptions
        monitorFormulaAndFunctionDataJobsMonitorOptions =
            (MonitorFormulaAndFunctionDataJobsMonitorOptions) o;
    return Objects.equals(
            this.alertOnEveryFailure,
            monitorFormulaAndFunctionDataJobsMonitorOptions.alertOnEveryFailure)
        && Objects.equals(
            this.additionalProperties,
            monitorFormulaAndFunctionDataJobsMonitorOptions.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(alertOnEveryFailure, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MonitorFormulaAndFunctionDataJobsMonitorOptions {\n");
    sb.append("    alertOnEveryFailure: ")
        .append(toIndentedString(alertOnEveryFailure))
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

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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** A sweep compared step by step, matching steps by concurrency. */
@JsonPropertyOrder({
  GpuBenchmarkSweepComparisonAttributes.JSON_PROPERTY_STEPS,
  GpuBenchmarkSweepComparisonAttributes.JSON_PROPERTY_WITH_SWEEP_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkSweepComparisonAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_STEPS = "steps";
  private List<GpuBenchmarkSweepComparisonStep> steps = new ArrayList<>();

  public static final String JSON_PROPERTY_WITH_SWEEP_ID = "with_sweep_id";
  private UUID withSweepId;

  public GpuBenchmarkSweepComparisonAttributes() {}

  @JsonCreator
  public GpuBenchmarkSweepComparisonAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_STEPS)
          List<GpuBenchmarkSweepComparisonStep> steps) {
    this.steps = steps;
    for (GpuBenchmarkSweepComparisonStep item : steps) {
      this.unparsed |= item.unparsed;
    }
  }

  public GpuBenchmarkSweepComparisonAttributes steps(List<GpuBenchmarkSweepComparisonStep> steps) {
    this.steps = steps;
    for (GpuBenchmarkSweepComparisonStep item : steps) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public GpuBenchmarkSweepComparisonAttributes addStepsItem(
      GpuBenchmarkSweepComparisonStep stepsItem) {
    this.steps.add(stepsItem);
    this.unparsed |= stepsItem.unparsed;
    return this;
  }

  /**
   * One comparison per completed step that has a run to compare with.
   *
   * @return steps
   */
  @JsonProperty(JSON_PROPERTY_STEPS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<GpuBenchmarkSweepComparisonStep> getSteps() {
    return steps;
  }

  public void setSteps(List<GpuBenchmarkSweepComparisonStep> steps) {
    this.steps = steps;
    if (steps != null) {
      for (GpuBenchmarkSweepComparisonStep item : steps) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public GpuBenchmarkSweepComparisonAttributes withSweepId(UUID withSweepId) {
    this.withSweepId = withSweepId;
    return this;
  }

  /**
   * The sweep compared with, when one was requested.
   *
   * @return withSweepId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_WITH_SWEEP_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getWithSweepId() {
    return withSweepId;
  }

  public void setWithSweepId(UUID withSweepId) {
    this.withSweepId = withSweepId;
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
   * @return GpuBenchmarkSweepComparisonAttributes
   */
  @JsonAnySetter
  public GpuBenchmarkSweepComparisonAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkSweepComparisonAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkSweepComparisonAttributes gpuBenchmarkSweepComparisonAttributes =
        (GpuBenchmarkSweepComparisonAttributes) o;
    return Objects.equals(this.steps, gpuBenchmarkSweepComparisonAttributes.steps)
        && Objects.equals(this.withSweepId, gpuBenchmarkSweepComparisonAttributes.withSweepId)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkSweepComparisonAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(steps, withSweepId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkSweepComparisonAttributes {\n");
    sb.append("    steps: ").append(toIndentedString(steps)).append("\n");
    sb.append("    withSweepId: ").append(toIndentedString(withSweepId)).append("\n");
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

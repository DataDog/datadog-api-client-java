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

/** Response containing the saved holdout analysis plan and pipeline refresh metadata. */
@JsonPropertyOrder({
  ExperimentsHoldoutAnalysisPlanV2MutationResponse.JSON_PROPERTY_DATA,
  ExperimentsHoldoutAnalysisPlanV2MutationResponse.JSON_PROPERTY_META
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ExperimentsHoldoutAnalysisPlanV2MutationResponse {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DATA = "data";
  private ExperimentsHoldoutAnalysisPlanV2Data data;

  public static final String JSON_PROPERTY_META = "meta";
  private ExperimentsPatchExperimentV2MetaDTO meta;

  public ExperimentsHoldoutAnalysisPlanV2MutationResponse() {}

  @JsonCreator
  public ExperimentsHoldoutAnalysisPlanV2MutationResponse(
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA)
          ExperimentsHoldoutAnalysisPlanV2Data data) {
    this.data = data;
    this.unparsed |= data.unparsed;
  }

  public ExperimentsHoldoutAnalysisPlanV2MutationResponse data(
      ExperimentsHoldoutAnalysisPlanV2Data data) {
    this.data = data;
    this.unparsed |= data.unparsed;
    return this;
  }

  /**
   * Holdout analysis plan resource object.
   *
   * @return data
   */
  @JsonProperty(JSON_PROPERTY_DATA)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ExperimentsHoldoutAnalysisPlanV2Data getData() {
    return data;
  }

  public void setData(ExperimentsHoldoutAnalysisPlanV2Data data) {
    this.data = data;
    if (data != null) {
      this.unparsed |= data.unparsed;
    }
  }

  public ExperimentsHoldoutAnalysisPlanV2MutationResponse meta(
      ExperimentsPatchExperimentV2MetaDTO meta) {
    this.meta = meta;
    this.unparsed |= meta.unparsed;
    return this;
  }

  /**
   * Refresh requirements and warnings returned by an experiment update.
   *
   * @return meta
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_META)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ExperimentsPatchExperimentV2MetaDTO getMeta() {
    return meta;
  }

  public void setMeta(ExperimentsPatchExperimentV2MetaDTO meta) {
    this.meta = meta;
    if (meta != null) {
      this.unparsed |= meta.unparsed;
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
   * @return ExperimentsHoldoutAnalysisPlanV2MutationResponse
   */
  @JsonAnySetter
  public ExperimentsHoldoutAnalysisPlanV2MutationResponse putAdditionalProperty(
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

  /** Return true if this ExperimentsHoldoutAnalysisPlanV2MutationResponse object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ExperimentsHoldoutAnalysisPlanV2MutationResponse
        experimentsHoldoutAnalysisPlanV2MutationResponse =
            (ExperimentsHoldoutAnalysisPlanV2MutationResponse) o;
    return Objects.equals(this.data, experimentsHoldoutAnalysisPlanV2MutationResponse.data)
        && Objects.equals(this.meta, experimentsHoldoutAnalysisPlanV2MutationResponse.meta)
        && Objects.equals(
            this.additionalProperties,
            experimentsHoldoutAnalysisPlanV2MutationResponse.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(data, meta, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ExperimentsHoldoutAnalysisPlanV2MutationResponse {\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
    sb.append("    meta: ").append(toIndentedString(meta)).append("\n");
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

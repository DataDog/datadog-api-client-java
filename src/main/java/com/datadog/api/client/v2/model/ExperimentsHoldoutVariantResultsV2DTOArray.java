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

/** Per-variant results from the latest successful run for a holdout phase. */
@JsonPropertyOrder({
  ExperimentsHoldoutVariantResultsV2DTOArray.JSON_PROPERTY_DATA,
  ExperimentsHoldoutVariantResultsV2DTOArray.JSON_PROPERTY_META
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ExperimentsHoldoutVariantResultsV2DTOArray {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DATA = "data";
  private List<ExperimentsHoldoutVariantResultsV2DTOData> data = new ArrayList<>();

  public static final String JSON_PROPERTY_META = "meta";
  private ExperimentsExperimentResultsV2MetaDTO meta;

  public ExperimentsHoldoutVariantResultsV2DTOArray() {}

  @JsonCreator
  public ExperimentsHoldoutVariantResultsV2DTOArray(
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA)
          List<ExperimentsHoldoutVariantResultsV2DTOData> data) {
    this.data = data;
    for (ExperimentsHoldoutVariantResultsV2DTOData item : data) {
      this.unparsed |= item.unparsed;
    }
  }

  public ExperimentsHoldoutVariantResultsV2DTOArray data(
      List<ExperimentsHoldoutVariantResultsV2DTOData> data) {
    this.data = data;
    for (ExperimentsHoldoutVariantResultsV2DTOData item : data) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public ExperimentsHoldoutVariantResultsV2DTOArray addDataItem(
      ExperimentsHoldoutVariantResultsV2DTOData dataItem) {
    this.data.add(dataItem);
    this.unparsed |= dataItem.unparsed;
    return this;
  }

  /**
   * Variant result resources for the selected holdout phase.
   *
   * @return data
   */
  @JsonProperty(JSON_PROPERTY_DATA)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<ExperimentsHoldoutVariantResultsV2DTOData> getData() {
    return data;
  }

  public void setData(List<ExperimentsHoldoutVariantResultsV2DTOData> data) {
    this.data = data;
    if (data != null) {
      for (ExperimentsHoldoutVariantResultsV2DTOData item : data) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ExperimentsHoldoutVariantResultsV2DTOArray meta(
      ExperimentsExperimentResultsV2MetaDTO meta) {
    this.meta = meta;
    this.unparsed |= meta.unparsed;
    return this;
  }

  /**
   * Selected experiment result run, its recorded EVSI forecast, and results freshness.
   *
   * @return meta
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_META)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ExperimentsExperimentResultsV2MetaDTO getMeta() {
    return meta;
  }

  public void setMeta(ExperimentsExperimentResultsV2MetaDTO meta) {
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
   * @return ExperimentsHoldoutVariantResultsV2DTOArray
   */
  @JsonAnySetter
  public ExperimentsHoldoutVariantResultsV2DTOArray putAdditionalProperty(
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

  /** Return true if this ExperimentsHoldoutVariantResultsV2DTOArray object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ExperimentsHoldoutVariantResultsV2DTOArray experimentsHoldoutVariantResultsV2DtoArray =
        (ExperimentsHoldoutVariantResultsV2DTOArray) o;
    return Objects.equals(this.data, experimentsHoldoutVariantResultsV2DtoArray.data)
        && Objects.equals(this.meta, experimentsHoldoutVariantResultsV2DtoArray.meta)
        && Objects.equals(
            this.additionalProperties,
            experimentsHoldoutVariantResultsV2DtoArray.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(data, meta, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ExperimentsHoldoutVariantResultsV2DTOArray {\n");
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

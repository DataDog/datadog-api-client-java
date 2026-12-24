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
import org.openapitools.jackson.nullable.JsonNullable;

/**
 * Partial entity document. Only the fields in the request change. <code>apiVersion</code>, <code>
 * kind</code>, and <code>metadata.name</code> identify the entity. Any other field accepts <code>
 * null</code>, which removes it.
 */
@JsonPropertyOrder({
  PatchCatalogEntityRequest.JSON_PROPERTY_API_VERSION,
  PatchCatalogEntityRequest.JSON_PROPERTY_DATADOG,
  PatchCatalogEntityRequest.JSON_PROPERTY_EXTENSIONS,
  PatchCatalogEntityRequest.JSON_PROPERTY_INTEGRATIONS,
  PatchCatalogEntityRequest.JSON_PROPERTY_KIND,
  PatchCatalogEntityRequest.JSON_PROPERTY_METADATA,
  PatchCatalogEntityRequest.JSON_PROPERTY_SPEC
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class PatchCatalogEntityRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_API_VERSION = "apiVersion";
  private String apiVersion;

  public static final String JSON_PROPERTY_DATADOG = "datadog";
  private JsonNullable<Map<String, Object>> datadog = JsonNullable.<Map<String, Object>>undefined();

  public static final String JSON_PROPERTY_EXTENSIONS = "extensions";
  private JsonNullable<Map<String, Object>> extensions =
      JsonNullable.<Map<String, Object>>undefined();

  public static final String JSON_PROPERTY_INTEGRATIONS = "integrations";
  private JsonNullable<Map<String, Object>> integrations =
      JsonNullable.<Map<String, Object>>undefined();

  public static final String JSON_PROPERTY_KIND = "kind";
  private String kind;

  public static final String JSON_PROPERTY_METADATA = "metadata";
  private PatchCatalogEntityRequestMetadata metadata;

  public static final String JSON_PROPERTY_SPEC = "spec";
  private JsonNullable<Map<String, Object>> spec = JsonNullable.<Map<String, Object>>undefined();

  public PatchCatalogEntityRequest() {}

  @JsonCreator
  public PatchCatalogEntityRequest(
      @JsonProperty(required = true, value = JSON_PROPERTY_API_VERSION) String apiVersion,
      @JsonProperty(required = true, value = JSON_PROPERTY_KIND) String kind,
      @JsonProperty(required = true, value = JSON_PROPERTY_METADATA)
          PatchCatalogEntityRequestMetadata metadata) {
    this.apiVersion = apiVersion;
    this.kind = kind;
    this.metadata = metadata;
    this.unparsed |= metadata.unparsed;
  }

  public PatchCatalogEntityRequest apiVersion(String apiVersion) {
    this.apiVersion = apiVersion;
    return this;
  }

  /**
   * The schema version of the entity to patch. It must match the stored entity. Only <code>v3
   * </code> is supported.
   *
   * @return apiVersion
   */
  @JsonProperty(JSON_PROPERTY_API_VERSION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getApiVersion() {
    return apiVersion;
  }

  public void setApiVersion(String apiVersion) {
    this.apiVersion = apiVersion;
  }

  public PatchCatalogEntityRequest datadog(Map<String, Object> datadog) {
    this.datadog = JsonNullable.<Map<String, Object>>of(datadog);
    return this;
  }

  public PatchCatalogEntityRequest putDatadogItem(String key, Object datadogItem) {
    if (this.datadog == null || !this.datadog.isPresent()) {
      this.datadog = JsonNullable.<Map<String, Object>>of(new HashMap<>());
    }
    try {
      this.datadog.get().put(key, datadogItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * Datadog product fields to change. Objects merge key by key. Lists and single values are
   * replaced as a whole.
   *
   * @return datadog
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Map<String, Object> getDatadog() {
    return datadog.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_DATADOG)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Map<String, Object>> getDatadog_JsonNullable() {
    return datadog;
  }

  @JsonProperty(JSON_PROPERTY_DATADOG)
  public void setDatadog_JsonNullable(JsonNullable<Map<String, Object>> datadog) {
    this.datadog = datadog;
  }

  public void setDatadog(Map<String, Object> datadog) {
    this.datadog = JsonNullable.<Map<String, Object>>of(datadog);
  }

  public PatchCatalogEntityRequest extensions(Map<String, Object> extensions) {
    this.extensions = JsonNullable.<Map<String, Object>>of(extensions);
    return this;
  }

  public PatchCatalogEntityRequest putExtensionsItem(String key, Object extensionsItem) {
    if (this.extensions == null || !this.extensions.isPresent()) {
      this.extensions = JsonNullable.<Map<String, Object>>of(new HashMap<>());
    }
    try {
      this.extensions.get().put(key, extensionsItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * Custom extensions. The server replaces each extension named here as a whole and does not change
   * the others. Use <code>null</code> to remove an extension.
   *
   * @return extensions
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Map<String, Object> getExtensions() {
    return extensions.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_EXTENSIONS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Map<String, Object>> getExtensions_JsonNullable() {
    return extensions;
  }

  @JsonProperty(JSON_PROPERTY_EXTENSIONS)
  public void setExtensions_JsonNullable(JsonNullable<Map<String, Object>> extensions) {
    this.extensions = extensions;
  }

  public void setExtensions(Map<String, Object> extensions) {
    this.extensions = JsonNullable.<Map<String, Object>>of(extensions);
  }

  public PatchCatalogEntityRequest integrations(Map<String, Object> integrations) {
    this.integrations = JsonNullable.<Map<String, Object>>of(integrations);
    return this;
  }

  public PatchCatalogEntityRequest putIntegrationsItem(String key, Object integrationsItem) {
    if (this.integrations == null || !this.integrations.isPresent()) {
      this.integrations = JsonNullable.<Map<String, Object>>of(new HashMap<>());
    }
    try {
      this.integrations.get().put(key, integrationsItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * Integration fields to change. Objects merge key by key. Lists and single values are replaced as
   * a whole.
   *
   * @return integrations
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Map<String, Object> getIntegrations() {
    return integrations.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_INTEGRATIONS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Map<String, Object>> getIntegrations_JsonNullable() {
    return integrations;
  }

  @JsonProperty(JSON_PROPERTY_INTEGRATIONS)
  public void setIntegrations_JsonNullable(JsonNullable<Map<String, Object>> integrations) {
    this.integrations = integrations;
  }

  public void setIntegrations(Map<String, Object> integrations) {
    this.integrations = JsonNullable.<Map<String, Object>>of(integrations);
  }

  public PatchCatalogEntityRequest kind(String kind) {
    this.kind = kind;
    return this;
  }

  /**
   * The kind of the entity to patch.
   *
   * @return kind
   */
  @JsonProperty(JSON_PROPERTY_KIND)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getKind() {
    return kind;
  }

  public void setKind(String kind) {
    this.kind = kind;
  }

  public PatchCatalogEntityRequest metadata(PatchCatalogEntityRequestMetadata metadata) {
    this.metadata = metadata;
    this.unparsed |= metadata.unparsed;
    return this;
  }

  /**
   * Metadata fields to change. The <code>name</code> identifies the entity. Other fields follow the
   * <code>EntityV3Metadata</code> schema, but all are optional and accept <code>null</code>.
   *
   * @return metadata
   */
  @JsonProperty(JSON_PROPERTY_METADATA)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public PatchCatalogEntityRequestMetadata getMetadata() {
    return metadata;
  }

  public void setMetadata(PatchCatalogEntityRequestMetadata metadata) {
    this.metadata = metadata;
    if (metadata != null) {
      this.unparsed |= metadata.unparsed;
    }
  }

  public PatchCatalogEntityRequest spec(Map<String, Object> spec) {
    this.spec = JsonNullable.<Map<String, Object>>of(spec);
    return this;
  }

  public PatchCatalogEntityRequest putSpecItem(String key, Object specItem) {
    if (this.spec == null || !this.spec.isPresent()) {
      this.spec = JsonNullable.<Map<String, Object>>of(new HashMap<>());
    }
    try {
      this.spec.get().put(key, specItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * Kind-specific fields to change. Objects merge key by key. Lists and single values are replaced
   * as a whole.
   *
   * @return spec
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Map<String, Object> getSpec() {
    return spec.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_SPEC)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Map<String, Object>> getSpec_JsonNullable() {
    return spec;
  }

  @JsonProperty(JSON_PROPERTY_SPEC)
  public void setSpec_JsonNullable(JsonNullable<Map<String, Object>> spec) {
    this.spec = spec;
  }

  public void setSpec(Map<String, Object> spec) {
    this.spec = JsonNullable.<Map<String, Object>>of(spec);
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
   * @return PatchCatalogEntityRequest
   */
  @JsonAnySetter
  public PatchCatalogEntityRequest putAdditionalProperty(String key, Object value) {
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

  /** Return true if this PatchCatalogEntityRequest object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PatchCatalogEntityRequest patchCatalogEntityRequest = (PatchCatalogEntityRequest) o;
    return Objects.equals(this.apiVersion, patchCatalogEntityRequest.apiVersion)
        && Objects.equals(this.datadog, patchCatalogEntityRequest.datadog)
        && Objects.equals(this.extensions, patchCatalogEntityRequest.extensions)
        && Objects.equals(this.integrations, patchCatalogEntityRequest.integrations)
        && Objects.equals(this.kind, patchCatalogEntityRequest.kind)
        && Objects.equals(this.metadata, patchCatalogEntityRequest.metadata)
        && Objects.equals(this.spec, patchCatalogEntityRequest.spec)
        && Objects.equals(
            this.additionalProperties, patchCatalogEntityRequest.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        apiVersion, datadog, extensions, integrations, kind, metadata, spec, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PatchCatalogEntityRequest {\n");
    sb.append("    apiVersion: ").append(toIndentedString(apiVersion)).append("\n");
    sb.append("    datadog: ").append(toIndentedString(datadog)).append("\n");
    sb.append("    extensions: ").append(toIndentedString(extensions)).append("\n");
    sb.append("    integrations: ").append(toIndentedString(integrations)).append("\n");
    sb.append("    kind: ").append(toIndentedString(kind)).append("\n");
    sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
    sb.append("    spec: ").append(toIndentedString(spec)).append("\n");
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

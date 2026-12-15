/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.integrations.v2.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/**
 * Tolerance for slow primary shard requests. Primary shard metrics can grow large enough for the
 * request to time out; enabling this keeps the rest of the collection running when that happens
 * instead of failing the run. Only has an effect alongside <code>elastic-cloud-primary-shard-stats
 * </code>.
 */
@JsonPropertyOrder({
  ElasticCloudPrimaryShardGracefulTimeoutIntegrationDataflowRequest.JSON_PROPERTY_ENABLED
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ElasticCloudPrimaryShardGracefulTimeoutIntegrationDataflowRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public ElasticCloudPrimaryShardGracefulTimeoutIntegrationDataflowRequest enabled(
      Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether this tolerance is applied. Defaults to <code>false</code>; set to <code>true</code> to
   * apply it.
   *
   * @return enabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getEnabled() {
    return enabled;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  /**
   * Return true if this ElasticCloudPrimaryShardGracefulTimeoutIntegrationDataflowRequest object is
   * equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ElasticCloudPrimaryShardGracefulTimeoutIntegrationDataflowRequest
        elasticCloudPrimaryShardGracefulTimeoutIntegrationDataflowRequest =
            (ElasticCloudPrimaryShardGracefulTimeoutIntegrationDataflowRequest) o;
    return Objects.equals(
        this.enabled, elasticCloudPrimaryShardGracefulTimeoutIntegrationDataflowRequest.enabled);
  }

  @Override
  public int hashCode() {
    return Objects.hash(enabled);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ElasticCloudPrimaryShardGracefulTimeoutIntegrationDataflowRequest {\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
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

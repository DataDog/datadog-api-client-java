/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.containers.v2.model;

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

/** The recommended and current capacity for one node pool. */
@JsonPropertyOrder({
  ClusterAutoscalingRecommendationAttributes.JSON_PROPERTY_ALLOCATIONS,
  ClusterAutoscalingRecommendationAttributes.JSON_PROPERTY_CLOUD_PROVIDER,
  ClusterAutoscalingRecommendationAttributes.JSON_PROPERTY_CLUSTER_ID,
  ClusterAutoscalingRecommendationAttributes.JSON_PROPERTY_CLUSTER_NAME,
  ClusterAutoscalingRecommendationAttributes.JSON_PROPERTY_CURRENT,
  ClusterAutoscalingRecommendationAttributes.JSON_PROPERTY_NODEPOOL,
  ClusterAutoscalingRecommendationAttributes.JSON_PROPERTY_NODEPOOL_SPEC,
  ClusterAutoscalingRecommendationAttributes.JSON_PROPERTY_PARENT_NODEPOOL,
  ClusterAutoscalingRecommendationAttributes.JSON_PROPERTY_RECOMMENDED,
  ClusterAutoscalingRecommendationAttributes.JSON_PROPERTY_REGION,
  ClusterAutoscalingRecommendationAttributes.JSON_PROPERTY_ZONES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ClusterAutoscalingRecommendationAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ALLOCATIONS = "allocations";
  private List<ClusterAutoscalingRecommendationAllocation> allocations = new ArrayList<>();

  public static final String JSON_PROPERTY_CLOUD_PROVIDER = "cloud_provider";
  private String cloudProvider;

  public static final String JSON_PROPERTY_CLUSTER_ID = "cluster_id";
  private String clusterId;

  public static final String JSON_PROPERTY_CLUSTER_NAME = "cluster_name";
  private String clusterName;

  public static final String JSON_PROPERTY_CURRENT = "current";
  private ClusterAutoscalingRecommendationResources current;

  public static final String JSON_PROPERTY_NODEPOOL = "nodepool";
  private String nodepool;

  public static final String JSON_PROPERTY_NODEPOOL_SPEC = "nodepool_spec";
  private String nodepoolSpec;

  public static final String JSON_PROPERTY_PARENT_NODEPOOL = "parent_nodepool";
  private String parentNodepool;

  public static final String JSON_PROPERTY_RECOMMENDED = "recommended";
  private ClusterAutoscalingRecommendationResources recommended;

  public static final String JSON_PROPERTY_REGION = "region";
  private String region;

  public static final String JSON_PROPERTY_ZONES = "zones";
  private List<String> zones = new ArrayList<>();

  public ClusterAutoscalingRecommendationAttributes() {}

  @JsonCreator
  public ClusterAutoscalingRecommendationAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_ALLOCATIONS)
          List<ClusterAutoscalingRecommendationAllocation> allocations,
      @JsonProperty(required = true, value = JSON_PROPERTY_CLOUD_PROVIDER) String cloudProvider,
      @JsonProperty(required = true, value = JSON_PROPERTY_CLUSTER_ID) String clusterId,
      @JsonProperty(required = true, value = JSON_PROPERTY_CLUSTER_NAME) String clusterName,
      @JsonProperty(required = true, value = JSON_PROPERTY_CURRENT)
          ClusterAutoscalingRecommendationResources current,
      @JsonProperty(required = true, value = JSON_PROPERTY_NODEPOOL) String nodepool,
      @JsonProperty(required = true, value = JSON_PROPERTY_NODEPOOL_SPEC) String nodepoolSpec,
      @JsonProperty(required = true, value = JSON_PROPERTY_RECOMMENDED)
          ClusterAutoscalingRecommendationResources recommended,
      @JsonProperty(required = true, value = JSON_PROPERTY_REGION) String region,
      @JsonProperty(required = true, value = JSON_PROPERTY_ZONES) List<String> zones) {
    this.allocations = allocations;
    for (ClusterAutoscalingRecommendationAllocation item : allocations) {
      this.unparsed |= item.unparsed;
    }
    this.cloudProvider = cloudProvider;
    this.clusterId = clusterId;
    this.clusterName = clusterName;
    this.current = current;
    this.unparsed |= current.unparsed;
    this.nodepool = nodepool;
    this.nodepoolSpec = nodepoolSpec;
    this.recommended = recommended;
    this.unparsed |= recommended.unparsed;
    this.region = region;
    this.zones = zones;
  }

  public ClusterAutoscalingRecommendationAttributes allocations(
      List<ClusterAutoscalingRecommendationAllocation> allocations) {
    this.allocations = allocations;
    for (ClusterAutoscalingRecommendationAllocation item : allocations) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public ClusterAutoscalingRecommendationAttributes addAllocationsItem(
      ClusterAutoscalingRecommendationAllocation allocationsItem) {
    this.allocations.add(allocationsItem);
    this.unparsed |= allocationsItem.unparsed;
    return this;
  }

  /**
   * The instance type allocations in the recommendation.
   *
   * @return allocations
   */
  @JsonProperty(JSON_PROPERTY_ALLOCATIONS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<ClusterAutoscalingRecommendationAllocation> getAllocations() {
    return allocations;
  }

  public void setAllocations(List<ClusterAutoscalingRecommendationAllocation> allocations) {
    this.allocations = allocations;
    if (allocations != null) {
      for (ClusterAutoscalingRecommendationAllocation item : allocations) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ClusterAutoscalingRecommendationAttributes cloudProvider(String cloudProvider) {
    this.cloudProvider = cloudProvider;
    return this;
  }

  /**
   * The cloud provider of the cluster.
   *
   * @return cloudProvider
   */
  @JsonProperty(JSON_PROPERTY_CLOUD_PROVIDER)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCloudProvider() {
    return cloudProvider;
  }

  public void setCloudProvider(String cloudProvider) {
    this.cloudProvider = cloudProvider;
  }

  public ClusterAutoscalingRecommendationAttributes clusterId(String clusterId) {
    this.clusterId = clusterId;
    return this;
  }

  /**
   * The Kubernetes cluster ID.
   *
   * @return clusterId
   */
  @JsonProperty(JSON_PROPERTY_CLUSTER_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getClusterId() {
    return clusterId;
  }

  public void setClusterId(String clusterId) {
    this.clusterId = clusterId;
  }

  public ClusterAutoscalingRecommendationAttributes clusterName(String clusterName) {
    this.clusterName = clusterName;
    return this;
  }

  /**
   * The Kubernetes cluster name.
   *
   * @return clusterName
   */
  @JsonProperty(JSON_PROPERTY_CLUSTER_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getClusterName() {
    return clusterName;
  }

  public void setClusterName(String clusterName) {
    this.clusterName = clusterName;
  }

  public ClusterAutoscalingRecommendationAttributes current(
      ClusterAutoscalingRecommendationResources current) {
    this.current = current;
    this.unparsed |= current.unparsed;
    return this;
  }

  /**
   * Cost, utilization, and capacity values for a node pool configuration.
   *
   * @return current
   */
  @JsonProperty(JSON_PROPERTY_CURRENT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ClusterAutoscalingRecommendationResources getCurrent() {
    return current;
  }

  public void setCurrent(ClusterAutoscalingRecommendationResources current) {
    this.current = current;
    if (current != null) {
      this.unparsed |= current.unparsed;
    }
  }

  public ClusterAutoscalingRecommendationAttributes nodepool(String nodepool) {
    this.nodepool = nodepool;
    return this;
  }

  /**
   * The recommended node pool name.
   *
   * @return nodepool
   */
  @JsonProperty(JSON_PROPERTY_NODEPOOL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getNodepool() {
    return nodepool;
  }

  public void setNodepool(String nodepool) {
    this.nodepool = nodepool;
  }

  public ClusterAutoscalingRecommendationAttributes nodepoolSpec(String nodepoolSpec) {
    this.nodepoolSpec = nodepoolSpec;
    return this;
  }

  /**
   * A Karpenter <code>karpenter.sh/v1</code> NodePool manifest encoded as JSON. The top-level
   * <code>metadata</code> of the NodePool includes the recommendation version.
   *
   * @return nodepoolSpec
   */
  @JsonProperty(JSON_PROPERTY_NODEPOOL_SPEC)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getNodepoolSpec() {
    return nodepoolSpec;
  }

  public void setNodepoolSpec(String nodepoolSpec) {
    this.nodepoolSpec = nodepoolSpec;
  }

  public ClusterAutoscalingRecommendationAttributes parentNodepool(String parentNodepool) {
    this.parentNodepool = parentNodepool;
    return this;
  }

  /**
   * The parent node pool name, when this recommendation was derived from another node pool.
   *
   * @return parentNodepool
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PARENT_NODEPOOL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getParentNodepool() {
    return parentNodepool;
  }

  public void setParentNodepool(String parentNodepool) {
    this.parentNodepool = parentNodepool;
  }

  public ClusterAutoscalingRecommendationAttributes recommended(
      ClusterAutoscalingRecommendationResources recommended) {
    this.recommended = recommended;
    this.unparsed |= recommended.unparsed;
    return this;
  }

  /**
   * Cost, utilization, and capacity values for a node pool configuration.
   *
   * @return recommended
   */
  @JsonProperty(JSON_PROPERTY_RECOMMENDED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ClusterAutoscalingRecommendationResources getRecommended() {
    return recommended;
  }

  public void setRecommended(ClusterAutoscalingRecommendationResources recommended) {
    this.recommended = recommended;
    if (recommended != null) {
      this.unparsed |= recommended.unparsed;
    }
  }

  public ClusterAutoscalingRecommendationAttributes region(String region) {
    this.region = region;
    return this;
  }

  /**
   * The cloud region of the cluster.
   *
   * @return region
   */
  @JsonProperty(JSON_PROPERTY_REGION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRegion() {
    return region;
  }

  public void setRegion(String region) {
    this.region = region;
  }

  public ClusterAutoscalingRecommendationAttributes zones(List<String> zones) {
    this.zones = zones;
    return this;
  }

  public ClusterAutoscalingRecommendationAttributes addZonesItem(String zonesItem) {
    this.zones.add(zonesItem);
    return this;
  }

  /**
   * The cloud availability zones used by the node pool.
   *
   * @return zones
   */
  @JsonProperty(JSON_PROPERTY_ZONES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getZones() {
    return zones;
  }

  public void setZones(List<String> zones) {
    this.zones = zones;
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
   * @return ClusterAutoscalingRecommendationAttributes
   */
  @JsonAnySetter
  public ClusterAutoscalingRecommendationAttributes putAdditionalProperty(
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

  /** Return true if this ClusterAutoscalingRecommendationAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ClusterAutoscalingRecommendationAttributes clusterAutoscalingRecommendationAttributes =
        (ClusterAutoscalingRecommendationAttributes) o;
    return Objects.equals(this.allocations, clusterAutoscalingRecommendationAttributes.allocations)
        && Objects.equals(
            this.cloudProvider, clusterAutoscalingRecommendationAttributes.cloudProvider)
        && Objects.equals(this.clusterId, clusterAutoscalingRecommendationAttributes.clusterId)
        && Objects.equals(this.clusterName, clusterAutoscalingRecommendationAttributes.clusterName)
        && Objects.equals(this.current, clusterAutoscalingRecommendationAttributes.current)
        && Objects.equals(this.nodepool, clusterAutoscalingRecommendationAttributes.nodepool)
        && Objects.equals(
            this.nodepoolSpec, clusterAutoscalingRecommendationAttributes.nodepoolSpec)
        && Objects.equals(
            this.parentNodepool, clusterAutoscalingRecommendationAttributes.parentNodepool)
        && Objects.equals(this.recommended, clusterAutoscalingRecommendationAttributes.recommended)
        && Objects.equals(this.region, clusterAutoscalingRecommendationAttributes.region)
        && Objects.equals(this.zones, clusterAutoscalingRecommendationAttributes.zones)
        && Objects.equals(
            this.additionalProperties,
            clusterAutoscalingRecommendationAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        allocations,
        cloudProvider,
        clusterId,
        clusterName,
        current,
        nodepool,
        nodepoolSpec,
        parentNodepool,
        recommended,
        region,
        zones,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ClusterAutoscalingRecommendationAttributes {\n");
    sb.append("    allocations: ").append(toIndentedString(allocations)).append("\n");
    sb.append("    cloudProvider: ").append(toIndentedString(cloudProvider)).append("\n");
    sb.append("    clusterId: ").append(toIndentedString(clusterId)).append("\n");
    sb.append("    clusterName: ").append(toIndentedString(clusterName)).append("\n");
    sb.append("    current: ").append(toIndentedString(current)).append("\n");
    sb.append("    nodepool: ").append(toIndentedString(nodepool)).append("\n");
    sb.append("    nodepoolSpec: ").append(toIndentedString(nodepoolSpec)).append("\n");
    sb.append("    parentNodepool: ").append(toIndentedString(parentNodepool)).append("\n");
    sb.append("    recommended: ").append(toIndentedString(recommended)).append("\n");
    sb.append("    region: ").append(toIndentedString(region)).append("\n");
    sb.append("    zones: ").append(toIndentedString(zones)).append("\n");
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

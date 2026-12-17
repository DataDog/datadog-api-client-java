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
import java.util.Objects;

/** Failing infrastructure that caused a Bits Deployment Analysis rule failure. */
@JsonPropertyOrder({
  DeploymentGatesRuleInfraRootCause.JSON_PROPERTY_RESOURCE,
  DeploymentGatesRuleInfraRootCause.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class DeploymentGatesRuleInfraRootCause {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_RESOURCE = "resource";
  private String resource;

  public static final String JSON_PROPERTY_TYPE = "type";
  private DeploymentGatesRuleInfraRootCauseType type;

  public DeploymentGatesRuleInfraRootCause() {}

  @JsonCreator
  public DeploymentGatesRuleInfraRootCause(
      @JsonProperty(required = true, value = JSON_PROPERTY_RESOURCE) String resource,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          DeploymentGatesRuleInfraRootCauseType type) {
    this.resource = resource;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public DeploymentGatesRuleInfraRootCause resource(String resource) {
    this.resource = resource;
    return this;
  }

  /**
   * The failing infrastructure, as a Datadog tag.
   *
   * @return resource
   */
  @JsonProperty(JSON_PROPERTY_RESOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getResource() {
    return resource;
  }

  public void setResource(String resource) {
    this.resource = resource;
  }

  public DeploymentGatesRuleInfraRootCause type(DeploymentGatesRuleInfraRootCauseType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The type identifier for an infrastructure root cause.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public DeploymentGatesRuleInfraRootCauseType getType() {
    return type;
  }

  public void setType(DeploymentGatesRuleInfraRootCauseType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  /** Return true if this DeploymentGatesRuleInfraRootCause object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DeploymentGatesRuleInfraRootCause deploymentGatesRuleInfraRootCause =
        (DeploymentGatesRuleInfraRootCause) o;
    return Objects.equals(this.resource, deploymentGatesRuleInfraRootCause.resource)
        && Objects.equals(this.type, deploymentGatesRuleInfraRootCause.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(resource, type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DeploymentGatesRuleInfraRootCause {\n");
    sb.append("    resource: ").append(toIndentedString(resource)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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

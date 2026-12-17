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

/** Another service at fault for a Bits Deployment Analysis rule failure. */
@JsonPropertyOrder({
  DeploymentGatesRuleServiceRootCause.JSON_PROPERTY_SERVICE,
  DeploymentGatesRuleServiceRootCause.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class DeploymentGatesRuleServiceRootCause {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_SERVICE = "service";
  private String service;

  public static final String JSON_PROPERTY_TYPE = "type";
  private DeploymentGatesRuleServiceRootCauseType type;

  public DeploymentGatesRuleServiceRootCause() {}

  @JsonCreator
  public DeploymentGatesRuleServiceRootCause(
      @JsonProperty(required = true, value = JSON_PROPERTY_SERVICE) String service,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          DeploymentGatesRuleServiceRootCauseType type) {
    this.service = service;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public DeploymentGatesRuleServiceRootCause service(String service) {
    this.service = service;
    return this;
  }

  /**
   * The other service at fault, which the deployed service calls or is called by.
   *
   * @return service
   */
  @JsonProperty(JSON_PROPERTY_SERVICE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getService() {
    return service;
  }

  public void setService(String service) {
    this.service = service;
  }

  public DeploymentGatesRuleServiceRootCause type(DeploymentGatesRuleServiceRootCauseType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The type identifier for a service root cause.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public DeploymentGatesRuleServiceRootCauseType getType() {
    return type;
  }

  public void setType(DeploymentGatesRuleServiceRootCauseType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  /** Return true if this DeploymentGatesRuleServiceRootCause object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DeploymentGatesRuleServiceRootCause deploymentGatesRuleServiceRootCause =
        (DeploymentGatesRuleServiceRootCause) o;
    return Objects.equals(this.service, deploymentGatesRuleServiceRootCause.service)
        && Objects.equals(this.type, deploymentGatesRuleServiceRootCause.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(service, type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DeploymentGatesRuleServiceRootCause {\n");
    sb.append("    service: ").append(toIndentedString(service)).append("\n");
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

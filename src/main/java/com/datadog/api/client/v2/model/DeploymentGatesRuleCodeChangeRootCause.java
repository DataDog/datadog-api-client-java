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

/** A commit in the deployed range that caused a Bits Deployment Analysis rule failure. */
@JsonPropertyOrder({
  DeploymentGatesRuleCodeChangeRootCause.JSON_PROPERTY_COMMIT_SHA,
  DeploymentGatesRuleCodeChangeRootCause.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class DeploymentGatesRuleCodeChangeRootCause {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMMIT_SHA = "commit_sha";
  private String commitSha;

  public static final String JSON_PROPERTY_TYPE = "type";
  private DeploymentGatesRuleCodeChangeRootCauseType type;

  public DeploymentGatesRuleCodeChangeRootCause() {}

  @JsonCreator
  public DeploymentGatesRuleCodeChangeRootCause(
      @JsonProperty(required = true, value = JSON_PROPERTY_COMMIT_SHA) String commitSha,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          DeploymentGatesRuleCodeChangeRootCauseType type) {
    this.commitSha = commitSha;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public DeploymentGatesRuleCodeChangeRootCause commitSha(String commitSha) {
    this.commitSha = commitSha;
    return this;
  }

  /**
   * The commit in the deployed range that caused the failure.
   *
   * @return commitSha
   */
  @JsonProperty(JSON_PROPERTY_COMMIT_SHA)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCommitSha() {
    return commitSha;
  }

  public void setCommitSha(String commitSha) {
    this.commitSha = commitSha;
  }

  public DeploymentGatesRuleCodeChangeRootCause type(
      DeploymentGatesRuleCodeChangeRootCauseType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The type identifier for a code change root cause.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public DeploymentGatesRuleCodeChangeRootCauseType getType() {
    return type;
  }

  public void setType(DeploymentGatesRuleCodeChangeRootCauseType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  /** Return true if this DeploymentGatesRuleCodeChangeRootCause object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DeploymentGatesRuleCodeChangeRootCause deploymentGatesRuleCodeChangeRootCause =
        (DeploymentGatesRuleCodeChangeRootCause) o;
    return Objects.equals(this.commitSha, deploymentGatesRuleCodeChangeRootCause.commitSha)
        && Objects.equals(this.type, deploymentGatesRuleCodeChangeRootCause.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(commitSha, type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DeploymentGatesRuleCodeChangeRootCause {\n");
    sb.append("    commitSha: ").append(toIndentedString(commitSha)).append("\n");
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

/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.bitsai.v2.model;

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

/** A process in a process tree. */
@JsonPropertyOrder({
  SecurityAgentInvestigationLineageProcess.JSON_PROPERTY_COMMAND_LINE,
  SecurityAgentInvestigationLineageProcess.JSON_PROPERTY_IMAGE_PATH,
  SecurityAgentInvestigationLineageProcess.JSON_PROPERTY_IS_ALERT_PROCESS,
  SecurityAgentInvestigationLineageProcess.JSON_PROPERTY_PARENT_PROCESS_ID,
  SecurityAgentInvestigationLineageProcess.JSON_PROPERTY_PARENT_START_TIME,
  SecurityAgentInvestigationLineageProcess.JSON_PROPERTY_PID,
  SecurityAgentInvestigationLineageProcess.JSON_PROPERTY_PROCESS_ID,
  SecurityAgentInvestigationLineageProcess.JSON_PROPERTY_START_TIME,
  SecurityAgentInvestigationLineageProcess.JSON_PROPERTY_STEP,
  SecurityAgentInvestigationLineageProcess.JSON_PROPERTY_VERDICT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentInvestigationLineageProcess {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMMAND_LINE = "command_line";
  private String commandLine;

  public static final String JSON_PROPERTY_IMAGE_PATH = "image_path";
  private String imagePath;

  public static final String JSON_PROPERTY_IS_ALERT_PROCESS = "is_alert_process";
  private Boolean isAlertProcess;

  public static final String JSON_PROPERTY_PARENT_PROCESS_ID = "parent_process_id";
  private String parentProcessId;

  public static final String JSON_PROPERTY_PARENT_START_TIME = "parent_start_time";
  private String parentStartTime;

  public static final String JSON_PROPERTY_PID = "pid";
  private Long pid;

  public static final String JSON_PROPERTY_PROCESS_ID = "process_id";
  private String processId;

  public static final String JSON_PROPERTY_START_TIME = "start_time";
  private String startTime;

  public static final String JSON_PROPERTY_STEP = "step";
  private String step;

  public static final String JSON_PROPERTY_VERDICT = "verdict";
  private SecurityAgentInvestigationLineageProcessVerdict verdict;

  public SecurityAgentInvestigationLineageProcess() {}

  @JsonCreator
  public SecurityAgentInvestigationLineageProcess(
      @JsonProperty(required = true, value = JSON_PROPERTY_IS_ALERT_PROCESS) Boolean isAlertProcess,
      @JsonProperty(required = true, value = JSON_PROPERTY_PROCESS_ID) String processId) {
    this.isAlertProcess = isAlertProcess;
    this.processId = processId;
  }

  public SecurityAgentInvestigationLineageProcess commandLine(String commandLine) {
    this.commandLine = commandLine;
    return this;
  }

  /**
   * Command line of the process. URLs and email addresses in it are rewritten so they can't be
   * clicked, such as <code>hxxps://example[.]com</code>.
   *
   * @return commandLine
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COMMAND_LINE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCommandLine() {
    return commandLine;
  }

  public void setCommandLine(String commandLine) {
    this.commandLine = commandLine;
  }

  public SecurityAgentInvestigationLineageProcess imagePath(String imagePath) {
    this.imagePath = imagePath;
    return this;
  }

  /**
   * Path of the process's executable.
   *
   * @return imagePath
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IMAGE_PATH)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getImagePath() {
    return imagePath;
  }

  public void setImagePath(String imagePath) {
    this.imagePath = imagePath;
  }

  public SecurityAgentInvestigationLineageProcess isAlertProcess(Boolean isAlertProcess) {
    this.isAlertProcess = isAlertProcess;
    return this;
  }

  /**
   * Whether the alert was raised on this process.
   *
   * @return isAlertProcess
   */
  @JsonProperty(JSON_PROPERTY_IS_ALERT_PROCESS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsAlertProcess() {
    return isAlertProcess;
  }

  public void setIsAlertProcess(Boolean isAlertProcess) {
    this.isAlertProcess = isAlertProcess;
  }

  public SecurityAgentInvestigationLineageProcess parentProcessId(String parentProcessId) {
    this.parentProcessId = parentProcessId;
    return this;
  }

  /**
   * ID of the parent process.
   *
   * @return parentProcessId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PARENT_PROCESS_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getParentProcessId() {
    return parentProcessId;
  }

  public void setParentProcessId(String parentProcessId) {
    this.parentProcessId = parentProcessId;
  }

  public SecurityAgentInvestigationLineageProcess parentStartTime(String parentStartTime) {
    this.parentStartTime = parentStartTime;
    return this;
  }

  /**
   * When the parent process started.
   *
   * @return parentStartTime
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PARENT_START_TIME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getParentStartTime() {
    return parentStartTime;
  }

  public void setParentStartTime(String parentStartTime) {
    this.parentStartTime = parentStartTime;
  }

  public SecurityAgentInvestigationLineageProcess pid(Long pid) {
    this.pid = pid;
    return this;
  }

  /**
   * Operating system ID of the process.
   *
   * @return pid
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getPid() {
    return pid;
  }

  public void setPid(Long pid) {
    this.pid = pid;
  }

  public SecurityAgentInvestigationLineageProcess processId(String processId) {
    this.processId = processId;
    return this;
  }

  /**
   * ID of the process, as the endpoint security product reports it.
   *
   * @return processId
   */
  @JsonProperty(JSON_PROPERTY_PROCESS_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getProcessId() {
    return processId;
  }

  public void setProcessId(String processId) {
    this.processId = processId;
  }

  public SecurityAgentInvestigationLineageProcess startTime(String startTime) {
    this.startTime = startTime;
    return this;
  }

  /**
   * When the process started.
   *
   * @return startTime
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_START_TIME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getStartTime() {
    return startTime;
  }

  public void setStartTime(String startTime) {
    this.startTime = startTime;
  }

  public SecurityAgentInvestigationLineageProcess step(String step) {
    this.step = step;
    return this;
  }

  /**
   * The step that investigated this process, as named in <code>steps</code>.
   *
   * @return step
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STEP)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getStep() {
    return step;
  }

  public void setStep(String step) {
    this.step = step;
  }

  public SecurityAgentInvestigationLineageProcess verdict(
      SecurityAgentInvestigationLineageProcessVerdict verdict) {
    this.verdict = verdict;
    this.unparsed |= !verdict.isValid();
    return this;
  }

  /**
   * Verdict on the process. Absent when the process has none.
   *
   * @return verdict
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VERDICT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SecurityAgentInvestigationLineageProcessVerdict getVerdict() {
    return verdict;
  }

  public void setVerdict(SecurityAgentInvestigationLineageProcessVerdict verdict) {
    if (!verdict.isValid()) {
      this.unparsed = true;
    }
    this.verdict = verdict;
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
   * @return SecurityAgentInvestigationLineageProcess
   */
  @JsonAnySetter
  public SecurityAgentInvestigationLineageProcess putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityAgentInvestigationLineageProcess object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentInvestigationLineageProcess securityAgentInvestigationLineageProcess =
        (SecurityAgentInvestigationLineageProcess) o;
    return Objects.equals(this.commandLine, securityAgentInvestigationLineageProcess.commandLine)
        && Objects.equals(this.imagePath, securityAgentInvestigationLineageProcess.imagePath)
        && Objects.equals(
            this.isAlertProcess, securityAgentInvestigationLineageProcess.isAlertProcess)
        && Objects.equals(
            this.parentProcessId, securityAgentInvestigationLineageProcess.parentProcessId)
        && Objects.equals(
            this.parentStartTime, securityAgentInvestigationLineageProcess.parentStartTime)
        && Objects.equals(this.pid, securityAgentInvestigationLineageProcess.pid)
        && Objects.equals(this.processId, securityAgentInvestigationLineageProcess.processId)
        && Objects.equals(this.startTime, securityAgentInvestigationLineageProcess.startTime)
        && Objects.equals(this.step, securityAgentInvestigationLineageProcess.step)
        && Objects.equals(this.verdict, securityAgentInvestigationLineageProcess.verdict)
        && Objects.equals(
            this.additionalProperties,
            securityAgentInvestigationLineageProcess.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        commandLine,
        imagePath,
        isAlertProcess,
        parentProcessId,
        parentStartTime,
        pid,
        processId,
        startTime,
        step,
        verdict,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentInvestigationLineageProcess {\n");
    sb.append("    commandLine: ").append(toIndentedString(commandLine)).append("\n");
    sb.append("    imagePath: ").append(toIndentedString(imagePath)).append("\n");
    sb.append("    isAlertProcess: ").append(toIndentedString(isAlertProcess)).append("\n");
    sb.append("    parentProcessId: ").append(toIndentedString(parentProcessId)).append("\n");
    sb.append("    parentStartTime: ").append(toIndentedString(parentStartTime)).append("\n");
    sb.append("    pid: ").append(toIndentedString(pid)).append("\n");
    sb.append("    processId: ").append(toIndentedString(processId)).append("\n");
    sb.append("    startTime: ").append(toIndentedString(startTime)).append("\n");
    sb.append("    step: ").append(toIndentedString(step)).append("\n");
    sb.append("    verdict: ").append(toIndentedString(verdict)).append("\n");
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

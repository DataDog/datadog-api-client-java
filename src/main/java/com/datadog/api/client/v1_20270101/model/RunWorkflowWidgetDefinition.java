/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Run workflow is widget that allows you to run a workflow from a dashboard. */
@JsonPropertyOrder({
  RunWorkflowWidgetDefinition.JSON_PROPERTY_DESCRIPTION,
  RunWorkflowWidgetDefinition.JSON_PROPERTY_INPUTS,
  RunWorkflowWidgetDefinition.JSON_PROPERTY_NOTES,
  RunWorkflowWidgetDefinition.JSON_PROPERTY_TITLE,
  RunWorkflowWidgetDefinition.JSON_PROPERTY_TITLE_ALIGN,
  RunWorkflowWidgetDefinition.JSON_PROPERTY_TITLE_SIZE,
  RunWorkflowWidgetDefinition.JSON_PROPERTY_TYPE,
  RunWorkflowWidgetDefinition.JSON_PROPERTY_WORKFLOW_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RunWorkflowWidgetDefinition {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_INPUTS = "inputs";
  private List<RunWorkflowExecutionInput> inputs = null;

  public static final String JSON_PROPERTY_NOTES = "notes";
  private String notes;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public static final String JSON_PROPERTY_TITLE_ALIGN = "title_align";
  private WidgetTextAlign titleAlign;

  public static final String JSON_PROPERTY_TITLE_SIZE = "title_size";
  private String titleSize;

  public static final String JSON_PROPERTY_TYPE = "type";
  private RunWorkflowWidgetDefinitionType type;

  public static final String JSON_PROPERTY_WORKFLOW_ID = "workflow_id";
  private String workflowId;

  public RunWorkflowWidgetDefinition() {}

  @JsonCreator
  public RunWorkflowWidgetDefinition(
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          RunWorkflowWidgetDefinitionType type,
      @JsonProperty(required = true, value = JSON_PROPERTY_WORKFLOW_ID) String workflowId) {
    this.type = type;
    this.unparsed |= !type.isValid();
    this.workflowId = workflowId;
  }

  public RunWorkflowWidgetDefinition description(String description) {
    this.description = description;
    return this;
  }

  /**
   * The description of the widget.
   *
   * @return description
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public RunWorkflowWidgetDefinition inputs(List<RunWorkflowExecutionInput> inputs) {
    this.inputs = inputs;
    if (inputs != null) {
      for (RunWorkflowExecutionInput item : inputs) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public RunWorkflowWidgetDefinition addInputsItem(RunWorkflowExecutionInput inputsItem) {
    if (this.inputs == null) {
      this.inputs = new ArrayList<>();
    }
    this.inputs.add(inputsItem);
    this.unparsed |= inputsItem.unparsed;
    return this;
  }

  /**
   * Array of workflow inputs to map to dashboard template variables.
   *
   * @return inputs
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INPUTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<RunWorkflowExecutionInput> getInputs() {
    return inputs;
  }

  public void setInputs(List<RunWorkflowExecutionInput> inputs) {
    this.inputs = inputs;
    if (inputs != null) {
      for (RunWorkflowExecutionInput item : inputs) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public RunWorkflowWidgetDefinition notes(String notes) {
    this.notes = notes;
    return this;
  }

  /**
   * Optional free-form notes associated with the widget.
   *
   * @return notes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NOTES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getNotes() {
    return notes;
  }

  public void setNotes(String notes) {
    this.notes = notes;
  }

  public RunWorkflowWidgetDefinition title(String title) {
    this.title = title;
    return this;
  }

  /**
   * Title of the widget.
   *
   * @return title
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TITLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public RunWorkflowWidgetDefinition titleAlign(WidgetTextAlign titleAlign) {
    this.titleAlign = titleAlign;
    this.unparsed |= !titleAlign.isValid();
    return this;
  }

  /**
   * Widget Text Align.
   *
   * @return titleAlign
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TITLE_ALIGN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public WidgetTextAlign getTitleAlign() {
    return titleAlign;
  }

  public void setTitleAlign(WidgetTextAlign titleAlign) {
    if (!titleAlign.isValid()) {
      this.unparsed = true;
    }
    this.titleAlign = titleAlign;
  }

  public RunWorkflowWidgetDefinition titleSize(String titleSize) {
    this.titleSize = titleSize;
    return this;
  }

  /**
   * Size of the title.
   *
   * @return titleSize
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TITLE_SIZE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTitleSize() {
    return titleSize;
  }

  public void setTitleSize(String titleSize) {
    this.titleSize = titleSize;
  }

  public RunWorkflowWidgetDefinition type(RunWorkflowWidgetDefinitionType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Type discriminator.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public RunWorkflowWidgetDefinitionType getType() {
    return type;
  }

  public void setType(RunWorkflowWidgetDefinitionType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  public RunWorkflowWidgetDefinition workflowId(String workflowId) {
    this.workflowId = workflowId;
    return this;
  }

  /**
   * Workflow id.
   *
   * @return workflowId
   */
  @JsonProperty(JSON_PROPERTY_WORKFLOW_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getWorkflowId() {
    return workflowId;
  }

  public void setWorkflowId(String workflowId) {
    this.workflowId = workflowId;
  }

  /** Return true if this RunWorkflowWidgetDefinition object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RunWorkflowWidgetDefinition runWorkflowWidgetDefinition = (RunWorkflowWidgetDefinition) o;
    return Objects.equals(this.description, runWorkflowWidgetDefinition.description)
        && Objects.equals(this.inputs, runWorkflowWidgetDefinition.inputs)
        && Objects.equals(this.notes, runWorkflowWidgetDefinition.notes)
        && Objects.equals(this.title, runWorkflowWidgetDefinition.title)
        && Objects.equals(this.titleAlign, runWorkflowWidgetDefinition.titleAlign)
        && Objects.equals(this.titleSize, runWorkflowWidgetDefinition.titleSize)
        && Objects.equals(this.type, runWorkflowWidgetDefinition.type)
        && Objects.equals(this.workflowId, runWorkflowWidgetDefinition.workflowId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(description, inputs, notes, title, titleAlign, titleSize, type, workflowId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RunWorkflowWidgetDefinition {\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    inputs: ").append(toIndentedString(inputs)).append("\n");
    sb.append("    notes: ").append(toIndentedString(notes)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    titleAlign: ").append(toIndentedString(titleAlign)).append("\n");
    sb.append("    titleSize: ").append(toIndentedString(titleSize)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    workflowId: ").append(toIndentedString(workflowId)).append("\n");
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

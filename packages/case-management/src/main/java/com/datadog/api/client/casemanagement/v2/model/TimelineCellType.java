/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.casemanagement.v2.model;

import com.datadog.api.client.core.ModelEnum;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * The type of the timeline event. <code>COMMENT</code> cells carry a comment message, <code>
 * CASE_CREATED</code> the work item's initial fields, <code>CASE_LIFECYCLE</code> a status change,
 * <code>ATTRIBUTE_UPDATE</code> and <code>CUSTOM_ATTRIBUTE_UPDATED</code> a field change. The other
 * types have no typed content, so strictly typed clients receive their <code>cell_content</code>
 * unparsed.
 */
@JsonSerialize(using = TimelineCellType.TimelineCellTypeSerializer.class)
public class TimelineCellType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "COMMENT",
              "ATTRIBUTE_UPDATE",
              "CASE_LIFECYCLE",
              "CASE_CREATED",
              "INTEGRATION",
              "NOTEBOOK_ADDED",
              "AUTO_CLOSED",
              "PROJECT_UPDATED",
              "EC_SIGNALS_DELETED",
              "CUSTOM",
              "RECOMMENDATION_ERROR_TRACKING_FIX",
              "CASE_LINK_AFFECTED",
              "CASE_MERGED",
              "CUSTOM_ATTRIBUTE_UPDATED",
              "ATTACHMENT",
              "REVIEW_DECISIONS_REQUESTED",
              "REVIEW_DECISION_RESOLVED",
              "REVIEW_DELETED",
              "REVIEW_UPDATED",
              "AGENT_SESSION_STARTED"));

  public static final TimelineCellType COMMENT = new TimelineCellType("COMMENT");
  public static final TimelineCellType ATTRIBUTE_UPDATE = new TimelineCellType("ATTRIBUTE_UPDATE");
  public static final TimelineCellType CASE_LIFECYCLE = new TimelineCellType("CASE_LIFECYCLE");
  public static final TimelineCellType CASE_CREATED = new TimelineCellType("CASE_CREATED");
  public static final TimelineCellType INTEGRATION = new TimelineCellType("INTEGRATION");
  public static final TimelineCellType NOTEBOOK_ADDED = new TimelineCellType("NOTEBOOK_ADDED");
  public static final TimelineCellType AUTO_CLOSED = new TimelineCellType("AUTO_CLOSED");
  public static final TimelineCellType PROJECT_UPDATED = new TimelineCellType("PROJECT_UPDATED");
  public static final TimelineCellType EC_SIGNALS_DELETED =
      new TimelineCellType("EC_SIGNALS_DELETED");
  public static final TimelineCellType CUSTOM = new TimelineCellType("CUSTOM");
  public static final TimelineCellType RECOMMENDATION_ERROR_TRACKING_FIX =
      new TimelineCellType("RECOMMENDATION_ERROR_TRACKING_FIX");
  public static final TimelineCellType CASE_LINK_AFFECTED =
      new TimelineCellType("CASE_LINK_AFFECTED");
  public static final TimelineCellType CASE_MERGED = new TimelineCellType("CASE_MERGED");
  public static final TimelineCellType CUSTOM_ATTRIBUTE_UPDATED =
      new TimelineCellType("CUSTOM_ATTRIBUTE_UPDATED");
  public static final TimelineCellType ATTACHMENT = new TimelineCellType("ATTACHMENT");
  public static final TimelineCellType REVIEW_DECISIONS_REQUESTED =
      new TimelineCellType("REVIEW_DECISIONS_REQUESTED");
  public static final TimelineCellType REVIEW_DECISION_RESOLVED =
      new TimelineCellType("REVIEW_DECISION_RESOLVED");
  public static final TimelineCellType REVIEW_DELETED = new TimelineCellType("REVIEW_DELETED");
  public static final TimelineCellType REVIEW_UPDATED = new TimelineCellType("REVIEW_UPDATED");
  public static final TimelineCellType AGENT_SESSION_STARTED =
      new TimelineCellType("AGENT_SESSION_STARTED");

  TimelineCellType(String value) {
    super(value, allowedValues);
  }

  public static class TimelineCellTypeSerializer extends StdSerializer<TimelineCellType> {
    public TimelineCellTypeSerializer(Class<TimelineCellType> t) {
      super(t);
    }

    public TimelineCellTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(TimelineCellType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TimelineCellType fromValue(String value) {
    return new TimelineCellType(value);
  }
}

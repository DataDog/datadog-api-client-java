/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.errortracking.v2.model;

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

/** Type of the life cycle event. */
@JsonSerialize(using = IssueLifecycleEventType.IssueLifecycleEventTypeSerializer.class)
public class IssueLifecycleEventType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("error_tracking_issue_state_change"));

  public static final IssueLifecycleEventType ERROR_TRACKING_ISSUE_STATE_CHANGE =
      new IssueLifecycleEventType("error_tracking_issue_state_change");

  IssueLifecycleEventType(String value) {
    super(value, allowedValues);
  }

  public static class IssueLifecycleEventTypeSerializer
      extends StdSerializer<IssueLifecycleEventType> {
    public IssueLifecycleEventTypeSerializer(Class<IssueLifecycleEventType> t) {
      super(t);
    }

    public IssueLifecycleEventTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IssueLifecycleEventType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IssueLifecycleEventType fromValue(String value) {
    return new IssueLifecycleEventType(value);
  }
}

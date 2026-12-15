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

/** Type of the object. */
@JsonSerialize(using = IssueSnoozeRequestDataType.IssueSnoozeRequestDataTypeSerializer.class)
public class IssueSnoozeRequestDataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("error_tracking_issue"));

  public static final IssueSnoozeRequestDataType ERROR_TRACKING_ISSUE =
      new IssueSnoozeRequestDataType("error_tracking_issue");

  IssueSnoozeRequestDataType(String value) {
    super(value, allowedValues);
  }

  public static class IssueSnoozeRequestDataTypeSerializer
      extends StdSerializer<IssueSnoozeRequestDataType> {
    public IssueSnoozeRequestDataTypeSerializer(Class<IssueSnoozeRequestDataType> t) {
      super(t);
    }

    public IssueSnoozeRequestDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IssueSnoozeRequestDataType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IssueSnoozeRequestDataType fromValue(String value) {
    return new IssueSnoozeRequestDataType(value);
  }
}

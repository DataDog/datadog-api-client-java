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
@JsonSerialize(
    using = IssueUpdateAssigneeRequestDataType.IssueUpdateAssigneeRequestDataTypeSerializer.class)
public class IssueUpdateAssigneeRequestDataType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("assignee"));

  public static final IssueUpdateAssigneeRequestDataType ASSIGNEE =
      new IssueUpdateAssigneeRequestDataType("assignee");

  IssueUpdateAssigneeRequestDataType(String value) {
    super(value, allowedValues);
  }

  public static class IssueUpdateAssigneeRequestDataTypeSerializer
      extends StdSerializer<IssueUpdateAssigneeRequestDataType> {
    public IssueUpdateAssigneeRequestDataTypeSerializer(
        Class<IssueUpdateAssigneeRequestDataType> t) {
      super(t);
    }

    public IssueUpdateAssigneeRequestDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IssueUpdateAssigneeRequestDataType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IssueUpdateAssigneeRequestDataType fromValue(String value) {
    return new IssueUpdateAssigneeRequestDataType(value);
  }
}

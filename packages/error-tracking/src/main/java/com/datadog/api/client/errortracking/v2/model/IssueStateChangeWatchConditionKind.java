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

/** Kind of the watch condition that was met. */
@JsonSerialize(
    using = IssueStateChangeWatchConditionKind.IssueStateChangeWatchConditionKindSerializer.class)
public class IssueStateChangeWatchConditionKind extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("OCCURRENCES", "CARDINALITY", "ELAPSED_TIME"));

  public static final IssueStateChangeWatchConditionKind OCCURRENCES =
      new IssueStateChangeWatchConditionKind("OCCURRENCES");
  public static final IssueStateChangeWatchConditionKind CARDINALITY =
      new IssueStateChangeWatchConditionKind("CARDINALITY");
  public static final IssueStateChangeWatchConditionKind ELAPSED_TIME =
      new IssueStateChangeWatchConditionKind("ELAPSED_TIME");

  IssueStateChangeWatchConditionKind(String value) {
    super(value, allowedValues);
  }

  public static class IssueStateChangeWatchConditionKindSerializer
      extends StdSerializer<IssueStateChangeWatchConditionKind> {
    public IssueStateChangeWatchConditionKindSerializer(
        Class<IssueStateChangeWatchConditionKind> t) {
      super(t);
    }

    public IssueStateChangeWatchConditionKindSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IssueStateChangeWatchConditionKind value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IssueStateChangeWatchConditionKind fromValue(String value) {
    return new IssueStateChangeWatchConditionKind(value);
  }
}

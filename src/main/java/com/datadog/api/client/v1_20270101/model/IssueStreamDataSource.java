/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

import com.datadog.api.client.ModelEnum;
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

/** Data source for Error Tracking issue stream queries. */
@JsonSerialize(using = IssueStreamDataSource.IssueStreamDataSourceSerializer.class)
public class IssueStreamDataSource extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "apm_issue_stream", "rum_issue_stream", "logs_issue_stream", "issue_stream"));

  public static final IssueStreamDataSource APM_ISSUE_STREAM =
      new IssueStreamDataSource("apm_issue_stream");
  public static final IssueStreamDataSource RUM_ISSUE_STREAM =
      new IssueStreamDataSource("rum_issue_stream");
  public static final IssueStreamDataSource LOGS_ISSUE_STREAM =
      new IssueStreamDataSource("logs_issue_stream");
  public static final IssueStreamDataSource ISSUE_STREAM =
      new IssueStreamDataSource("issue_stream");

  IssueStreamDataSource(String value) {
    super(value, allowedValues);
  }

  public static class IssueStreamDataSourceSerializer extends StdSerializer<IssueStreamDataSource> {
    public IssueStreamDataSourceSerializer(Class<IssueStreamDataSource> t) {
      super(t);
    }

    public IssueStreamDataSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IssueStreamDataSource value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IssueStreamDataSource fromValue(String value) {
    return new IssueStreamDataSource(value);
  }
}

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

/** What happened to the pull request. */
@JsonSerialize(
    using = IssueStateChangePullRequestEvent.IssueStateChangePullRequestEventSerializer.class)
public class IssueStateChangePullRequestEvent extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("linked", "unlinked", "merged", "closed", "reopened"));

  public static final IssueStateChangePullRequestEvent LINKED =
      new IssueStateChangePullRequestEvent("linked");
  public static final IssueStateChangePullRequestEvent UNLINKED =
      new IssueStateChangePullRequestEvent("unlinked");
  public static final IssueStateChangePullRequestEvent MERGED =
      new IssueStateChangePullRequestEvent("merged");
  public static final IssueStateChangePullRequestEvent CLOSED =
      new IssueStateChangePullRequestEvent("closed");
  public static final IssueStateChangePullRequestEvent REOPENED =
      new IssueStateChangePullRequestEvent("reopened");

  IssueStateChangePullRequestEvent(String value) {
    super(value, allowedValues);
  }

  public static class IssueStateChangePullRequestEventSerializer
      extends StdSerializer<IssueStateChangePullRequestEvent> {
    public IssueStateChangePullRequestEventSerializer(Class<IssueStateChangePullRequestEvent> t) {
      super(t);
    }

    public IssueStateChangePullRequestEventSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IssueStateChangePullRequestEvent value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IssueStateChangePullRequestEvent fromValue(String value) {
    return new IssueStateChangePullRequestEvent(value);
  }
}

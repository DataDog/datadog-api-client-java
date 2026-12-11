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

/** Why the issue state changed. */
@JsonSerialize(
    using = IssueStateChangeByPublicApiReason.IssueStateChangeByPublicApiReasonSerializer.class)
public class IssueStateChangeByPublicApiReason extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("PUBLIC_API"));

  public static final IssueStateChangeByPublicApiReason PUBLIC_API =
      new IssueStateChangeByPublicApiReason("PUBLIC_API");

  IssueStateChangeByPublicApiReason(String value) {
    super(value, allowedValues);
  }

  public static class IssueStateChangeByPublicApiReasonSerializer
      extends StdSerializer<IssueStateChangeByPublicApiReason> {
    public IssueStateChangeByPublicApiReasonSerializer(Class<IssueStateChangeByPublicApiReason> t) {
      super(t);
    }

    public IssueStateChangeByPublicApiReasonSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IssueStateChangeByPublicApiReason value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IssueStateChangeByPublicApiReason fromValue(String value) {
    return new IssueStateChangeByPublicApiReason(value);
  }
}

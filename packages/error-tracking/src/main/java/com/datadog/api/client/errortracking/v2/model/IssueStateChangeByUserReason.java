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
@JsonSerialize(using = IssueStateChangeByUserReason.IssueStateChangeByUserReasonSerializer.class)
public class IssueStateChangeByUserReason extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("USER"));

  public static final IssueStateChangeByUserReason USER = new IssueStateChangeByUserReason("USER");

  IssueStateChangeByUserReason(String value) {
    super(value, allowedValues);
  }

  public static class IssueStateChangeByUserReasonSerializer
      extends StdSerializer<IssueStateChangeByUserReason> {
    public IssueStateChangeByUserReasonSerializer(Class<IssueStateChangeByUserReason> t) {
      super(t);
    }

    public IssueStateChangeByUserReasonSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IssueStateChangeByUserReason value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IssueStateChangeByUserReason fromValue(String value) {
    return new IssueStateChangeByUserReason(value);
  }
}

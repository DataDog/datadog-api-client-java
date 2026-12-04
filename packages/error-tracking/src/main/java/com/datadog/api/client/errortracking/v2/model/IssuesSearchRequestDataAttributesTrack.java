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

/**
 * Track of the events to query. Either <code>track</code> or <code>persona</code> must be
 * specified. If both are specified, <code>persona</code> is ignored.
 */
@JsonSerialize(
    using =
        IssuesSearchRequestDataAttributesTrack.IssuesSearchRequestDataAttributesTrackSerializer
            .class)
public class IssuesSearchRequestDataAttributesTrack extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("trace", "logs", "rum", "llmobs"));

  public static final IssuesSearchRequestDataAttributesTrack TRACE =
      new IssuesSearchRequestDataAttributesTrack("trace");
  public static final IssuesSearchRequestDataAttributesTrack LOGS =
      new IssuesSearchRequestDataAttributesTrack("logs");
  public static final IssuesSearchRequestDataAttributesTrack RUM =
      new IssuesSearchRequestDataAttributesTrack("rum");
  public static final IssuesSearchRequestDataAttributesTrack LLMOBS =
      new IssuesSearchRequestDataAttributesTrack("llmobs");

  IssuesSearchRequestDataAttributesTrack(String value) {
    super(value, allowedValues);
  }

  public static class IssuesSearchRequestDataAttributesTrackSerializer
      extends StdSerializer<IssuesSearchRequestDataAttributesTrack> {
    public IssuesSearchRequestDataAttributesTrackSerializer(
        Class<IssuesSearchRequestDataAttributesTrack> t) {
      super(t);
    }

    public IssuesSearchRequestDataAttributesTrackSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IssuesSearchRequestDataAttributesTrack value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IssuesSearchRequestDataAttributesTrack fromValue(String value) {
    return new IssuesSearchRequestDataAttributesTrack(value);
  }
}

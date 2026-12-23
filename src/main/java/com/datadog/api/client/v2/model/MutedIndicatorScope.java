/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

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

/**
 * Where the indicator is muted: <code>global</code> for the Datadog known-good list, <code>org
 * </code> for indicators muted by the organization, or <code>all</code> when both apply. To filter
 * for <code>all</code> rows, query <code>scope:global AND scope:org</code>.
 */
@JsonSerialize(using = MutedIndicatorScope.MutedIndicatorScopeSerializer.class)
public class MutedIndicatorScope extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("all", "global", "org"));

  public static final MutedIndicatorScope ALL = new MutedIndicatorScope("all");
  public static final MutedIndicatorScope GLOBAL = new MutedIndicatorScope("global");
  public static final MutedIndicatorScope ORG = new MutedIndicatorScope("org");

  MutedIndicatorScope(String value) {
    super(value, allowedValues);
  }

  public static class MutedIndicatorScopeSerializer extends StdSerializer<MutedIndicatorScope> {
    public MutedIndicatorScopeSerializer(Class<MutedIndicatorScope> t) {
      super(t);
    }

    public MutedIndicatorScopeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MutedIndicatorScope value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MutedIndicatorScope fromValue(String value) {
    return new MutedIndicatorScope(value);
  }
}

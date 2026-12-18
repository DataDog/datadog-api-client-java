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

/** Holdout analysis phase whose latest successful results to return. */
@JsonSerialize(
    using = ExperimentsHoldoutResultsPhase.ExperimentsHoldoutResultsPhaseSerializer.class)
public class ExperimentsHoldoutResultsPhase extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("preliminary", "primary"));

  public static final ExperimentsHoldoutResultsPhase PRELIMINARY =
      new ExperimentsHoldoutResultsPhase("preliminary");
  public static final ExperimentsHoldoutResultsPhase PRIMARY =
      new ExperimentsHoldoutResultsPhase("primary");

  ExperimentsHoldoutResultsPhase(String value) {
    super(value, allowedValues);
  }

  public static class ExperimentsHoldoutResultsPhaseSerializer
      extends StdSerializer<ExperimentsHoldoutResultsPhase> {
    public ExperimentsHoldoutResultsPhaseSerializer(Class<ExperimentsHoldoutResultsPhase> t) {
      super(t);
    }

    public ExperimentsHoldoutResultsPhaseSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ExperimentsHoldoutResultsPhase value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ExperimentsHoldoutResultsPhase fromValue(String value) {
    return new ExperimentsHoldoutResultsPhase(value);
  }
}

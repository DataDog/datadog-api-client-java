/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.experiments.v2.model;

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

/** Why no optimal variant is reported. Absent when one is, or when the cause isn't known. */
@JsonSerialize(
    using =
        ExperimentsBanditOptimalVariantUnavailableReason
            .ExperimentsBanditOptimalVariantUnavailableReasonSerializer.class)
public class ExperimentsBanditOptimalVariantUnavailableReason extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "NO_RESULTS_YET", "WARMUP", "NOT_ENOUGH_DATA", "NO_DIFFERENCE", "STATS_UNAVAILABLE"));

  public static final ExperimentsBanditOptimalVariantUnavailableReason NO_RESULTS_YET =
      new ExperimentsBanditOptimalVariantUnavailableReason("NO_RESULTS_YET");
  public static final ExperimentsBanditOptimalVariantUnavailableReason WARMUP =
      new ExperimentsBanditOptimalVariantUnavailableReason("WARMUP");
  public static final ExperimentsBanditOptimalVariantUnavailableReason NOT_ENOUGH_DATA =
      new ExperimentsBanditOptimalVariantUnavailableReason("NOT_ENOUGH_DATA");
  public static final ExperimentsBanditOptimalVariantUnavailableReason NO_DIFFERENCE =
      new ExperimentsBanditOptimalVariantUnavailableReason("NO_DIFFERENCE");
  public static final ExperimentsBanditOptimalVariantUnavailableReason STATS_UNAVAILABLE =
      new ExperimentsBanditOptimalVariantUnavailableReason("STATS_UNAVAILABLE");

  ExperimentsBanditOptimalVariantUnavailableReason(String value) {
    super(value, allowedValues);
  }

  public static class ExperimentsBanditOptimalVariantUnavailableReasonSerializer
      extends StdSerializer<ExperimentsBanditOptimalVariantUnavailableReason> {
    public ExperimentsBanditOptimalVariantUnavailableReasonSerializer(
        Class<ExperimentsBanditOptimalVariantUnavailableReason> t) {
      super(t);
    }

    public ExperimentsBanditOptimalVariantUnavailableReasonSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ExperimentsBanditOptimalVariantUnavailableReason value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ExperimentsBanditOptimalVariantUnavailableReason fromValue(String value) {
    return new ExperimentsBanditOptimalVariantUnavailableReason(value);
  }
}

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

/** Outcome of attempting to refresh one experiment. */
@JsonSerialize(
    using =
        ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome
            .ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcomeSerializer.class)
public class ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome
    extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "TRIGGERED",
              "SKIPPED_ALREADY_RUNNING",
              "SKIPPED_NOT_EDITABLE",
              "SKIPPED_ORG_AT_CAPACITY",
              "FAILED"));

  public static final ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome
      TRIGGERED =
          new ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome("TRIGGERED");
  public static final ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome
      SKIPPED_ALREADY_RUNNING =
          new ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome(
              "SKIPPED_ALREADY_RUNNING");
  public static final ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome
      SKIPPED_NOT_EDITABLE =
          new ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome(
              "SKIPPED_NOT_EDITABLE");
  public static final ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome
      SKIPPED_ORG_AT_CAPACITY =
          new ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome(
              "SKIPPED_ORG_AT_CAPACITY");
  public static final ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome FAILED =
      new ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome("FAILED");

  ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome(String value) {
    super(value, allowedValues);
  }

  public static class ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcomeSerializer
      extends StdSerializer<ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome> {
    public ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcomeSerializer(
        Class<ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome> t) {
      super(t);
    }

    public ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcomeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome fromValue(
      String value) {
    return new ExperimentsRefreshExperimentResultsBatchMetaV2DTOResultsItemsOutcome(value);
  }
}

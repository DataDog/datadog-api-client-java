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

/** Reason the diagnostic check could not be evaluated. */
@JsonSerialize(
    using =
        ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReason
            .ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReasonSerializer
            .class)
public class ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReason
    extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "NO_ASSIGNMENTS", "NO_DIMENSIONAL_DATA", "NO_METRIC_DATA", "ZERO_VARIANCE"));

  public static final
  ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReason NO_ASSIGNMENTS =
      new ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReason(
          "NO_ASSIGNMENTS");
  public static final
  ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReason
      NO_DIMENSIONAL_DATA =
          new ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReason(
              "NO_DIMENSIONAL_DATA");
  public static final
  ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReason NO_METRIC_DATA =
      new ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReason(
          "NO_METRIC_DATA");
  public static final
  ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReason ZERO_VARIANCE =
      new ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReason(
          "ZERO_VARIANCE");

  ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReason(String value) {
    super(value, allowedValues);
  }

  public static
  class ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReasonSerializer
      extends StdSerializer<
          ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReason> {
    public
    ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReasonSerializer(
        Class<ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReason> t) {
      super(t);
    }

    public
    ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReasonSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReason value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReason
      fromValue(String value) {
    return new ExperimentsExperimentDiagnosticsV2DTODataAttributesDiagnosticsItemsSkippedReason(
        value);
  }
}

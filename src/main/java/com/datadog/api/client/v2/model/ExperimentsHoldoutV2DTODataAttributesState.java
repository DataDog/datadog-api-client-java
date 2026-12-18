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

/** Lifecycle phase of the holdout. */
@JsonSerialize(
    using =
        ExperimentsHoldoutV2DTODataAttributesState
            .ExperimentsHoldoutV2DTODataAttributesStateSerializer.class)
public class ExperimentsHoldoutV2DTODataAttributesState extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "PENDING",
              "INCLUDING",
              "WAITING_FOR_ANALYSIS",
              "ANALYSING",
              "COMPLETE",
              "ARCHIVED",
              "UNKNOWN"));

  public static final ExperimentsHoldoutV2DTODataAttributesState PENDING =
      new ExperimentsHoldoutV2DTODataAttributesState("PENDING");
  public static final ExperimentsHoldoutV2DTODataAttributesState INCLUDING =
      new ExperimentsHoldoutV2DTODataAttributesState("INCLUDING");
  public static final ExperimentsHoldoutV2DTODataAttributesState WAITING_FOR_ANALYSIS =
      new ExperimentsHoldoutV2DTODataAttributesState("WAITING_FOR_ANALYSIS");
  public static final ExperimentsHoldoutV2DTODataAttributesState ANALYSING =
      new ExperimentsHoldoutV2DTODataAttributesState("ANALYSING");
  public static final ExperimentsHoldoutV2DTODataAttributesState COMPLETE =
      new ExperimentsHoldoutV2DTODataAttributesState("COMPLETE");
  public static final ExperimentsHoldoutV2DTODataAttributesState ARCHIVED =
      new ExperimentsHoldoutV2DTODataAttributesState("ARCHIVED");
  public static final ExperimentsHoldoutV2DTODataAttributesState UNKNOWN =
      new ExperimentsHoldoutV2DTODataAttributesState("UNKNOWN");

  ExperimentsHoldoutV2DTODataAttributesState(String value) {
    super(value, allowedValues);
  }

  public static class ExperimentsHoldoutV2DTODataAttributesStateSerializer
      extends StdSerializer<ExperimentsHoldoutV2DTODataAttributesState> {
    public ExperimentsHoldoutV2DTODataAttributesStateSerializer(
        Class<ExperimentsHoldoutV2DTODataAttributesState> t) {
      super(t);
    }

    public ExperimentsHoldoutV2DTODataAttributesStateSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ExperimentsHoldoutV2DTODataAttributesState value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ExperimentsHoldoutV2DTODataAttributesState fromValue(String value) {
    return new ExperimentsHoldoutV2DTODataAttributesState(value);
  }
}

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

/** Experiment holdout order resource type. */
@JsonSerialize(
    using =
        ExperimentsExperimentHoldoutOrderV2DTODataType
            .ExperimentsExperimentHoldoutOrderV2DTODataTypeSerializer.class)
public class ExperimentsExperimentHoldoutOrderV2DTODataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("experiment-holdout-orders"));

  public static final ExperimentsExperimentHoldoutOrderV2DTODataType EXPERIMENT_HOLDOUT_ORDERS =
      new ExperimentsExperimentHoldoutOrderV2DTODataType("experiment-holdout-orders");

  ExperimentsExperimentHoldoutOrderV2DTODataType(String value) {
    super(value, allowedValues);
  }

  public static class ExperimentsExperimentHoldoutOrderV2DTODataTypeSerializer
      extends StdSerializer<ExperimentsExperimentHoldoutOrderV2DTODataType> {
    public ExperimentsExperimentHoldoutOrderV2DTODataTypeSerializer(
        Class<ExperimentsExperimentHoldoutOrderV2DTODataType> t) {
      super(t);
    }

    public ExperimentsExperimentHoldoutOrderV2DTODataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ExperimentsExperimentHoldoutOrderV2DTODataType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ExperimentsExperimentHoldoutOrderV2DTODataType fromValue(String value) {
    return new ExperimentsExperimentHoldoutOrderV2DTODataType(value);
  }
}

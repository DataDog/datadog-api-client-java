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

/** Whether exposure uses a fixed fraction or a sequence of steps. */
@JsonSerialize(
    using =
        ExperimentsCreateExperimentV2RequestDataAttributesTrafficExposureMode
            .ExperimentsCreateExperimentV2RequestDataAttributesTrafficExposureModeSerializer.class)
public class ExperimentsCreateExperimentV2RequestDataAttributesTrafficExposureMode
    extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("STATIC", "STEPS"));

  public static final ExperimentsCreateExperimentV2RequestDataAttributesTrafficExposureMode STATIC =
      new ExperimentsCreateExperimentV2RequestDataAttributesTrafficExposureMode("STATIC");
  public static final ExperimentsCreateExperimentV2RequestDataAttributesTrafficExposureMode STEPS =
      new ExperimentsCreateExperimentV2RequestDataAttributesTrafficExposureMode("STEPS");

  ExperimentsCreateExperimentV2RequestDataAttributesTrafficExposureMode(String value) {
    super(value, allowedValues);
  }

  public static
  class ExperimentsCreateExperimentV2RequestDataAttributesTrafficExposureModeSerializer
      extends StdSerializer<ExperimentsCreateExperimentV2RequestDataAttributesTrafficExposureMode> {
    public ExperimentsCreateExperimentV2RequestDataAttributesTrafficExposureModeSerializer(
        Class<ExperimentsCreateExperimentV2RequestDataAttributesTrafficExposureMode> t) {
      super(t);
    }

    public ExperimentsCreateExperimentV2RequestDataAttributesTrafficExposureModeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ExperimentsCreateExperimentV2RequestDataAttributesTrafficExposureMode value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ExperimentsCreateExperimentV2RequestDataAttributesTrafficExposureMode fromValue(
      String value) {
    return new ExperimentsCreateExperimentV2RequestDataAttributesTrafficExposureMode(value);
  }
}

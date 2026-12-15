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

/** Traffic summary resource type. */
@JsonSerialize(
    using =
        ExperimentsTrafficSummaryV2DTODataType.ExperimentsTrafficSummaryV2DTODataTypeSerializer
            .class)
public class ExperimentsTrafficSummaryV2DTODataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("traffic-summary"));

  public static final ExperimentsTrafficSummaryV2DTODataType TRAFFIC_SUMMARY =
      new ExperimentsTrafficSummaryV2DTODataType("traffic-summary");

  ExperimentsTrafficSummaryV2DTODataType(String value) {
    super(value, allowedValues);
  }

  public static class ExperimentsTrafficSummaryV2DTODataTypeSerializer
      extends StdSerializer<ExperimentsTrafficSummaryV2DTODataType> {
    public ExperimentsTrafficSummaryV2DTODataTypeSerializer(
        Class<ExperimentsTrafficSummaryV2DTODataType> t) {
      super(t);
    }

    public ExperimentsTrafficSummaryV2DTODataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ExperimentsTrafficSummaryV2DTODataType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ExperimentsTrafficSummaryV2DTODataType fromValue(String value) {
    return new ExperimentsTrafficSummaryV2DTODataType(value);
  }
}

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

/** Metric SQL model property values resource type. */
@JsonSerialize(
    using =
        ExperimentsMetricSQLModelPropertyValueV2DTODataType
            .ExperimentsMetricSQLModelPropertyValueV2DTODataTypeSerializer.class)
public class ExperimentsMetricSQLModelPropertyValueV2DTODataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("metric-sql-model-property-values"));

  public static final ExperimentsMetricSQLModelPropertyValueV2DTODataType
      METRIC_SQL_MODEL_PROPERTY_VALUES =
          new ExperimentsMetricSQLModelPropertyValueV2DTODataType(
              "metric-sql-model-property-values");

  ExperimentsMetricSQLModelPropertyValueV2DTODataType(String value) {
    super(value, allowedValues);
  }

  public static class ExperimentsMetricSQLModelPropertyValueV2DTODataTypeSerializer
      extends StdSerializer<ExperimentsMetricSQLModelPropertyValueV2DTODataType> {
    public ExperimentsMetricSQLModelPropertyValueV2DTODataTypeSerializer(
        Class<ExperimentsMetricSQLModelPropertyValueV2DTODataType> t) {
      super(t);
    }

    public ExperimentsMetricSQLModelPropertyValueV2DTODataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ExperimentsMetricSQLModelPropertyValueV2DTODataType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ExperimentsMetricSQLModelPropertyValueV2DTODataType fromValue(String value) {
    return new ExperimentsMetricSQLModelPropertyValueV2DTODataType(value);
  }
}

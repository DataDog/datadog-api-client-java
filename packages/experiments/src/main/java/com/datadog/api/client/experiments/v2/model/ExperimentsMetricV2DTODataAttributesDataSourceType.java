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

/** Source of the data used to calculate the metric. */
@JsonSerialize(
    using =
        ExperimentsMetricV2DTODataAttributesDataSourceType
            .ExperimentsMetricV2DTODataAttributesDataSourceTypeSerializer.class)
public class ExperimentsMetricV2DTODataAttributesDataSourceType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "DATADOG", "DATADOG_REFERENCE_TABLE", "CUSTOMER_WAREHOUSE", "IMPORTED", "UNKNOWN"));

  public static final ExperimentsMetricV2DTODataAttributesDataSourceType DATADOG =
      new ExperimentsMetricV2DTODataAttributesDataSourceType("DATADOG");
  public static final ExperimentsMetricV2DTODataAttributesDataSourceType DATADOG_REFERENCE_TABLE =
      new ExperimentsMetricV2DTODataAttributesDataSourceType("DATADOG_REFERENCE_TABLE");
  public static final ExperimentsMetricV2DTODataAttributesDataSourceType CUSTOMER_WAREHOUSE =
      new ExperimentsMetricV2DTODataAttributesDataSourceType("CUSTOMER_WAREHOUSE");
  public static final ExperimentsMetricV2DTODataAttributesDataSourceType IMPORTED =
      new ExperimentsMetricV2DTODataAttributesDataSourceType("IMPORTED");
  public static final ExperimentsMetricV2DTODataAttributesDataSourceType UNKNOWN =
      new ExperimentsMetricV2DTODataAttributesDataSourceType("UNKNOWN");

  ExperimentsMetricV2DTODataAttributesDataSourceType(String value) {
    super(value, allowedValues);
  }

  public static class ExperimentsMetricV2DTODataAttributesDataSourceTypeSerializer
      extends StdSerializer<ExperimentsMetricV2DTODataAttributesDataSourceType> {
    public ExperimentsMetricV2DTODataAttributesDataSourceTypeSerializer(
        Class<ExperimentsMetricV2DTODataAttributesDataSourceType> t) {
      super(t);
    }

    public ExperimentsMetricV2DTODataAttributesDataSourceTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ExperimentsMetricV2DTODataAttributesDataSourceType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ExperimentsMetricV2DTODataAttributesDataSourceType fromValue(String value) {
    return new ExperimentsMetricV2DTODataAttributesDataSourceType(value);
  }
}

/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.monitors.v1.model;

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

/** Data source for aggregate filtered queries. */
@JsonSerialize(
    using =
        MonitorFormulaAndFunctionAggregateFilteredDataSource
            .MonitorFormulaAndFunctionAggregateFilteredDataSourceSerializer.class)
public class MonitorFormulaAndFunctionAggregateFilteredDataSource extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("aggregate_filtered_query"));

  public static final MonitorFormulaAndFunctionAggregateFilteredDataSource
      AGGREGATE_FILTERED_QUERY =
          new MonitorFormulaAndFunctionAggregateFilteredDataSource("aggregate_filtered_query");

  MonitorFormulaAndFunctionAggregateFilteredDataSource(String value) {
    super(value, allowedValues);
  }

  public static class MonitorFormulaAndFunctionAggregateFilteredDataSourceSerializer
      extends StdSerializer<MonitorFormulaAndFunctionAggregateFilteredDataSource> {
    public MonitorFormulaAndFunctionAggregateFilteredDataSourceSerializer(
        Class<MonitorFormulaAndFunctionAggregateFilteredDataSource> t) {
      super(t);
    }

    public MonitorFormulaAndFunctionAggregateFilteredDataSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MonitorFormulaAndFunctionAggregateFilteredDataSource value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MonitorFormulaAndFunctionAggregateFilteredDataSource fromValue(String value) {
    return new MonitorFormulaAndFunctionAggregateFilteredDataSource(value);
  }
}

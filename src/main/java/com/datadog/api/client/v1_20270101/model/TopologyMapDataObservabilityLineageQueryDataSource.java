/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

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

/** Data source for the query. */
@JsonSerialize(
    using =
        TopologyMapDataObservabilityLineageQueryDataSource
            .TopologyMapDataObservabilityLineageQueryDataSourceSerializer.class)
public class TopologyMapDataObservabilityLineageQueryDataSource extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("data_observability_lineage"));

  public static final TopologyMapDataObservabilityLineageQueryDataSource
      DATA_OBSERVABILITY_LINEAGE =
          new TopologyMapDataObservabilityLineageQueryDataSource("data_observability_lineage");

  TopologyMapDataObservabilityLineageQueryDataSource(String value) {
    super(value, allowedValues);
  }

  public static class TopologyMapDataObservabilityLineageQueryDataSourceSerializer
      extends StdSerializer<TopologyMapDataObservabilityLineageQueryDataSource> {
    public TopologyMapDataObservabilityLineageQueryDataSourceSerializer(
        Class<TopologyMapDataObservabilityLineageQueryDataSource> t) {
      super(t);
    }

    public TopologyMapDataObservabilityLineageQueryDataSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TopologyMapDataObservabilityLineageQueryDataSource value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TopologyMapDataObservabilityLineageQueryDataSource fromValue(String value) {
    return new TopologyMapDataObservabilityLineageQueryDataSource(value);
  }
}

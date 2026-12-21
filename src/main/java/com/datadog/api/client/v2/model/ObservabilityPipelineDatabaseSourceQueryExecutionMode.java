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

/**
 * The execution mode. - <code>batch</code>: Runs the same query on each execution and returns all
 * results. Ignores end-to-end acknowledgments. - <code>incremental</code>: Runs a parameterized
 * query that returns only rows past a stored checkpoint. The query must include a placeholder for
 * the checkpoint value (<code>?</code> for MySQL, <code>@P1</code> for Microsoft SQL Server) and an
 * <code>ORDER BY</code> clause on <code>column</code>.
 */
@JsonSerialize(
    using =
        ObservabilityPipelineDatabaseSourceQueryExecutionMode
            .ObservabilityPipelineDatabaseSourceQueryExecutionModeSerializer.class)
public class ObservabilityPipelineDatabaseSourceQueryExecutionMode extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("batch", "incremental"));

  public static final ObservabilityPipelineDatabaseSourceQueryExecutionMode BATCH =
      new ObservabilityPipelineDatabaseSourceQueryExecutionMode("batch");
  public static final ObservabilityPipelineDatabaseSourceQueryExecutionMode INCREMENTAL =
      new ObservabilityPipelineDatabaseSourceQueryExecutionMode("incremental");

  ObservabilityPipelineDatabaseSourceQueryExecutionMode(String value) {
    super(value, allowedValues);
  }

  public static class ObservabilityPipelineDatabaseSourceQueryExecutionModeSerializer
      extends StdSerializer<ObservabilityPipelineDatabaseSourceQueryExecutionMode> {
    public ObservabilityPipelineDatabaseSourceQueryExecutionModeSerializer(
        Class<ObservabilityPipelineDatabaseSourceQueryExecutionMode> t) {
      super(t);
    }

    public ObservabilityPipelineDatabaseSourceQueryExecutionModeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ObservabilityPipelineDatabaseSourceQueryExecutionMode value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ObservabilityPipelineDatabaseSourceQueryExecutionMode fromValue(String value) {
    return new ObservabilityPipelineDatabaseSourceQueryExecutionMode(value);
  }
}

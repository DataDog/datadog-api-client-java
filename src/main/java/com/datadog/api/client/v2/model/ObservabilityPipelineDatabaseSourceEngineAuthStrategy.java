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
 * The authentication strategy. - <code>sql</code>: SQL Server authentication, with <code>User ID
 * </code> and <code>Password</code> in the connection string. - <code>entra_id</code>: Microsoft
 * Entra ID authentication with <code>credential</code>. The connection string must not contain
 * <code>User ID</code> or <code>Password</code>.
 */
@JsonSerialize(
    using =
        ObservabilityPipelineDatabaseSourceEngineAuthStrategy
            .ObservabilityPipelineDatabaseSourceEngineAuthStrategySerializer.class)
public class ObservabilityPipelineDatabaseSourceEngineAuthStrategy extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("sql", "entra_id"));

  public static final ObservabilityPipelineDatabaseSourceEngineAuthStrategy SQL =
      new ObservabilityPipelineDatabaseSourceEngineAuthStrategy("sql");
  public static final ObservabilityPipelineDatabaseSourceEngineAuthStrategy ENTRA_ID =
      new ObservabilityPipelineDatabaseSourceEngineAuthStrategy("entra_id");

  ObservabilityPipelineDatabaseSourceEngineAuthStrategy(String value) {
    super(value, allowedValues);
  }

  public static class ObservabilityPipelineDatabaseSourceEngineAuthStrategySerializer
      extends StdSerializer<ObservabilityPipelineDatabaseSourceEngineAuthStrategy> {
    public ObservabilityPipelineDatabaseSourceEngineAuthStrategySerializer(
        Class<ObservabilityPipelineDatabaseSourceEngineAuthStrategy> t) {
      super(t);
    }

    public ObservabilityPipelineDatabaseSourceEngineAuthStrategySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ObservabilityPipelineDatabaseSourceEngineAuthStrategy value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ObservabilityPipelineDatabaseSourceEngineAuthStrategy fromValue(String value) {
    return new ObservabilityPipelineDatabaseSourceEngineAuthStrategy(value);
  }
}

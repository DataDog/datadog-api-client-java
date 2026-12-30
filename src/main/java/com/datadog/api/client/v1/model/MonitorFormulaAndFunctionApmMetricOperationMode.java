/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1.model;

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

/** Operation mode used for aggregate operation values. */
@JsonSerialize(
    using =
        MonitorFormulaAndFunctionApmMetricOperationMode
            .MonitorFormulaAndFunctionApmMetricOperationModeSerializer.class)
public class MonitorFormulaAndFunctionApmMetricOperationMode extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("union", "primary"));

  public static final MonitorFormulaAndFunctionApmMetricOperationMode UNION =
      new MonitorFormulaAndFunctionApmMetricOperationMode("union");
  public static final MonitorFormulaAndFunctionApmMetricOperationMode PRIMARY =
      new MonitorFormulaAndFunctionApmMetricOperationMode("primary");

  MonitorFormulaAndFunctionApmMetricOperationMode(String value) {
    super(value, allowedValues);
  }

  public static class MonitorFormulaAndFunctionApmMetricOperationModeSerializer
      extends StdSerializer<MonitorFormulaAndFunctionApmMetricOperationMode> {
    public MonitorFormulaAndFunctionApmMetricOperationModeSerializer(
        Class<MonitorFormulaAndFunctionApmMetricOperationMode> t) {
      super(t);
    }

    public MonitorFormulaAndFunctionApmMetricOperationModeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MonitorFormulaAndFunctionApmMetricOperationMode value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MonitorFormulaAndFunctionApmMetricOperationMode fromValue(String value) {
    return new MonitorFormulaAndFunctionApmMetricOperationMode(value);
  }
}

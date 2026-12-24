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

/** Slo Measure Enum. */
@JsonSerialize(using = SloMeasureEnum.SloMeasureEnumSerializer.class)
public class SloMeasureEnum extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "burn_rate", "error_budget_burndown", "error_budget_remaining", "slo_status"));

  public static final SloMeasureEnum BURN_RATE = new SloMeasureEnum("burn_rate");
  public static final SloMeasureEnum ERROR_BUDGET_BURNDOWN =
      new SloMeasureEnum("error_budget_burndown");
  public static final SloMeasureEnum ERROR_BUDGET_REMAINING =
      new SloMeasureEnum("error_budget_remaining");
  public static final SloMeasureEnum SLO_STATUS = new SloMeasureEnum("slo_status");

  SloMeasureEnum(String value) {
    super(value, allowedValues);
  }

  public static class SloMeasureEnumSerializer extends StdSerializer<SloMeasureEnum> {
    public SloMeasureEnumSerializer(Class<SloMeasureEnum> t) {
      super(t);
    }

    public SloMeasureEnumSerializer() {
      this(null);
    }

    @Override
    public void serialize(SloMeasureEnum value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SloMeasureEnum fromValue(String value) {
    return new SloMeasureEnum(value);
  }
}

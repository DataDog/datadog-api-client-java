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

/** Field and direction used to sort signal grouping strategies. */
@JsonSerialize(using = SignalGroupingStrategySort.SignalGroupingStrategySortSerializer.class)
public class SignalGroupingStrategySort extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "name",
              "-name",
              "updated_at",
              "-updated_at",
              "created_at",
              "-created_at",
              "strategy_type",
              "-strategy_type",
              "lookback",
              "-lookback"));

  public static final SignalGroupingStrategySort NAME_ASCENDING =
      new SignalGroupingStrategySort("name");
  public static final SignalGroupingStrategySort NAME_DESCENDING =
      new SignalGroupingStrategySort("-name");
  public static final SignalGroupingStrategySort UPDATED_AT_ASCENDING =
      new SignalGroupingStrategySort("updated_at");
  public static final SignalGroupingStrategySort UPDATED_AT_DESCENDING =
      new SignalGroupingStrategySort("-updated_at");
  public static final SignalGroupingStrategySort CREATED_AT_ASCENDING =
      new SignalGroupingStrategySort("created_at");
  public static final SignalGroupingStrategySort CREATED_AT_DESCENDING =
      new SignalGroupingStrategySort("-created_at");
  public static final SignalGroupingStrategySort STRATEGY_TYPE_ASCENDING =
      new SignalGroupingStrategySort("strategy_type");
  public static final SignalGroupingStrategySort STRATEGY_TYPE_DESCENDING =
      new SignalGroupingStrategySort("-strategy_type");
  public static final SignalGroupingStrategySort LOOKBACK_ASCENDING =
      new SignalGroupingStrategySort("lookback");
  public static final SignalGroupingStrategySort LOOKBACK_DESCENDING =
      new SignalGroupingStrategySort("-lookback");

  SignalGroupingStrategySort(String value) {
    super(value, allowedValues);
  }

  public static class SignalGroupingStrategySortSerializer
      extends StdSerializer<SignalGroupingStrategySort> {
    public SignalGroupingStrategySortSerializer(Class<SignalGroupingStrategySort> t) {
      super(t);
    }

    public SignalGroupingStrategySortSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SignalGroupingStrategySort value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SignalGroupingStrategySort fromValue(String value) {
    return new SignalGroupingStrategySort(value);
  }
}

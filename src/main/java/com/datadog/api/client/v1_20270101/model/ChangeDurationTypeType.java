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

/** Type discriminator. */
@JsonSerialize(using = ChangeDurationTypeType.ChangeDurationTypeTypeSerializer.class)
public class ChangeDurationTypeType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("previous_timeframe", "previous_day", "previous_week", "previous_month"));

  public static final ChangeDurationTypeType PREVIOUS_TIMEFRAME =
      new ChangeDurationTypeType("previous_timeframe");
  public static final ChangeDurationTypeType PREVIOUS_DAY =
      new ChangeDurationTypeType("previous_day");
  public static final ChangeDurationTypeType PREVIOUS_WEEK =
      new ChangeDurationTypeType("previous_week");
  public static final ChangeDurationTypeType PREVIOUS_MONTH =
      new ChangeDurationTypeType("previous_month");

  ChangeDurationTypeType(String value) {
    super(value, allowedValues);
  }

  public static class ChangeDurationTypeTypeSerializer
      extends StdSerializer<ChangeDurationTypeType> {
    public ChangeDurationTypeTypeSerializer(Class<ChangeDurationTypeType> t) {
      super(t);
    }

    public ChangeDurationTypeTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ChangeDurationTypeType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ChangeDurationTypeType fromValue(String value) {
    return new ChangeDurationTypeType(value);
  }
}

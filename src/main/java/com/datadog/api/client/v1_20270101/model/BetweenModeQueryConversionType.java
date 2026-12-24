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

/** Between Mode Query Conversion Type. */
@JsonSerialize(
    using = BetweenModeQueryConversionType.BetweenModeQueryConversionTypeSerializer.class)
public class BetweenModeQueryConversionType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("conversion", "drop-off"));

  public static final BetweenModeQueryConversionType CONVERSION =
      new BetweenModeQueryConversionType("conversion");
  public static final BetweenModeQueryConversionType DROP_OFF =
      new BetweenModeQueryConversionType("drop-off");

  BetweenModeQueryConversionType(String value) {
    super(value, allowedValues);
  }

  public static class BetweenModeQueryConversionTypeSerializer
      extends StdSerializer<BetweenModeQueryConversionType> {
    public BetweenModeQueryConversionTypeSerializer(Class<BetweenModeQueryConversionType> t) {
      super(t);
    }

    public BetweenModeQueryConversionTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        BetweenModeQueryConversionType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static BetweenModeQueryConversionType fromValue(String value) {
    return new BetweenModeQueryConversionType(value);
  }
}

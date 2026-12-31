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

/** Between Mode Query Counting Method. */
@JsonSerialize(
    using = BetweenModeQueryCountingMethod.BetweenModeQueryCountingMethodSerializer.class)
public class BetweenModeQueryCountingMethod extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("uniques", "totals"));

  public static final BetweenModeQueryCountingMethod UNIQUES =
      new BetweenModeQueryCountingMethod("uniques");
  public static final BetweenModeQueryCountingMethod TOTALS =
      new BetweenModeQueryCountingMethod("totals");

  BetweenModeQueryCountingMethod(String value) {
    super(value, allowedValues);
  }

  public static class BetweenModeQueryCountingMethodSerializer
      extends StdSerializer<BetweenModeQueryCountingMethod> {
    public BetweenModeQueryCountingMethodSerializer(Class<BetweenModeQueryCountingMethod> t) {
      super(t);
    }

    public BetweenModeQueryCountingMethodSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        BetweenModeQueryCountingMethod value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static BetweenModeQueryCountingMethod fromValue(String value) {
    return new BetweenModeQueryCountingMethod(value);
  }
}

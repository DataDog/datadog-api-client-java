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

/** The pagination style. */
@JsonSerialize(
    using = SignalGroupingStrategyListPageType.SignalGroupingStrategyListPageTypeSerializer.class)
public class SignalGroupingStrategyListPageType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("number_size"));

  public static final SignalGroupingStrategyListPageType NUMBER_SIZE =
      new SignalGroupingStrategyListPageType("number_size");

  SignalGroupingStrategyListPageType(String value) {
    super(value, allowedValues);
  }

  public static class SignalGroupingStrategyListPageTypeSerializer
      extends StdSerializer<SignalGroupingStrategyListPageType> {
    public SignalGroupingStrategyListPageTypeSerializer(
        Class<SignalGroupingStrategyListPageType> t) {
      super(t);
    }

    public SignalGroupingStrategyListPageTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SignalGroupingStrategyListPageType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SignalGroupingStrategyListPageType fromValue(String value) {
    return new SignalGroupingStrategyListPageType(value);
  }
}

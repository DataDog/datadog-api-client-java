/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.synthetics.v2.model;

import com.datadog.api.client.core.ModelEnum;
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

/** Type of the jitter assertion. */
@JsonSerialize(
    using =
        SyntheticsNetworkAssertionJitterType.SyntheticsNetworkAssertionJitterTypeSerializer.class)
public class SyntheticsNetworkAssertionJitterType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("jitter"));

  public static final SyntheticsNetworkAssertionJitterType JITTER =
      new SyntheticsNetworkAssertionJitterType("jitter");

  SyntheticsNetworkAssertionJitterType(String value) {
    super(value, allowedValues);
  }

  public static class SyntheticsNetworkAssertionJitterTypeSerializer
      extends StdSerializer<SyntheticsNetworkAssertionJitterType> {
    public SyntheticsNetworkAssertionJitterTypeSerializer(
        Class<SyntheticsNetworkAssertionJitterType> t) {
      super(t);
    }

    public SyntheticsNetworkAssertionJitterTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SyntheticsNetworkAssertionJitterType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SyntheticsNetworkAssertionJitterType fromValue(String value) {
    return new SyntheticsNetworkAssertionJitterType(value);
  }
}

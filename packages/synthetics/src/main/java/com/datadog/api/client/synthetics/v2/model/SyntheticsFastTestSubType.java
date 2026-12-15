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

/** Subtype of the Synthetic test that produced this result. */
@JsonSerialize(using = SyntheticsFastTestSubType.SyntheticsFastTestSubTypeSerializer.class)
public class SyntheticsFastTestSubType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "dns", "grpc", "http", "icmp", "mcp", "multi", "ssl", "tcp", "udp", "websocket"));

  public static final SyntheticsFastTestSubType DNS = new SyntheticsFastTestSubType("dns");
  public static final SyntheticsFastTestSubType GRPC = new SyntheticsFastTestSubType("grpc");
  public static final SyntheticsFastTestSubType HTTP = new SyntheticsFastTestSubType("http");
  public static final SyntheticsFastTestSubType ICMP = new SyntheticsFastTestSubType("icmp");
  public static final SyntheticsFastTestSubType MCP = new SyntheticsFastTestSubType("mcp");
  public static final SyntheticsFastTestSubType MULTI = new SyntheticsFastTestSubType("multi");
  public static final SyntheticsFastTestSubType SSL = new SyntheticsFastTestSubType("ssl");
  public static final SyntheticsFastTestSubType TCP = new SyntheticsFastTestSubType("tcp");
  public static final SyntheticsFastTestSubType UDP = new SyntheticsFastTestSubType("udp");
  public static final SyntheticsFastTestSubType WEBSOCKET =
      new SyntheticsFastTestSubType("websocket");

  SyntheticsFastTestSubType(String value) {
    super(value, allowedValues);
  }

  public static class SyntheticsFastTestSubTypeSerializer
      extends StdSerializer<SyntheticsFastTestSubType> {
    public SyntheticsFastTestSubTypeSerializer(Class<SyntheticsFastTestSubType> t) {
      super(t);
    }

    public SyntheticsFastTestSubTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SyntheticsFastTestSubType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SyntheticsFastTestSubType fromValue(String value) {
    return new SyntheticsFastTestSubType(value);
  }
}

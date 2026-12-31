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

/** Network data sources, used in NDM and CNM products respectively */
@JsonSerialize(using = NetworkSankeyQueryDataSource.NetworkSankeyQueryDataSourceSerializer.class)
public class NetworkSankeyQueryDataSource extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("network", "network_device_flows"));

  public static final NetworkSankeyQueryDataSource NETWORK =
      new NetworkSankeyQueryDataSource("network");
  public static final NetworkSankeyQueryDataSource NETWORK_DEVICE_FLOWS =
      new NetworkSankeyQueryDataSource("network_device_flows");

  NetworkSankeyQueryDataSource(String value) {
    super(value, allowedValues);
  }

  public static class NetworkSankeyQueryDataSourceSerializer
      extends StdSerializer<NetworkSankeyQueryDataSource> {
    public NetworkSankeyQueryDataSourceSerializer(Class<NetworkSankeyQueryDataSource> t) {
      super(t);
    }

    public NetworkSankeyQueryDataSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        NetworkSankeyQueryDataSource value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static NetworkSankeyQueryDataSource fromValue(String value) {
    return new NetworkSankeyQueryDataSource(value);
  }
}

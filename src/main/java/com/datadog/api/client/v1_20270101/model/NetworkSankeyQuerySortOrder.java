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

/** Network Sankey Query Sort Order. */
@JsonSerialize(using = NetworkSankeyQuerySortOrder.NetworkSankeyQuerySortOrderSerializer.class)
public class NetworkSankeyQuerySortOrder extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("desc", "asc"));

  public static final NetworkSankeyQuerySortOrder DESC = new NetworkSankeyQuerySortOrder("desc");
  public static final NetworkSankeyQuerySortOrder ASC = new NetworkSankeyQuerySortOrder("asc");

  NetworkSankeyQuerySortOrder(String value) {
    super(value, allowedValues);
  }

  public static class NetworkSankeyQuerySortOrderSerializer
      extends StdSerializer<NetworkSankeyQuerySortOrder> {
    public NetworkSankeyQuerySortOrderSerializer(Class<NetworkSankeyQuerySortOrder> t) {
      super(t);
    }

    public NetworkSankeyQuerySortOrderSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        NetworkSankeyQuerySortOrder value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static NetworkSankeyQuerySortOrder fromValue(String value) {
    return new NetworkSankeyQuerySortOrder(value);
  }
}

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

/** Topology Map Network Path Query Test Ids Item Id Type. */
@JsonSerialize(
    using =
        TopologyMapNetworkPathQueryTestIdsItemIdType
            .TopologyMapNetworkPathQueryTestIdsItemIdTypeSerializer.class)
public class TopologyMapNetworkPathQueryTestIdsItemIdType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("test_id", "test_config_id", "test_result_id", "on_demand_task_id"));

  public static final TopologyMapNetworkPathQueryTestIdsItemIdType TEST_ID =
      new TopologyMapNetworkPathQueryTestIdsItemIdType("test_id");
  public static final TopologyMapNetworkPathQueryTestIdsItemIdType TEST_CONFIG_ID =
      new TopologyMapNetworkPathQueryTestIdsItemIdType("test_config_id");
  public static final TopologyMapNetworkPathQueryTestIdsItemIdType TEST_RESULT_ID =
      new TopologyMapNetworkPathQueryTestIdsItemIdType("test_result_id");
  public static final TopologyMapNetworkPathQueryTestIdsItemIdType ON_DEMAND_TASK_ID =
      new TopologyMapNetworkPathQueryTestIdsItemIdType("on_demand_task_id");

  TopologyMapNetworkPathQueryTestIdsItemIdType(String value) {
    super(value, allowedValues);
  }

  public static class TopologyMapNetworkPathQueryTestIdsItemIdTypeSerializer
      extends StdSerializer<TopologyMapNetworkPathQueryTestIdsItemIdType> {
    public TopologyMapNetworkPathQueryTestIdsItemIdTypeSerializer(
        Class<TopologyMapNetworkPathQueryTestIdsItemIdType> t) {
      super(t);
    }

    public TopologyMapNetworkPathQueryTestIdsItemIdTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TopologyMapNetworkPathQueryTestIdsItemIdType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TopologyMapNetworkPathQueryTestIdsItemIdType fromValue(String value) {
    return new TopologyMapNetworkPathQueryTestIdsItemIdType(value);
  }
}

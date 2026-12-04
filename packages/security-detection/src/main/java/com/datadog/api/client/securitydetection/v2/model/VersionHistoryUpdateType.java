/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securitydetection.v2.model;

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

/** The type of change. */
@JsonSerialize(using = VersionHistoryUpdateType.VersionHistoryUpdateTypeSerializer.class)
public class VersionHistoryUpdateType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("create", "update", "delete"));

  public static final VersionHistoryUpdateType CREATE = new VersionHistoryUpdateType("create");
  public static final VersionHistoryUpdateType UPDATE = new VersionHistoryUpdateType("update");
  public static final VersionHistoryUpdateType DELETE = new VersionHistoryUpdateType("delete");

  VersionHistoryUpdateType(String value) {
    super(value, allowedValues);
  }

  public static class VersionHistoryUpdateTypeSerializer
      extends StdSerializer<VersionHistoryUpdateType> {
    public VersionHistoryUpdateTypeSerializer(Class<VersionHistoryUpdateType> t) {
      super(t);
    }

    public VersionHistoryUpdateTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        VersionHistoryUpdateType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static VersionHistoryUpdateType fromValue(String value) {
    return new VersionHistoryUpdateType(value);
  }
}

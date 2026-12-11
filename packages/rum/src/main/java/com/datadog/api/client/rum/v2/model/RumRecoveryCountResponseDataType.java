/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.rum.v2.model;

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

/** JSON:API resource type. */
@JsonSerialize(
    using = RumRecoveryCountResponseDataType.RumRecoveryCountResponseDataTypeSerializer.class)
public class RumRecoveryCountResponseDataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("rum_recovery_count"));

  public static final RumRecoveryCountResponseDataType RUM_RECOVERY_COUNT =
      new RumRecoveryCountResponseDataType("rum_recovery_count");

  RumRecoveryCountResponseDataType(String value) {
    super(value, allowedValues);
  }

  public static class RumRecoveryCountResponseDataTypeSerializer
      extends StdSerializer<RumRecoveryCountResponseDataType> {
    public RumRecoveryCountResponseDataTypeSerializer(Class<RumRecoveryCountResponseDataType> t) {
      super(t);
    }

    public RumRecoveryCountResponseDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RumRecoveryCountResponseDataType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RumRecoveryCountResponseDataType fromValue(String value) {
    return new RumRecoveryCountResponseDataType(value);
  }
}

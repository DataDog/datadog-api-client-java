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

/** The resource type for a bulk delete response. */
@JsonSerialize(
    using =
        SecurityMonitoringRuleBulkDeleteResponseDataType
            .SecurityMonitoringRuleBulkDeleteResponseDataTypeSerializer.class)
public class SecurityMonitoringRuleBulkDeleteResponseDataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("bulk_delete_response"));

  public static final SecurityMonitoringRuleBulkDeleteResponseDataType BULK_DELETE_RESPONSE =
      new SecurityMonitoringRuleBulkDeleteResponseDataType("bulk_delete_response");

  SecurityMonitoringRuleBulkDeleteResponseDataType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityMonitoringRuleBulkDeleteResponseDataTypeSerializer
      extends StdSerializer<SecurityMonitoringRuleBulkDeleteResponseDataType> {
    public SecurityMonitoringRuleBulkDeleteResponseDataTypeSerializer(
        Class<SecurityMonitoringRuleBulkDeleteResponseDataType> t) {
      super(t);
    }

    public SecurityMonitoringRuleBulkDeleteResponseDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityMonitoringRuleBulkDeleteResponseDataType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityMonitoringRuleBulkDeleteResponseDataType fromValue(String value) {
    return new SecurityMonitoringRuleBulkDeleteResponseDataType(value);
  }
}

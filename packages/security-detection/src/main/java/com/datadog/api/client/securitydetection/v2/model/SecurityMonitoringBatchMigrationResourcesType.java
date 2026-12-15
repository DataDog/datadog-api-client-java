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

/** The type of resource for a request on a set of batch migration resources. */
@JsonSerialize(
    using =
        SecurityMonitoringBatchMigrationResourcesType
            .SecurityMonitoringBatchMigrationResourcesTypeSerializer.class)
public class SecurityMonitoringBatchMigrationResourcesType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("batchMigrationResources"));

  public static final SecurityMonitoringBatchMigrationResourcesType BATCH_MIGRATION_RESOURCES =
      new SecurityMonitoringBatchMigrationResourcesType("batchMigrationResources");

  SecurityMonitoringBatchMigrationResourcesType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityMonitoringBatchMigrationResourcesTypeSerializer
      extends StdSerializer<SecurityMonitoringBatchMigrationResourcesType> {
    public SecurityMonitoringBatchMigrationResourcesTypeSerializer(
        Class<SecurityMonitoringBatchMigrationResourcesType> t) {
      super(t);
    }

    public SecurityMonitoringBatchMigrationResourcesTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityMonitoringBatchMigrationResourcesType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityMonitoringBatchMigrationResourcesType fromValue(String value) {
    return new SecurityMonitoringBatchMigrationResourcesType(value);
  }
}

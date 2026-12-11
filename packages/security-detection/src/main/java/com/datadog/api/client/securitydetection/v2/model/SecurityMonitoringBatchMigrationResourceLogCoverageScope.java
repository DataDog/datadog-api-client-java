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

/**
 * What was counted: <code>rule_query</code> for the rule's own query, or <code>log_source</code>
 * for one source it names, counted because the rule query matched nothing.
 */
@JsonSerialize(
    using =
        SecurityMonitoringBatchMigrationResourceLogCoverageScope
            .SecurityMonitoringBatchMigrationResourceLogCoverageScopeSerializer.class)
public class SecurityMonitoringBatchMigrationResourceLogCoverageScope extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("rule_query", "log_source"));

  public static final SecurityMonitoringBatchMigrationResourceLogCoverageScope RULE_QUERY =
      new SecurityMonitoringBatchMigrationResourceLogCoverageScope("rule_query");
  public static final SecurityMonitoringBatchMigrationResourceLogCoverageScope LOG_SOURCE =
      new SecurityMonitoringBatchMigrationResourceLogCoverageScope("log_source");

  SecurityMonitoringBatchMigrationResourceLogCoverageScope(String value) {
    super(value, allowedValues);
  }

  public static class SecurityMonitoringBatchMigrationResourceLogCoverageScopeSerializer
      extends StdSerializer<SecurityMonitoringBatchMigrationResourceLogCoverageScope> {
    public SecurityMonitoringBatchMigrationResourceLogCoverageScopeSerializer(
        Class<SecurityMonitoringBatchMigrationResourceLogCoverageScope> t) {
      super(t);
    }

    public SecurityMonitoringBatchMigrationResourceLogCoverageScopeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityMonitoringBatchMigrationResourceLogCoverageScope value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityMonitoringBatchMigrationResourceLogCoverageScope fromValue(String value) {
    return new SecurityMonitoringBatchMigrationResourceLogCoverageScope(value);
  }
}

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

/** Data source for the query. */
@JsonSerialize(
    using =
        LegacyProductAnalyticsFunnelQueryDataSource
            .LegacyProductAnalyticsFunnelQueryDataSourceSerializer.class)
public class LegacyProductAnalyticsFunnelQueryDataSource extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("product_analytics"));

  public static final LegacyProductAnalyticsFunnelQueryDataSource PRODUCT_ANALYTICS =
      new LegacyProductAnalyticsFunnelQueryDataSource("product_analytics");

  LegacyProductAnalyticsFunnelQueryDataSource(String value) {
    super(value, allowedValues);
  }

  public static class LegacyProductAnalyticsFunnelQueryDataSourceSerializer
      extends StdSerializer<LegacyProductAnalyticsFunnelQueryDataSource> {
    public LegacyProductAnalyticsFunnelQueryDataSourceSerializer(
        Class<LegacyProductAnalyticsFunnelQueryDataSource> t) {
      super(t);
    }

    public LegacyProductAnalyticsFunnelQueryDataSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        LegacyProductAnalyticsFunnelQueryDataSource value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static LegacyProductAnalyticsFunnelQueryDataSource fromValue(String value) {
    return new LegacyProductAnalyticsFunnelQueryDataSource(value);
  }
}

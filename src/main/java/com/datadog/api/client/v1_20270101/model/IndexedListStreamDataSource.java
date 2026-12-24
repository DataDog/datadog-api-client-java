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

/** Data source for indexed list stream queries. */
@JsonSerialize(using = IndexedListStreamDataSource.IndexedListStreamDataSourceSerializer.class)
public class IndexedListStreamDataSource extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "errors_stream",
              "recommendations_stream",
              "security_runtime_stream",
              "database_recommendations_stream"));

  public static final IndexedListStreamDataSource ERRORS_STREAM =
      new IndexedListStreamDataSource("errors_stream");
  public static final IndexedListStreamDataSource RECOMMENDATIONS_STREAM =
      new IndexedListStreamDataSource("recommendations_stream");
  public static final IndexedListStreamDataSource SECURITY_RUNTIME_STREAM =
      new IndexedListStreamDataSource("security_runtime_stream");
  public static final IndexedListStreamDataSource DATABASE_RECOMMENDATIONS_STREAM =
      new IndexedListStreamDataSource("database_recommendations_stream");

  IndexedListStreamDataSource(String value) {
    super(value, allowedValues);
  }

  public static class IndexedListStreamDataSourceSerializer
      extends StdSerializer<IndexedListStreamDataSource> {
    public IndexedListStreamDataSourceSerializer(Class<IndexedListStreamDataSource> t) {
      super(t);
    }

    public IndexedListStreamDataSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IndexedListStreamDataSource value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IndexedListStreamDataSource fromValue(String value) {
    return new IndexedListStreamDataSource(value);
  }
}

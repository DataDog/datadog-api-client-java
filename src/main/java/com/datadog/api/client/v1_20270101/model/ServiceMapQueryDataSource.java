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
@JsonSerialize(using = ServiceMapQueryDataSource.ServiceMapQueryDataSourceSerializer.class)
public class ServiceMapQueryDataSource extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("service_map"));

  public static final ServiceMapQueryDataSource SERVICE_MAP =
      new ServiceMapQueryDataSource("service_map");

  ServiceMapQueryDataSource(String value) {
    super(value, allowedValues);
  }

  public static class ServiceMapQueryDataSourceSerializer
      extends StdSerializer<ServiceMapQueryDataSource> {
    public ServiceMapQueryDataSourceSerializer(Class<ServiceMapQueryDataSource> t) {
      super(t);
    }

    public ServiceMapQueryDataSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ServiceMapQueryDataSource value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ServiceMapQueryDataSource fromValue(String value) {
    return new ServiceMapQueryDataSource(value);
  }
}

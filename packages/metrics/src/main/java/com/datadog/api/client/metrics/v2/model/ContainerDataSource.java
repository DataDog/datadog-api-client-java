/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.metrics.v2.model;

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

/** A data source for container-level infrastructure metrics. */
@JsonSerialize(using = ContainerDataSource.ContainerDataSourceSerializer.class)
public class ContainerDataSource extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("container"));

  public static final ContainerDataSource CONTAINER = new ContainerDataSource("container");

  ContainerDataSource(String value) {
    super(value, allowedValues);
  }

  public static class ContainerDataSourceSerializer extends StdSerializer<ContainerDataSource> {
    public ContainerDataSourceSerializer(Class<ContainerDataSource> t) {
      super(t);
    }

    public ContainerDataSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ContainerDataSource value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ContainerDataSource fromValue(String value) {
    return new ContainerDataSource(value);
  }
}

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

/** Container View Enum. */
@JsonSerialize(using = ContainerViewEnum.ContainerViewEnumSerializer.class)
public class ContainerViewEnum extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("process", "container"));

  public static final ContainerViewEnum PROCESS = new ContainerViewEnum("process");
  public static final ContainerViewEnum CONTAINER = new ContainerViewEnum("container");

  ContainerViewEnum(String value) {
    super(value, allowedValues);
  }

  public static class ContainerViewEnumSerializer extends StdSerializer<ContainerViewEnum> {
    public ContainerViewEnumSerializer(Class<ContainerViewEnum> t) {
      super(t);
    }

    public ContainerViewEnumSerializer() {
      this(null);
    }

    @Override
    public void serialize(ContainerViewEnum value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ContainerViewEnum fromValue(String value) {
    return new ContainerViewEnum(value);
  }
}

/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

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

/** Hosts resource type. */
@JsonSerialize(using = APIKeyIncludedHostType.APIKeyIncludedHostTypeSerializer.class)
public class APIKeyIncludedHostType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("hosts"));

  public static final APIKeyIncludedHostType HOSTS = new APIKeyIncludedHostType("hosts");

  APIKeyIncludedHostType(String value) {
    super(value, allowedValues);
  }

  public static class APIKeyIncludedHostTypeSerializer
      extends StdSerializer<APIKeyIncludedHostType> {
    public APIKeyIncludedHostTypeSerializer(Class<APIKeyIncludedHostType> t) {
      super(t);
    }

    public APIKeyIncludedHostTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        APIKeyIncludedHostType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static APIKeyIncludedHostType fromValue(String value) {
    return new APIKeyIncludedHostType(value);
  }
}

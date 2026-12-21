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

/** The JSON:API resource type for notebook folders. */
@JsonSerialize(using = FolderType.FolderTypeSerializer.class)
public class FolderType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("folders"));

  public static final FolderType FOLDERS = new FolderType("folders");

  FolderType(String value) {
    super(value, allowedValues);
  }

  public static class FolderTypeSerializer extends StdSerializer<FolderType> {
    public FolderTypeSerializer(Class<FolderType> t) {
      super(t);
    }

    public FolderTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(FolderType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static FolderType fromValue(String value) {
    return new FolderType(value);
  }
}

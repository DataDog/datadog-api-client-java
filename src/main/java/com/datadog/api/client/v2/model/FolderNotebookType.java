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

/** The JSON:API resource type for notebooks. */
@JsonSerialize(using = FolderNotebookType.FolderNotebookTypeSerializer.class)
public class FolderNotebookType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("notebooks"));

  public static final FolderNotebookType NOTEBOOKS = new FolderNotebookType("notebooks");

  FolderNotebookType(String value) {
    super(value, allowedValues);
  }

  public static class FolderNotebookTypeSerializer extends StdSerializer<FolderNotebookType> {
    public FolderNotebookTypeSerializer(Class<FolderNotebookType> t) {
      super(t);
    }

    public FolderNotebookTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(FolderNotebookType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static FolderNotebookType fromValue(String value) {
    return new FolderNotebookType(value);
  }
}

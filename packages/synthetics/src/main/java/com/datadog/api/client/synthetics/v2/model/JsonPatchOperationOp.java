/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.synthetics.v2.model;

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

/** The operation to perform. */
@JsonSerialize(using = JsonPatchOperationOp.JsonPatchOperationOpSerializer.class)
public class JsonPatchOperationOp extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("add", "remove", "replace", "move", "copy", "test"));

  public static final JsonPatchOperationOp ADD = new JsonPatchOperationOp("add");
  public static final JsonPatchOperationOp REMOVE = new JsonPatchOperationOp("remove");
  public static final JsonPatchOperationOp REPLACE = new JsonPatchOperationOp("replace");
  public static final JsonPatchOperationOp MOVE = new JsonPatchOperationOp("move");
  public static final JsonPatchOperationOp COPY = new JsonPatchOperationOp("copy");
  public static final JsonPatchOperationOp TEST = new JsonPatchOperationOp("test");

  JsonPatchOperationOp(String value) {
    super(value, allowedValues);
  }

  public static class JsonPatchOperationOpSerializer extends StdSerializer<JsonPatchOperationOp> {
    public JsonPatchOperationOpSerializer(Class<JsonPatchOperationOp> t) {
      super(t);
    }

    public JsonPatchOperationOpSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        JsonPatchOperationOp value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static JsonPatchOperationOp fromValue(String value) {
    return new JsonPatchOperationOp(value);
  }
}

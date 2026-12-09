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

/**
 * How the saved filter was authored. RULES indicates rule-based authoring and LIST indicates list
 * import. Omitted, null, and empty values default to RULES.
 */
@JsonSerialize(using = CreateSavedFilterCreationType.CreateSavedFilterCreationTypeSerializer.class)
public class CreateSavedFilterCreationType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("RULES", "LIST", ""));

  public static final CreateSavedFilterCreationType RULES =
      new CreateSavedFilterCreationType("RULES");
  public static final CreateSavedFilterCreationType LIST =
      new CreateSavedFilterCreationType("LIST");
  public static final CreateSavedFilterCreationType DEFAULT = new CreateSavedFilterCreationType("");

  CreateSavedFilterCreationType(String value) {
    super(value, allowedValues);
  }

  public static class CreateSavedFilterCreationTypeSerializer
      extends StdSerializer<CreateSavedFilterCreationType> {
    public CreateSavedFilterCreationTypeSerializer(Class<CreateSavedFilterCreationType> t) {
      super(t);
    }

    public CreateSavedFilterCreationTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CreateSavedFilterCreationType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CreateSavedFilterCreationType fromValue(String value) {
    return new CreateSavedFilterCreationType(value);
  }
}

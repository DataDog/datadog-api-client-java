/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.statuspages.v2.model;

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

/**
 * The type of the status page controlling how the status page is accessed. Public pages are
 * accessible to anyone, internal pages are accessible to authenticated users in the Datadog
 * organization, and private pages are accessible only to users matching an allow email access
 * policy and no deny email access policy.
 */
@JsonSerialize(
    using =
        CreateStatusPageRequestDataAttributesType
            .CreateStatusPageRequestDataAttributesTypeSerializer.class)
public class CreateStatusPageRequestDataAttributesType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("public", "internal", "private"));

  public static final CreateStatusPageRequestDataAttributesType PUBLIC =
      new CreateStatusPageRequestDataAttributesType("public");
  public static final CreateStatusPageRequestDataAttributesType INTERNAL =
      new CreateStatusPageRequestDataAttributesType("internal");
  public static final CreateStatusPageRequestDataAttributesType PRIVATE =
      new CreateStatusPageRequestDataAttributesType("private");

  CreateStatusPageRequestDataAttributesType(String value) {
    super(value, allowedValues);
  }

  public static class CreateStatusPageRequestDataAttributesTypeSerializer
      extends StdSerializer<CreateStatusPageRequestDataAttributesType> {
    public CreateStatusPageRequestDataAttributesTypeSerializer(
        Class<CreateStatusPageRequestDataAttributesType> t) {
      super(t);
    }

    public CreateStatusPageRequestDataAttributesTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CreateStatusPageRequestDataAttributesType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CreateStatusPageRequestDataAttributesType fromValue(String value) {
    return new CreateStatusPageRequestDataAttributesType(value);
  }
}

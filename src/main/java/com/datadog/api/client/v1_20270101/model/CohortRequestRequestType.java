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

/** Request type discriminator. */
@JsonSerialize(using = CohortRequestRequestType.CohortRequestRequestTypeSerializer.class)
public class CohortRequestRequestType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("cohort"));

  public static final CohortRequestRequestType COHORT = new CohortRequestRequestType("cohort");

  CohortRequestRequestType(String value) {
    super(value, allowedValues);
  }

  public static class CohortRequestRequestTypeSerializer
      extends StdSerializer<CohortRequestRequestType> {
    public CohortRequestRequestTypeSerializer(Class<CohortRequestRequestType> t) {
      super(t);
    }

    public CohortRequestRequestTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CohortRequestRequestType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CohortRequestRequestType fromValue(String value) {
    return new CohortRequestRequestType(value);
  }
}

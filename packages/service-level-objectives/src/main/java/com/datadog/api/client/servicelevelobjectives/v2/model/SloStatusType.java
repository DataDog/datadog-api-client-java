/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.servicelevelobjectives.v2.model;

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

/** The type of the SLO status resource. */
@JsonSerialize(using = SloStatusType.SloStatusTypeSerializer.class)
public class SloStatusType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("slo_status"));

  public static final SloStatusType SLO_STATUS = new SloStatusType("slo_status");

  SloStatusType(String value) {
    super(value, allowedValues);
  }

  public static class SloStatusTypeSerializer extends StdSerializer<SloStatusType> {
    public SloStatusTypeSerializer(Class<SloStatusType> t) {
      super(t);
    }

    public SloStatusTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(SloStatusType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SloStatusType fromValue(String value) {
    return new SloStatusType(value);
  }
}

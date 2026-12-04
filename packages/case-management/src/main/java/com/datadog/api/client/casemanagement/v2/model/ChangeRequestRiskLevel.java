/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.casemanagement.v2.model;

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

/** The risk level of the change request. */
@JsonSerialize(using = ChangeRequestRiskLevel.ChangeRequestRiskLevelSerializer.class)
public class ChangeRequestRiskLevel extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("UNDEFINED", "LOW", "MEDIUM", "HIGH"));

  public static final ChangeRequestRiskLevel UNDEFINED = new ChangeRequestRiskLevel("UNDEFINED");
  public static final ChangeRequestRiskLevel LOW = new ChangeRequestRiskLevel("LOW");
  public static final ChangeRequestRiskLevel MEDIUM = new ChangeRequestRiskLevel("MEDIUM");
  public static final ChangeRequestRiskLevel HIGH = new ChangeRequestRiskLevel("HIGH");

  ChangeRequestRiskLevel(String value) {
    super(value, allowedValues);
  }

  public static class ChangeRequestRiskLevelSerializer
      extends StdSerializer<ChangeRequestRiskLevel> {
    public ChangeRequestRiskLevelSerializer(Class<ChangeRequestRiskLevel> t) {
      super(t);
    }

    public ChangeRequestRiskLevelSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ChangeRequestRiskLevel value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ChangeRequestRiskLevel fromValue(String value) {
    return new ChangeRequestRiskLevel(value);
  }
}

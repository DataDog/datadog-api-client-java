/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.bitsai.v2.model;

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

/** Verdict on the process. Absent when the process has none. */
@JsonSerialize(
    using =
        SecurityAgentInvestigationLineageProcessVerdict
            .SecurityAgentInvestigationLineageProcessVerdictSerializer.class)
public class SecurityAgentInvestigationLineageProcessVerdict extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("benign", "suspicious", "uninvestigated"));

  public static final SecurityAgentInvestigationLineageProcessVerdict BENIGN =
      new SecurityAgentInvestigationLineageProcessVerdict("benign");
  public static final SecurityAgentInvestigationLineageProcessVerdict SUSPICIOUS =
      new SecurityAgentInvestigationLineageProcessVerdict("suspicious");
  public static final SecurityAgentInvestigationLineageProcessVerdict UNINVESTIGATED =
      new SecurityAgentInvestigationLineageProcessVerdict("uninvestigated");

  SecurityAgentInvestigationLineageProcessVerdict(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentInvestigationLineageProcessVerdictSerializer
      extends StdSerializer<SecurityAgentInvestigationLineageProcessVerdict> {
    public SecurityAgentInvestigationLineageProcessVerdictSerializer(
        Class<SecurityAgentInvestigationLineageProcessVerdict> t) {
      super(t);
    }

    public SecurityAgentInvestigationLineageProcessVerdictSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentInvestigationLineageProcessVerdict value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentInvestigationLineageProcessVerdict fromValue(String value) {
    return new SecurityAgentInvestigationLineageProcessVerdict(value);
  }
}

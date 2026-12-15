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

/** The status of the degradation. */
@JsonSerialize(
    using =
        PatchDegradationRequestDataAttributesStatus
            .PatchDegradationRequestDataAttributesStatusSerializer.class)
public class PatchDegradationRequestDataAttributesStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("investigating", "identified", "monitoring", "resolved"));

  public static final PatchDegradationRequestDataAttributesStatus INVESTIGATING =
      new PatchDegradationRequestDataAttributesStatus("investigating");
  public static final PatchDegradationRequestDataAttributesStatus IDENTIFIED =
      new PatchDegradationRequestDataAttributesStatus("identified");
  public static final PatchDegradationRequestDataAttributesStatus MONITORING =
      new PatchDegradationRequestDataAttributesStatus("monitoring");
  public static final PatchDegradationRequestDataAttributesStatus RESOLVED =
      new PatchDegradationRequestDataAttributesStatus("resolved");

  PatchDegradationRequestDataAttributesStatus(String value) {
    super(value, allowedValues);
  }

  public static class PatchDegradationRequestDataAttributesStatusSerializer
      extends StdSerializer<PatchDegradationRequestDataAttributesStatus> {
    public PatchDegradationRequestDataAttributesStatusSerializer(
        Class<PatchDegradationRequestDataAttributesStatus> t) {
      super(t);
    }

    public PatchDegradationRequestDataAttributesStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        PatchDegradationRequestDataAttributesStatus value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static PatchDegradationRequestDataAttributesStatus fromValue(String value) {
    return new PatchDegradationRequestDataAttributesStatus(value);
  }
}

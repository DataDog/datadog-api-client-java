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

/** The review status of the postmortem. */
@JsonSerialize(using = IncidentPostmortemStatus.IncidentPostmortemStatusSerializer.class)
public class IncidentPostmortemStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("draft", "in_review", "completed"));

  public static final IncidentPostmortemStatus DRAFT = new IncidentPostmortemStatus("draft");
  public static final IncidentPostmortemStatus IN_REVIEW =
      new IncidentPostmortemStatus("in_review");
  public static final IncidentPostmortemStatus COMPLETED =
      new IncidentPostmortemStatus("completed");

  IncidentPostmortemStatus(String value) {
    super(value, allowedValues);
  }

  public static class IncidentPostmortemStatusSerializer
      extends StdSerializer<IncidentPostmortemStatus> {
    public IncidentPostmortemStatusSerializer(Class<IncidentPostmortemStatus> t) {
      super(t);
    }

    public IncidentPostmortemStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IncidentPostmortemStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IncidentPostmortemStatus fromValue(String value) {
    return new IncidentPostmortemStatus(value);
  }
}

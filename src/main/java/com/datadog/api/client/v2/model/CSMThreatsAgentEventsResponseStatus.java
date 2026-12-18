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

/** The status of the response. */
@JsonSerialize(
    using = CSMThreatsAgentEventsResponseStatus.CSMThreatsAgentEventsResponseStatusSerializer.class)
public class CSMThreatsAgentEventsResponseStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("done", "timeout"));

  public static final CSMThreatsAgentEventsResponseStatus DONE =
      new CSMThreatsAgentEventsResponseStatus("done");
  public static final CSMThreatsAgentEventsResponseStatus TIMEOUT =
      new CSMThreatsAgentEventsResponseStatus("timeout");

  CSMThreatsAgentEventsResponseStatus(String value) {
    super(value, allowedValues);
  }

  public static class CSMThreatsAgentEventsResponseStatusSerializer
      extends StdSerializer<CSMThreatsAgentEventsResponseStatus> {
    public CSMThreatsAgentEventsResponseStatusSerializer(
        Class<CSMThreatsAgentEventsResponseStatus> t) {
      super(t);
    }

    public CSMThreatsAgentEventsResponseStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CSMThreatsAgentEventsResponseStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CSMThreatsAgentEventsResponseStatus fromValue(String value) {
    return new CSMThreatsAgentEventsResponseStatus(value);
  }
}

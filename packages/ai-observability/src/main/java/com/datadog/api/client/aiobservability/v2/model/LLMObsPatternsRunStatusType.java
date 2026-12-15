/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.aiobservability.v2.model;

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

/** Resource type of an Agent Observability patterns run status. */
@JsonSerialize(using = LLMObsPatternsRunStatusType.LLMObsPatternsRunStatusTypeSerializer.class)
public class LLMObsPatternsRunStatusType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("topic_discovery_run_status"));

  public static final LLMObsPatternsRunStatusType TOPIC_DISCOVERY_RUN_STATUS =
      new LLMObsPatternsRunStatusType("topic_discovery_run_status");

  LLMObsPatternsRunStatusType(String value) {
    super(value, allowedValues);
  }

  public static class LLMObsPatternsRunStatusTypeSerializer
      extends StdSerializer<LLMObsPatternsRunStatusType> {
    public LLMObsPatternsRunStatusTypeSerializer(Class<LLMObsPatternsRunStatusType> t) {
      super(t);
    }

    public LLMObsPatternsRunStatusTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        LLMObsPatternsRunStatusType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static LLMObsPatternsRunStatusType fromValue(String value) {
    return new LLMObsPatternsRunStatusType(value);
  }
}

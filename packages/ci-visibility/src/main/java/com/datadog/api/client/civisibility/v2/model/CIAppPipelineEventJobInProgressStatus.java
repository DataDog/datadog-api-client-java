/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.civisibility.v2.model;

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

/** The in-progress status of the job. */
@JsonSerialize(
    using =
        CIAppPipelineEventJobInProgressStatus.CIAppPipelineEventJobInProgressStatusSerializer.class)
public class CIAppPipelineEventJobInProgressStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("running"));

  public static final CIAppPipelineEventJobInProgressStatus RUNNING =
      new CIAppPipelineEventJobInProgressStatus("running");

  CIAppPipelineEventJobInProgressStatus(String value) {
    super(value, allowedValues);
  }

  public static class CIAppPipelineEventJobInProgressStatusSerializer
      extends StdSerializer<CIAppPipelineEventJobInProgressStatus> {
    public CIAppPipelineEventJobInProgressStatusSerializer(
        Class<CIAppPipelineEventJobInProgressStatus> t) {
      super(t);
    }

    public CIAppPipelineEventJobInProgressStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CIAppPipelineEventJobInProgressStatus value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CIAppPipelineEventJobInProgressStatus fromValue(String value) {
    return new CIAppPipelineEventJobInProgressStatus(value);
  }
}

/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.aigateway.v2.model;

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
 * Result of the <code>track_existing</code> recount. Present on update responses only when the
 * request sets <code>track_existing</code> to <code>true</code>. A failed recount leaves the other
 * changes, including a scope change, saved. Retry it with another update.
 */
@JsonSerialize(
    using = AiGatewayBudgetTrackExistingStatus.AiGatewayBudgetTrackExistingStatusSerializer.class)
public class AiGatewayBudgetTrackExistingStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("succeeded", "failed"));

  public static final AiGatewayBudgetTrackExistingStatus SUCCEEDED =
      new AiGatewayBudgetTrackExistingStatus("succeeded");
  public static final AiGatewayBudgetTrackExistingStatus FAILED =
      new AiGatewayBudgetTrackExistingStatus("failed");

  AiGatewayBudgetTrackExistingStatus(String value) {
    super(value, allowedValues);
  }

  public static class AiGatewayBudgetTrackExistingStatusSerializer
      extends StdSerializer<AiGatewayBudgetTrackExistingStatus> {
    public AiGatewayBudgetTrackExistingStatusSerializer(
        Class<AiGatewayBudgetTrackExistingStatus> t) {
      super(t);
    }

    public AiGatewayBudgetTrackExistingStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        AiGatewayBudgetTrackExistingStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static AiGatewayBudgetTrackExistingStatus fromValue(String value) {
    return new AiGatewayBudgetTrackExistingStatus(value);
  }
}

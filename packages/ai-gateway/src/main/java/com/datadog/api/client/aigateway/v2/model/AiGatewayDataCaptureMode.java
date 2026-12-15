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

/** Controls whether AI Gateway captures request and response content in addition to metadata. */
@JsonSerialize(using = AiGatewayDataCaptureMode.AiGatewayDataCaptureModeSerializer.class)
public class AiGatewayDataCaptureMode extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("metadata_only", "full_capture"));

  public static final AiGatewayDataCaptureMode METADATA_ONLY =
      new AiGatewayDataCaptureMode("metadata_only");
  public static final AiGatewayDataCaptureMode FULL_CAPTURE =
      new AiGatewayDataCaptureMode("full_capture");

  AiGatewayDataCaptureMode(String value) {
    super(value, allowedValues);
  }

  public static class AiGatewayDataCaptureModeSerializer
      extends StdSerializer<AiGatewayDataCaptureMode> {
    public AiGatewayDataCaptureModeSerializer(Class<AiGatewayDataCaptureMode> t) {
      super(t);
    }

    public AiGatewayDataCaptureModeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        AiGatewayDataCaptureMode value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static AiGatewayDataCaptureMode fromValue(String value) {
    return new AiGatewayDataCaptureMode(value);
  }
}

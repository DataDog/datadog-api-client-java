/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.incidentresponse.v2.model;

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

/** The current status of the On-Call Page. */
@JsonSerialize(using = OnCallPageStatus.OnCallPageStatusSerializer.class)
public class OnCallPageStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("triggered", "acknowledged", "resolved"));

  public static final OnCallPageStatus TRIGGERED = new OnCallPageStatus("triggered");
  public static final OnCallPageStatus ACKNOWLEDGED = new OnCallPageStatus("acknowledged");
  public static final OnCallPageStatus RESOLVED = new OnCallPageStatus("resolved");

  OnCallPageStatus(String value) {
    super(value, allowedValues);
  }

  public static class OnCallPageStatusSerializer extends StdSerializer<OnCallPageStatus> {
    public OnCallPageStatusSerializer(Class<OnCallPageStatus> t) {
      super(t);
    }

    public OnCallPageStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(OnCallPageStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static OnCallPageStatus fromValue(String value) {
    return new OnCallPageStatus(value);
  }
}

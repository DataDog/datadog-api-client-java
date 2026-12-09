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

/** Status of a guidance entry (<code>enabled</code> or <code>disabled</code>). */
@JsonSerialize(using = SecurityAgentGuidanceStatus.SecurityAgentGuidanceStatusSerializer.class)
public class SecurityAgentGuidanceStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("enabled", "disabled"));

  public static final SecurityAgentGuidanceStatus ENABLED =
      new SecurityAgentGuidanceStatus("enabled");
  public static final SecurityAgentGuidanceStatus DISABLED =
      new SecurityAgentGuidanceStatus("disabled");

  SecurityAgentGuidanceStatus(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentGuidanceStatusSerializer
      extends StdSerializer<SecurityAgentGuidanceStatus> {
    public SecurityAgentGuidanceStatusSerializer(Class<SecurityAgentGuidanceStatus> t) {
      super(t);
    }

    public SecurityAgentGuidanceStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentGuidanceStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentGuidanceStatus fromValue(String value) {
    return new SecurityAgentGuidanceStatus(value);
  }
}

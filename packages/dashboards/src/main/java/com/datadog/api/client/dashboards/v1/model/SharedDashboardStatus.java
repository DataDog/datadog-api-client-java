/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.dashboards.v1.model;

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
 * Active means the dashboard is publicly available. Paused means the dashboard is not publicly
 * available.
 */
@JsonSerialize(using = SharedDashboardStatus.SharedDashboardStatusSerializer.class)
public class SharedDashboardStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("active", "paused"));

  public static final SharedDashboardStatus ACTIVE = new SharedDashboardStatus("active");
  public static final SharedDashboardStatus PAUSED = new SharedDashboardStatus("paused");

  SharedDashboardStatus(String value) {
    super(value, allowedValues);
  }

  public static class SharedDashboardStatusSerializer extends StdSerializer<SharedDashboardStatus> {
    public SharedDashboardStatusSerializer(Class<SharedDashboardStatus> t) {
      super(t);
    }

    public SharedDashboardStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SharedDashboardStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SharedDashboardStatus fromValue(String value) {
    return new SharedDashboardStatus(value);
  }
}

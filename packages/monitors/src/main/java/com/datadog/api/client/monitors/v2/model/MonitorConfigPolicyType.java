/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.monitors.v2.model;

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
 * The monitor configuration policy type. <code>tag</code> enforces required tags on monitors.
 * <code>downtime</code> sets a maximum downtime duration for the organization.
 */
@JsonSerialize(using = MonitorConfigPolicyType.MonitorConfigPolicyTypeSerializer.class)
public class MonitorConfigPolicyType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("tag", "downtime"));

  public static final MonitorConfigPolicyType TAG = new MonitorConfigPolicyType("tag");
  public static final MonitorConfigPolicyType DOWNTIME = new MonitorConfigPolicyType("downtime");

  MonitorConfigPolicyType(String value) {
    super(value, allowedValues);
  }

  public static class MonitorConfigPolicyTypeSerializer
      extends StdSerializer<MonitorConfigPolicyType> {
    public MonitorConfigPolicyTypeSerializer(Class<MonitorConfigPolicyType> t) {
      super(t);
    }

    public MonitorConfigPolicyTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MonitorConfigPolicyType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MonitorConfigPolicyType fromValue(String value) {
    return new MonitorConfigPolicyType(value);
  }
}

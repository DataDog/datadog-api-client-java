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

/**
 * The current enforcement status of the quota. - <code>ok</code>: no notification threshold has
 * been crossed. - <code>notified</code>: a notification threshold has been crossed, but events
 * aren't being limited. - <code>quota_met</code>: usage has reached the limit, but no sampling or
 * dropping applies yet. - <code>sampling</code>: the quota is sampling events. - <code>dropping
 * </code>: the quota is dropping events. - <code>disabled</code>: the quota isn't enabled.
 */
@JsonSerialize(using = TelemetryQuotaStatus.TelemetryQuotaStatusSerializer.class)
public class TelemetryQuotaStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("ok", "notified", "quota_met", "sampling", "dropping", "disabled"));

  public static final TelemetryQuotaStatus OK = new TelemetryQuotaStatus("ok");
  public static final TelemetryQuotaStatus NOTIFIED = new TelemetryQuotaStatus("notified");
  public static final TelemetryQuotaStatus QUOTA_MET = new TelemetryQuotaStatus("quota_met");
  public static final TelemetryQuotaStatus SAMPLING = new TelemetryQuotaStatus("sampling");
  public static final TelemetryQuotaStatus DROPPING = new TelemetryQuotaStatus("dropping");
  public static final TelemetryQuotaStatus DISABLED = new TelemetryQuotaStatus("disabled");

  TelemetryQuotaStatus(String value) {
    super(value, allowedValues);
  }

  public static class TelemetryQuotaStatusSerializer extends StdSerializer<TelemetryQuotaStatus> {
    public TelemetryQuotaStatusSerializer(Class<TelemetryQuotaStatus> t) {
      super(t);
    }

    public TelemetryQuotaStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TelemetryQuotaStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TelemetryQuotaStatus fromValue(String value) {
    return new TelemetryQuotaStatus(value);
  }
}

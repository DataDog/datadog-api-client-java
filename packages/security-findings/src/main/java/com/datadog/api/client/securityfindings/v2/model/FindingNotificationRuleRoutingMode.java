/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securityfindings.v2.model;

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
 * The routing mode for the notification rule: <code>manual</code> sends notifications to the
 * configured targets, <code>dynamic</code> sends them to the team attached to the finding.
 */
@JsonSerialize(
    using = FindingNotificationRuleRoutingMode.FindingNotificationRuleRoutingModeSerializer.class)
public class FindingNotificationRuleRoutingMode extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("manual", "dynamic"));

  public static final FindingNotificationRuleRoutingMode MANUAL =
      new FindingNotificationRuleRoutingMode("manual");
  public static final FindingNotificationRuleRoutingMode DYNAMIC =
      new FindingNotificationRuleRoutingMode("dynamic");

  FindingNotificationRuleRoutingMode(String value) {
    super(value, allowedValues);
  }

  public static class FindingNotificationRuleRoutingModeSerializer
      extends StdSerializer<FindingNotificationRuleRoutingMode> {
    public FindingNotificationRuleRoutingModeSerializer(
        Class<FindingNotificationRuleRoutingMode> t) {
      super(t);
    }

    public FindingNotificationRuleRoutingModeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        FindingNotificationRuleRoutingMode value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static FindingNotificationRuleRoutingMode fromValue(String value) {
    return new FindingNotificationRuleRoutingMode(value);
  }
}

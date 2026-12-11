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
 * The JSON:API type for notification rules. It is shared with the notification rules endpoints at
 * <code>/api/v2/security/vulnerabilities/notification_rules</code>, which read and write the same
 * notification rules as this API.
 */
@JsonSerialize(using = FindingNotificationRuleType.FindingNotificationRuleTypeSerializer.class)
public class FindingNotificationRuleType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("notification_rules"));

  public static final FindingNotificationRuleType NOTIFICATION_RULES =
      new FindingNotificationRuleType("notification_rules");

  FindingNotificationRuleType(String value) {
    super(value, allowedValues);
  }

  public static class FindingNotificationRuleTypeSerializer
      extends StdSerializer<FindingNotificationRuleType> {
    public FindingNotificationRuleTypeSerializer(Class<FindingNotificationRuleType> t) {
      super(t);
    }

    public FindingNotificationRuleTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        FindingNotificationRuleType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static FindingNotificationRuleType fromValue(String value) {
    return new FindingNotificationRuleType(value);
  }
}

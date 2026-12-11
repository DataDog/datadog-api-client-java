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

/** The type of security finding that the notification rule applies to. */
@JsonSerialize(
    using = FindingNotificationRuleFindingType.FindingNotificationRuleFindingTypeSerializer.class)
public class FindingNotificationRuleFindingType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "api_security",
              "attack_path",
              "host_and_container_vulnerability",
              "iac_misconfiguration",
              "identity_risk",
              "library_vulnerability",
              "misconfiguration",
              "runtime_code_vulnerability",
              "secret",
              "sensitive_data",
              "static_code_vulnerability",
              "workload_activity"));

  public static final FindingNotificationRuleFindingType API_SECURITY =
      new FindingNotificationRuleFindingType("api_security");
  public static final FindingNotificationRuleFindingType ATTACK_PATH =
      new FindingNotificationRuleFindingType("attack_path");
  public static final FindingNotificationRuleFindingType HOST_AND_CONTAINER_VULNERABILITY =
      new FindingNotificationRuleFindingType("host_and_container_vulnerability");
  public static final FindingNotificationRuleFindingType IAC_MISCONFIGURATION =
      new FindingNotificationRuleFindingType("iac_misconfiguration");
  public static final FindingNotificationRuleFindingType IDENTITY_RISK =
      new FindingNotificationRuleFindingType("identity_risk");
  public static final FindingNotificationRuleFindingType LIBRARY_VULNERABILITY =
      new FindingNotificationRuleFindingType("library_vulnerability");
  public static final FindingNotificationRuleFindingType MISCONFIGURATION =
      new FindingNotificationRuleFindingType("misconfiguration");
  public static final FindingNotificationRuleFindingType RUNTIME_CODE_VULNERABILITY =
      new FindingNotificationRuleFindingType("runtime_code_vulnerability");
  public static final FindingNotificationRuleFindingType SECRET =
      new FindingNotificationRuleFindingType("secret");
  public static final FindingNotificationRuleFindingType SENSITIVE_DATA =
      new FindingNotificationRuleFindingType("sensitive_data");
  public static final FindingNotificationRuleFindingType STATIC_CODE_VULNERABILITY =
      new FindingNotificationRuleFindingType("static_code_vulnerability");
  public static final FindingNotificationRuleFindingType WORKLOAD_ACTIVITY =
      new FindingNotificationRuleFindingType("workload_activity");

  FindingNotificationRuleFindingType(String value) {
    super(value, allowedValues);
  }

  public static class FindingNotificationRuleFindingTypeSerializer
      extends StdSerializer<FindingNotificationRuleFindingType> {
    public FindingNotificationRuleFindingTypeSerializer(
        Class<FindingNotificationRuleFindingType> t) {
      super(t);
    }

    public FindingNotificationRuleFindingTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        FindingNotificationRuleFindingType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static FindingNotificationRuleFindingType fromValue(String value) {
    return new FindingNotificationRuleFindingType(value);
  }
}

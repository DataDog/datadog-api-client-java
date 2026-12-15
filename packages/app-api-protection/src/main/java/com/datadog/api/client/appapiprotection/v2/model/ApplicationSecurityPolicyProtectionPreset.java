/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.appapiprotection.v2.model;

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

/** A protection preset, which makes a predefined set of Datadog-managed WAF rules blocking. */
@JsonSerialize(
    using =
        ApplicationSecurityPolicyProtectionPreset
            .ApplicationSecurityPolicyProtectionPresetSerializer.class)
public class ApplicationSecurityPolicyProtectionPreset extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("attack-tools", "rasp", "all-confidence-one"));

  public static final ApplicationSecurityPolicyProtectionPreset ATTACK_TOOLS =
      new ApplicationSecurityPolicyProtectionPreset("attack-tools");
  public static final ApplicationSecurityPolicyProtectionPreset RASP =
      new ApplicationSecurityPolicyProtectionPreset("rasp");
  public static final ApplicationSecurityPolicyProtectionPreset ALL_CONFIDENCE_ONE =
      new ApplicationSecurityPolicyProtectionPreset("all-confidence-one");

  ApplicationSecurityPolicyProtectionPreset(String value) {
    super(value, allowedValues);
  }

  public static class ApplicationSecurityPolicyProtectionPresetSerializer
      extends StdSerializer<ApplicationSecurityPolicyProtectionPreset> {
    public ApplicationSecurityPolicyProtectionPresetSerializer(
        Class<ApplicationSecurityPolicyProtectionPreset> t) {
      super(t);
    }

    public ApplicationSecurityPolicyProtectionPresetSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ApplicationSecurityPolicyProtectionPreset value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ApplicationSecurityPolicyProtectionPreset fromValue(String value) {
    return new ApplicationSecurityPolicyProtectionPreset(value);
  }
}

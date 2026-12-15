/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.sensitivedatascanner.v2.model;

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
 * How the rules of the scanning group are managed. A <code>managed</code> group includes every
 * library rule with one of its subscribed rule labels. A <code>user</code> group only includes the
 * rules added to it.
 */
@JsonSerialize(
    using =
        SensitiveDataScannerGroupManagementMode.SensitiveDataScannerGroupManagementModeSerializer
            .class)
public class SensitiveDataScannerGroupManagementMode extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("managed", "user"));

  public static final SensitiveDataScannerGroupManagementMode MANAGED =
      new SensitiveDataScannerGroupManagementMode("managed");
  public static final SensitiveDataScannerGroupManagementMode USER =
      new SensitiveDataScannerGroupManagementMode("user");

  SensitiveDataScannerGroupManagementMode(String value) {
    super(value, allowedValues);
  }

  public static class SensitiveDataScannerGroupManagementModeSerializer
      extends StdSerializer<SensitiveDataScannerGroupManagementMode> {
    public SensitiveDataScannerGroupManagementModeSerializer(
        Class<SensitiveDataScannerGroupManagementMode> t) {
      super(t);
    }

    public SensitiveDataScannerGroupManagementModeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SensitiveDataScannerGroupManagementMode value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SensitiveDataScannerGroupManagementMode fromValue(String value) {
    return new SensitiveDataScannerGroupManagementMode(value);
  }
}

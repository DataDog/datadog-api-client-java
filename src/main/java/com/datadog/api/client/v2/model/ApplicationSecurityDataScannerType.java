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
 * The type of the resource. The value should always be <code>application_security_data_scanner
 * </code>.
 */
@JsonSerialize(
    using = ApplicationSecurityDataScannerType.ApplicationSecurityDataScannerTypeSerializer.class)
public class ApplicationSecurityDataScannerType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("application_security_data_scanner"));

  public static final ApplicationSecurityDataScannerType APPLICATION_SECURITY_DATA_SCANNER =
      new ApplicationSecurityDataScannerType("application_security_data_scanner");

  ApplicationSecurityDataScannerType(String value) {
    super(value, allowedValues);
  }

  public static class ApplicationSecurityDataScannerTypeSerializer
      extends StdSerializer<ApplicationSecurityDataScannerType> {
    public ApplicationSecurityDataScannerTypeSerializer(
        Class<ApplicationSecurityDataScannerType> t) {
      super(t);
    }

    public ApplicationSecurityDataScannerTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ApplicationSecurityDataScannerType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ApplicationSecurityDataScannerType fromValue(String value) {
    return new ApplicationSecurityDataScannerType(value);
  }
}

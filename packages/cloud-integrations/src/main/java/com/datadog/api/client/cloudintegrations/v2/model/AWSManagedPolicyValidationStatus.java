/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.cloudintegrations.v2.model;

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
 * Result of the managed policy check. <code>VALIDATION_STATUS_OK</code> means the policy is
 * attached and <code>VALIDATION_STATUS_MISSING_POLICY</code> means it is not. <code>
 * VALIDATION_STATUS_CREDENTIAL_ERROR</code> and <code>VALIDATION_STATUS_PERMISSION_ERROR</code>
 * mean Datadog could not complete the check because it could not assume the integration's
 * credentials or was not allowed to list its attached policies. <code>VALIDATION_STATUS_UNSPECIFIED
 * </code> is the default value and is not returned for a completed check; treat it as an unknown
 * result.
 */
@JsonSerialize(
    using = AWSManagedPolicyValidationStatus.AWSManagedPolicyValidationStatusSerializer.class)
public class AWSManagedPolicyValidationStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "VALIDATION_STATUS_UNSPECIFIED",
              "VALIDATION_STATUS_OK",
              "VALIDATION_STATUS_MISSING_POLICY",
              "VALIDATION_STATUS_CREDENTIAL_ERROR",
              "VALIDATION_STATUS_PERMISSION_ERROR"));

  public static final AWSManagedPolicyValidationStatus VALIDATION_STATUS_UNSPECIFIED =
      new AWSManagedPolicyValidationStatus("VALIDATION_STATUS_UNSPECIFIED");
  public static final AWSManagedPolicyValidationStatus VALIDATION_STATUS_OK =
      new AWSManagedPolicyValidationStatus("VALIDATION_STATUS_OK");
  public static final AWSManagedPolicyValidationStatus VALIDATION_STATUS_MISSING_POLICY =
      new AWSManagedPolicyValidationStatus("VALIDATION_STATUS_MISSING_POLICY");
  public static final AWSManagedPolicyValidationStatus VALIDATION_STATUS_CREDENTIAL_ERROR =
      new AWSManagedPolicyValidationStatus("VALIDATION_STATUS_CREDENTIAL_ERROR");
  public static final AWSManagedPolicyValidationStatus VALIDATION_STATUS_PERMISSION_ERROR =
      new AWSManagedPolicyValidationStatus("VALIDATION_STATUS_PERMISSION_ERROR");

  AWSManagedPolicyValidationStatus(String value) {
    super(value, allowedValues);
  }

  public static class AWSManagedPolicyValidationStatusSerializer
      extends StdSerializer<AWSManagedPolicyValidationStatus> {
    public AWSManagedPolicyValidationStatusSerializer(Class<AWSManagedPolicyValidationStatus> t) {
      super(t);
    }

    public AWSManagedPolicyValidationStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        AWSManagedPolicyValidationStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static AWSManagedPolicyValidationStatus fromValue(String value) {
    return new AWSManagedPolicyValidationStatus(value);
  }
}

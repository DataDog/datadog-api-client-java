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

/** AWS managed policy validation resource type. */
@JsonSerialize(
    using = AWSManagedPolicyValidationType.AWSManagedPolicyValidationTypeSerializer.class)
public class AWSManagedPolicyValidationType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("managed_policy_validation"));

  public static final AWSManagedPolicyValidationType MANAGED_POLICY_VALIDATION =
      new AWSManagedPolicyValidationType("managed_policy_validation");

  AWSManagedPolicyValidationType(String value) {
    super(value, allowedValues);
  }

  public static class AWSManagedPolicyValidationTypeSerializer
      extends StdSerializer<AWSManagedPolicyValidationType> {
    public AWSManagedPolicyValidationTypeSerializer(Class<AWSManagedPolicyValidationType> t) {
      super(t);
    }

    public AWSManagedPolicyValidationTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        AWSManagedPolicyValidationType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static AWSManagedPolicyValidationType fromValue(String value) {
    return new AWSManagedPolicyValidationType(value);
  }
}

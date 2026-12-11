/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.integrations.v2.model;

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

/** Type identifier for ServiceNow user resources */
@JsonSerialize(using = ServiceNowUserType.ServiceNowUserTypeSerializer.class)
public class ServiceNowUserType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("users"));

  public static final ServiceNowUserType USERS = new ServiceNowUserType("users");

  ServiceNowUserType(String value) {
    super(value, allowedValues);
  }

  public static class ServiceNowUserTypeSerializer extends StdSerializer<ServiceNowUserType> {
    public ServiceNowUserTypeSerializer(Class<ServiceNowUserType> t) {
      super(t);
    }

    public ServiceNowUserTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(ServiceNowUserType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ServiceNowUserType fromValue(String value) {
    return new ServiceNowUserType(value);
  }
}

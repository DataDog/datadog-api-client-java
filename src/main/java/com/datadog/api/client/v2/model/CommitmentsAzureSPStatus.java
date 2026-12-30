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

/** Status of an Azure Savings Plan. */
@JsonSerialize(using = CommitmentsAzureSPStatus.CommitmentsAzureSPStatusSerializer.class)
public class CommitmentsAzureSPStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("active", "expired"));

  public static final CommitmentsAzureSPStatus ACTIVE = new CommitmentsAzureSPStatus("active");
  public static final CommitmentsAzureSPStatus EXPIRED = new CommitmentsAzureSPStatus("expired");

  CommitmentsAzureSPStatus(String value) {
    super(value, allowedValues);
  }

  public static class CommitmentsAzureSPStatusSerializer
      extends StdSerializer<CommitmentsAzureSPStatus> {
    public CommitmentsAzureSPStatusSerializer(Class<CommitmentsAzureSPStatus> t) {
      super(t);
    }

    public CommitmentsAzureSPStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CommitmentsAzureSPStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CommitmentsAzureSPStatus fromValue(String value) {
    return new CommitmentsAzureSPStatus(value);
  }
}

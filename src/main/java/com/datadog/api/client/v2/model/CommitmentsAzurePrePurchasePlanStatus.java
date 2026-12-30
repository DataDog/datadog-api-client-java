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

/** Status of an Azure pre-purchase plan. <code>null</code> when the expiration date is unknown. */
@JsonSerialize(
    using =
        CommitmentsAzurePrePurchasePlanStatus.CommitmentsAzurePrePurchasePlanStatusSerializer.class)
public class CommitmentsAzurePrePurchasePlanStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("active", "expired"));

  public static final CommitmentsAzurePrePurchasePlanStatus ACTIVE =
      new CommitmentsAzurePrePurchasePlanStatus("active");
  public static final CommitmentsAzurePrePurchasePlanStatus EXPIRED =
      new CommitmentsAzurePrePurchasePlanStatus("expired");

  CommitmentsAzurePrePurchasePlanStatus(String value) {
    super(value, allowedValues);
  }

  public static class CommitmentsAzurePrePurchasePlanStatusSerializer
      extends StdSerializer<CommitmentsAzurePrePurchasePlanStatus> {
    public CommitmentsAzurePrePurchasePlanStatusSerializer(
        Class<CommitmentsAzurePrePurchasePlanStatus> t) {
      super(t);
    }

    public CommitmentsAzurePrePurchasePlanStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CommitmentsAzurePrePurchasePlanStatus value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CommitmentsAzurePrePurchasePlanStatus fromValue(String value) {
    return new CommitmentsAzurePrePurchasePlanStatus(value);
  }
}

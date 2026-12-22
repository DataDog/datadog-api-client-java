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
 * The ticketing system to create tickets in. <code>case_management</code> is Datadog Work
 * Management, formerly called Case Management. <code>linear</code> is not available on the
 * Government sites (US1-FED and US2-FED).
 */
@JsonSerialize(using = TicketCreationTarget.TicketCreationTargetSerializer.class)
public class TicketCreationTarget extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("jira", "case_management", "linear", "servicenow"));

  public static final TicketCreationTarget JIRA = new TicketCreationTarget("jira");
  public static final TicketCreationTarget CASE_MANAGEMENT =
      new TicketCreationTarget("case_management");
  public static final TicketCreationTarget LINEAR = new TicketCreationTarget("linear");
  public static final TicketCreationTarget SERVICENOW = new TicketCreationTarget("servicenow");

  TicketCreationTarget(String value) {
    super(value, allowedValues);
  }

  public static class TicketCreationTargetSerializer extends StdSerializer<TicketCreationTarget> {
    public TicketCreationTargetSerializer(Class<TicketCreationTarget> t) {
      super(t);
    }

    public TicketCreationTargetSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TicketCreationTarget value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TicketCreationTarget fromValue(String value) {
    return new TicketCreationTarget(value);
  }
}

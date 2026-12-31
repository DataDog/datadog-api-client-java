/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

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
 * Issues search persona filter. While we unified the issues search by returning issues regardless
 * of track, We should still be able to serve each individual persona with the Data they understand
 * eg. by applying browser, widget renders only issues related to/from browser.
 */
@JsonSerialize(using = IssueStreamPersona.IssueStreamPersonaSerializer.class)
public class IssueStreamPersona extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("all", "browser", "mobile", "backend", "agent"));

  public static final IssueStreamPersona ALL = new IssueStreamPersona("all");
  public static final IssueStreamPersona BROWSER = new IssueStreamPersona("browser");
  public static final IssueStreamPersona MOBILE = new IssueStreamPersona("mobile");
  public static final IssueStreamPersona BACKEND = new IssueStreamPersona("backend");
  public static final IssueStreamPersona AGENT = new IssueStreamPersona("agent");

  IssueStreamPersona(String value) {
    super(value, allowedValues);
  }

  public static class IssueStreamPersonaSerializer extends StdSerializer<IssueStreamPersona> {
    public IssueStreamPersonaSerializer(Class<IssueStreamPersona> t) {
      super(t);
    }

    public IssueStreamPersonaSerializer() {
      this(null);
    }

    @Override
    public void serialize(IssueStreamPersona value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IssueStreamPersona fromValue(String value) {
    return new IssueStreamPersona(value);
  }
}

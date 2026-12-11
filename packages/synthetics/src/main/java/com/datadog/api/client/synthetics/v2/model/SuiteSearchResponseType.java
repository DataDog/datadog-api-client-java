/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.synthetics.v2.model;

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

/** Type for the Synthetics suites search response, <code>suites_search</code>. */
@JsonSerialize(using = SuiteSearchResponseType.SuiteSearchResponseTypeSerializer.class)
public class SuiteSearchResponseType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("suites_search"));

  public static final SuiteSearchResponseType SUITES_SEARCH =
      new SuiteSearchResponseType("suites_search");

  SuiteSearchResponseType(String value) {
    super(value, allowedValues);
  }

  public static class SuiteSearchResponseTypeSerializer
      extends StdSerializer<SuiteSearchResponseType> {
    public SuiteSearchResponseTypeSerializer(Class<SuiteSearchResponseType> t) {
      super(t);
    }

    public SuiteSearchResponseTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SuiteSearchResponseType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SuiteSearchResponseType fromValue(String value) {
    return new SuiteSearchResponseType(value);
  }
}

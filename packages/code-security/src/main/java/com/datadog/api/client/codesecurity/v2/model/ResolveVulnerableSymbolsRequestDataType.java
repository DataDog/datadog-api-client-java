/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.codesecurity.v2.model;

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

/** The type identifier for requests to resolve vulnerable symbols. */
@JsonSerialize(
    using =
        ResolveVulnerableSymbolsRequestDataType.ResolveVulnerableSymbolsRequestDataTypeSerializer
            .class)
public class ResolveVulnerableSymbolsRequestDataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("resolve-vulnerable-symbols-request"));

  public static final ResolveVulnerableSymbolsRequestDataType RESOLVE_VULNERABLE_SYMBOLS_REQUEST =
      new ResolveVulnerableSymbolsRequestDataType("resolve-vulnerable-symbols-request");

  ResolveVulnerableSymbolsRequestDataType(String value) {
    super(value, allowedValues);
  }

  public static class ResolveVulnerableSymbolsRequestDataTypeSerializer
      extends StdSerializer<ResolveVulnerableSymbolsRequestDataType> {
    public ResolveVulnerableSymbolsRequestDataTypeSerializer(
        Class<ResolveVulnerableSymbolsRequestDataType> t) {
      super(t);
    }

    public ResolveVulnerableSymbolsRequestDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ResolveVulnerableSymbolsRequestDataType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ResolveVulnerableSymbolsRequestDataType fromValue(String value) {
    return new ResolveVulnerableSymbolsRequestDataType(value);
  }
}

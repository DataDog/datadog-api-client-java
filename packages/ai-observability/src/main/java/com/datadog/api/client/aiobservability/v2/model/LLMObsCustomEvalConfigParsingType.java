/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.aiobservability.v2.model;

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

/** Output parsing type for a custom LLM judge evaluator. */
@JsonSerialize(
    using = LLMObsCustomEvalConfigParsingType.LLMObsCustomEvalConfigParsingTypeSerializer.class)
public class LLMObsCustomEvalConfigParsingType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("structured_output", "json", "keyword_search", "typed_questions"));

  public static final LLMObsCustomEvalConfigParsingType STRUCTURED_OUTPUT =
      new LLMObsCustomEvalConfigParsingType("structured_output");
  public static final LLMObsCustomEvalConfigParsingType JSON =
      new LLMObsCustomEvalConfigParsingType("json");
  public static final LLMObsCustomEvalConfigParsingType KEYWORD_SEARCH =
      new LLMObsCustomEvalConfigParsingType("keyword_search");
  public static final LLMObsCustomEvalConfigParsingType TYPED_QUESTIONS =
      new LLMObsCustomEvalConfigParsingType("typed_questions");

  LLMObsCustomEvalConfigParsingType(String value) {
    super(value, allowedValues);
  }

  public static class LLMObsCustomEvalConfigParsingTypeSerializer
      extends StdSerializer<LLMObsCustomEvalConfigParsingType> {
    public LLMObsCustomEvalConfigParsingTypeSerializer(Class<LLMObsCustomEvalConfigParsingType> t) {
      super(t);
    }

    public LLMObsCustomEvalConfigParsingTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        LLMObsCustomEvalConfigParsingType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static LLMObsCustomEvalConfigParsingType fromValue(String value) {
    return new LLMObsCustomEvalConfigParsingType(value);
  }
}

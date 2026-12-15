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

/** Programming language */
@JsonSerialize(using = Language.LanguageSerializer.class)
public class Language extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "PYTHON",
              "JAVASCRIPT",
              "TYPESCRIPT",
              "JAVA",
              "GO",
              "YAML",
              "RUBY",
              "CSHARP",
              "PHP",
              "KOTLIN",
              "SWIFT",
              "DART",
              "DOCKERFILE",
              "ELIXIR",
              "JSON",
              "RUST",
              "TERRAFORM",
              "STARLARK",
              "BASH",
              "MARKDOWN",
              "APEX",
              "R",
              "SQL"));

  public static final Language PYTHON = new Language("PYTHON");
  public static final Language JAVASCRIPT = new Language("JAVASCRIPT");
  public static final Language TYPESCRIPT = new Language("TYPESCRIPT");
  public static final Language JAVA = new Language("JAVA");
  public static final Language GO = new Language("GO");
  public static final Language YAML = new Language("YAML");
  public static final Language RUBY = new Language("RUBY");
  public static final Language CSHARP = new Language("CSHARP");
  public static final Language PHP = new Language("PHP");
  public static final Language KOTLIN = new Language("KOTLIN");
  public static final Language SWIFT = new Language("SWIFT");
  public static final Language DART = new Language("DART");
  public static final Language DOCKERFILE = new Language("DOCKERFILE");
  public static final Language ELIXIR = new Language("ELIXIR");
  public static final Language JSON = new Language("JSON");
  public static final Language RUST = new Language("RUST");
  public static final Language TERRAFORM = new Language("TERRAFORM");
  public static final Language STARLARK = new Language("STARLARK");
  public static final Language BASH = new Language("BASH");
  public static final Language MARKDOWN = new Language("MARKDOWN");
  public static final Language APEX = new Language("APEX");
  public static final Language R = new Language("R");
  public static final Language SQL = new Language("SQL");

  Language(String value) {
    super(value, allowedValues);
  }

  public static class LanguageSerializer extends StdSerializer<Language> {
    public LanguageSerializer(Class<Language> t) {
      super(t);
    }

    public LanguageSerializer() {
      this(null);
    }

    @Override
    public void serialize(Language value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static Language fromValue(String value) {
    return new Language(value);
  }
}

/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.appapiprotection.v2.model;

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

/**
 * A WAF transformer applied to the inputs before the conditions are evaluated. <code>keys_only
 * </code> and <code>values_only</code> select whether the conditions run on the keys or the values
 * of the inputs.
 */
@JsonSerialize(
    using =
        ApplicationSecurityWafCustomRuleTransformer
            .ApplicationSecurityWafCustomRuleTransformerSerializer.class)
public class ApplicationSecurityWafCustomRuleTransformer extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "keys_only",
              "values_only",
              "lowercase",
              "remove_nulls",
              "compress_whitespace",
              "normalize_path",
              "normalize_path_win",
              "url_decode",
              "url_decode_iis",
              "css_decode",
              "js_decode",
              "html_entity_decode",
              "base64_decode",
              "base64url_decode",
              "base64_encode",
              "shell_unescape",
              "url_basename",
              "url_path",
              "url_querystring",
              "remove_comments",
              "unicode_normalize"));

  public static final ApplicationSecurityWafCustomRuleTransformer KEYS_ONLY =
      new ApplicationSecurityWafCustomRuleTransformer("keys_only");
  public static final ApplicationSecurityWafCustomRuleTransformer VALUES_ONLY =
      new ApplicationSecurityWafCustomRuleTransformer("values_only");
  public static final ApplicationSecurityWafCustomRuleTransformer LOWERCASE =
      new ApplicationSecurityWafCustomRuleTransformer("lowercase");
  public static final ApplicationSecurityWafCustomRuleTransformer REMOVE_NULLS =
      new ApplicationSecurityWafCustomRuleTransformer("remove_nulls");
  public static final ApplicationSecurityWafCustomRuleTransformer COMPRESS_WHITESPACE =
      new ApplicationSecurityWafCustomRuleTransformer("compress_whitespace");
  public static final ApplicationSecurityWafCustomRuleTransformer NORMALIZE_PATH =
      new ApplicationSecurityWafCustomRuleTransformer("normalize_path");
  public static final ApplicationSecurityWafCustomRuleTransformer NORMALIZE_PATH_WIN =
      new ApplicationSecurityWafCustomRuleTransformer("normalize_path_win");
  public static final ApplicationSecurityWafCustomRuleTransformer URL_DECODE =
      new ApplicationSecurityWafCustomRuleTransformer("url_decode");
  public static final ApplicationSecurityWafCustomRuleTransformer URL_DECODE_IIS =
      new ApplicationSecurityWafCustomRuleTransformer("url_decode_iis");
  public static final ApplicationSecurityWafCustomRuleTransformer CSS_DECODE =
      new ApplicationSecurityWafCustomRuleTransformer("css_decode");
  public static final ApplicationSecurityWafCustomRuleTransformer JS_DECODE =
      new ApplicationSecurityWafCustomRuleTransformer("js_decode");
  public static final ApplicationSecurityWafCustomRuleTransformer HTML_ENTITY_DECODE =
      new ApplicationSecurityWafCustomRuleTransformer("html_entity_decode");
  public static final ApplicationSecurityWafCustomRuleTransformer BASE64_DECODE =
      new ApplicationSecurityWafCustomRuleTransformer("base64_decode");
  public static final ApplicationSecurityWafCustomRuleTransformer BASE64URL_DECODE =
      new ApplicationSecurityWafCustomRuleTransformer("base64url_decode");
  public static final ApplicationSecurityWafCustomRuleTransformer BASE64_ENCODE =
      new ApplicationSecurityWafCustomRuleTransformer("base64_encode");
  public static final ApplicationSecurityWafCustomRuleTransformer SHELL_UNESCAPE =
      new ApplicationSecurityWafCustomRuleTransformer("shell_unescape");
  public static final ApplicationSecurityWafCustomRuleTransformer URL_BASENAME =
      new ApplicationSecurityWafCustomRuleTransformer("url_basename");
  public static final ApplicationSecurityWafCustomRuleTransformer URL_PATH =
      new ApplicationSecurityWafCustomRuleTransformer("url_path");
  public static final ApplicationSecurityWafCustomRuleTransformer URL_QUERYSTRING =
      new ApplicationSecurityWafCustomRuleTransformer("url_querystring");
  public static final ApplicationSecurityWafCustomRuleTransformer REMOVE_COMMENTS =
      new ApplicationSecurityWafCustomRuleTransformer("remove_comments");
  public static final ApplicationSecurityWafCustomRuleTransformer UNICODE_NORMALIZE =
      new ApplicationSecurityWafCustomRuleTransformer("unicode_normalize");

  ApplicationSecurityWafCustomRuleTransformer(String value) {
    super(value, allowedValues);
  }

  public static class ApplicationSecurityWafCustomRuleTransformerSerializer
      extends StdSerializer<ApplicationSecurityWafCustomRuleTransformer> {
    public ApplicationSecurityWafCustomRuleTransformerSerializer(
        Class<ApplicationSecurityWafCustomRuleTransformer> t) {
      super(t);
    }

    public ApplicationSecurityWafCustomRuleTransformerSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ApplicationSecurityWafCustomRuleTransformer value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ApplicationSecurityWafCustomRuleTransformer fromValue(String value) {
    return new ApplicationSecurityWafCustomRuleTransformer(value);
  }
}

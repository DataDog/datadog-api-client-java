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
 * The operator used to match the parameter name (<code>key</code>) or value (<code>value</code>) of
 * an API request or response. - <code>match_regex</code>: matches when the regular expression in
 * <code>parameters.regex</code> matches. - <code>match_regex_with_checksum</code>: matches when the
 * regular expression in <code>parameters.regex</code> matches and the match also passes a checksum
 * validation. - <code>phrase_match</code>: matches when one of the phrases in <code>parameters.list
 * </code> is found. - <code>exact_match</code>: matches when the scanned string is exactly one of
 * the strings in <code>parameters.list</code>.
 */
@JsonSerialize(
    using =
        ApplicationSecurityDataScannerConditionOperator
            .ApplicationSecurityDataScannerConditionOperatorSerializer.class)
public class ApplicationSecurityDataScannerConditionOperator extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("match_regex", "match_regex_with_checksum", "phrase_match", "exact_match"));

  public static final ApplicationSecurityDataScannerConditionOperator MATCH_REGEX =
      new ApplicationSecurityDataScannerConditionOperator("match_regex");
  public static final ApplicationSecurityDataScannerConditionOperator MATCH_REGEX_WITH_CHECKSUM =
      new ApplicationSecurityDataScannerConditionOperator("match_regex_with_checksum");
  public static final ApplicationSecurityDataScannerConditionOperator PHRASE_MATCH =
      new ApplicationSecurityDataScannerConditionOperator("phrase_match");
  public static final ApplicationSecurityDataScannerConditionOperator EXACT_MATCH =
      new ApplicationSecurityDataScannerConditionOperator("exact_match");

  ApplicationSecurityDataScannerConditionOperator(String value) {
    super(value, allowedValues);
  }

  public static class ApplicationSecurityDataScannerConditionOperatorSerializer
      extends StdSerializer<ApplicationSecurityDataScannerConditionOperator> {
    public ApplicationSecurityDataScannerConditionOperatorSerializer(
        Class<ApplicationSecurityDataScannerConditionOperator> t) {
      super(t);
    }

    public ApplicationSecurityDataScannerConditionOperatorSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ApplicationSecurityDataScannerConditionOperator value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ApplicationSecurityDataScannerConditionOperator fromValue(String value) {
    return new ApplicationSecurityDataScannerConditionOperator(value);
  }
}

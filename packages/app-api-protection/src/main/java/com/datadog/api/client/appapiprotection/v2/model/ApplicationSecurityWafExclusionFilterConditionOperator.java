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
 * The operator used to match the condition inputs. Exclusion filter conditions only use <code>
 * inputs</code>, <code>regex</code>, <code>list</code>, and <code>options</code>, so operators that
 * need a value to compare against are not available.
 */
@JsonSerialize(
    using =
        ApplicationSecurityWafExclusionFilterConditionOperator
            .ApplicationSecurityWafExclusionFilterConditionOperatorSerializer.class)
public class ApplicationSecurityWafExclusionFilterConditionOperator extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "match_regex",
              "!match_regex",
              "phrase_match",
              "!phrase_match",
              "exact_match",
              "!exact_match",
              "ip_match",
              "!ip_match",
              "is_xss",
              "is_sqli",
              "exists",
              "!exists"));

  public static final ApplicationSecurityWafExclusionFilterConditionOperator MATCH_REGEX =
      new ApplicationSecurityWafExclusionFilterConditionOperator("match_regex");
  public static final ApplicationSecurityWafExclusionFilterConditionOperator NOT_MATCH_REGEX =
      new ApplicationSecurityWafExclusionFilterConditionOperator("!match_regex");
  public static final ApplicationSecurityWafExclusionFilterConditionOperator PHRASE_MATCH =
      new ApplicationSecurityWafExclusionFilterConditionOperator("phrase_match");
  public static final ApplicationSecurityWafExclusionFilterConditionOperator NOT_PHRASE_MATCH =
      new ApplicationSecurityWafExclusionFilterConditionOperator("!phrase_match");
  public static final ApplicationSecurityWafExclusionFilterConditionOperator EXACT_MATCH =
      new ApplicationSecurityWafExclusionFilterConditionOperator("exact_match");
  public static final ApplicationSecurityWafExclusionFilterConditionOperator NOT_EXACT_MATCH =
      new ApplicationSecurityWafExclusionFilterConditionOperator("!exact_match");
  public static final ApplicationSecurityWafExclusionFilterConditionOperator IP_MATCH =
      new ApplicationSecurityWafExclusionFilterConditionOperator("ip_match");
  public static final ApplicationSecurityWafExclusionFilterConditionOperator NOT_IP_MATCH =
      new ApplicationSecurityWafExclusionFilterConditionOperator("!ip_match");
  public static final ApplicationSecurityWafExclusionFilterConditionOperator IS_XSS =
      new ApplicationSecurityWafExclusionFilterConditionOperator("is_xss");
  public static final ApplicationSecurityWafExclusionFilterConditionOperator IS_SQLI =
      new ApplicationSecurityWafExclusionFilterConditionOperator("is_sqli");
  public static final ApplicationSecurityWafExclusionFilterConditionOperator EXISTS =
      new ApplicationSecurityWafExclusionFilterConditionOperator("exists");
  public static final ApplicationSecurityWafExclusionFilterConditionOperator NOT_EXISTS =
      new ApplicationSecurityWafExclusionFilterConditionOperator("!exists");

  ApplicationSecurityWafExclusionFilterConditionOperator(String value) {
    super(value, allowedValues);
  }

  public static class ApplicationSecurityWafExclusionFilterConditionOperatorSerializer
      extends StdSerializer<ApplicationSecurityWafExclusionFilterConditionOperator> {
    public ApplicationSecurityWafExclusionFilterConditionOperatorSerializer(
        Class<ApplicationSecurityWafExclusionFilterConditionOperator> t) {
      super(t);
    }

    public ApplicationSecurityWafExclusionFilterConditionOperatorSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ApplicationSecurityWafExclusionFilterConditionOperator value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ApplicationSecurityWafExclusionFilterConditionOperator fromValue(String value) {
    return new ApplicationSecurityWafExclusionFilterConditionOperator(value);
  }
}

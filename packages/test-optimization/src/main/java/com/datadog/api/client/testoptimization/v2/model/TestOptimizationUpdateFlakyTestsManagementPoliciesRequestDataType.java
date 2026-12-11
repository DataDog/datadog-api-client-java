/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.testoptimization.v2.model;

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
 * JSON:API type for update Flaky Tests Management policies request. The value must always be <code>
 * test_optimization_update_flaky_tests_management_policies_request</code>.
 */
@JsonSerialize(
    using =
        TestOptimizationUpdateFlakyTestsManagementPoliciesRequestDataType
            .TestOptimizationUpdateFlakyTestsManagementPoliciesRequestDataTypeSerializer.class)
public class TestOptimizationUpdateFlakyTestsManagementPoliciesRequestDataType
    extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("test_optimization_update_flaky_tests_management_policies_request"));

  public static final TestOptimizationUpdateFlakyTestsManagementPoliciesRequestDataType
      TEST_OPTIMIZATION_UPDATE_FLAKY_TESTS_MANAGEMENT_POLICIES_REQUEST =
          new TestOptimizationUpdateFlakyTestsManagementPoliciesRequestDataType(
              "test_optimization_update_flaky_tests_management_policies_request");

  TestOptimizationUpdateFlakyTestsManagementPoliciesRequestDataType(String value) {
    super(value, allowedValues);
  }

  public static class TestOptimizationUpdateFlakyTestsManagementPoliciesRequestDataTypeSerializer
      extends StdSerializer<TestOptimizationUpdateFlakyTestsManagementPoliciesRequestDataType> {
    public TestOptimizationUpdateFlakyTestsManagementPoliciesRequestDataTypeSerializer(
        Class<TestOptimizationUpdateFlakyTestsManagementPoliciesRequestDataType> t) {
      super(t);
    }

    public TestOptimizationUpdateFlakyTestsManagementPoliciesRequestDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TestOptimizationUpdateFlakyTestsManagementPoliciesRequestDataType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TestOptimizationUpdateFlakyTestsManagementPoliciesRequestDataType fromValue(
      String value) {
    return new TestOptimizationUpdateFlakyTestsManagementPoliciesRequestDataType(value);
  }
}

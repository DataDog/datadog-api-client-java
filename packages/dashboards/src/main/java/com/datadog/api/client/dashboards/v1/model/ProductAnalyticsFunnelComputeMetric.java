/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.dashboards.v1.model;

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
 * Metric for user journey funnel compute. <code>__dd.conversion</code> and <code>
 * __dd.conversion_rate</code> accept <code>count</code> (unique users/sessions) and <code>
 * cardinality</code> (total users/sessions) as aggregations.
 */
@JsonSerialize(
    using = ProductAnalyticsFunnelComputeMetric.ProductAnalyticsFunnelComputeMetricSerializer.class)
public class ProductAnalyticsFunnelComputeMetric extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("__dd.conversion", "__dd.conversion_rate"));

  public static final ProductAnalyticsFunnelComputeMetric CONVERSION =
      new ProductAnalyticsFunnelComputeMetric("__dd.conversion");
  public static final ProductAnalyticsFunnelComputeMetric CONVERSION_RATE =
      new ProductAnalyticsFunnelComputeMetric("__dd.conversion_rate");

  ProductAnalyticsFunnelComputeMetric(String value) {
    super(value, allowedValues);
  }

  public static class ProductAnalyticsFunnelComputeMetricSerializer
      extends StdSerializer<ProductAnalyticsFunnelComputeMetric> {
    public ProductAnalyticsFunnelComputeMetricSerializer(
        Class<ProductAnalyticsFunnelComputeMetric> t) {
      super(t);
    }

    public ProductAnalyticsFunnelComputeMetricSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ProductAnalyticsFunnelComputeMetric value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ProductAnalyticsFunnelComputeMetric fromValue(String value) {
    return new ProductAnalyticsFunnelComputeMetric(value);
  }
}

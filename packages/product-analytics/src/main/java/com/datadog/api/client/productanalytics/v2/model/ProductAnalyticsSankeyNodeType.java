/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.productanalytics.v2.model;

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
 * The kind of node. <code>regular</code> is a single facet value, <code>other</code> rolls up the
 * values that did not fit within <code>entries_per_step</code>, and <code>dropoff</code> collects
 * the sessions that ended at this column.
 */
@JsonSerialize(
    using = ProductAnalyticsSankeyNodeType.ProductAnalyticsSankeyNodeTypeSerializer.class)
public class ProductAnalyticsSankeyNodeType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("regular", "other", "dropoff"));

  public static final ProductAnalyticsSankeyNodeType REGULAR =
      new ProductAnalyticsSankeyNodeType("regular");
  public static final ProductAnalyticsSankeyNodeType OTHER =
      new ProductAnalyticsSankeyNodeType("other");
  public static final ProductAnalyticsSankeyNodeType DROPOFF =
      new ProductAnalyticsSankeyNodeType("dropoff");

  ProductAnalyticsSankeyNodeType(String value) {
    super(value, allowedValues);
  }

  public static class ProductAnalyticsSankeyNodeTypeSerializer
      extends StdSerializer<ProductAnalyticsSankeyNodeType> {
    public ProductAnalyticsSankeyNodeTypeSerializer(Class<ProductAnalyticsSankeyNodeType> t) {
      super(t);
    }

    public ProductAnalyticsSankeyNodeTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ProductAnalyticsSankeyNodeType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ProductAnalyticsSankeyNodeType fromValue(String value) {
    return new ProductAnalyticsSankeyNodeType(value);
  }
}

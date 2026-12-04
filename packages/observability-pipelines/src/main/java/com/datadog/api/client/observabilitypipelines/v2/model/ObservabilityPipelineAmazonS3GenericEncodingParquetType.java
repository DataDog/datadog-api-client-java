/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.observabilitypipelines.v2.model;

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

/** The encoding type. Always <code>parquet</code>. */
@JsonSerialize(
    using =
        ObservabilityPipelineAmazonS3GenericEncodingParquetType
            .ObservabilityPipelineAmazonS3GenericEncodingParquetTypeSerializer.class)
public class ObservabilityPipelineAmazonS3GenericEncodingParquetType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("parquet"));

  public static final ObservabilityPipelineAmazonS3GenericEncodingParquetType PARQUET =
      new ObservabilityPipelineAmazonS3GenericEncodingParquetType("parquet");

  ObservabilityPipelineAmazonS3GenericEncodingParquetType(String value) {
    super(value, allowedValues);
  }

  public static class ObservabilityPipelineAmazonS3GenericEncodingParquetTypeSerializer
      extends StdSerializer<ObservabilityPipelineAmazonS3GenericEncodingParquetType> {
    public ObservabilityPipelineAmazonS3GenericEncodingParquetTypeSerializer(
        Class<ObservabilityPipelineAmazonS3GenericEncodingParquetType> t) {
      super(t);
    }

    public ObservabilityPipelineAmazonS3GenericEncodingParquetTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ObservabilityPipelineAmazonS3GenericEncodingParquetType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ObservabilityPipelineAmazonS3GenericEncodingParquetType fromValue(String value) {
    return new ObservabilityPipelineAmazonS3GenericEncodingParquetType(value);
  }
}

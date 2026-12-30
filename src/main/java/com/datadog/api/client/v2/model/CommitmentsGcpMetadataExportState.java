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

/** State of the committed use discount metadata export of a GCP billing account. */
@JsonSerialize(
    using = CommitmentsGcpMetadataExportState.CommitmentsGcpMetadataExportStateSerializer.class)
public class CommitmentsGcpMetadataExportState extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("missing", "opted_out", "pending", "ok", "error"));

  public static final CommitmentsGcpMetadataExportState MISSING =
      new CommitmentsGcpMetadataExportState("missing");
  public static final CommitmentsGcpMetadataExportState OPTED_OUT =
      new CommitmentsGcpMetadataExportState("opted_out");
  public static final CommitmentsGcpMetadataExportState PENDING =
      new CommitmentsGcpMetadataExportState("pending");
  public static final CommitmentsGcpMetadataExportState OK =
      new CommitmentsGcpMetadataExportState("ok");
  public static final CommitmentsGcpMetadataExportState ERROR =
      new CommitmentsGcpMetadataExportState("error");

  CommitmentsGcpMetadataExportState(String value) {
    super(value, allowedValues);
  }

  public static class CommitmentsGcpMetadataExportStateSerializer
      extends StdSerializer<CommitmentsGcpMetadataExportState> {
    public CommitmentsGcpMetadataExportStateSerializer(Class<CommitmentsGcpMetadataExportState> t) {
      super(t);
    }

    public CommitmentsGcpMetadataExportStateSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CommitmentsGcpMetadataExportState value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CommitmentsGcpMetadataExportState fromValue(String value) {
    return new CommitmentsGcpMetadataExportState(value);
  }
}

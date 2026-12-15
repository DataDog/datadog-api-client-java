/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securitydetection.v2.model;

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
 * Sort key for the returned contributors. Add a <code>-</code> prefix to sort in descending order.
 */
@JsonSerialize(using = EntityRiskContributorsSort.EntityRiskContributorsSortSerializer.class)
public class EntityRiskContributorsSort extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "score_contribution.score_impact",
              "-score_contribution.score_impact",
              "last_seen_at",
              "-last_seen_at",
              "severity",
              "-severity"));

  public static final EntityRiskContributorsSort SCORE_IMPACT_ASCENDING =
      new EntityRiskContributorsSort("score_contribution.score_impact");
  public static final EntityRiskContributorsSort SCORE_IMPACT_DESCENDING =
      new EntityRiskContributorsSort("-score_contribution.score_impact");
  public static final EntityRiskContributorsSort LAST_SEEN_AT_ASCENDING =
      new EntityRiskContributorsSort("last_seen_at");
  public static final EntityRiskContributorsSort LAST_SEEN_AT_DESCENDING =
      new EntityRiskContributorsSort("-last_seen_at");
  public static final EntityRiskContributorsSort SEVERITY_ASCENDING =
      new EntityRiskContributorsSort("severity");
  public static final EntityRiskContributorsSort SEVERITY_DESCENDING =
      new EntityRiskContributorsSort("-severity");

  EntityRiskContributorsSort(String value) {
    super(value, allowedValues);
  }

  public static class EntityRiskContributorsSortSerializer
      extends StdSerializer<EntityRiskContributorsSort> {
    public EntityRiskContributorsSortSerializer(Class<EntityRiskContributorsSort> t) {
      super(t);
    }

    public EntityRiskContributorsSortSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        EntityRiskContributorsSort value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static EntityRiskContributorsSort fromValue(String value) {
    return new EntityRiskContributorsSort(value);
  }
}

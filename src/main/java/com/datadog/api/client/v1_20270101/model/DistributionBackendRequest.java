/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

import com.datadog.api.client.AbstractOpenApiSchema;
import com.datadog.api.client.JSON;
import com.datadog.api.client.UnparsedObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import jakarta.ws.rs.core.GenericType;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
@JsonDeserialize(using = DistributionBackendRequest.DistributionBackendRequestDeserializer.class)
@JsonSerialize(using = DistributionBackendRequest.DistributionBackendRequestSerializer.class)
public class DistributionBackendRequest extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(DistributionBackendRequest.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class DistributionBackendRequestSerializer
      extends StdSerializer<DistributionBackendRequest> {
    public DistributionBackendRequestSerializer(Class<DistributionBackendRequest> t) {
      super(t);
    }

    public DistributionBackendRequestSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        DistributionBackendRequest value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class DistributionBackendRequestDeserializer
      extends StdDeserializer<DistributionBackendRequest> {
    public DistributionBackendRequestDeserializer() {
      this(DistributionBackendRequest.class);
    }

    public DistributionBackendRequestDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public DistributionBackendRequest deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize DistributionBackendRequestFormula
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DistributionBackendRequestFormula.class.equals(Integer.class)
            || DistributionBackendRequestFormula.class.equals(Long.class)
            || DistributionBackendRequestFormula.class.equals(Float.class)
            || DistributionBackendRequestFormula.class.equals(Double.class)
            || DistributionBackendRequestFormula.class.equals(Boolean.class)
            || DistributionBackendRequestFormula.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DistributionBackendRequestFormula.class.equals(Integer.class)
                        || DistributionBackendRequestFormula.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DistributionBackendRequestFormula.class.equals(Float.class)
                        || DistributionBackendRequestFormula.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DistributionBackendRequestFormula.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DistributionBackendRequestFormula.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(DistributionBackendRequestFormula.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DistributionBackendRequestFormula) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'DistributionBackendRequestFormula'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'DistributionBackendRequestFormula'", e);
      }

      // deserialize StyledMetricRequest
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (StyledMetricRequest.class.equals(Integer.class)
            || StyledMetricRequest.class.equals(Long.class)
            || StyledMetricRequest.class.equals(Float.class)
            || StyledMetricRequest.class.equals(Double.class)
            || StyledMetricRequest.class.equals(Boolean.class)
            || StyledMetricRequest.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((StyledMetricRequest.class.equals(Integer.class)
                        || StyledMetricRequest.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((StyledMetricRequest.class.equals(Float.class)
                        || StyledMetricRequest.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (StyledMetricRequest.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (StyledMetricRequest.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(StyledMetricRequest.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((StyledMetricRequest) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'StyledMetricRequest'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'StyledMetricRequest'", e);
      }

      // deserialize DistributionBackendRequestLogQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DistributionBackendRequestLogQuery.class.equals(Integer.class)
            || DistributionBackendRequestLogQuery.class.equals(Long.class)
            || DistributionBackendRequestLogQuery.class.equals(Float.class)
            || DistributionBackendRequestLogQuery.class.equals(Double.class)
            || DistributionBackendRequestLogQuery.class.equals(Boolean.class)
            || DistributionBackendRequestLogQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DistributionBackendRequestLogQuery.class.equals(Integer.class)
                        || DistributionBackendRequestLogQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DistributionBackendRequestLogQuery.class.equals(Float.class)
                        || DistributionBackendRequestLogQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DistributionBackendRequestLogQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DistributionBackendRequestLogQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(DistributionBackendRequestLogQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DistributionBackendRequestLogQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'DistributionBackendRequestLogQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'DistributionBackendRequestLogQuery'",
            e);
      }

      // deserialize DistributionBackendRequestApmQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DistributionBackendRequestApmQuery.class.equals(Integer.class)
            || DistributionBackendRequestApmQuery.class.equals(Long.class)
            || DistributionBackendRequestApmQuery.class.equals(Float.class)
            || DistributionBackendRequestApmQuery.class.equals(Double.class)
            || DistributionBackendRequestApmQuery.class.equals(Boolean.class)
            || DistributionBackendRequestApmQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DistributionBackendRequestApmQuery.class.equals(Integer.class)
                        || DistributionBackendRequestApmQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DistributionBackendRequestApmQuery.class.equals(Float.class)
                        || DistributionBackendRequestApmQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DistributionBackendRequestApmQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DistributionBackendRequestApmQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(DistributionBackendRequestApmQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DistributionBackendRequestApmQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'DistributionBackendRequestApmQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'DistributionBackendRequestApmQuery'",
            e);
      }

      // deserialize DistributionBackendRequestNetworkQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DistributionBackendRequestNetworkQuery.class.equals(Integer.class)
            || DistributionBackendRequestNetworkQuery.class.equals(Long.class)
            || DistributionBackendRequestNetworkQuery.class.equals(Float.class)
            || DistributionBackendRequestNetworkQuery.class.equals(Double.class)
            || DistributionBackendRequestNetworkQuery.class.equals(Boolean.class)
            || DistributionBackendRequestNetworkQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DistributionBackendRequestNetworkQuery.class.equals(Integer.class)
                        || DistributionBackendRequestNetworkQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DistributionBackendRequestNetworkQuery.class.equals(Float.class)
                        || DistributionBackendRequestNetworkQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DistributionBackendRequestNetworkQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DistributionBackendRequestNetworkQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(DistributionBackendRequestNetworkQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DistributionBackendRequestNetworkQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER, "Input data matches schema 'DistributionBackendRequestNetworkQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'DistributionBackendRequestNetworkQuery'",
            e);
      }

      // deserialize DistributionBackendRequestRumQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DistributionBackendRequestRumQuery.class.equals(Integer.class)
            || DistributionBackendRequestRumQuery.class.equals(Long.class)
            || DistributionBackendRequestRumQuery.class.equals(Float.class)
            || DistributionBackendRequestRumQuery.class.equals(Double.class)
            || DistributionBackendRequestRumQuery.class.equals(Boolean.class)
            || DistributionBackendRequestRumQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DistributionBackendRequestRumQuery.class.equals(Integer.class)
                        || DistributionBackendRequestRumQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DistributionBackendRequestRumQuery.class.equals(Float.class)
                        || DistributionBackendRequestRumQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DistributionBackendRequestRumQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DistributionBackendRequestRumQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(DistributionBackendRequestRumQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DistributionBackendRequestRumQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'DistributionBackendRequestRumQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'DistributionBackendRequestRumQuery'",
            e);
      }

      // deserialize DistributionBackendRequestSecurityQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DistributionBackendRequestSecurityQuery.class.equals(Integer.class)
            || DistributionBackendRequestSecurityQuery.class.equals(Long.class)
            || DistributionBackendRequestSecurityQuery.class.equals(Float.class)
            || DistributionBackendRequestSecurityQuery.class.equals(Double.class)
            || DistributionBackendRequestSecurityQuery.class.equals(Boolean.class)
            || DistributionBackendRequestSecurityQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DistributionBackendRequestSecurityQuery.class.equals(Integer.class)
                        || DistributionBackendRequestSecurityQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DistributionBackendRequestSecurityQuery.class.equals(Float.class)
                        || DistributionBackendRequestSecurityQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DistributionBackendRequestSecurityQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DistributionBackendRequestSecurityQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(DistributionBackendRequestSecurityQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DistributionBackendRequestSecurityQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER, "Input data matches schema 'DistributionBackendRequestSecurityQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'DistributionBackendRequestSecurityQuery'",
            e);
      }

      // deserialize DistributionBackendRequestEventQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DistributionBackendRequestEventQuery.class.equals(Integer.class)
            || DistributionBackendRequestEventQuery.class.equals(Long.class)
            || DistributionBackendRequestEventQuery.class.equals(Float.class)
            || DistributionBackendRequestEventQuery.class.equals(Double.class)
            || DistributionBackendRequestEventQuery.class.equals(Boolean.class)
            || DistributionBackendRequestEventQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DistributionBackendRequestEventQuery.class.equals(Integer.class)
                        || DistributionBackendRequestEventQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DistributionBackendRequestEventQuery.class.equals(Float.class)
                        || DistributionBackendRequestEventQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DistributionBackendRequestEventQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DistributionBackendRequestEventQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(DistributionBackendRequestEventQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DistributionBackendRequestEventQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'DistributionBackendRequestEventQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'DistributionBackendRequestEventQuery'",
            e);
      }

      // deserialize DistributionBackendRequestProfileMetricsQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DistributionBackendRequestProfileMetricsQuery.class.equals(Integer.class)
            || DistributionBackendRequestProfileMetricsQuery.class.equals(Long.class)
            || DistributionBackendRequestProfileMetricsQuery.class.equals(Float.class)
            || DistributionBackendRequestProfileMetricsQuery.class.equals(Double.class)
            || DistributionBackendRequestProfileMetricsQuery.class.equals(Boolean.class)
            || DistributionBackendRequestProfileMetricsQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DistributionBackendRequestProfileMetricsQuery.class.equals(Integer.class)
                        || DistributionBackendRequestProfileMetricsQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DistributionBackendRequestProfileMetricsQuery.class.equals(Float.class)
                        || DistributionBackendRequestProfileMetricsQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DistributionBackendRequestProfileMetricsQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DistributionBackendRequestProfileMetricsQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(DistributionBackendRequestProfileMetricsQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DistributionBackendRequestProfileMetricsQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'DistributionBackendRequestProfileMetricsQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'DistributionBackendRequestProfileMetricsQuery'",
            e);
      }

      // deserialize DistributionBackendRequestAuditQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DistributionBackendRequestAuditQuery.class.equals(Integer.class)
            || DistributionBackendRequestAuditQuery.class.equals(Long.class)
            || DistributionBackendRequestAuditQuery.class.equals(Float.class)
            || DistributionBackendRequestAuditQuery.class.equals(Double.class)
            || DistributionBackendRequestAuditQuery.class.equals(Boolean.class)
            || DistributionBackendRequestAuditQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DistributionBackendRequestAuditQuery.class.equals(Integer.class)
                        || DistributionBackendRequestAuditQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DistributionBackendRequestAuditQuery.class.equals(Float.class)
                        || DistributionBackendRequestAuditQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DistributionBackendRequestAuditQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DistributionBackendRequestAuditQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(DistributionBackendRequestAuditQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DistributionBackendRequestAuditQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'DistributionBackendRequestAuditQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'DistributionBackendRequestAuditQuery'",
            e);
      }

      // deserialize DistributionBackendRequestApmStatsQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DistributionBackendRequestApmStatsQuery.class.equals(Integer.class)
            || DistributionBackendRequestApmStatsQuery.class.equals(Long.class)
            || DistributionBackendRequestApmStatsQuery.class.equals(Float.class)
            || DistributionBackendRequestApmStatsQuery.class.equals(Double.class)
            || DistributionBackendRequestApmStatsQuery.class.equals(Boolean.class)
            || DistributionBackendRequestApmStatsQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DistributionBackendRequestApmStatsQuery.class.equals(Integer.class)
                        || DistributionBackendRequestApmStatsQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DistributionBackendRequestApmStatsQuery.class.equals(Float.class)
                        || DistributionBackendRequestApmStatsQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DistributionBackendRequestApmStatsQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DistributionBackendRequestApmStatsQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(DistributionBackendRequestApmStatsQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DistributionBackendRequestApmStatsQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER, "Input data matches schema 'DistributionBackendRequestApmStatsQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'DistributionBackendRequestApmStatsQuery'",
            e);
      }

      // deserialize StyledProcessRequest
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (StyledProcessRequest.class.equals(Integer.class)
            || StyledProcessRequest.class.equals(Long.class)
            || StyledProcessRequest.class.equals(Float.class)
            || StyledProcessRequest.class.equals(Double.class)
            || StyledProcessRequest.class.equals(Boolean.class)
            || StyledProcessRequest.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((StyledProcessRequest.class.equals(Integer.class)
                        || StyledProcessRequest.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((StyledProcessRequest.class.equals(Float.class)
                        || StyledProcessRequest.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (StyledProcessRequest.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (StyledProcessRequest.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(StyledProcessRequest.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((StyledProcessRequest) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'StyledProcessRequest'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'StyledProcessRequest'", e);
      }

      // deserialize StyledMetricsHistogramRequest
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (StyledMetricsHistogramRequest.class.equals(Integer.class)
            || StyledMetricsHistogramRequest.class.equals(Long.class)
            || StyledMetricsHistogramRequest.class.equals(Float.class)
            || StyledMetricsHistogramRequest.class.equals(Double.class)
            || StyledMetricsHistogramRequest.class.equals(Boolean.class)
            || StyledMetricsHistogramRequest.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((StyledMetricsHistogramRequest.class.equals(Integer.class)
                        || StyledMetricsHistogramRequest.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((StyledMetricsHistogramRequest.class.equals(Float.class)
                        || StyledMetricsHistogramRequest.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (StyledMetricsHistogramRequest.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (StyledMetricsHistogramRequest.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(StyledMetricsHistogramRequest.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((StyledMetricsHistogramRequest) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'StyledMetricsHistogramRequest'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'StyledMetricsHistogramRequest'", e);
      }

      // deserialize DistributionBackendRequestHistogram
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DistributionBackendRequestHistogram.class.equals(Integer.class)
            || DistributionBackendRequestHistogram.class.equals(Long.class)
            || DistributionBackendRequestHistogram.class.equals(Float.class)
            || DistributionBackendRequestHistogram.class.equals(Double.class)
            || DistributionBackendRequestHistogram.class.equals(Boolean.class)
            || DistributionBackendRequestHistogram.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DistributionBackendRequestHistogram.class.equals(Integer.class)
                        || DistributionBackendRequestHistogram.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DistributionBackendRequestHistogram.class.equals(Float.class)
                        || DistributionBackendRequestHistogram.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DistributionBackendRequestHistogram.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DistributionBackendRequestHistogram.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(DistributionBackendRequestHistogram.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DistributionBackendRequestHistogram) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'DistributionBackendRequestHistogram'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'DistributionBackendRequestHistogram'",
            e);
      }

      // deserialize DistributionBackendRequestHistogram2
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DistributionBackendRequestHistogram2.class.equals(Integer.class)
            || DistributionBackendRequestHistogram2.class.equals(Long.class)
            || DistributionBackendRequestHistogram2.class.equals(Float.class)
            || DistributionBackendRequestHistogram2.class.equals(Double.class)
            || DistributionBackendRequestHistogram2.class.equals(Boolean.class)
            || DistributionBackendRequestHistogram2.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DistributionBackendRequestHistogram2.class.equals(Integer.class)
                        || DistributionBackendRequestHistogram2.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DistributionBackendRequestHistogram2.class.equals(Float.class)
                        || DistributionBackendRequestHistogram2.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DistributionBackendRequestHistogram2.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DistributionBackendRequestHistogram2.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(DistributionBackendRequestHistogram2.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DistributionBackendRequestHistogram2) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'DistributionBackendRequestHistogram2'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'DistributionBackendRequestHistogram2'",
            e);
      }

      // deserialize DistributionBackendRequestHistogram3
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DistributionBackendRequestHistogram3.class.equals(Integer.class)
            || DistributionBackendRequestHistogram3.class.equals(Long.class)
            || DistributionBackendRequestHistogram3.class.equals(Float.class)
            || DistributionBackendRequestHistogram3.class.equals(Double.class)
            || DistributionBackendRequestHistogram3.class.equals(Boolean.class)
            || DistributionBackendRequestHistogram3.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DistributionBackendRequestHistogram3.class.equals(Integer.class)
                        || DistributionBackendRequestHistogram3.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DistributionBackendRequestHistogram3.class.equals(Float.class)
                        || DistributionBackendRequestHistogram3.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DistributionBackendRequestHistogram3.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DistributionBackendRequestHistogram3.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(DistributionBackendRequestHistogram3.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DistributionBackendRequestHistogram3) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'DistributionBackendRequestHistogram3'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'DistributionBackendRequestHistogram3'",
            e);
      }

      DistributionBackendRequest ret = new DistributionBackendRequest();
      if (match == 1) {
        ret.setActualInstance(deserialized);
      } else {
        Map<String, Object> res =
            new ObjectMapper()
                .readValue(
                    tree.traverse(jp.getCodec()).readValueAsTree().toString(),
                    new TypeReference<Map<String, Object>>() {});
        ret.setActualInstance(new UnparsedObject(res));
      }
      return ret;
    }

    /** Handle deserialization of the 'null' value. */
    @Override
    public DistributionBackendRequest getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "DistributionBackendRequest cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public DistributionBackendRequest() {
    super("oneOf", Boolean.FALSE);
  }

  public DistributionBackendRequest(DistributionBackendRequestFormula o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DistributionBackendRequest(StyledMetricRequest o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DistributionBackendRequest(DistributionBackendRequestLogQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DistributionBackendRequest(DistributionBackendRequestApmQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DistributionBackendRequest(DistributionBackendRequestNetworkQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DistributionBackendRequest(DistributionBackendRequestRumQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DistributionBackendRequest(DistributionBackendRequestSecurityQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DistributionBackendRequest(DistributionBackendRequestEventQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DistributionBackendRequest(DistributionBackendRequestProfileMetricsQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DistributionBackendRequest(DistributionBackendRequestAuditQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DistributionBackendRequest(DistributionBackendRequestApmStatsQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DistributionBackendRequest(StyledProcessRequest o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DistributionBackendRequest(StyledMetricsHistogramRequest o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DistributionBackendRequest(DistributionBackendRequestHistogram o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DistributionBackendRequest(DistributionBackendRequestHistogram2 o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DistributionBackendRequest(DistributionBackendRequestHistogram3 o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "DistributionBackendRequestFormula",
        new GenericType<DistributionBackendRequestFormula>() {});
    schemas.put("StyledMetricRequest", new GenericType<StyledMetricRequest>() {});
    schemas.put(
        "DistributionBackendRequestLogQuery",
        new GenericType<DistributionBackendRequestLogQuery>() {});
    schemas.put(
        "DistributionBackendRequestApmQuery",
        new GenericType<DistributionBackendRequestApmQuery>() {});
    schemas.put(
        "DistributionBackendRequestNetworkQuery",
        new GenericType<DistributionBackendRequestNetworkQuery>() {});
    schemas.put(
        "DistributionBackendRequestRumQuery",
        new GenericType<DistributionBackendRequestRumQuery>() {});
    schemas.put(
        "DistributionBackendRequestSecurityQuery",
        new GenericType<DistributionBackendRequestSecurityQuery>() {});
    schemas.put(
        "DistributionBackendRequestEventQuery",
        new GenericType<DistributionBackendRequestEventQuery>() {});
    schemas.put(
        "DistributionBackendRequestProfileMetricsQuery",
        new GenericType<DistributionBackendRequestProfileMetricsQuery>() {});
    schemas.put(
        "DistributionBackendRequestAuditQuery",
        new GenericType<DistributionBackendRequestAuditQuery>() {});
    schemas.put(
        "DistributionBackendRequestApmStatsQuery",
        new GenericType<DistributionBackendRequestApmStatsQuery>() {});
    schemas.put("StyledProcessRequest", new GenericType<StyledProcessRequest>() {});
    schemas.put(
        "StyledMetricsHistogramRequest", new GenericType<StyledMetricsHistogramRequest>() {});
    schemas.put(
        "DistributionBackendRequestHistogram",
        new GenericType<DistributionBackendRequestHistogram>() {});
    schemas.put(
        "DistributionBackendRequestHistogram2",
        new GenericType<DistributionBackendRequestHistogram2>() {});
    schemas.put(
        "DistributionBackendRequestHistogram3",
        new GenericType<DistributionBackendRequestHistogram3>() {});
    JSON.registerDescendants(
        DistributionBackendRequest.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return DistributionBackendRequest.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: DistributionBackendRequestFormula, StyledMetricRequest,
   * DistributionBackendRequestLogQuery, DistributionBackendRequestApmQuery,
   * DistributionBackendRequestNetworkQuery, DistributionBackendRequestRumQuery,
   * DistributionBackendRequestSecurityQuery, DistributionBackendRequestEventQuery,
   * DistributionBackendRequestProfileMetricsQuery, DistributionBackendRequestAuditQuery,
   * DistributionBackendRequestApmStatsQuery, StyledProcessRequest, StyledMetricsHistogramRequest,
   * DistributionBackendRequestHistogram, DistributionBackendRequestHistogram2,
   * DistributionBackendRequestHistogram3
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        DistributionBackendRequestFormula.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(StyledMetricRequest.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DistributionBackendRequestLogQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DistributionBackendRequestApmQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DistributionBackendRequestNetworkQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DistributionBackendRequestRumQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DistributionBackendRequestSecurityQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DistributionBackendRequestEventQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DistributionBackendRequestProfileMetricsQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DistributionBackendRequestAuditQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DistributionBackendRequestApmStatsQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(StyledProcessRequest.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(StyledMetricsHistogramRequest.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DistributionBackendRequestHistogram.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DistributionBackendRequestHistogram2.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DistributionBackendRequestHistogram3.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be DistributionBackendRequestFormula, StyledMetricRequest,"
            + " DistributionBackendRequestLogQuery, DistributionBackendRequestApmQuery,"
            + " DistributionBackendRequestNetworkQuery, DistributionBackendRequestRumQuery,"
            + " DistributionBackendRequestSecurityQuery, DistributionBackendRequestEventQuery,"
            + " DistributionBackendRequestProfileMetricsQuery,"
            + " DistributionBackendRequestAuditQuery, DistributionBackendRequestApmStatsQuery,"
            + " StyledProcessRequest, StyledMetricsHistogramRequest,"
            + " DistributionBackendRequestHistogram, DistributionBackendRequestHistogram2,"
            + " DistributionBackendRequestHistogram3");
  }

  /**
   * Get the actual instance, which can be the following: DistributionBackendRequestFormula,
   * StyledMetricRequest, DistributionBackendRequestLogQuery, DistributionBackendRequestApmQuery,
   * DistributionBackendRequestNetworkQuery, DistributionBackendRequestRumQuery,
   * DistributionBackendRequestSecurityQuery, DistributionBackendRequestEventQuery,
   * DistributionBackendRequestProfileMetricsQuery, DistributionBackendRequestAuditQuery,
   * DistributionBackendRequestApmStatsQuery, StyledProcessRequest, StyledMetricsHistogramRequest,
   * DistributionBackendRequestHistogram, DistributionBackendRequestHistogram2,
   * DistributionBackendRequestHistogram3
   *
   * @return The actual instance (DistributionBackendRequestFormula, StyledMetricRequest,
   *     DistributionBackendRequestLogQuery, DistributionBackendRequestApmQuery,
   *     DistributionBackendRequestNetworkQuery, DistributionBackendRequestRumQuery,
   *     DistributionBackendRequestSecurityQuery, DistributionBackendRequestEventQuery,
   *     DistributionBackendRequestProfileMetricsQuery, DistributionBackendRequestAuditQuery,
   *     DistributionBackendRequestApmStatsQuery, StyledProcessRequest,
   *     StyledMetricsHistogramRequest, DistributionBackendRequestHistogram,
   *     DistributionBackendRequestHistogram2, DistributionBackendRequestHistogram3)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `DistributionBackendRequestFormula`. If the actual instance is not
   * `DistributionBackendRequestFormula`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DistributionBackendRequestFormula`
   * @throws ClassCastException if the instance is not `DistributionBackendRequestFormula`
   */
  public DistributionBackendRequestFormula getDistributionBackendRequestFormula()
      throws ClassCastException {
    return (DistributionBackendRequestFormula) super.getActualInstance();
  }

  /**
   * Get the actual instance of `StyledMetricRequest`. If the actual instance is not
   * `StyledMetricRequest`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `StyledMetricRequest`
   * @throws ClassCastException if the instance is not `StyledMetricRequest`
   */
  public StyledMetricRequest getStyledMetricRequest() throws ClassCastException {
    return (StyledMetricRequest) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DistributionBackendRequestLogQuery`. If the actual instance is not
   * `DistributionBackendRequestLogQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DistributionBackendRequestLogQuery`
   * @throws ClassCastException if the instance is not `DistributionBackendRequestLogQuery`
   */
  public DistributionBackendRequestLogQuery getDistributionBackendRequestLogQuery()
      throws ClassCastException {
    return (DistributionBackendRequestLogQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DistributionBackendRequestApmQuery`. If the actual instance is not
   * `DistributionBackendRequestApmQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DistributionBackendRequestApmQuery`
   * @throws ClassCastException if the instance is not `DistributionBackendRequestApmQuery`
   */
  public DistributionBackendRequestApmQuery getDistributionBackendRequestApmQuery()
      throws ClassCastException {
    return (DistributionBackendRequestApmQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DistributionBackendRequestNetworkQuery`. If the actual instance is
   * not `DistributionBackendRequestNetworkQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DistributionBackendRequestNetworkQuery`
   * @throws ClassCastException if the instance is not `DistributionBackendRequestNetworkQuery`
   */
  public DistributionBackendRequestNetworkQuery getDistributionBackendRequestNetworkQuery()
      throws ClassCastException {
    return (DistributionBackendRequestNetworkQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DistributionBackendRequestRumQuery`. If the actual instance is not
   * `DistributionBackendRequestRumQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DistributionBackendRequestRumQuery`
   * @throws ClassCastException if the instance is not `DistributionBackendRequestRumQuery`
   */
  public DistributionBackendRequestRumQuery getDistributionBackendRequestRumQuery()
      throws ClassCastException {
    return (DistributionBackendRequestRumQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DistributionBackendRequestSecurityQuery`. If the actual instance is
   * not `DistributionBackendRequestSecurityQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DistributionBackendRequestSecurityQuery`
   * @throws ClassCastException if the instance is not `DistributionBackendRequestSecurityQuery`
   */
  public DistributionBackendRequestSecurityQuery getDistributionBackendRequestSecurityQuery()
      throws ClassCastException {
    return (DistributionBackendRequestSecurityQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DistributionBackendRequestEventQuery`. If the actual instance is
   * not `DistributionBackendRequestEventQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DistributionBackendRequestEventQuery`
   * @throws ClassCastException if the instance is not `DistributionBackendRequestEventQuery`
   */
  public DistributionBackendRequestEventQuery getDistributionBackendRequestEventQuery()
      throws ClassCastException {
    return (DistributionBackendRequestEventQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DistributionBackendRequestProfileMetricsQuery`. If the actual
   * instance is not `DistributionBackendRequestProfileMetricsQuery`, the ClassCastException will be
   * thrown.
   *
   * @return The actual instance of `DistributionBackendRequestProfileMetricsQuery`
   * @throws ClassCastException if the instance is not
   *     `DistributionBackendRequestProfileMetricsQuery`
   */
  public DistributionBackendRequestProfileMetricsQuery
      getDistributionBackendRequestProfileMetricsQuery() throws ClassCastException {
    return (DistributionBackendRequestProfileMetricsQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DistributionBackendRequestAuditQuery`. If the actual instance is
   * not `DistributionBackendRequestAuditQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DistributionBackendRequestAuditQuery`
   * @throws ClassCastException if the instance is not `DistributionBackendRequestAuditQuery`
   */
  public DistributionBackendRequestAuditQuery getDistributionBackendRequestAuditQuery()
      throws ClassCastException {
    return (DistributionBackendRequestAuditQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DistributionBackendRequestApmStatsQuery`. If the actual instance is
   * not `DistributionBackendRequestApmStatsQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DistributionBackendRequestApmStatsQuery`
   * @throws ClassCastException if the instance is not `DistributionBackendRequestApmStatsQuery`
   */
  public DistributionBackendRequestApmStatsQuery getDistributionBackendRequestApmStatsQuery()
      throws ClassCastException {
    return (DistributionBackendRequestApmStatsQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `StyledProcessRequest`. If the actual instance is not
   * `StyledProcessRequest`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `StyledProcessRequest`
   * @throws ClassCastException if the instance is not `StyledProcessRequest`
   */
  public StyledProcessRequest getStyledProcessRequest() throws ClassCastException {
    return (StyledProcessRequest) super.getActualInstance();
  }

  /**
   * Get the actual instance of `StyledMetricsHistogramRequest`. If the actual instance is not
   * `StyledMetricsHistogramRequest`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `StyledMetricsHistogramRequest`
   * @throws ClassCastException if the instance is not `StyledMetricsHistogramRequest`
   */
  public StyledMetricsHistogramRequest getStyledMetricsHistogramRequest()
      throws ClassCastException {
    return (StyledMetricsHistogramRequest) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DistributionBackendRequestHistogram`. If the actual instance is not
   * `DistributionBackendRequestHistogram`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DistributionBackendRequestHistogram`
   * @throws ClassCastException if the instance is not `DistributionBackendRequestHistogram`
   */
  public DistributionBackendRequestHistogram getDistributionBackendRequestHistogram()
      throws ClassCastException {
    return (DistributionBackendRequestHistogram) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DistributionBackendRequestHistogram2`. If the actual instance is
   * not `DistributionBackendRequestHistogram2`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DistributionBackendRequestHistogram2`
   * @throws ClassCastException if the instance is not `DistributionBackendRequestHistogram2`
   */
  public DistributionBackendRequestHistogram2 getDistributionBackendRequestHistogram2()
      throws ClassCastException {
    return (DistributionBackendRequestHistogram2) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DistributionBackendRequestHistogram3`. If the actual instance is
   * not `DistributionBackendRequestHistogram3`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DistributionBackendRequestHistogram3`
   * @throws ClassCastException if the instance is not `DistributionBackendRequestHistogram3`
   */
  public DistributionBackendRequestHistogram3 getDistributionBackendRequestHistogram3()
      throws ClassCastException {
    return (DistributionBackendRequestHistogram3) super.getActualInstance();
  }
}

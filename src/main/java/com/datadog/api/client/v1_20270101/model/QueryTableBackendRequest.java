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
@JsonDeserialize(using = QueryTableBackendRequest.QueryTableBackendRequestDeserializer.class)
@JsonSerialize(using = QueryTableBackendRequest.QueryTableBackendRequestSerializer.class)
public class QueryTableBackendRequest extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(QueryTableBackendRequest.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class QueryTableBackendRequestSerializer
      extends StdSerializer<QueryTableBackendRequest> {
    public QueryTableBackendRequestSerializer(Class<QueryTableBackendRequest> t) {
      super(t);
    }

    public QueryTableBackendRequestSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        QueryTableBackendRequest value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class QueryTableBackendRequestDeserializer
      extends StdDeserializer<QueryTableBackendRequest> {
    public QueryTableBackendRequestDeserializer() {
      this(QueryTableBackendRequest.class);
    }

    public QueryTableBackendRequestDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public QueryTableBackendRequest deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize QueryTableBackendRequestQ
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryTableBackendRequestQ.class.equals(Integer.class)
            || QueryTableBackendRequestQ.class.equals(Long.class)
            || QueryTableBackendRequestQ.class.equals(Float.class)
            || QueryTableBackendRequestQ.class.equals(Double.class)
            || QueryTableBackendRequestQ.class.equals(Boolean.class)
            || QueryTableBackendRequestQ.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryTableBackendRequestQ.class.equals(Integer.class)
                        || QueryTableBackendRequestQ.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryTableBackendRequestQ.class.equals(Float.class)
                        || QueryTableBackendRequestQ.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryTableBackendRequestQ.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryTableBackendRequestQ.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(QueryTableBackendRequestQ.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryTableBackendRequestQ) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryTableBackendRequestQ'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'QueryTableBackendRequestQ'", e);
      }

      // deserialize QueryTableBackendRequestLogQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryTableBackendRequestLogQuery.class.equals(Integer.class)
            || QueryTableBackendRequestLogQuery.class.equals(Long.class)
            || QueryTableBackendRequestLogQuery.class.equals(Float.class)
            || QueryTableBackendRequestLogQuery.class.equals(Double.class)
            || QueryTableBackendRequestLogQuery.class.equals(Boolean.class)
            || QueryTableBackendRequestLogQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryTableBackendRequestLogQuery.class.equals(Integer.class)
                        || QueryTableBackendRequestLogQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryTableBackendRequestLogQuery.class.equals(Float.class)
                        || QueryTableBackendRequestLogQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryTableBackendRequestLogQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryTableBackendRequestLogQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(QueryTableBackendRequestLogQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryTableBackendRequestLogQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryTableBackendRequestLogQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'QueryTableBackendRequestLogQuery'", e);
      }

      // deserialize QueryTableBackendRequestApmQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryTableBackendRequestApmQuery.class.equals(Integer.class)
            || QueryTableBackendRequestApmQuery.class.equals(Long.class)
            || QueryTableBackendRequestApmQuery.class.equals(Float.class)
            || QueryTableBackendRequestApmQuery.class.equals(Double.class)
            || QueryTableBackendRequestApmQuery.class.equals(Boolean.class)
            || QueryTableBackendRequestApmQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryTableBackendRequestApmQuery.class.equals(Integer.class)
                        || QueryTableBackendRequestApmQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryTableBackendRequestApmQuery.class.equals(Float.class)
                        || QueryTableBackendRequestApmQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryTableBackendRequestApmQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryTableBackendRequestApmQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(QueryTableBackendRequestApmQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryTableBackendRequestApmQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryTableBackendRequestApmQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'QueryTableBackendRequestApmQuery'", e);
      }

      // deserialize QueryTableBackendRequestNetworkQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryTableBackendRequestNetworkQuery.class.equals(Integer.class)
            || QueryTableBackendRequestNetworkQuery.class.equals(Long.class)
            || QueryTableBackendRequestNetworkQuery.class.equals(Float.class)
            || QueryTableBackendRequestNetworkQuery.class.equals(Double.class)
            || QueryTableBackendRequestNetworkQuery.class.equals(Boolean.class)
            || QueryTableBackendRequestNetworkQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryTableBackendRequestNetworkQuery.class.equals(Integer.class)
                        || QueryTableBackendRequestNetworkQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryTableBackendRequestNetworkQuery.class.equals(Float.class)
                        || QueryTableBackendRequestNetworkQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryTableBackendRequestNetworkQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryTableBackendRequestNetworkQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(QueryTableBackendRequestNetworkQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryTableBackendRequestNetworkQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryTableBackendRequestNetworkQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'QueryTableBackendRequestNetworkQuery'",
            e);
      }

      // deserialize QueryTableBackendRequestRumQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryTableBackendRequestRumQuery.class.equals(Integer.class)
            || QueryTableBackendRequestRumQuery.class.equals(Long.class)
            || QueryTableBackendRequestRumQuery.class.equals(Float.class)
            || QueryTableBackendRequestRumQuery.class.equals(Double.class)
            || QueryTableBackendRequestRumQuery.class.equals(Boolean.class)
            || QueryTableBackendRequestRumQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryTableBackendRequestRumQuery.class.equals(Integer.class)
                        || QueryTableBackendRequestRumQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryTableBackendRequestRumQuery.class.equals(Float.class)
                        || QueryTableBackendRequestRumQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryTableBackendRequestRumQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryTableBackendRequestRumQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(QueryTableBackendRequestRumQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryTableBackendRequestRumQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryTableBackendRequestRumQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'QueryTableBackendRequestRumQuery'", e);
      }

      // deserialize QueryTableBackendRequestSecurityQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryTableBackendRequestSecurityQuery.class.equals(Integer.class)
            || QueryTableBackendRequestSecurityQuery.class.equals(Long.class)
            || QueryTableBackendRequestSecurityQuery.class.equals(Float.class)
            || QueryTableBackendRequestSecurityQuery.class.equals(Double.class)
            || QueryTableBackendRequestSecurityQuery.class.equals(Boolean.class)
            || QueryTableBackendRequestSecurityQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryTableBackendRequestSecurityQuery.class.equals(Integer.class)
                        || QueryTableBackendRequestSecurityQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryTableBackendRequestSecurityQuery.class.equals(Float.class)
                        || QueryTableBackendRequestSecurityQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryTableBackendRequestSecurityQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryTableBackendRequestSecurityQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(QueryTableBackendRequestSecurityQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryTableBackendRequestSecurityQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryTableBackendRequestSecurityQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'QueryTableBackendRequestSecurityQuery'",
            e);
      }

      // deserialize QueryTableBackendRequestEventQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryTableBackendRequestEventQuery.class.equals(Integer.class)
            || QueryTableBackendRequestEventQuery.class.equals(Long.class)
            || QueryTableBackendRequestEventQuery.class.equals(Float.class)
            || QueryTableBackendRequestEventQuery.class.equals(Double.class)
            || QueryTableBackendRequestEventQuery.class.equals(Boolean.class)
            || QueryTableBackendRequestEventQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryTableBackendRequestEventQuery.class.equals(Integer.class)
                        || QueryTableBackendRequestEventQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryTableBackendRequestEventQuery.class.equals(Float.class)
                        || QueryTableBackendRequestEventQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryTableBackendRequestEventQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryTableBackendRequestEventQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(QueryTableBackendRequestEventQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryTableBackendRequestEventQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryTableBackendRequestEventQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'QueryTableBackendRequestEventQuery'",
            e);
      }

      // deserialize QueryTableBackendRequestProfileMetricsQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryTableBackendRequestProfileMetricsQuery.class.equals(Integer.class)
            || QueryTableBackendRequestProfileMetricsQuery.class.equals(Long.class)
            || QueryTableBackendRequestProfileMetricsQuery.class.equals(Float.class)
            || QueryTableBackendRequestProfileMetricsQuery.class.equals(Double.class)
            || QueryTableBackendRequestProfileMetricsQuery.class.equals(Boolean.class)
            || QueryTableBackendRequestProfileMetricsQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryTableBackendRequestProfileMetricsQuery.class.equals(Integer.class)
                        || QueryTableBackendRequestProfileMetricsQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryTableBackendRequestProfileMetricsQuery.class.equals(Float.class)
                        || QueryTableBackendRequestProfileMetricsQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryTableBackendRequestProfileMetricsQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryTableBackendRequestProfileMetricsQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(QueryTableBackendRequestProfileMetricsQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryTableBackendRequestProfileMetricsQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'QueryTableBackendRequestProfileMetricsQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'QueryTableBackendRequestProfileMetricsQuery'",
            e);
      }

      // deserialize QueryTableBackendRequestAuditQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryTableBackendRequestAuditQuery.class.equals(Integer.class)
            || QueryTableBackendRequestAuditQuery.class.equals(Long.class)
            || QueryTableBackendRequestAuditQuery.class.equals(Float.class)
            || QueryTableBackendRequestAuditQuery.class.equals(Double.class)
            || QueryTableBackendRequestAuditQuery.class.equals(Boolean.class)
            || QueryTableBackendRequestAuditQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryTableBackendRequestAuditQuery.class.equals(Integer.class)
                        || QueryTableBackendRequestAuditQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryTableBackendRequestAuditQuery.class.equals(Float.class)
                        || QueryTableBackendRequestAuditQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryTableBackendRequestAuditQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryTableBackendRequestAuditQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(QueryTableBackendRequestAuditQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryTableBackendRequestAuditQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryTableBackendRequestAuditQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'QueryTableBackendRequestAuditQuery'",
            e);
      }

      // deserialize QueryTableBackendRequestApmStatsQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryTableBackendRequestApmStatsQuery.class.equals(Integer.class)
            || QueryTableBackendRequestApmStatsQuery.class.equals(Long.class)
            || QueryTableBackendRequestApmStatsQuery.class.equals(Float.class)
            || QueryTableBackendRequestApmStatsQuery.class.equals(Double.class)
            || QueryTableBackendRequestApmStatsQuery.class.equals(Boolean.class)
            || QueryTableBackendRequestApmStatsQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryTableBackendRequestApmStatsQuery.class.equals(Integer.class)
                        || QueryTableBackendRequestApmStatsQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryTableBackendRequestApmStatsQuery.class.equals(Float.class)
                        || QueryTableBackendRequestApmStatsQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryTableBackendRequestApmStatsQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryTableBackendRequestApmStatsQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(QueryTableBackendRequestApmStatsQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryTableBackendRequestApmStatsQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryTableBackendRequestApmStatsQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'QueryTableBackendRequestApmStatsQuery'",
            e);
      }

      // deserialize QueryTableBackendRequestTableFormula
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryTableBackendRequestTableFormula.class.equals(Integer.class)
            || QueryTableBackendRequestTableFormula.class.equals(Long.class)
            || QueryTableBackendRequestTableFormula.class.equals(Float.class)
            || QueryTableBackendRequestTableFormula.class.equals(Double.class)
            || QueryTableBackendRequestTableFormula.class.equals(Boolean.class)
            || QueryTableBackendRequestTableFormula.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryTableBackendRequestTableFormula.class.equals(Integer.class)
                        || QueryTableBackendRequestTableFormula.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryTableBackendRequestTableFormula.class.equals(Float.class)
                        || QueryTableBackendRequestTableFormula.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryTableBackendRequestTableFormula.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryTableBackendRequestTableFormula.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(QueryTableBackendRequestTableFormula.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryTableBackendRequestTableFormula) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryTableBackendRequestTableFormula'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'QueryTableBackendRequestTableFormula'",
            e);
      }

      QueryTableBackendRequest ret = new QueryTableBackendRequest();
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
    public QueryTableBackendRequest getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "QueryTableBackendRequest cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public QueryTableBackendRequest() {
    super("oneOf", Boolean.FALSE);
  }

  public QueryTableBackendRequest(QueryTableBackendRequestQ o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryTableBackendRequest(QueryTableBackendRequestLogQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryTableBackendRequest(QueryTableBackendRequestApmQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryTableBackendRequest(QueryTableBackendRequestNetworkQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryTableBackendRequest(QueryTableBackendRequestRumQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryTableBackendRequest(QueryTableBackendRequestSecurityQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryTableBackendRequest(QueryTableBackendRequestEventQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryTableBackendRequest(QueryTableBackendRequestProfileMetricsQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryTableBackendRequest(QueryTableBackendRequestAuditQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryTableBackendRequest(QueryTableBackendRequestApmStatsQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryTableBackendRequest(QueryTableBackendRequestTableFormula o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("QueryTableBackendRequestQ", new GenericType<QueryTableBackendRequestQ>() {});
    schemas.put(
        "QueryTableBackendRequestLogQuery", new GenericType<QueryTableBackendRequestLogQuery>() {});
    schemas.put(
        "QueryTableBackendRequestApmQuery", new GenericType<QueryTableBackendRequestApmQuery>() {});
    schemas.put(
        "QueryTableBackendRequestNetworkQuery",
        new GenericType<QueryTableBackendRequestNetworkQuery>() {});
    schemas.put(
        "QueryTableBackendRequestRumQuery", new GenericType<QueryTableBackendRequestRumQuery>() {});
    schemas.put(
        "QueryTableBackendRequestSecurityQuery",
        new GenericType<QueryTableBackendRequestSecurityQuery>() {});
    schemas.put(
        "QueryTableBackendRequestEventQuery",
        new GenericType<QueryTableBackendRequestEventQuery>() {});
    schemas.put(
        "QueryTableBackendRequestProfileMetricsQuery",
        new GenericType<QueryTableBackendRequestProfileMetricsQuery>() {});
    schemas.put(
        "QueryTableBackendRequestAuditQuery",
        new GenericType<QueryTableBackendRequestAuditQuery>() {});
    schemas.put(
        "QueryTableBackendRequestApmStatsQuery",
        new GenericType<QueryTableBackendRequestApmStatsQuery>() {});
    schemas.put(
        "QueryTableBackendRequestTableFormula",
        new GenericType<QueryTableBackendRequestTableFormula>() {});
    JSON.registerDescendants(QueryTableBackendRequest.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return QueryTableBackendRequest.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: QueryTableBackendRequestQ, QueryTableBackendRequestLogQuery,
   * QueryTableBackendRequestApmQuery, QueryTableBackendRequestNetworkQuery,
   * QueryTableBackendRequestRumQuery, QueryTableBackendRequestSecurityQuery,
   * QueryTableBackendRequestEventQuery, QueryTableBackendRequestProfileMetricsQuery,
   * QueryTableBackendRequestAuditQuery, QueryTableBackendRequestApmStatsQuery,
   * QueryTableBackendRequestTableFormula
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(QueryTableBackendRequestQ.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryTableBackendRequestLogQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryTableBackendRequestApmQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryTableBackendRequestNetworkQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryTableBackendRequestRumQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryTableBackendRequestSecurityQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryTableBackendRequestEventQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryTableBackendRequestProfileMetricsQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryTableBackendRequestAuditQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryTableBackendRequestApmStatsQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryTableBackendRequestTableFormula.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be QueryTableBackendRequestQ,"
            + " QueryTableBackendRequestLogQuery, QueryTableBackendRequestApmQuery,"
            + " QueryTableBackendRequestNetworkQuery, QueryTableBackendRequestRumQuery,"
            + " QueryTableBackendRequestSecurityQuery, QueryTableBackendRequestEventQuery,"
            + " QueryTableBackendRequestProfileMetricsQuery, QueryTableBackendRequestAuditQuery,"
            + " QueryTableBackendRequestApmStatsQuery, QueryTableBackendRequestTableFormula");
  }

  /**
   * Get the actual instance, which can be the following: QueryTableBackendRequestQ,
   * QueryTableBackendRequestLogQuery, QueryTableBackendRequestApmQuery,
   * QueryTableBackendRequestNetworkQuery, QueryTableBackendRequestRumQuery,
   * QueryTableBackendRequestSecurityQuery, QueryTableBackendRequestEventQuery,
   * QueryTableBackendRequestProfileMetricsQuery, QueryTableBackendRequestAuditQuery,
   * QueryTableBackendRequestApmStatsQuery, QueryTableBackendRequestTableFormula
   *
   * @return The actual instance (QueryTableBackendRequestQ, QueryTableBackendRequestLogQuery,
   *     QueryTableBackendRequestApmQuery, QueryTableBackendRequestNetworkQuery,
   *     QueryTableBackendRequestRumQuery, QueryTableBackendRequestSecurityQuery,
   *     QueryTableBackendRequestEventQuery, QueryTableBackendRequestProfileMetricsQuery,
   *     QueryTableBackendRequestAuditQuery, QueryTableBackendRequestApmStatsQuery,
   *     QueryTableBackendRequestTableFormula)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryTableBackendRequestQ`. If the actual instance is not
   * `QueryTableBackendRequestQ`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryTableBackendRequestQ`
   * @throws ClassCastException if the instance is not `QueryTableBackendRequestQ`
   */
  public QueryTableBackendRequestQ getQueryTableBackendRequestQ() throws ClassCastException {
    return (QueryTableBackendRequestQ) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryTableBackendRequestLogQuery`. If the actual instance is not
   * `QueryTableBackendRequestLogQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryTableBackendRequestLogQuery`
   * @throws ClassCastException if the instance is not `QueryTableBackendRequestLogQuery`
   */
  public QueryTableBackendRequestLogQuery getQueryTableBackendRequestLogQuery()
      throws ClassCastException {
    return (QueryTableBackendRequestLogQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryTableBackendRequestApmQuery`. If the actual instance is not
   * `QueryTableBackendRequestApmQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryTableBackendRequestApmQuery`
   * @throws ClassCastException if the instance is not `QueryTableBackendRequestApmQuery`
   */
  public QueryTableBackendRequestApmQuery getQueryTableBackendRequestApmQuery()
      throws ClassCastException {
    return (QueryTableBackendRequestApmQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryTableBackendRequestNetworkQuery`. If the actual instance is
   * not `QueryTableBackendRequestNetworkQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryTableBackendRequestNetworkQuery`
   * @throws ClassCastException if the instance is not `QueryTableBackendRequestNetworkQuery`
   */
  public QueryTableBackendRequestNetworkQuery getQueryTableBackendRequestNetworkQuery()
      throws ClassCastException {
    return (QueryTableBackendRequestNetworkQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryTableBackendRequestRumQuery`. If the actual instance is not
   * `QueryTableBackendRequestRumQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryTableBackendRequestRumQuery`
   * @throws ClassCastException if the instance is not `QueryTableBackendRequestRumQuery`
   */
  public QueryTableBackendRequestRumQuery getQueryTableBackendRequestRumQuery()
      throws ClassCastException {
    return (QueryTableBackendRequestRumQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryTableBackendRequestSecurityQuery`. If the actual instance is
   * not `QueryTableBackendRequestSecurityQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryTableBackendRequestSecurityQuery`
   * @throws ClassCastException if the instance is not `QueryTableBackendRequestSecurityQuery`
   */
  public QueryTableBackendRequestSecurityQuery getQueryTableBackendRequestSecurityQuery()
      throws ClassCastException {
    return (QueryTableBackendRequestSecurityQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryTableBackendRequestEventQuery`. If the actual instance is not
   * `QueryTableBackendRequestEventQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryTableBackendRequestEventQuery`
   * @throws ClassCastException if the instance is not `QueryTableBackendRequestEventQuery`
   */
  public QueryTableBackendRequestEventQuery getQueryTableBackendRequestEventQuery()
      throws ClassCastException {
    return (QueryTableBackendRequestEventQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryTableBackendRequestProfileMetricsQuery`. If the actual
   * instance is not `QueryTableBackendRequestProfileMetricsQuery`, the ClassCastException will be
   * thrown.
   *
   * @return The actual instance of `QueryTableBackendRequestProfileMetricsQuery`
   * @throws ClassCastException if the instance is not `QueryTableBackendRequestProfileMetricsQuery`
   */
  public QueryTableBackendRequestProfileMetricsQuery
      getQueryTableBackendRequestProfileMetricsQuery() throws ClassCastException {
    return (QueryTableBackendRequestProfileMetricsQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryTableBackendRequestAuditQuery`. If the actual instance is not
   * `QueryTableBackendRequestAuditQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryTableBackendRequestAuditQuery`
   * @throws ClassCastException if the instance is not `QueryTableBackendRequestAuditQuery`
   */
  public QueryTableBackendRequestAuditQuery getQueryTableBackendRequestAuditQuery()
      throws ClassCastException {
    return (QueryTableBackendRequestAuditQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryTableBackendRequestApmStatsQuery`. If the actual instance is
   * not `QueryTableBackendRequestApmStatsQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryTableBackendRequestApmStatsQuery`
   * @throws ClassCastException if the instance is not `QueryTableBackendRequestApmStatsQuery`
   */
  public QueryTableBackendRequestApmStatsQuery getQueryTableBackendRequestApmStatsQuery()
      throws ClassCastException {
    return (QueryTableBackendRequestApmStatsQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryTableBackendRequestTableFormula`. If the actual instance is
   * not `QueryTableBackendRequestTableFormula`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryTableBackendRequestTableFormula`
   * @throws ClassCastException if the instance is not `QueryTableBackendRequestTableFormula`
   */
  public QueryTableBackendRequestTableFormula getQueryTableBackendRequestTableFormula()
      throws ClassCastException {
    return (QueryTableBackendRequestTableFormula) super.getActualInstance();
  }
}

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
@JsonDeserialize(using = GeomapBackendRegionsRequest.GeomapBackendRegionsRequestDeserializer.class)
@JsonSerialize(using = GeomapBackendRegionsRequest.GeomapBackendRegionsRequestSerializer.class)
public class GeomapBackendRegionsRequest extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(GeomapBackendRegionsRequest.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class GeomapBackendRegionsRequestSerializer
      extends StdSerializer<GeomapBackendRegionsRequest> {
    public GeomapBackendRegionsRequestSerializer(Class<GeomapBackendRegionsRequest> t) {
      super(t);
    }

    public GeomapBackendRegionsRequestSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GeomapBackendRegionsRequest value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class GeomapBackendRegionsRequestDeserializer
      extends StdDeserializer<GeomapBackendRegionsRequest> {
    public GeomapBackendRegionsRequestDeserializer() {
      this(GeomapBackendRegionsRequest.class);
    }

    public GeomapBackendRegionsRequestDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public GeomapBackendRegionsRequest deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize GeomapBackendRegionsRequestFormula
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (GeomapBackendRegionsRequestFormula.class.equals(Integer.class)
            || GeomapBackendRegionsRequestFormula.class.equals(Long.class)
            || GeomapBackendRegionsRequestFormula.class.equals(Float.class)
            || GeomapBackendRegionsRequestFormula.class.equals(Double.class)
            || GeomapBackendRegionsRequestFormula.class.equals(Boolean.class)
            || GeomapBackendRegionsRequestFormula.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((GeomapBackendRegionsRequestFormula.class.equals(Integer.class)
                        || GeomapBackendRegionsRequestFormula.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((GeomapBackendRegionsRequestFormula.class.equals(Float.class)
                        || GeomapBackendRegionsRequestFormula.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (GeomapBackendRegionsRequestFormula.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (GeomapBackendRegionsRequestFormula.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(GeomapBackendRegionsRequestFormula.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((GeomapBackendRegionsRequestFormula) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'GeomapBackendRegionsRequestFormula'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'GeomapBackendRegionsRequestFormula'",
            e);
      }

      // deserialize GeomapBackendRegionsRequestQ
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (GeomapBackendRegionsRequestQ.class.equals(Integer.class)
            || GeomapBackendRegionsRequestQ.class.equals(Long.class)
            || GeomapBackendRegionsRequestQ.class.equals(Float.class)
            || GeomapBackendRegionsRequestQ.class.equals(Double.class)
            || GeomapBackendRegionsRequestQ.class.equals(Boolean.class)
            || GeomapBackendRegionsRequestQ.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((GeomapBackendRegionsRequestQ.class.equals(Integer.class)
                        || GeomapBackendRegionsRequestQ.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((GeomapBackendRegionsRequestQ.class.equals(Float.class)
                        || GeomapBackendRegionsRequestQ.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (GeomapBackendRegionsRequestQ.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (GeomapBackendRegionsRequestQ.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(GeomapBackendRegionsRequestQ.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((GeomapBackendRegionsRequestQ) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'GeomapBackendRegionsRequestQ'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'GeomapBackendRegionsRequestQ'", e);
      }

      // deserialize GeomapBackendRegionsRequestLogQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (GeomapBackendRegionsRequestLogQuery.class.equals(Integer.class)
            || GeomapBackendRegionsRequestLogQuery.class.equals(Long.class)
            || GeomapBackendRegionsRequestLogQuery.class.equals(Float.class)
            || GeomapBackendRegionsRequestLogQuery.class.equals(Double.class)
            || GeomapBackendRegionsRequestLogQuery.class.equals(Boolean.class)
            || GeomapBackendRegionsRequestLogQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((GeomapBackendRegionsRequestLogQuery.class.equals(Integer.class)
                        || GeomapBackendRegionsRequestLogQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((GeomapBackendRegionsRequestLogQuery.class.equals(Float.class)
                        || GeomapBackendRegionsRequestLogQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (GeomapBackendRegionsRequestLogQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (GeomapBackendRegionsRequestLogQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(GeomapBackendRegionsRequestLogQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((GeomapBackendRegionsRequestLogQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'GeomapBackendRegionsRequestLogQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'GeomapBackendRegionsRequestLogQuery'",
            e);
      }

      // deserialize GeomapBackendRegionsRequestApmQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (GeomapBackendRegionsRequestApmQuery.class.equals(Integer.class)
            || GeomapBackendRegionsRequestApmQuery.class.equals(Long.class)
            || GeomapBackendRegionsRequestApmQuery.class.equals(Float.class)
            || GeomapBackendRegionsRequestApmQuery.class.equals(Double.class)
            || GeomapBackendRegionsRequestApmQuery.class.equals(Boolean.class)
            || GeomapBackendRegionsRequestApmQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((GeomapBackendRegionsRequestApmQuery.class.equals(Integer.class)
                        || GeomapBackendRegionsRequestApmQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((GeomapBackendRegionsRequestApmQuery.class.equals(Float.class)
                        || GeomapBackendRegionsRequestApmQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (GeomapBackendRegionsRequestApmQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (GeomapBackendRegionsRequestApmQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(GeomapBackendRegionsRequestApmQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((GeomapBackendRegionsRequestApmQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'GeomapBackendRegionsRequestApmQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'GeomapBackendRegionsRequestApmQuery'",
            e);
      }

      // deserialize GeomapBackendRegionsRequestNetworkQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (GeomapBackendRegionsRequestNetworkQuery.class.equals(Integer.class)
            || GeomapBackendRegionsRequestNetworkQuery.class.equals(Long.class)
            || GeomapBackendRegionsRequestNetworkQuery.class.equals(Float.class)
            || GeomapBackendRegionsRequestNetworkQuery.class.equals(Double.class)
            || GeomapBackendRegionsRequestNetworkQuery.class.equals(Boolean.class)
            || GeomapBackendRegionsRequestNetworkQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((GeomapBackendRegionsRequestNetworkQuery.class.equals(Integer.class)
                        || GeomapBackendRegionsRequestNetworkQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((GeomapBackendRegionsRequestNetworkQuery.class.equals(Float.class)
                        || GeomapBackendRegionsRequestNetworkQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (GeomapBackendRegionsRequestNetworkQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (GeomapBackendRegionsRequestNetworkQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(GeomapBackendRegionsRequestNetworkQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((GeomapBackendRegionsRequestNetworkQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER, "Input data matches schema 'GeomapBackendRegionsRequestNetworkQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'GeomapBackendRegionsRequestNetworkQuery'",
            e);
      }

      // deserialize GeomapBackendRegionsRequestRumQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (GeomapBackendRegionsRequestRumQuery.class.equals(Integer.class)
            || GeomapBackendRegionsRequestRumQuery.class.equals(Long.class)
            || GeomapBackendRegionsRequestRumQuery.class.equals(Float.class)
            || GeomapBackendRegionsRequestRumQuery.class.equals(Double.class)
            || GeomapBackendRegionsRequestRumQuery.class.equals(Boolean.class)
            || GeomapBackendRegionsRequestRumQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((GeomapBackendRegionsRequestRumQuery.class.equals(Integer.class)
                        || GeomapBackendRegionsRequestRumQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((GeomapBackendRegionsRequestRumQuery.class.equals(Float.class)
                        || GeomapBackendRegionsRequestRumQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (GeomapBackendRegionsRequestRumQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (GeomapBackendRegionsRequestRumQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(GeomapBackendRegionsRequestRumQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((GeomapBackendRegionsRequestRumQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'GeomapBackendRegionsRequestRumQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'GeomapBackendRegionsRequestRumQuery'",
            e);
      }

      // deserialize GeomapBackendRegionsRequestSecurityQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (GeomapBackendRegionsRequestSecurityQuery.class.equals(Integer.class)
            || GeomapBackendRegionsRequestSecurityQuery.class.equals(Long.class)
            || GeomapBackendRegionsRequestSecurityQuery.class.equals(Float.class)
            || GeomapBackendRegionsRequestSecurityQuery.class.equals(Double.class)
            || GeomapBackendRegionsRequestSecurityQuery.class.equals(Boolean.class)
            || GeomapBackendRegionsRequestSecurityQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((GeomapBackendRegionsRequestSecurityQuery.class.equals(Integer.class)
                        || GeomapBackendRegionsRequestSecurityQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((GeomapBackendRegionsRequestSecurityQuery.class.equals(Float.class)
                        || GeomapBackendRegionsRequestSecurityQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (GeomapBackendRegionsRequestSecurityQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (GeomapBackendRegionsRequestSecurityQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(GeomapBackendRegionsRequestSecurityQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((GeomapBackendRegionsRequestSecurityQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER, "Input data matches schema 'GeomapBackendRegionsRequestSecurityQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'GeomapBackendRegionsRequestSecurityQuery'",
            e);
      }

      // deserialize GeomapBackendRegionsRequestEventQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (GeomapBackendRegionsRequestEventQuery.class.equals(Integer.class)
            || GeomapBackendRegionsRequestEventQuery.class.equals(Long.class)
            || GeomapBackendRegionsRequestEventQuery.class.equals(Float.class)
            || GeomapBackendRegionsRequestEventQuery.class.equals(Double.class)
            || GeomapBackendRegionsRequestEventQuery.class.equals(Boolean.class)
            || GeomapBackendRegionsRequestEventQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((GeomapBackendRegionsRequestEventQuery.class.equals(Integer.class)
                        || GeomapBackendRegionsRequestEventQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((GeomapBackendRegionsRequestEventQuery.class.equals(Float.class)
                        || GeomapBackendRegionsRequestEventQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (GeomapBackendRegionsRequestEventQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (GeomapBackendRegionsRequestEventQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(GeomapBackendRegionsRequestEventQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((GeomapBackendRegionsRequestEventQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'GeomapBackendRegionsRequestEventQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'GeomapBackendRegionsRequestEventQuery'",
            e);
      }

      // deserialize GeomapBackendRegionsRequestProfileMetricsQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (GeomapBackendRegionsRequestProfileMetricsQuery.class.equals(Integer.class)
            || GeomapBackendRegionsRequestProfileMetricsQuery.class.equals(Long.class)
            || GeomapBackendRegionsRequestProfileMetricsQuery.class.equals(Float.class)
            || GeomapBackendRegionsRequestProfileMetricsQuery.class.equals(Double.class)
            || GeomapBackendRegionsRequestProfileMetricsQuery.class.equals(Boolean.class)
            || GeomapBackendRegionsRequestProfileMetricsQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((GeomapBackendRegionsRequestProfileMetricsQuery.class.equals(Integer.class)
                        || GeomapBackendRegionsRequestProfileMetricsQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((GeomapBackendRegionsRequestProfileMetricsQuery.class.equals(Float.class)
                        || GeomapBackendRegionsRequestProfileMetricsQuery.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (GeomapBackendRegionsRequestProfileMetricsQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (GeomapBackendRegionsRequestProfileMetricsQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(GeomapBackendRegionsRequestProfileMetricsQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((GeomapBackendRegionsRequestProfileMetricsQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'GeomapBackendRegionsRequestProfileMetricsQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'GeomapBackendRegionsRequestProfileMetricsQuery'",
            e);
      }

      // deserialize GeomapBackendRegionsRequestAuditQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (GeomapBackendRegionsRequestAuditQuery.class.equals(Integer.class)
            || GeomapBackendRegionsRequestAuditQuery.class.equals(Long.class)
            || GeomapBackendRegionsRequestAuditQuery.class.equals(Float.class)
            || GeomapBackendRegionsRequestAuditQuery.class.equals(Double.class)
            || GeomapBackendRegionsRequestAuditQuery.class.equals(Boolean.class)
            || GeomapBackendRegionsRequestAuditQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((GeomapBackendRegionsRequestAuditQuery.class.equals(Integer.class)
                        || GeomapBackendRegionsRequestAuditQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((GeomapBackendRegionsRequestAuditQuery.class.equals(Float.class)
                        || GeomapBackendRegionsRequestAuditQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (GeomapBackendRegionsRequestAuditQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (GeomapBackendRegionsRequestAuditQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(GeomapBackendRegionsRequestAuditQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((GeomapBackendRegionsRequestAuditQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'GeomapBackendRegionsRequestAuditQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'GeomapBackendRegionsRequestAuditQuery'",
            e);
      }

      GeomapBackendRegionsRequest ret = new GeomapBackendRegionsRequest();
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
    public GeomapBackendRegionsRequest getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "GeomapBackendRegionsRequest cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public GeomapBackendRegionsRequest() {
    super("oneOf", Boolean.FALSE);
  }

  public GeomapBackendRegionsRequest(GeomapBackendRegionsRequestFormula o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public GeomapBackendRegionsRequest(GeomapBackendRegionsRequestQ o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public GeomapBackendRegionsRequest(GeomapBackendRegionsRequestLogQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public GeomapBackendRegionsRequest(GeomapBackendRegionsRequestApmQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public GeomapBackendRegionsRequest(GeomapBackendRegionsRequestNetworkQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public GeomapBackendRegionsRequest(GeomapBackendRegionsRequestRumQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public GeomapBackendRegionsRequest(GeomapBackendRegionsRequestSecurityQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public GeomapBackendRegionsRequest(GeomapBackendRegionsRequestEventQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public GeomapBackendRegionsRequest(GeomapBackendRegionsRequestProfileMetricsQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public GeomapBackendRegionsRequest(GeomapBackendRegionsRequestAuditQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "GeomapBackendRegionsRequestFormula",
        new GenericType<GeomapBackendRegionsRequestFormula>() {});
    schemas.put("GeomapBackendRegionsRequestQ", new GenericType<GeomapBackendRegionsRequestQ>() {});
    schemas.put(
        "GeomapBackendRegionsRequestLogQuery",
        new GenericType<GeomapBackendRegionsRequestLogQuery>() {});
    schemas.put(
        "GeomapBackendRegionsRequestApmQuery",
        new GenericType<GeomapBackendRegionsRequestApmQuery>() {});
    schemas.put(
        "GeomapBackendRegionsRequestNetworkQuery",
        new GenericType<GeomapBackendRegionsRequestNetworkQuery>() {});
    schemas.put(
        "GeomapBackendRegionsRequestRumQuery",
        new GenericType<GeomapBackendRegionsRequestRumQuery>() {});
    schemas.put(
        "GeomapBackendRegionsRequestSecurityQuery",
        new GenericType<GeomapBackendRegionsRequestSecurityQuery>() {});
    schemas.put(
        "GeomapBackendRegionsRequestEventQuery",
        new GenericType<GeomapBackendRegionsRequestEventQuery>() {});
    schemas.put(
        "GeomapBackendRegionsRequestProfileMetricsQuery",
        new GenericType<GeomapBackendRegionsRequestProfileMetricsQuery>() {});
    schemas.put(
        "GeomapBackendRegionsRequestAuditQuery",
        new GenericType<GeomapBackendRegionsRequestAuditQuery>() {});
    JSON.registerDescendants(
        GeomapBackendRegionsRequest.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return GeomapBackendRegionsRequest.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: GeomapBackendRegionsRequestFormula,
   * GeomapBackendRegionsRequestQ, GeomapBackendRegionsRequestLogQuery,
   * GeomapBackendRegionsRequestApmQuery, GeomapBackendRegionsRequestNetworkQuery,
   * GeomapBackendRegionsRequestRumQuery, GeomapBackendRegionsRequestSecurityQuery,
   * GeomapBackendRegionsRequestEventQuery, GeomapBackendRegionsRequestProfileMetricsQuery,
   * GeomapBackendRegionsRequestAuditQuery
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        GeomapBackendRegionsRequestFormula.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(GeomapBackendRegionsRequestQ.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        GeomapBackendRegionsRequestLogQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        GeomapBackendRegionsRequestApmQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        GeomapBackendRegionsRequestNetworkQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        GeomapBackendRegionsRequestRumQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        GeomapBackendRegionsRequestSecurityQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        GeomapBackendRegionsRequestEventQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        GeomapBackendRegionsRequestProfileMetricsQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        GeomapBackendRegionsRequestAuditQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be GeomapBackendRegionsRequestFormula,"
            + " GeomapBackendRegionsRequestQ, GeomapBackendRegionsRequestLogQuery,"
            + " GeomapBackendRegionsRequestApmQuery, GeomapBackendRegionsRequestNetworkQuery,"
            + " GeomapBackendRegionsRequestRumQuery, GeomapBackendRegionsRequestSecurityQuery,"
            + " GeomapBackendRegionsRequestEventQuery,"
            + " GeomapBackendRegionsRequestProfileMetricsQuery,"
            + " GeomapBackendRegionsRequestAuditQuery");
  }

  /**
   * Get the actual instance, which can be the following: GeomapBackendRegionsRequestFormula,
   * GeomapBackendRegionsRequestQ, GeomapBackendRegionsRequestLogQuery,
   * GeomapBackendRegionsRequestApmQuery, GeomapBackendRegionsRequestNetworkQuery,
   * GeomapBackendRegionsRequestRumQuery, GeomapBackendRegionsRequestSecurityQuery,
   * GeomapBackendRegionsRequestEventQuery, GeomapBackendRegionsRequestProfileMetricsQuery,
   * GeomapBackendRegionsRequestAuditQuery
   *
   * @return The actual instance (GeomapBackendRegionsRequestFormula, GeomapBackendRegionsRequestQ,
   *     GeomapBackendRegionsRequestLogQuery, GeomapBackendRegionsRequestApmQuery,
   *     GeomapBackendRegionsRequestNetworkQuery, GeomapBackendRegionsRequestRumQuery,
   *     GeomapBackendRegionsRequestSecurityQuery, GeomapBackendRegionsRequestEventQuery,
   *     GeomapBackendRegionsRequestProfileMetricsQuery, GeomapBackendRegionsRequestAuditQuery)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `GeomapBackendRegionsRequestFormula`. If the actual instance is not
   * `GeomapBackendRegionsRequestFormula`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `GeomapBackendRegionsRequestFormula`
   * @throws ClassCastException if the instance is not `GeomapBackendRegionsRequestFormula`
   */
  public GeomapBackendRegionsRequestFormula getGeomapBackendRegionsRequestFormula()
      throws ClassCastException {
    return (GeomapBackendRegionsRequestFormula) super.getActualInstance();
  }

  /**
   * Get the actual instance of `GeomapBackendRegionsRequestQ`. If the actual instance is not
   * `GeomapBackendRegionsRequestQ`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `GeomapBackendRegionsRequestQ`
   * @throws ClassCastException if the instance is not `GeomapBackendRegionsRequestQ`
   */
  public GeomapBackendRegionsRequestQ getGeomapBackendRegionsRequestQ() throws ClassCastException {
    return (GeomapBackendRegionsRequestQ) super.getActualInstance();
  }

  /**
   * Get the actual instance of `GeomapBackendRegionsRequestLogQuery`. If the actual instance is not
   * `GeomapBackendRegionsRequestLogQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `GeomapBackendRegionsRequestLogQuery`
   * @throws ClassCastException if the instance is not `GeomapBackendRegionsRequestLogQuery`
   */
  public GeomapBackendRegionsRequestLogQuery getGeomapBackendRegionsRequestLogQuery()
      throws ClassCastException {
    return (GeomapBackendRegionsRequestLogQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `GeomapBackendRegionsRequestApmQuery`. If the actual instance is not
   * `GeomapBackendRegionsRequestApmQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `GeomapBackendRegionsRequestApmQuery`
   * @throws ClassCastException if the instance is not `GeomapBackendRegionsRequestApmQuery`
   */
  public GeomapBackendRegionsRequestApmQuery getGeomapBackendRegionsRequestApmQuery()
      throws ClassCastException {
    return (GeomapBackendRegionsRequestApmQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `GeomapBackendRegionsRequestNetworkQuery`. If the actual instance is
   * not `GeomapBackendRegionsRequestNetworkQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `GeomapBackendRegionsRequestNetworkQuery`
   * @throws ClassCastException if the instance is not `GeomapBackendRegionsRequestNetworkQuery`
   */
  public GeomapBackendRegionsRequestNetworkQuery getGeomapBackendRegionsRequestNetworkQuery()
      throws ClassCastException {
    return (GeomapBackendRegionsRequestNetworkQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `GeomapBackendRegionsRequestRumQuery`. If the actual instance is not
   * `GeomapBackendRegionsRequestRumQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `GeomapBackendRegionsRequestRumQuery`
   * @throws ClassCastException if the instance is not `GeomapBackendRegionsRequestRumQuery`
   */
  public GeomapBackendRegionsRequestRumQuery getGeomapBackendRegionsRequestRumQuery()
      throws ClassCastException {
    return (GeomapBackendRegionsRequestRumQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `GeomapBackendRegionsRequestSecurityQuery`. If the actual instance
   * is not `GeomapBackendRegionsRequestSecurityQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `GeomapBackendRegionsRequestSecurityQuery`
   * @throws ClassCastException if the instance is not `GeomapBackendRegionsRequestSecurityQuery`
   */
  public GeomapBackendRegionsRequestSecurityQuery getGeomapBackendRegionsRequestSecurityQuery()
      throws ClassCastException {
    return (GeomapBackendRegionsRequestSecurityQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `GeomapBackendRegionsRequestEventQuery`. If the actual instance is
   * not `GeomapBackendRegionsRequestEventQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `GeomapBackendRegionsRequestEventQuery`
   * @throws ClassCastException if the instance is not `GeomapBackendRegionsRequestEventQuery`
   */
  public GeomapBackendRegionsRequestEventQuery getGeomapBackendRegionsRequestEventQuery()
      throws ClassCastException {
    return (GeomapBackendRegionsRequestEventQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `GeomapBackendRegionsRequestProfileMetricsQuery`. If the actual
   * instance is not `GeomapBackendRegionsRequestProfileMetricsQuery`, the ClassCastException will
   * be thrown.
   *
   * @return The actual instance of `GeomapBackendRegionsRequestProfileMetricsQuery`
   * @throws ClassCastException if the instance is not
   *     `GeomapBackendRegionsRequestProfileMetricsQuery`
   */
  public GeomapBackendRegionsRequestProfileMetricsQuery
      getGeomapBackendRegionsRequestProfileMetricsQuery() throws ClassCastException {
    return (GeomapBackendRegionsRequestProfileMetricsQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `GeomapBackendRegionsRequestAuditQuery`. If the actual instance is
   * not `GeomapBackendRegionsRequestAuditQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `GeomapBackendRegionsRequestAuditQuery`
   * @throws ClassCastException if the instance is not `GeomapBackendRegionsRequestAuditQuery`
   */
  public GeomapBackendRegionsRequestAuditQuery getGeomapBackendRegionsRequestAuditQuery()
      throws ClassCastException {
    return (GeomapBackendRegionsRequestAuditQuery) super.getActualInstance();
  }
}

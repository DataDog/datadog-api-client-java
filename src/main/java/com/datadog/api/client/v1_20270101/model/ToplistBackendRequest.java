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
@JsonDeserialize(using = ToplistBackendRequest.ToplistBackendRequestDeserializer.class)
@JsonSerialize(using = ToplistBackendRequest.ToplistBackendRequestSerializer.class)
public class ToplistBackendRequest extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(ToplistBackendRequest.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class ToplistBackendRequestSerializer extends StdSerializer<ToplistBackendRequest> {
    public ToplistBackendRequestSerializer(Class<ToplistBackendRequest> t) {
      super(t);
    }

    public ToplistBackendRequestSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ToplistBackendRequest value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class ToplistBackendRequestDeserializer
      extends StdDeserializer<ToplistBackendRequest> {
    public ToplistBackendRequestDeserializer() {
      this(ToplistBackendRequest.class);
    }

    public ToplistBackendRequestDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public ToplistBackendRequest deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize FormattedScalarFormulaRequest
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (FormattedScalarFormulaRequest.class.equals(Integer.class)
            || FormattedScalarFormulaRequest.class.equals(Long.class)
            || FormattedScalarFormulaRequest.class.equals(Float.class)
            || FormattedScalarFormulaRequest.class.equals(Double.class)
            || FormattedScalarFormulaRequest.class.equals(Boolean.class)
            || FormattedScalarFormulaRequest.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((FormattedScalarFormulaRequest.class.equals(Integer.class)
                        || FormattedScalarFormulaRequest.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((FormattedScalarFormulaRequest.class.equals(Float.class)
                        || FormattedScalarFormulaRequest.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (FormattedScalarFormulaRequest.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (FormattedScalarFormulaRequest.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(FormattedScalarFormulaRequest.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((FormattedScalarFormulaRequest) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'FormattedScalarFormulaRequest'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'FormattedScalarFormulaRequest'", e);
      }

      // deserialize ToplistBackendRequestQ
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ToplistBackendRequestQ.class.equals(Integer.class)
            || ToplistBackendRequestQ.class.equals(Long.class)
            || ToplistBackendRequestQ.class.equals(Float.class)
            || ToplistBackendRequestQ.class.equals(Double.class)
            || ToplistBackendRequestQ.class.equals(Boolean.class)
            || ToplistBackendRequestQ.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ToplistBackendRequestQ.class.equals(Integer.class)
                        || ToplistBackendRequestQ.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ToplistBackendRequestQ.class.equals(Float.class)
                        || ToplistBackendRequestQ.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ToplistBackendRequestQ.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ToplistBackendRequestQ.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ToplistBackendRequestQ.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ToplistBackendRequestQ) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ToplistBackendRequestQ'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'ToplistBackendRequestQ'", e);
      }

      // deserialize ToplistBackendRequestLogQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ToplistBackendRequestLogQuery.class.equals(Integer.class)
            || ToplistBackendRequestLogQuery.class.equals(Long.class)
            || ToplistBackendRequestLogQuery.class.equals(Float.class)
            || ToplistBackendRequestLogQuery.class.equals(Double.class)
            || ToplistBackendRequestLogQuery.class.equals(Boolean.class)
            || ToplistBackendRequestLogQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ToplistBackendRequestLogQuery.class.equals(Integer.class)
                        || ToplistBackendRequestLogQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ToplistBackendRequestLogQuery.class.equals(Float.class)
                        || ToplistBackendRequestLogQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ToplistBackendRequestLogQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ToplistBackendRequestLogQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ToplistBackendRequestLogQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ToplistBackendRequestLogQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ToplistBackendRequestLogQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'ToplistBackendRequestLogQuery'", e);
      }

      // deserialize ToplistBackendRequestApmQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ToplistBackendRequestApmQuery.class.equals(Integer.class)
            || ToplistBackendRequestApmQuery.class.equals(Long.class)
            || ToplistBackendRequestApmQuery.class.equals(Float.class)
            || ToplistBackendRequestApmQuery.class.equals(Double.class)
            || ToplistBackendRequestApmQuery.class.equals(Boolean.class)
            || ToplistBackendRequestApmQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ToplistBackendRequestApmQuery.class.equals(Integer.class)
                        || ToplistBackendRequestApmQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ToplistBackendRequestApmQuery.class.equals(Float.class)
                        || ToplistBackendRequestApmQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ToplistBackendRequestApmQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ToplistBackendRequestApmQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ToplistBackendRequestApmQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ToplistBackendRequestApmQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ToplistBackendRequestApmQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'ToplistBackendRequestApmQuery'", e);
      }

      // deserialize ToplistBackendRequestNetworkQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ToplistBackendRequestNetworkQuery.class.equals(Integer.class)
            || ToplistBackendRequestNetworkQuery.class.equals(Long.class)
            || ToplistBackendRequestNetworkQuery.class.equals(Float.class)
            || ToplistBackendRequestNetworkQuery.class.equals(Double.class)
            || ToplistBackendRequestNetworkQuery.class.equals(Boolean.class)
            || ToplistBackendRequestNetworkQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ToplistBackendRequestNetworkQuery.class.equals(Integer.class)
                        || ToplistBackendRequestNetworkQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ToplistBackendRequestNetworkQuery.class.equals(Float.class)
                        || ToplistBackendRequestNetworkQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ToplistBackendRequestNetworkQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ToplistBackendRequestNetworkQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ToplistBackendRequestNetworkQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ToplistBackendRequestNetworkQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ToplistBackendRequestNetworkQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'ToplistBackendRequestNetworkQuery'", e);
      }

      // deserialize ToplistBackendRequestRumQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ToplistBackendRequestRumQuery.class.equals(Integer.class)
            || ToplistBackendRequestRumQuery.class.equals(Long.class)
            || ToplistBackendRequestRumQuery.class.equals(Float.class)
            || ToplistBackendRequestRumQuery.class.equals(Double.class)
            || ToplistBackendRequestRumQuery.class.equals(Boolean.class)
            || ToplistBackendRequestRumQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ToplistBackendRequestRumQuery.class.equals(Integer.class)
                        || ToplistBackendRequestRumQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ToplistBackendRequestRumQuery.class.equals(Float.class)
                        || ToplistBackendRequestRumQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ToplistBackendRequestRumQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ToplistBackendRequestRumQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ToplistBackendRequestRumQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ToplistBackendRequestRumQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ToplistBackendRequestRumQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'ToplistBackendRequestRumQuery'", e);
      }

      // deserialize ToplistBackendRequestSecurityQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ToplistBackendRequestSecurityQuery.class.equals(Integer.class)
            || ToplistBackendRequestSecurityQuery.class.equals(Long.class)
            || ToplistBackendRequestSecurityQuery.class.equals(Float.class)
            || ToplistBackendRequestSecurityQuery.class.equals(Double.class)
            || ToplistBackendRequestSecurityQuery.class.equals(Boolean.class)
            || ToplistBackendRequestSecurityQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ToplistBackendRequestSecurityQuery.class.equals(Integer.class)
                        || ToplistBackendRequestSecurityQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ToplistBackendRequestSecurityQuery.class.equals(Float.class)
                        || ToplistBackendRequestSecurityQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ToplistBackendRequestSecurityQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ToplistBackendRequestSecurityQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ToplistBackendRequestSecurityQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ToplistBackendRequestSecurityQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ToplistBackendRequestSecurityQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'ToplistBackendRequestSecurityQuery'",
            e);
      }

      // deserialize ToplistBackendRequestEventQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ToplistBackendRequestEventQuery.class.equals(Integer.class)
            || ToplistBackendRequestEventQuery.class.equals(Long.class)
            || ToplistBackendRequestEventQuery.class.equals(Float.class)
            || ToplistBackendRequestEventQuery.class.equals(Double.class)
            || ToplistBackendRequestEventQuery.class.equals(Boolean.class)
            || ToplistBackendRequestEventQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ToplistBackendRequestEventQuery.class.equals(Integer.class)
                        || ToplistBackendRequestEventQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ToplistBackendRequestEventQuery.class.equals(Float.class)
                        || ToplistBackendRequestEventQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ToplistBackendRequestEventQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ToplistBackendRequestEventQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ToplistBackendRequestEventQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ToplistBackendRequestEventQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ToplistBackendRequestEventQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'ToplistBackendRequestEventQuery'", e);
      }

      // deserialize ToplistBackendRequestProfileMetricsQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ToplistBackendRequestProfileMetricsQuery.class.equals(Integer.class)
            || ToplistBackendRequestProfileMetricsQuery.class.equals(Long.class)
            || ToplistBackendRequestProfileMetricsQuery.class.equals(Float.class)
            || ToplistBackendRequestProfileMetricsQuery.class.equals(Double.class)
            || ToplistBackendRequestProfileMetricsQuery.class.equals(Boolean.class)
            || ToplistBackendRequestProfileMetricsQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ToplistBackendRequestProfileMetricsQuery.class.equals(Integer.class)
                        || ToplistBackendRequestProfileMetricsQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ToplistBackendRequestProfileMetricsQuery.class.equals(Float.class)
                        || ToplistBackendRequestProfileMetricsQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ToplistBackendRequestProfileMetricsQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ToplistBackendRequestProfileMetricsQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(ToplistBackendRequestProfileMetricsQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ToplistBackendRequestProfileMetricsQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER, "Input data matches schema 'ToplistBackendRequestProfileMetricsQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'ToplistBackendRequestProfileMetricsQuery'",
            e);
      }

      // deserialize ToplistBackendRequestAuditQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ToplistBackendRequestAuditQuery.class.equals(Integer.class)
            || ToplistBackendRequestAuditQuery.class.equals(Long.class)
            || ToplistBackendRequestAuditQuery.class.equals(Float.class)
            || ToplistBackendRequestAuditQuery.class.equals(Double.class)
            || ToplistBackendRequestAuditQuery.class.equals(Boolean.class)
            || ToplistBackendRequestAuditQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ToplistBackendRequestAuditQuery.class.equals(Integer.class)
                        || ToplistBackendRequestAuditQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ToplistBackendRequestAuditQuery.class.equals(Float.class)
                        || ToplistBackendRequestAuditQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ToplistBackendRequestAuditQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ToplistBackendRequestAuditQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ToplistBackendRequestAuditQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ToplistBackendRequestAuditQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ToplistBackendRequestAuditQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'ToplistBackendRequestAuditQuery'", e);
      }

      // deserialize ToplistBackendRequestProcessQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ToplistBackendRequestProcessQuery.class.equals(Integer.class)
            || ToplistBackendRequestProcessQuery.class.equals(Long.class)
            || ToplistBackendRequestProcessQuery.class.equals(Float.class)
            || ToplistBackendRequestProcessQuery.class.equals(Double.class)
            || ToplistBackendRequestProcessQuery.class.equals(Boolean.class)
            || ToplistBackendRequestProcessQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ToplistBackendRequestProcessQuery.class.equals(Integer.class)
                        || ToplistBackendRequestProcessQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ToplistBackendRequestProcessQuery.class.equals(Float.class)
                        || ToplistBackendRequestProcessQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ToplistBackendRequestProcessQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ToplistBackendRequestProcessQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ToplistBackendRequestProcessQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ToplistBackendRequestProcessQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ToplistBackendRequestProcessQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'ToplistBackendRequestProcessQuery'", e);
      }

      ToplistBackendRequest ret = new ToplistBackendRequest();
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
    public ToplistBackendRequest getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "ToplistBackendRequest cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public ToplistBackendRequest() {
    super("oneOf", Boolean.FALSE);
  }

  public ToplistBackendRequest(FormattedScalarFormulaRequest o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ToplistBackendRequest(ToplistBackendRequestQ o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ToplistBackendRequest(ToplistBackendRequestLogQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ToplistBackendRequest(ToplistBackendRequestApmQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ToplistBackendRequest(ToplistBackendRequestNetworkQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ToplistBackendRequest(ToplistBackendRequestRumQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ToplistBackendRequest(ToplistBackendRequestSecurityQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ToplistBackendRequest(ToplistBackendRequestEventQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ToplistBackendRequest(ToplistBackendRequestProfileMetricsQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ToplistBackendRequest(ToplistBackendRequestAuditQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ToplistBackendRequest(ToplistBackendRequestProcessQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "FormattedScalarFormulaRequest", new GenericType<FormattedScalarFormulaRequest>() {});
    schemas.put("ToplistBackendRequestQ", new GenericType<ToplistBackendRequestQ>() {});
    schemas.put(
        "ToplistBackendRequestLogQuery", new GenericType<ToplistBackendRequestLogQuery>() {});
    schemas.put(
        "ToplistBackendRequestApmQuery", new GenericType<ToplistBackendRequestApmQuery>() {});
    schemas.put(
        "ToplistBackendRequestNetworkQuery",
        new GenericType<ToplistBackendRequestNetworkQuery>() {});
    schemas.put(
        "ToplistBackendRequestRumQuery", new GenericType<ToplistBackendRequestRumQuery>() {});
    schemas.put(
        "ToplistBackendRequestSecurityQuery",
        new GenericType<ToplistBackendRequestSecurityQuery>() {});
    schemas.put(
        "ToplistBackendRequestEventQuery", new GenericType<ToplistBackendRequestEventQuery>() {});
    schemas.put(
        "ToplistBackendRequestProfileMetricsQuery",
        new GenericType<ToplistBackendRequestProfileMetricsQuery>() {});
    schemas.put(
        "ToplistBackendRequestAuditQuery", new GenericType<ToplistBackendRequestAuditQuery>() {});
    schemas.put(
        "ToplistBackendRequestProcessQuery",
        new GenericType<ToplistBackendRequestProcessQuery>() {});
    JSON.registerDescendants(ToplistBackendRequest.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return ToplistBackendRequest.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: FormattedScalarFormulaRequest, ToplistBackendRequestQ,
   * ToplistBackendRequestLogQuery, ToplistBackendRequestApmQuery,
   * ToplistBackendRequestNetworkQuery, ToplistBackendRequestRumQuery,
   * ToplistBackendRequestSecurityQuery, ToplistBackendRequestEventQuery,
   * ToplistBackendRequestProfileMetricsQuery, ToplistBackendRequestAuditQuery,
   * ToplistBackendRequestProcessQuery
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(FormattedScalarFormulaRequest.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(ToplistBackendRequestQ.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(ToplistBackendRequestLogQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(ToplistBackendRequestApmQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        ToplistBackendRequestNetworkQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(ToplistBackendRequestRumQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        ToplistBackendRequestSecurityQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        ToplistBackendRequestEventQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        ToplistBackendRequestProfileMetricsQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        ToplistBackendRequestAuditQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        ToplistBackendRequestProcessQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be FormattedScalarFormulaRequest, ToplistBackendRequestQ,"
            + " ToplistBackendRequestLogQuery, ToplistBackendRequestApmQuery,"
            + " ToplistBackendRequestNetworkQuery, ToplistBackendRequestRumQuery,"
            + " ToplistBackendRequestSecurityQuery, ToplistBackendRequestEventQuery,"
            + " ToplistBackendRequestProfileMetricsQuery, ToplistBackendRequestAuditQuery,"
            + " ToplistBackendRequestProcessQuery");
  }

  /**
   * Get the actual instance, which can be the following: FormattedScalarFormulaRequest,
   * ToplistBackendRequestQ, ToplistBackendRequestLogQuery, ToplistBackendRequestApmQuery,
   * ToplistBackendRequestNetworkQuery, ToplistBackendRequestRumQuery,
   * ToplistBackendRequestSecurityQuery, ToplistBackendRequestEventQuery,
   * ToplistBackendRequestProfileMetricsQuery, ToplistBackendRequestAuditQuery,
   * ToplistBackendRequestProcessQuery
   *
   * @return The actual instance (FormattedScalarFormulaRequest, ToplistBackendRequestQ,
   *     ToplistBackendRequestLogQuery, ToplistBackendRequestApmQuery,
   *     ToplistBackendRequestNetworkQuery, ToplistBackendRequestRumQuery,
   *     ToplistBackendRequestSecurityQuery, ToplistBackendRequestEventQuery,
   *     ToplistBackendRequestProfileMetricsQuery, ToplistBackendRequestAuditQuery,
   *     ToplistBackendRequestProcessQuery)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `FormattedScalarFormulaRequest`. If the actual instance is not
   * `FormattedScalarFormulaRequest`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `FormattedScalarFormulaRequest`
   * @throws ClassCastException if the instance is not `FormattedScalarFormulaRequest`
   */
  public FormattedScalarFormulaRequest getFormattedScalarFormulaRequest()
      throws ClassCastException {
    return (FormattedScalarFormulaRequest) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ToplistBackendRequestQ`. If the actual instance is not
   * `ToplistBackendRequestQ`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ToplistBackendRequestQ`
   * @throws ClassCastException if the instance is not `ToplistBackendRequestQ`
   */
  public ToplistBackendRequestQ getToplistBackendRequestQ() throws ClassCastException {
    return (ToplistBackendRequestQ) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ToplistBackendRequestLogQuery`. If the actual instance is not
   * `ToplistBackendRequestLogQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ToplistBackendRequestLogQuery`
   * @throws ClassCastException if the instance is not `ToplistBackendRequestLogQuery`
   */
  public ToplistBackendRequestLogQuery getToplistBackendRequestLogQuery()
      throws ClassCastException {
    return (ToplistBackendRequestLogQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ToplistBackendRequestApmQuery`. If the actual instance is not
   * `ToplistBackendRequestApmQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ToplistBackendRequestApmQuery`
   * @throws ClassCastException if the instance is not `ToplistBackendRequestApmQuery`
   */
  public ToplistBackendRequestApmQuery getToplistBackendRequestApmQuery()
      throws ClassCastException {
    return (ToplistBackendRequestApmQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ToplistBackendRequestNetworkQuery`. If the actual instance is not
   * `ToplistBackendRequestNetworkQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ToplistBackendRequestNetworkQuery`
   * @throws ClassCastException if the instance is not `ToplistBackendRequestNetworkQuery`
   */
  public ToplistBackendRequestNetworkQuery getToplistBackendRequestNetworkQuery()
      throws ClassCastException {
    return (ToplistBackendRequestNetworkQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ToplistBackendRequestRumQuery`. If the actual instance is not
   * `ToplistBackendRequestRumQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ToplistBackendRequestRumQuery`
   * @throws ClassCastException if the instance is not `ToplistBackendRequestRumQuery`
   */
  public ToplistBackendRequestRumQuery getToplistBackendRequestRumQuery()
      throws ClassCastException {
    return (ToplistBackendRequestRumQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ToplistBackendRequestSecurityQuery`. If the actual instance is not
   * `ToplistBackendRequestSecurityQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ToplistBackendRequestSecurityQuery`
   * @throws ClassCastException if the instance is not `ToplistBackendRequestSecurityQuery`
   */
  public ToplistBackendRequestSecurityQuery getToplistBackendRequestSecurityQuery()
      throws ClassCastException {
    return (ToplistBackendRequestSecurityQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ToplistBackendRequestEventQuery`. If the actual instance is not
   * `ToplistBackendRequestEventQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ToplistBackendRequestEventQuery`
   * @throws ClassCastException if the instance is not `ToplistBackendRequestEventQuery`
   */
  public ToplistBackendRequestEventQuery getToplistBackendRequestEventQuery()
      throws ClassCastException {
    return (ToplistBackendRequestEventQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ToplistBackendRequestProfileMetricsQuery`. If the actual instance
   * is not `ToplistBackendRequestProfileMetricsQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ToplistBackendRequestProfileMetricsQuery`
   * @throws ClassCastException if the instance is not `ToplistBackendRequestProfileMetricsQuery`
   */
  public ToplistBackendRequestProfileMetricsQuery getToplistBackendRequestProfileMetricsQuery()
      throws ClassCastException {
    return (ToplistBackendRequestProfileMetricsQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ToplistBackendRequestAuditQuery`. If the actual instance is not
   * `ToplistBackendRequestAuditQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ToplistBackendRequestAuditQuery`
   * @throws ClassCastException if the instance is not `ToplistBackendRequestAuditQuery`
   */
  public ToplistBackendRequestAuditQuery getToplistBackendRequestAuditQuery()
      throws ClassCastException {
    return (ToplistBackendRequestAuditQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ToplistBackendRequestProcessQuery`. If the actual instance is not
   * `ToplistBackendRequestProcessQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ToplistBackendRequestProcessQuery`
   * @throws ClassCastException if the instance is not `ToplistBackendRequestProcessQuery`
   */
  public ToplistBackendRequestProcessQuery getToplistBackendRequestProcessQuery()
      throws ClassCastException {
    return (ToplistBackendRequestProcessQuery) super.getActualInstance();
  }
}

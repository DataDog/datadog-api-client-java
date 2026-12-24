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
@JsonDeserialize(using = QueryValueBackendRequest.QueryValueBackendRequestDeserializer.class)
@JsonSerialize(using = QueryValueBackendRequest.QueryValueBackendRequestSerializer.class)
public class QueryValueBackendRequest extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(QueryValueBackendRequest.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class QueryValueBackendRequestSerializer
      extends StdSerializer<QueryValueBackendRequest> {
    public QueryValueBackendRequestSerializer(Class<QueryValueBackendRequest> t) {
      super(t);
    }

    public QueryValueBackendRequestSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        QueryValueBackendRequest value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class QueryValueBackendRequestDeserializer
      extends StdDeserializer<QueryValueBackendRequest> {
    public QueryValueBackendRequestDeserializer() {
      this(QueryValueBackendRequest.class);
    }

    public QueryValueBackendRequestDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public QueryValueBackendRequest deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize QueryValueBackendRequestFormula
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryValueBackendRequestFormula.class.equals(Integer.class)
            || QueryValueBackendRequestFormula.class.equals(Long.class)
            || QueryValueBackendRequestFormula.class.equals(Float.class)
            || QueryValueBackendRequestFormula.class.equals(Double.class)
            || QueryValueBackendRequestFormula.class.equals(Boolean.class)
            || QueryValueBackendRequestFormula.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryValueBackendRequestFormula.class.equals(Integer.class)
                        || QueryValueBackendRequestFormula.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryValueBackendRequestFormula.class.equals(Float.class)
                        || QueryValueBackendRequestFormula.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryValueBackendRequestFormula.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryValueBackendRequestFormula.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(QueryValueBackendRequestFormula.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryValueBackendRequestFormula) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryValueBackendRequestFormula'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'QueryValueBackendRequestFormula'", e);
      }

      // deserialize QueryValueBackendRequestQ
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryValueBackendRequestQ.class.equals(Integer.class)
            || QueryValueBackendRequestQ.class.equals(Long.class)
            || QueryValueBackendRequestQ.class.equals(Float.class)
            || QueryValueBackendRequestQ.class.equals(Double.class)
            || QueryValueBackendRequestQ.class.equals(Boolean.class)
            || QueryValueBackendRequestQ.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryValueBackendRequestQ.class.equals(Integer.class)
                        || QueryValueBackendRequestQ.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryValueBackendRequestQ.class.equals(Float.class)
                        || QueryValueBackendRequestQ.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryValueBackendRequestQ.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryValueBackendRequestQ.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(QueryValueBackendRequestQ.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryValueBackendRequestQ) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryValueBackendRequestQ'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'QueryValueBackendRequestQ'", e);
      }

      // deserialize QueryValueBackendRequestLogQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryValueBackendRequestLogQuery.class.equals(Integer.class)
            || QueryValueBackendRequestLogQuery.class.equals(Long.class)
            || QueryValueBackendRequestLogQuery.class.equals(Float.class)
            || QueryValueBackendRequestLogQuery.class.equals(Double.class)
            || QueryValueBackendRequestLogQuery.class.equals(Boolean.class)
            || QueryValueBackendRequestLogQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryValueBackendRequestLogQuery.class.equals(Integer.class)
                        || QueryValueBackendRequestLogQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryValueBackendRequestLogQuery.class.equals(Float.class)
                        || QueryValueBackendRequestLogQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryValueBackendRequestLogQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryValueBackendRequestLogQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(QueryValueBackendRequestLogQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryValueBackendRequestLogQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryValueBackendRequestLogQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'QueryValueBackendRequestLogQuery'", e);
      }

      // deserialize QueryValueBackendRequestApmQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryValueBackendRequestApmQuery.class.equals(Integer.class)
            || QueryValueBackendRequestApmQuery.class.equals(Long.class)
            || QueryValueBackendRequestApmQuery.class.equals(Float.class)
            || QueryValueBackendRequestApmQuery.class.equals(Double.class)
            || QueryValueBackendRequestApmQuery.class.equals(Boolean.class)
            || QueryValueBackendRequestApmQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryValueBackendRequestApmQuery.class.equals(Integer.class)
                        || QueryValueBackendRequestApmQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryValueBackendRequestApmQuery.class.equals(Float.class)
                        || QueryValueBackendRequestApmQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryValueBackendRequestApmQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryValueBackendRequestApmQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(QueryValueBackendRequestApmQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryValueBackendRequestApmQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryValueBackendRequestApmQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'QueryValueBackendRequestApmQuery'", e);
      }

      // deserialize QueryValueBackendRequestNetworkQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryValueBackendRequestNetworkQuery.class.equals(Integer.class)
            || QueryValueBackendRequestNetworkQuery.class.equals(Long.class)
            || QueryValueBackendRequestNetworkQuery.class.equals(Float.class)
            || QueryValueBackendRequestNetworkQuery.class.equals(Double.class)
            || QueryValueBackendRequestNetworkQuery.class.equals(Boolean.class)
            || QueryValueBackendRequestNetworkQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryValueBackendRequestNetworkQuery.class.equals(Integer.class)
                        || QueryValueBackendRequestNetworkQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryValueBackendRequestNetworkQuery.class.equals(Float.class)
                        || QueryValueBackendRequestNetworkQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryValueBackendRequestNetworkQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryValueBackendRequestNetworkQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(QueryValueBackendRequestNetworkQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryValueBackendRequestNetworkQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryValueBackendRequestNetworkQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'QueryValueBackendRequestNetworkQuery'",
            e);
      }

      // deserialize QueryValueBackendRequestRumQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryValueBackendRequestRumQuery.class.equals(Integer.class)
            || QueryValueBackendRequestRumQuery.class.equals(Long.class)
            || QueryValueBackendRequestRumQuery.class.equals(Float.class)
            || QueryValueBackendRequestRumQuery.class.equals(Double.class)
            || QueryValueBackendRequestRumQuery.class.equals(Boolean.class)
            || QueryValueBackendRequestRumQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryValueBackendRequestRumQuery.class.equals(Integer.class)
                        || QueryValueBackendRequestRumQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryValueBackendRequestRumQuery.class.equals(Float.class)
                        || QueryValueBackendRequestRumQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryValueBackendRequestRumQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryValueBackendRequestRumQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(QueryValueBackendRequestRumQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryValueBackendRequestRumQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryValueBackendRequestRumQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'QueryValueBackendRequestRumQuery'", e);
      }

      // deserialize QueryValueBackendRequestSecurityQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryValueBackendRequestSecurityQuery.class.equals(Integer.class)
            || QueryValueBackendRequestSecurityQuery.class.equals(Long.class)
            || QueryValueBackendRequestSecurityQuery.class.equals(Float.class)
            || QueryValueBackendRequestSecurityQuery.class.equals(Double.class)
            || QueryValueBackendRequestSecurityQuery.class.equals(Boolean.class)
            || QueryValueBackendRequestSecurityQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryValueBackendRequestSecurityQuery.class.equals(Integer.class)
                        || QueryValueBackendRequestSecurityQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryValueBackendRequestSecurityQuery.class.equals(Float.class)
                        || QueryValueBackendRequestSecurityQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryValueBackendRequestSecurityQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryValueBackendRequestSecurityQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(QueryValueBackendRequestSecurityQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryValueBackendRequestSecurityQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryValueBackendRequestSecurityQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'QueryValueBackendRequestSecurityQuery'",
            e);
      }

      // deserialize QueryValueBackendRequestEventQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryValueBackendRequestEventQuery.class.equals(Integer.class)
            || QueryValueBackendRequestEventQuery.class.equals(Long.class)
            || QueryValueBackendRequestEventQuery.class.equals(Float.class)
            || QueryValueBackendRequestEventQuery.class.equals(Double.class)
            || QueryValueBackendRequestEventQuery.class.equals(Boolean.class)
            || QueryValueBackendRequestEventQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryValueBackendRequestEventQuery.class.equals(Integer.class)
                        || QueryValueBackendRequestEventQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryValueBackendRequestEventQuery.class.equals(Float.class)
                        || QueryValueBackendRequestEventQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryValueBackendRequestEventQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryValueBackendRequestEventQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(QueryValueBackendRequestEventQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryValueBackendRequestEventQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryValueBackendRequestEventQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'QueryValueBackendRequestEventQuery'",
            e);
      }

      // deserialize QueryValueBackendRequestProfileMetricsQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryValueBackendRequestProfileMetricsQuery.class.equals(Integer.class)
            || QueryValueBackendRequestProfileMetricsQuery.class.equals(Long.class)
            || QueryValueBackendRequestProfileMetricsQuery.class.equals(Float.class)
            || QueryValueBackendRequestProfileMetricsQuery.class.equals(Double.class)
            || QueryValueBackendRequestProfileMetricsQuery.class.equals(Boolean.class)
            || QueryValueBackendRequestProfileMetricsQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryValueBackendRequestProfileMetricsQuery.class.equals(Integer.class)
                        || QueryValueBackendRequestProfileMetricsQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryValueBackendRequestProfileMetricsQuery.class.equals(Float.class)
                        || QueryValueBackendRequestProfileMetricsQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryValueBackendRequestProfileMetricsQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryValueBackendRequestProfileMetricsQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(QueryValueBackendRequestProfileMetricsQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryValueBackendRequestProfileMetricsQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'QueryValueBackendRequestProfileMetricsQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'QueryValueBackendRequestProfileMetricsQuery'",
            e);
      }

      // deserialize QueryValueBackendRequestAuditQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (QueryValueBackendRequestAuditQuery.class.equals(Integer.class)
            || QueryValueBackendRequestAuditQuery.class.equals(Long.class)
            || QueryValueBackendRequestAuditQuery.class.equals(Float.class)
            || QueryValueBackendRequestAuditQuery.class.equals(Double.class)
            || QueryValueBackendRequestAuditQuery.class.equals(Boolean.class)
            || QueryValueBackendRequestAuditQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((QueryValueBackendRequestAuditQuery.class.equals(Integer.class)
                        || QueryValueBackendRequestAuditQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((QueryValueBackendRequestAuditQuery.class.equals(Float.class)
                        || QueryValueBackendRequestAuditQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (QueryValueBackendRequestAuditQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (QueryValueBackendRequestAuditQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(QueryValueBackendRequestAuditQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((QueryValueBackendRequestAuditQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'QueryValueBackendRequestAuditQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'QueryValueBackendRequestAuditQuery'",
            e);
      }

      QueryValueBackendRequest ret = new QueryValueBackendRequest();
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
    public QueryValueBackendRequest getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "QueryValueBackendRequest cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public QueryValueBackendRequest() {
    super("oneOf", Boolean.FALSE);
  }

  public QueryValueBackendRequest(QueryValueBackendRequestFormula o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryValueBackendRequest(QueryValueBackendRequestQ o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryValueBackendRequest(QueryValueBackendRequestLogQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryValueBackendRequest(QueryValueBackendRequestApmQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryValueBackendRequest(QueryValueBackendRequestNetworkQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryValueBackendRequest(QueryValueBackendRequestRumQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryValueBackendRequest(QueryValueBackendRequestSecurityQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryValueBackendRequest(QueryValueBackendRequestEventQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryValueBackendRequest(QueryValueBackendRequestProfileMetricsQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public QueryValueBackendRequest(QueryValueBackendRequestAuditQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "QueryValueBackendRequestFormula", new GenericType<QueryValueBackendRequestFormula>() {});
    schemas.put("QueryValueBackendRequestQ", new GenericType<QueryValueBackendRequestQ>() {});
    schemas.put(
        "QueryValueBackendRequestLogQuery", new GenericType<QueryValueBackendRequestLogQuery>() {});
    schemas.put(
        "QueryValueBackendRequestApmQuery", new GenericType<QueryValueBackendRequestApmQuery>() {});
    schemas.put(
        "QueryValueBackendRequestNetworkQuery",
        new GenericType<QueryValueBackendRequestNetworkQuery>() {});
    schemas.put(
        "QueryValueBackendRequestRumQuery", new GenericType<QueryValueBackendRequestRumQuery>() {});
    schemas.put(
        "QueryValueBackendRequestSecurityQuery",
        new GenericType<QueryValueBackendRequestSecurityQuery>() {});
    schemas.put(
        "QueryValueBackendRequestEventQuery",
        new GenericType<QueryValueBackendRequestEventQuery>() {});
    schemas.put(
        "QueryValueBackendRequestProfileMetricsQuery",
        new GenericType<QueryValueBackendRequestProfileMetricsQuery>() {});
    schemas.put(
        "QueryValueBackendRequestAuditQuery",
        new GenericType<QueryValueBackendRequestAuditQuery>() {});
    JSON.registerDescendants(QueryValueBackendRequest.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return QueryValueBackendRequest.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: QueryValueBackendRequestFormula, QueryValueBackendRequestQ,
   * QueryValueBackendRequestLogQuery, QueryValueBackendRequestApmQuery,
   * QueryValueBackendRequestNetworkQuery, QueryValueBackendRequestRumQuery,
   * QueryValueBackendRequestSecurityQuery, QueryValueBackendRequestEventQuery,
   * QueryValueBackendRequestProfileMetricsQuery, QueryValueBackendRequestAuditQuery
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        QueryValueBackendRequestFormula.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(QueryValueBackendRequestQ.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryValueBackendRequestLogQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryValueBackendRequestApmQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryValueBackendRequestNetworkQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryValueBackendRequestRumQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryValueBackendRequestSecurityQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryValueBackendRequestEventQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryValueBackendRequestProfileMetricsQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        QueryValueBackendRequestAuditQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be QueryValueBackendRequestFormula, QueryValueBackendRequestQ,"
            + " QueryValueBackendRequestLogQuery, QueryValueBackendRequestApmQuery,"
            + " QueryValueBackendRequestNetworkQuery, QueryValueBackendRequestRumQuery,"
            + " QueryValueBackendRequestSecurityQuery, QueryValueBackendRequestEventQuery,"
            + " QueryValueBackendRequestProfileMetricsQuery, QueryValueBackendRequestAuditQuery");
  }

  /**
   * Get the actual instance, which can be the following: QueryValueBackendRequestFormula,
   * QueryValueBackendRequestQ, QueryValueBackendRequestLogQuery, QueryValueBackendRequestApmQuery,
   * QueryValueBackendRequestNetworkQuery, QueryValueBackendRequestRumQuery,
   * QueryValueBackendRequestSecurityQuery, QueryValueBackendRequestEventQuery,
   * QueryValueBackendRequestProfileMetricsQuery, QueryValueBackendRequestAuditQuery
   *
   * @return The actual instance (QueryValueBackendRequestFormula, QueryValueBackendRequestQ,
   *     QueryValueBackendRequestLogQuery, QueryValueBackendRequestApmQuery,
   *     QueryValueBackendRequestNetworkQuery, QueryValueBackendRequestRumQuery,
   *     QueryValueBackendRequestSecurityQuery, QueryValueBackendRequestEventQuery,
   *     QueryValueBackendRequestProfileMetricsQuery, QueryValueBackendRequestAuditQuery)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryValueBackendRequestFormula`. If the actual instance is not
   * `QueryValueBackendRequestFormula`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryValueBackendRequestFormula`
   * @throws ClassCastException if the instance is not `QueryValueBackendRequestFormula`
   */
  public QueryValueBackendRequestFormula getQueryValueBackendRequestFormula()
      throws ClassCastException {
    return (QueryValueBackendRequestFormula) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryValueBackendRequestQ`. If the actual instance is not
   * `QueryValueBackendRequestQ`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryValueBackendRequestQ`
   * @throws ClassCastException if the instance is not `QueryValueBackendRequestQ`
   */
  public QueryValueBackendRequestQ getQueryValueBackendRequestQ() throws ClassCastException {
    return (QueryValueBackendRequestQ) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryValueBackendRequestLogQuery`. If the actual instance is not
   * `QueryValueBackendRequestLogQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryValueBackendRequestLogQuery`
   * @throws ClassCastException if the instance is not `QueryValueBackendRequestLogQuery`
   */
  public QueryValueBackendRequestLogQuery getQueryValueBackendRequestLogQuery()
      throws ClassCastException {
    return (QueryValueBackendRequestLogQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryValueBackendRequestApmQuery`. If the actual instance is not
   * `QueryValueBackendRequestApmQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryValueBackendRequestApmQuery`
   * @throws ClassCastException if the instance is not `QueryValueBackendRequestApmQuery`
   */
  public QueryValueBackendRequestApmQuery getQueryValueBackendRequestApmQuery()
      throws ClassCastException {
    return (QueryValueBackendRequestApmQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryValueBackendRequestNetworkQuery`. If the actual instance is
   * not `QueryValueBackendRequestNetworkQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryValueBackendRequestNetworkQuery`
   * @throws ClassCastException if the instance is not `QueryValueBackendRequestNetworkQuery`
   */
  public QueryValueBackendRequestNetworkQuery getQueryValueBackendRequestNetworkQuery()
      throws ClassCastException {
    return (QueryValueBackendRequestNetworkQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryValueBackendRequestRumQuery`. If the actual instance is not
   * `QueryValueBackendRequestRumQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryValueBackendRequestRumQuery`
   * @throws ClassCastException if the instance is not `QueryValueBackendRequestRumQuery`
   */
  public QueryValueBackendRequestRumQuery getQueryValueBackendRequestRumQuery()
      throws ClassCastException {
    return (QueryValueBackendRequestRumQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryValueBackendRequestSecurityQuery`. If the actual instance is
   * not `QueryValueBackendRequestSecurityQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryValueBackendRequestSecurityQuery`
   * @throws ClassCastException if the instance is not `QueryValueBackendRequestSecurityQuery`
   */
  public QueryValueBackendRequestSecurityQuery getQueryValueBackendRequestSecurityQuery()
      throws ClassCastException {
    return (QueryValueBackendRequestSecurityQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryValueBackendRequestEventQuery`. If the actual instance is not
   * `QueryValueBackendRequestEventQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryValueBackendRequestEventQuery`
   * @throws ClassCastException if the instance is not `QueryValueBackendRequestEventQuery`
   */
  public QueryValueBackendRequestEventQuery getQueryValueBackendRequestEventQuery()
      throws ClassCastException {
    return (QueryValueBackendRequestEventQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryValueBackendRequestProfileMetricsQuery`. If the actual
   * instance is not `QueryValueBackendRequestProfileMetricsQuery`, the ClassCastException will be
   * thrown.
   *
   * @return The actual instance of `QueryValueBackendRequestProfileMetricsQuery`
   * @throws ClassCastException if the instance is not `QueryValueBackendRequestProfileMetricsQuery`
   */
  public QueryValueBackendRequestProfileMetricsQuery
      getQueryValueBackendRequestProfileMetricsQuery() throws ClassCastException {
    return (QueryValueBackendRequestProfileMetricsQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `QueryValueBackendRequestAuditQuery`. If the actual instance is not
   * `QueryValueBackendRequestAuditQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `QueryValueBackendRequestAuditQuery`
   * @throws ClassCastException if the instance is not `QueryValueBackendRequestAuditQuery`
   */
  public QueryValueBackendRequestAuditQuery getQueryValueBackendRequestAuditQuery()
      throws ClassCastException {
    return (QueryValueBackendRequestAuditQuery) super.getActualInstance();
  }
}

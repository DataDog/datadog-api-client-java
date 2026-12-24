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
@JsonDeserialize(using = ListStreamQuery.ListStreamQueryDeserializer.class)
@JsonSerialize(using = ListStreamQuery.ListStreamQuerySerializer.class)
public class ListStreamQuery extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(ListStreamQuery.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class ListStreamQuerySerializer extends StdSerializer<ListStreamQuery> {
    public ListStreamQuerySerializer(Class<ListStreamQuery> t) {
      super(t);
    }

    public ListStreamQuerySerializer() {
      this(null);
    }

    @Override
    public void serialize(ListStreamQuery value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class ListStreamQueryDeserializer extends StdDeserializer<ListStreamQuery> {
    public ListStreamQueryDeserializer() {
      this(ListStreamQuery.class);
    }

    public ListStreamQueryDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public ListStreamQuery deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize EventsPlatformListStreamQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (EventsPlatformListStreamQuery.class.equals(Integer.class)
            || EventsPlatformListStreamQuery.class.equals(Long.class)
            || EventsPlatformListStreamQuery.class.equals(Float.class)
            || EventsPlatformListStreamQuery.class.equals(Double.class)
            || EventsPlatformListStreamQuery.class.equals(Boolean.class)
            || EventsPlatformListStreamQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((EventsPlatformListStreamQuery.class.equals(Integer.class)
                        || EventsPlatformListStreamQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((EventsPlatformListStreamQuery.class.equals(Float.class)
                        || EventsPlatformListStreamQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (EventsPlatformListStreamQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (EventsPlatformListStreamQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(EventsPlatformListStreamQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((EventsPlatformListStreamQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'EventsPlatformListStreamQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'EventsPlatformListStreamQuery'", e);
      }

      // deserialize LogsStreamQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (LogsStreamQuery.class.equals(Integer.class)
            || LogsStreamQuery.class.equals(Long.class)
            || LogsStreamQuery.class.equals(Float.class)
            || LogsStreamQuery.class.equals(Double.class)
            || LogsStreamQuery.class.equals(Boolean.class)
            || LogsStreamQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((LogsStreamQuery.class.equals(Integer.class)
                        || LogsStreamQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((LogsStreamQuery.class.equals(Float.class)
                        || LogsStreamQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (LogsStreamQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (LogsStreamQuery.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(LogsStreamQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((LogsStreamQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'LogsStreamQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'LogsStreamQuery'", e);
      }

      // deserialize LogsPatternStreamQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (LogsPatternStreamQuery.class.equals(Integer.class)
            || LogsPatternStreamQuery.class.equals(Long.class)
            || LogsPatternStreamQuery.class.equals(Float.class)
            || LogsPatternStreamQuery.class.equals(Double.class)
            || LogsPatternStreamQuery.class.equals(Boolean.class)
            || LogsPatternStreamQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((LogsPatternStreamQuery.class.equals(Integer.class)
                        || LogsPatternStreamQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((LogsPatternStreamQuery.class.equals(Float.class)
                        || LogsPatternStreamQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (LogsPatternStreamQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (LogsPatternStreamQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(LogsPatternStreamQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((LogsPatternStreamQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'LogsPatternStreamQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'LogsPatternStreamQuery'", e);
      }

      // deserialize LogsTransactionStreamQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (LogsTransactionStreamQuery.class.equals(Integer.class)
            || LogsTransactionStreamQuery.class.equals(Long.class)
            || LogsTransactionStreamQuery.class.equals(Float.class)
            || LogsTransactionStreamQuery.class.equals(Double.class)
            || LogsTransactionStreamQuery.class.equals(Boolean.class)
            || LogsTransactionStreamQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((LogsTransactionStreamQuery.class.equals(Integer.class)
                        || LogsTransactionStreamQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((LogsTransactionStreamQuery.class.equals(Float.class)
                        || LogsTransactionStreamQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (LogsTransactionStreamQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (LogsTransactionStreamQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(LogsTransactionStreamQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((LogsTransactionStreamQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'LogsTransactionStreamQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'LogsTransactionStreamQuery'", e);
      }

      // deserialize AuditStreamQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (AuditStreamQuery.class.equals(Integer.class)
            || AuditStreamQuery.class.equals(Long.class)
            || AuditStreamQuery.class.equals(Float.class)
            || AuditStreamQuery.class.equals(Double.class)
            || AuditStreamQuery.class.equals(Boolean.class)
            || AuditStreamQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((AuditStreamQuery.class.equals(Integer.class)
                        || AuditStreamQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((AuditStreamQuery.class.equals(Float.class)
                        || AuditStreamQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (AuditStreamQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (AuditStreamQuery.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(AuditStreamQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((AuditStreamQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'AuditStreamQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'AuditStreamQuery'", e);
      }

      // deserialize TraceStreamQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (TraceStreamQuery.class.equals(Integer.class)
            || TraceStreamQuery.class.equals(Long.class)
            || TraceStreamQuery.class.equals(Float.class)
            || TraceStreamQuery.class.equals(Double.class)
            || TraceStreamQuery.class.equals(Boolean.class)
            || TraceStreamQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((TraceStreamQuery.class.equals(Integer.class)
                        || TraceStreamQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((TraceStreamQuery.class.equals(Float.class)
                        || TraceStreamQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (TraceStreamQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (TraceStreamQuery.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(TraceStreamQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((TraceStreamQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'TraceStreamQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'TraceStreamQuery'", e);
      }

      // deserialize IndexedListStreamQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IndexedListStreamQuery.class.equals(Integer.class)
            || IndexedListStreamQuery.class.equals(Long.class)
            || IndexedListStreamQuery.class.equals(Float.class)
            || IndexedListStreamQuery.class.equals(Double.class)
            || IndexedListStreamQuery.class.equals(Boolean.class)
            || IndexedListStreamQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IndexedListStreamQuery.class.equals(Integer.class)
                        || IndexedListStreamQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IndexedListStreamQuery.class.equals(Float.class)
                        || IndexedListStreamQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IndexedListStreamQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IndexedListStreamQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(IndexedListStreamQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IndexedListStreamQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'IndexedListStreamQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'IndexedListStreamQuery'", e);
      }

      // deserialize EventStreamQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (EventStreamQuery.class.equals(Integer.class)
            || EventStreamQuery.class.equals(Long.class)
            || EventStreamQuery.class.equals(Float.class)
            || EventStreamQuery.class.equals(Double.class)
            || EventStreamQuery.class.equals(Boolean.class)
            || EventStreamQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((EventStreamQuery.class.equals(Integer.class)
                        || EventStreamQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((EventStreamQuery.class.equals(Float.class)
                        || EventStreamQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (EventStreamQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (EventStreamQuery.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(EventStreamQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((EventStreamQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'EventStreamQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'EventStreamQuery'", e);
      }

      // deserialize PatternListStreamQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (PatternListStreamQuery.class.equals(Integer.class)
            || PatternListStreamQuery.class.equals(Long.class)
            || PatternListStreamQuery.class.equals(Float.class)
            || PatternListStreamQuery.class.equals(Double.class)
            || PatternListStreamQuery.class.equals(Boolean.class)
            || PatternListStreamQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((PatternListStreamQuery.class.equals(Integer.class)
                        || PatternListStreamQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((PatternListStreamQuery.class.equals(Float.class)
                        || PatternListStreamQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (PatternListStreamQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (PatternListStreamQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(PatternListStreamQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((PatternListStreamQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'PatternListStreamQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'PatternListStreamQuery'", e);
      }

      // deserialize RumStreamQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (RumStreamQuery.class.equals(Integer.class)
            || RumStreamQuery.class.equals(Long.class)
            || RumStreamQuery.class.equals(Float.class)
            || RumStreamQuery.class.equals(Double.class)
            || RumStreamQuery.class.equals(Boolean.class)
            || RumStreamQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((RumStreamQuery.class.equals(Integer.class)
                        || RumStreamQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((RumStreamQuery.class.equals(Float.class)
                        || RumStreamQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (RumStreamQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (RumStreamQuery.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(RumStreamQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((RumStreamQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'RumStreamQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'RumStreamQuery'", e);
      }

      // deserialize BasicListStreamQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (BasicListStreamQuery.class.equals(Integer.class)
            || BasicListStreamQuery.class.equals(Long.class)
            || BasicListStreamQuery.class.equals(Float.class)
            || BasicListStreamQuery.class.equals(Double.class)
            || BasicListStreamQuery.class.equals(Boolean.class)
            || BasicListStreamQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((BasicListStreamQuery.class.equals(Integer.class)
                        || BasicListStreamQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((BasicListStreamQuery.class.equals(Float.class)
                        || BasicListStreamQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (BasicListStreamQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (BasicListStreamQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(BasicListStreamQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((BasicListStreamQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'BasicListStreamQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'BasicListStreamQuery'", e);
      }

      // deserialize ApmRecommendationsStreamQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ApmRecommendationsStreamQuery.class.equals(Integer.class)
            || ApmRecommendationsStreamQuery.class.equals(Long.class)
            || ApmRecommendationsStreamQuery.class.equals(Float.class)
            || ApmRecommendationsStreamQuery.class.equals(Double.class)
            || ApmRecommendationsStreamQuery.class.equals(Boolean.class)
            || ApmRecommendationsStreamQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ApmRecommendationsStreamQuery.class.equals(Integer.class)
                        || ApmRecommendationsStreamQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ApmRecommendationsStreamQuery.class.equals(Float.class)
                        || ApmRecommendationsStreamQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ApmRecommendationsStreamQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ApmRecommendationsStreamQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ApmRecommendationsStreamQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ApmRecommendationsStreamQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ApmRecommendationsStreamQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'ApmRecommendationsStreamQuery'", e);
      }

      // deserialize DoraListStreamQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DoraListStreamQuery.class.equals(Integer.class)
            || DoraListStreamQuery.class.equals(Long.class)
            || DoraListStreamQuery.class.equals(Float.class)
            || DoraListStreamQuery.class.equals(Double.class)
            || DoraListStreamQuery.class.equals(Boolean.class)
            || DoraListStreamQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DoraListStreamQuery.class.equals(Integer.class)
                        || DoraListStreamQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DoraListStreamQuery.class.equals(Float.class)
                        || DoraListStreamQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DoraListStreamQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DoraListStreamQuery.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(DoraListStreamQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DoraListStreamQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'DoraListStreamQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'DoraListStreamQuery'", e);
      }

      ListStreamQuery ret = new ListStreamQuery();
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
    public ListStreamQuery getNullValue(DeserializationContext ctxt) throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "ListStreamQuery cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public ListStreamQuery() {
    super("oneOf", Boolean.FALSE);
  }

  public ListStreamQuery(EventsPlatformListStreamQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ListStreamQuery(LogsStreamQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ListStreamQuery(LogsPatternStreamQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ListStreamQuery(LogsTransactionStreamQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ListStreamQuery(AuditStreamQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ListStreamQuery(TraceStreamQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ListStreamQuery(IndexedListStreamQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ListStreamQuery(EventStreamQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ListStreamQuery(PatternListStreamQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ListStreamQuery(RumStreamQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ListStreamQuery(BasicListStreamQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ListStreamQuery(ApmRecommendationsStreamQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ListStreamQuery(DoraListStreamQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "EventsPlatformListStreamQuery", new GenericType<EventsPlatformListStreamQuery>() {});
    schemas.put("LogsStreamQuery", new GenericType<LogsStreamQuery>() {});
    schemas.put("LogsPatternStreamQuery", new GenericType<LogsPatternStreamQuery>() {});
    schemas.put("LogsTransactionStreamQuery", new GenericType<LogsTransactionStreamQuery>() {});
    schemas.put("AuditStreamQuery", new GenericType<AuditStreamQuery>() {});
    schemas.put("TraceStreamQuery", new GenericType<TraceStreamQuery>() {});
    schemas.put("IndexedListStreamQuery", new GenericType<IndexedListStreamQuery>() {});
    schemas.put("EventStreamQuery", new GenericType<EventStreamQuery>() {});
    schemas.put("PatternListStreamQuery", new GenericType<PatternListStreamQuery>() {});
    schemas.put("RumStreamQuery", new GenericType<RumStreamQuery>() {});
    schemas.put("BasicListStreamQuery", new GenericType<BasicListStreamQuery>() {});
    schemas.put(
        "ApmRecommendationsStreamQuery", new GenericType<ApmRecommendationsStreamQuery>() {});
    schemas.put("DoraListStreamQuery", new GenericType<DoraListStreamQuery>() {});
    JSON.registerDescendants(ListStreamQuery.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return ListStreamQuery.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: EventsPlatformListStreamQuery, LogsStreamQuery,
   * LogsPatternStreamQuery, LogsTransactionStreamQuery, AuditStreamQuery, TraceStreamQuery,
   * IndexedListStreamQuery, EventStreamQuery, PatternListStreamQuery, RumStreamQuery,
   * BasicListStreamQuery, ApmRecommendationsStreamQuery, DoraListStreamQuery
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(EventsPlatformListStreamQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(LogsStreamQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(LogsPatternStreamQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(LogsTransactionStreamQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(AuditStreamQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(TraceStreamQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(IndexedListStreamQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(EventStreamQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(PatternListStreamQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(RumStreamQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(BasicListStreamQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(ApmRecommendationsStreamQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(DoraListStreamQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be EventsPlatformListStreamQuery, LogsStreamQuery,"
            + " LogsPatternStreamQuery, LogsTransactionStreamQuery, AuditStreamQuery,"
            + " TraceStreamQuery, IndexedListStreamQuery, EventStreamQuery, PatternListStreamQuery,"
            + " RumStreamQuery, BasicListStreamQuery, ApmRecommendationsStreamQuery,"
            + " DoraListStreamQuery");
  }

  /**
   * Get the actual instance, which can be the following: EventsPlatformListStreamQuery,
   * LogsStreamQuery, LogsPatternStreamQuery, LogsTransactionStreamQuery, AuditStreamQuery,
   * TraceStreamQuery, IndexedListStreamQuery, EventStreamQuery, PatternListStreamQuery,
   * RumStreamQuery, BasicListStreamQuery, ApmRecommendationsStreamQuery, DoraListStreamQuery
   *
   * @return The actual instance (EventsPlatformListStreamQuery, LogsStreamQuery,
   *     LogsPatternStreamQuery, LogsTransactionStreamQuery, AuditStreamQuery, TraceStreamQuery,
   *     IndexedListStreamQuery, EventStreamQuery, PatternListStreamQuery, RumStreamQuery,
   *     BasicListStreamQuery, ApmRecommendationsStreamQuery, DoraListStreamQuery)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `EventsPlatformListStreamQuery`. If the actual instance is not
   * `EventsPlatformListStreamQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `EventsPlatformListStreamQuery`
   * @throws ClassCastException if the instance is not `EventsPlatformListStreamQuery`
   */
  public EventsPlatformListStreamQuery getEventsPlatformListStreamQuery()
      throws ClassCastException {
    return (EventsPlatformListStreamQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `LogsStreamQuery`. If the actual instance is not `LogsStreamQuery`,
   * the ClassCastException will be thrown.
   *
   * @return The actual instance of `LogsStreamQuery`
   * @throws ClassCastException if the instance is not `LogsStreamQuery`
   */
  public LogsStreamQuery getLogsStreamQuery() throws ClassCastException {
    return (LogsStreamQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `LogsPatternStreamQuery`. If the actual instance is not
   * `LogsPatternStreamQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `LogsPatternStreamQuery`
   * @throws ClassCastException if the instance is not `LogsPatternStreamQuery`
   */
  public LogsPatternStreamQuery getLogsPatternStreamQuery() throws ClassCastException {
    return (LogsPatternStreamQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `LogsTransactionStreamQuery`. If the actual instance is not
   * `LogsTransactionStreamQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `LogsTransactionStreamQuery`
   * @throws ClassCastException if the instance is not `LogsTransactionStreamQuery`
   */
  public LogsTransactionStreamQuery getLogsTransactionStreamQuery() throws ClassCastException {
    return (LogsTransactionStreamQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `AuditStreamQuery`. If the actual instance is not
   * `AuditStreamQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `AuditStreamQuery`
   * @throws ClassCastException if the instance is not `AuditStreamQuery`
   */
  public AuditStreamQuery getAuditStreamQuery() throws ClassCastException {
    return (AuditStreamQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `TraceStreamQuery`. If the actual instance is not
   * `TraceStreamQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `TraceStreamQuery`
   * @throws ClassCastException if the instance is not `TraceStreamQuery`
   */
  public TraceStreamQuery getTraceStreamQuery() throws ClassCastException {
    return (TraceStreamQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IndexedListStreamQuery`. If the actual instance is not
   * `IndexedListStreamQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `IndexedListStreamQuery`
   * @throws ClassCastException if the instance is not `IndexedListStreamQuery`
   */
  public IndexedListStreamQuery getIndexedListStreamQuery() throws ClassCastException {
    return (IndexedListStreamQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `EventStreamQuery`. If the actual instance is not
   * `EventStreamQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `EventStreamQuery`
   * @throws ClassCastException if the instance is not `EventStreamQuery`
   */
  public EventStreamQuery getEventStreamQuery() throws ClassCastException {
    return (EventStreamQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `PatternListStreamQuery`. If the actual instance is not
   * `PatternListStreamQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `PatternListStreamQuery`
   * @throws ClassCastException if the instance is not `PatternListStreamQuery`
   */
  public PatternListStreamQuery getPatternListStreamQuery() throws ClassCastException {
    return (PatternListStreamQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `RumStreamQuery`. If the actual instance is not `RumStreamQuery`,
   * the ClassCastException will be thrown.
   *
   * @return The actual instance of `RumStreamQuery`
   * @throws ClassCastException if the instance is not `RumStreamQuery`
   */
  public RumStreamQuery getRumStreamQuery() throws ClassCastException {
    return (RumStreamQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `BasicListStreamQuery`. If the actual instance is not
   * `BasicListStreamQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `BasicListStreamQuery`
   * @throws ClassCastException if the instance is not `BasicListStreamQuery`
   */
  public BasicListStreamQuery getBasicListStreamQuery() throws ClassCastException {
    return (BasicListStreamQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ApmRecommendationsStreamQuery`. If the actual instance is not
   * `ApmRecommendationsStreamQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ApmRecommendationsStreamQuery`
   * @throws ClassCastException if the instance is not `ApmRecommendationsStreamQuery`
   */
  public ApmRecommendationsStreamQuery getApmRecommendationsStreamQuery()
      throws ClassCastException {
    return (ApmRecommendationsStreamQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DoraListStreamQuery`. If the actual instance is not
   * `DoraListStreamQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DoraListStreamQuery`
   * @throws ClassCastException if the instance is not `DoraListStreamQuery`
   */
  public DoraListStreamQuery getDoraListStreamQuery() throws ClassCastException {
    return (DoraListStreamQuery) super.getActualInstance();
  }
}

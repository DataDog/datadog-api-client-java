/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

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
@JsonDeserialize(using = EventPipelineProcessor.EventPipelineProcessorDeserializer.class)
@JsonSerialize(using = EventPipelineProcessor.EventPipelineProcessorSerializer.class)
public class EventPipelineProcessor extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(EventPipelineProcessor.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class EventPipelineProcessorSerializer
      extends StdSerializer<EventPipelineProcessor> {
    public EventPipelineProcessorSerializer(Class<EventPipelineProcessor> t) {
      super(t);
    }

    public EventPipelineProcessorSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        EventPipelineProcessor value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class EventPipelineProcessorDeserializer
      extends StdDeserializer<EventPipelineProcessor> {
    public EventPipelineProcessorDeserializer() {
      this(EventPipelineProcessor.class);
    }

    public EventPipelineProcessorDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public EventPipelineProcessor deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize EventPipelineAggregationKeyProcessor
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (EventPipelineAggregationKeyProcessor.class.equals(Integer.class)
            || EventPipelineAggregationKeyProcessor.class.equals(Long.class)
            || EventPipelineAggregationKeyProcessor.class.equals(Float.class)
            || EventPipelineAggregationKeyProcessor.class.equals(Double.class)
            || EventPipelineAggregationKeyProcessor.class.equals(Boolean.class)
            || EventPipelineAggregationKeyProcessor.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((EventPipelineAggregationKeyProcessor.class.equals(Integer.class)
                        || EventPipelineAggregationKeyProcessor.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((EventPipelineAggregationKeyProcessor.class.equals(Float.class)
                        || EventPipelineAggregationKeyProcessor.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (EventPipelineAggregationKeyProcessor.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (EventPipelineAggregationKeyProcessor.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(EventPipelineAggregationKeyProcessor.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((EventPipelineAggregationKeyProcessor) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'EventPipelineAggregationKeyProcessor'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'EventPipelineAggregationKeyProcessor'",
            e);
      }

      // deserialize EventPipelineArithmeticProcessor
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (EventPipelineArithmeticProcessor.class.equals(Integer.class)
            || EventPipelineArithmeticProcessor.class.equals(Long.class)
            || EventPipelineArithmeticProcessor.class.equals(Float.class)
            || EventPipelineArithmeticProcessor.class.equals(Double.class)
            || EventPipelineArithmeticProcessor.class.equals(Boolean.class)
            || EventPipelineArithmeticProcessor.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((EventPipelineArithmeticProcessor.class.equals(Integer.class)
                        || EventPipelineArithmeticProcessor.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((EventPipelineArithmeticProcessor.class.equals(Float.class)
                        || EventPipelineArithmeticProcessor.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (EventPipelineArithmeticProcessor.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (EventPipelineArithmeticProcessor.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(EventPipelineArithmeticProcessor.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((EventPipelineArithmeticProcessor) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'EventPipelineArithmeticProcessor'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'EventPipelineArithmeticProcessor'", e);
      }

      // deserialize EventPipelineAttributeRemapper
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (EventPipelineAttributeRemapper.class.equals(Integer.class)
            || EventPipelineAttributeRemapper.class.equals(Long.class)
            || EventPipelineAttributeRemapper.class.equals(Float.class)
            || EventPipelineAttributeRemapper.class.equals(Double.class)
            || EventPipelineAttributeRemapper.class.equals(Boolean.class)
            || EventPipelineAttributeRemapper.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((EventPipelineAttributeRemapper.class.equals(Integer.class)
                        || EventPipelineAttributeRemapper.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((EventPipelineAttributeRemapper.class.equals(Float.class)
                        || EventPipelineAttributeRemapper.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (EventPipelineAttributeRemapper.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (EventPipelineAttributeRemapper.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(EventPipelineAttributeRemapper.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((EventPipelineAttributeRemapper) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'EventPipelineAttributeRemapper'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'EventPipelineAttributeRemapper'", e);
      }

      // deserialize EventPipelineCategoryProcessor
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (EventPipelineCategoryProcessor.class.equals(Integer.class)
            || EventPipelineCategoryProcessor.class.equals(Long.class)
            || EventPipelineCategoryProcessor.class.equals(Float.class)
            || EventPipelineCategoryProcessor.class.equals(Double.class)
            || EventPipelineCategoryProcessor.class.equals(Boolean.class)
            || EventPipelineCategoryProcessor.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((EventPipelineCategoryProcessor.class.equals(Integer.class)
                        || EventPipelineCategoryProcessor.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((EventPipelineCategoryProcessor.class.equals(Float.class)
                        || EventPipelineCategoryProcessor.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (EventPipelineCategoryProcessor.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (EventPipelineCategoryProcessor.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(EventPipelineCategoryProcessor.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((EventPipelineCategoryProcessor) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'EventPipelineCategoryProcessor'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'EventPipelineCategoryProcessor'", e);
      }

      // deserialize EventPipelineDateRemapper
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (EventPipelineDateRemapper.class.equals(Integer.class)
            || EventPipelineDateRemapper.class.equals(Long.class)
            || EventPipelineDateRemapper.class.equals(Float.class)
            || EventPipelineDateRemapper.class.equals(Double.class)
            || EventPipelineDateRemapper.class.equals(Boolean.class)
            || EventPipelineDateRemapper.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((EventPipelineDateRemapper.class.equals(Integer.class)
                        || EventPipelineDateRemapper.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((EventPipelineDateRemapper.class.equals(Float.class)
                        || EventPipelineDateRemapper.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (EventPipelineDateRemapper.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (EventPipelineDateRemapper.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(EventPipelineDateRemapper.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((EventPipelineDateRemapper) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'EventPipelineDateRemapper'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'EventPipelineDateRemapper'", e);
      }

      // deserialize EventPipelineGrokParser
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (EventPipelineGrokParser.class.equals(Integer.class)
            || EventPipelineGrokParser.class.equals(Long.class)
            || EventPipelineGrokParser.class.equals(Float.class)
            || EventPipelineGrokParser.class.equals(Double.class)
            || EventPipelineGrokParser.class.equals(Boolean.class)
            || EventPipelineGrokParser.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((EventPipelineGrokParser.class.equals(Integer.class)
                        || EventPipelineGrokParser.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((EventPipelineGrokParser.class.equals(Float.class)
                        || EventPipelineGrokParser.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (EventPipelineGrokParser.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (EventPipelineGrokParser.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(EventPipelineGrokParser.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((EventPipelineGrokParser) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'EventPipelineGrokParser'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'EventPipelineGrokParser'", e);
      }

      // deserialize EventPipelineLookupProcessor
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (EventPipelineLookupProcessor.class.equals(Integer.class)
            || EventPipelineLookupProcessor.class.equals(Long.class)
            || EventPipelineLookupProcessor.class.equals(Float.class)
            || EventPipelineLookupProcessor.class.equals(Double.class)
            || EventPipelineLookupProcessor.class.equals(Boolean.class)
            || EventPipelineLookupProcessor.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((EventPipelineLookupProcessor.class.equals(Integer.class)
                        || EventPipelineLookupProcessor.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((EventPipelineLookupProcessor.class.equals(Float.class)
                        || EventPipelineLookupProcessor.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (EventPipelineLookupProcessor.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (EventPipelineLookupProcessor.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(EventPipelineLookupProcessor.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((EventPipelineLookupProcessor) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'EventPipelineLookupProcessor'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'EventPipelineLookupProcessor'", e);
      }

      // deserialize EventPipelineReferenceTableLookupProcessor
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (EventPipelineReferenceTableLookupProcessor.class.equals(Integer.class)
            || EventPipelineReferenceTableLookupProcessor.class.equals(Long.class)
            || EventPipelineReferenceTableLookupProcessor.class.equals(Float.class)
            || EventPipelineReferenceTableLookupProcessor.class.equals(Double.class)
            || EventPipelineReferenceTableLookupProcessor.class.equals(Boolean.class)
            || EventPipelineReferenceTableLookupProcessor.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((EventPipelineReferenceTableLookupProcessor.class.equals(Integer.class)
                        || EventPipelineReferenceTableLookupProcessor.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((EventPipelineReferenceTableLookupProcessor.class.equals(Float.class)
                        || EventPipelineReferenceTableLookupProcessor.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (EventPipelineReferenceTableLookupProcessor.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (EventPipelineReferenceTableLookupProcessor.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(EventPipelineReferenceTableLookupProcessor.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((EventPipelineReferenceTableLookupProcessor) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'EventPipelineReferenceTableLookupProcessor'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'EventPipelineReferenceTableLookupProcessor'",
            e);
      }

      // deserialize EventPipelineServiceRemapper
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (EventPipelineServiceRemapper.class.equals(Integer.class)
            || EventPipelineServiceRemapper.class.equals(Long.class)
            || EventPipelineServiceRemapper.class.equals(Float.class)
            || EventPipelineServiceRemapper.class.equals(Double.class)
            || EventPipelineServiceRemapper.class.equals(Boolean.class)
            || EventPipelineServiceRemapper.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((EventPipelineServiceRemapper.class.equals(Integer.class)
                        || EventPipelineServiceRemapper.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((EventPipelineServiceRemapper.class.equals(Float.class)
                        || EventPipelineServiceRemapper.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (EventPipelineServiceRemapper.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (EventPipelineServiceRemapper.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(EventPipelineServiceRemapper.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((EventPipelineServiceRemapper) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'EventPipelineServiceRemapper'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'EventPipelineServiceRemapper'", e);
      }

      // deserialize EventPipelineStatusRemapper
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (EventPipelineStatusRemapper.class.equals(Integer.class)
            || EventPipelineStatusRemapper.class.equals(Long.class)
            || EventPipelineStatusRemapper.class.equals(Float.class)
            || EventPipelineStatusRemapper.class.equals(Double.class)
            || EventPipelineStatusRemapper.class.equals(Boolean.class)
            || EventPipelineStatusRemapper.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((EventPipelineStatusRemapper.class.equals(Integer.class)
                        || EventPipelineStatusRemapper.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((EventPipelineStatusRemapper.class.equals(Float.class)
                        || EventPipelineStatusRemapper.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (EventPipelineStatusRemapper.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (EventPipelineStatusRemapper.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(EventPipelineStatusRemapper.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((EventPipelineStatusRemapper) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'EventPipelineStatusRemapper'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'EventPipelineStatusRemapper'", e);
      }

      // deserialize EventPipelineStringBuilderProcessor
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (EventPipelineStringBuilderProcessor.class.equals(Integer.class)
            || EventPipelineStringBuilderProcessor.class.equals(Long.class)
            || EventPipelineStringBuilderProcessor.class.equals(Float.class)
            || EventPipelineStringBuilderProcessor.class.equals(Double.class)
            || EventPipelineStringBuilderProcessor.class.equals(Boolean.class)
            || EventPipelineStringBuilderProcessor.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((EventPipelineStringBuilderProcessor.class.equals(Integer.class)
                        || EventPipelineStringBuilderProcessor.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((EventPipelineStringBuilderProcessor.class.equals(Float.class)
                        || EventPipelineStringBuilderProcessor.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (EventPipelineStringBuilderProcessor.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (EventPipelineStringBuilderProcessor.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(EventPipelineStringBuilderProcessor.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((EventPipelineStringBuilderProcessor) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'EventPipelineStringBuilderProcessor'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'EventPipelineStringBuilderProcessor'",
            e);
      }

      // deserialize EventPipelineVrlProcessor
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (EventPipelineVrlProcessor.class.equals(Integer.class)
            || EventPipelineVrlProcessor.class.equals(Long.class)
            || EventPipelineVrlProcessor.class.equals(Float.class)
            || EventPipelineVrlProcessor.class.equals(Double.class)
            || EventPipelineVrlProcessor.class.equals(Boolean.class)
            || EventPipelineVrlProcessor.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((EventPipelineVrlProcessor.class.equals(Integer.class)
                        || EventPipelineVrlProcessor.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((EventPipelineVrlProcessor.class.equals(Float.class)
                        || EventPipelineVrlProcessor.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (EventPipelineVrlProcessor.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (EventPipelineVrlProcessor.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(EventPipelineVrlProcessor.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((EventPipelineVrlProcessor) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'EventPipelineVrlProcessor'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'EventPipelineVrlProcessor'", e);
      }

      EventPipelineProcessor ret = new EventPipelineProcessor();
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
    public EventPipelineProcessor getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "EventPipelineProcessor cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public EventPipelineProcessor() {
    super("oneOf", Boolean.FALSE);
  }

  public EventPipelineProcessor(EventPipelineAggregationKeyProcessor o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public EventPipelineProcessor(EventPipelineArithmeticProcessor o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public EventPipelineProcessor(EventPipelineAttributeRemapper o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public EventPipelineProcessor(EventPipelineCategoryProcessor o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public EventPipelineProcessor(EventPipelineDateRemapper o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public EventPipelineProcessor(EventPipelineGrokParser o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public EventPipelineProcessor(EventPipelineLookupProcessor o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public EventPipelineProcessor(EventPipelineReferenceTableLookupProcessor o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public EventPipelineProcessor(EventPipelineServiceRemapper o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public EventPipelineProcessor(EventPipelineStatusRemapper o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public EventPipelineProcessor(EventPipelineStringBuilderProcessor o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public EventPipelineProcessor(EventPipelineVrlProcessor o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "EventPipelineAggregationKeyProcessor",
        new GenericType<EventPipelineAggregationKeyProcessor>() {});
    schemas.put(
        "EventPipelineArithmeticProcessor", new GenericType<EventPipelineArithmeticProcessor>() {});
    schemas.put(
        "EventPipelineAttributeRemapper", new GenericType<EventPipelineAttributeRemapper>() {});
    schemas.put(
        "EventPipelineCategoryProcessor", new GenericType<EventPipelineCategoryProcessor>() {});
    schemas.put("EventPipelineDateRemapper", new GenericType<EventPipelineDateRemapper>() {});
    schemas.put("EventPipelineGrokParser", new GenericType<EventPipelineGrokParser>() {});
    schemas.put("EventPipelineLookupProcessor", new GenericType<EventPipelineLookupProcessor>() {});
    schemas.put(
        "EventPipelineReferenceTableLookupProcessor",
        new GenericType<EventPipelineReferenceTableLookupProcessor>() {});
    schemas.put("EventPipelineServiceRemapper", new GenericType<EventPipelineServiceRemapper>() {});
    schemas.put("EventPipelineStatusRemapper", new GenericType<EventPipelineStatusRemapper>() {});
    schemas.put(
        "EventPipelineStringBuilderProcessor",
        new GenericType<EventPipelineStringBuilderProcessor>() {});
    schemas.put("EventPipelineVrlProcessor", new GenericType<EventPipelineVrlProcessor>() {});
    JSON.registerDescendants(EventPipelineProcessor.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return EventPipelineProcessor.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: EventPipelineAggregationKeyProcessor,
   * EventPipelineArithmeticProcessor, EventPipelineAttributeRemapper,
   * EventPipelineCategoryProcessor, EventPipelineDateRemapper, EventPipelineGrokParser,
   * EventPipelineLookupProcessor, EventPipelineReferenceTableLookupProcessor,
   * EventPipelineServiceRemapper, EventPipelineStatusRemapper, EventPipelineStringBuilderProcessor,
   * EventPipelineVrlProcessor
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        EventPipelineAggregationKeyProcessor.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        EventPipelineArithmeticProcessor.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        EventPipelineAttributeRemapper.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        EventPipelineCategoryProcessor.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(EventPipelineDateRemapper.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(EventPipelineGrokParser.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(EventPipelineLookupProcessor.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        EventPipelineReferenceTableLookupProcessor.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(EventPipelineServiceRemapper.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(EventPipelineStatusRemapper.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        EventPipelineStringBuilderProcessor.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(EventPipelineVrlProcessor.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be EventPipelineAggregationKeyProcessor,"
            + " EventPipelineArithmeticProcessor, EventPipelineAttributeRemapper,"
            + " EventPipelineCategoryProcessor, EventPipelineDateRemapper, EventPipelineGrokParser,"
            + " EventPipelineLookupProcessor, EventPipelineReferenceTableLookupProcessor,"
            + " EventPipelineServiceRemapper, EventPipelineStatusRemapper,"
            + " EventPipelineStringBuilderProcessor, EventPipelineVrlProcessor");
  }

  /**
   * Get the actual instance, which can be the following: EventPipelineAggregationKeyProcessor,
   * EventPipelineArithmeticProcessor, EventPipelineAttributeRemapper,
   * EventPipelineCategoryProcessor, EventPipelineDateRemapper, EventPipelineGrokParser,
   * EventPipelineLookupProcessor, EventPipelineReferenceTableLookupProcessor,
   * EventPipelineServiceRemapper, EventPipelineStatusRemapper, EventPipelineStringBuilderProcessor,
   * EventPipelineVrlProcessor
   *
   * @return The actual instance (EventPipelineAggregationKeyProcessor,
   *     EventPipelineArithmeticProcessor, EventPipelineAttributeRemapper,
   *     EventPipelineCategoryProcessor, EventPipelineDateRemapper, EventPipelineGrokParser,
   *     EventPipelineLookupProcessor, EventPipelineReferenceTableLookupProcessor,
   *     EventPipelineServiceRemapper, EventPipelineStatusRemapper,
   *     EventPipelineStringBuilderProcessor, EventPipelineVrlProcessor)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `EventPipelineAggregationKeyProcessor`. If the actual instance is
   * not `EventPipelineAggregationKeyProcessor`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `EventPipelineAggregationKeyProcessor`
   * @throws ClassCastException if the instance is not `EventPipelineAggregationKeyProcessor`
   */
  public EventPipelineAggregationKeyProcessor getEventPipelineAggregationKeyProcessor()
      throws ClassCastException {
    return (EventPipelineAggregationKeyProcessor) super.getActualInstance();
  }

  /**
   * Get the actual instance of `EventPipelineArithmeticProcessor`. If the actual instance is not
   * `EventPipelineArithmeticProcessor`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `EventPipelineArithmeticProcessor`
   * @throws ClassCastException if the instance is not `EventPipelineArithmeticProcessor`
   */
  public EventPipelineArithmeticProcessor getEventPipelineArithmeticProcessor()
      throws ClassCastException {
    return (EventPipelineArithmeticProcessor) super.getActualInstance();
  }

  /**
   * Get the actual instance of `EventPipelineAttributeRemapper`. If the actual instance is not
   * `EventPipelineAttributeRemapper`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `EventPipelineAttributeRemapper`
   * @throws ClassCastException if the instance is not `EventPipelineAttributeRemapper`
   */
  public EventPipelineAttributeRemapper getEventPipelineAttributeRemapper()
      throws ClassCastException {
    return (EventPipelineAttributeRemapper) super.getActualInstance();
  }

  /**
   * Get the actual instance of `EventPipelineCategoryProcessor`. If the actual instance is not
   * `EventPipelineCategoryProcessor`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `EventPipelineCategoryProcessor`
   * @throws ClassCastException if the instance is not `EventPipelineCategoryProcessor`
   */
  public EventPipelineCategoryProcessor getEventPipelineCategoryProcessor()
      throws ClassCastException {
    return (EventPipelineCategoryProcessor) super.getActualInstance();
  }

  /**
   * Get the actual instance of `EventPipelineDateRemapper`. If the actual instance is not
   * `EventPipelineDateRemapper`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `EventPipelineDateRemapper`
   * @throws ClassCastException if the instance is not `EventPipelineDateRemapper`
   */
  public EventPipelineDateRemapper getEventPipelineDateRemapper() throws ClassCastException {
    return (EventPipelineDateRemapper) super.getActualInstance();
  }

  /**
   * Get the actual instance of `EventPipelineGrokParser`. If the actual instance is not
   * `EventPipelineGrokParser`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `EventPipelineGrokParser`
   * @throws ClassCastException if the instance is not `EventPipelineGrokParser`
   */
  public EventPipelineGrokParser getEventPipelineGrokParser() throws ClassCastException {
    return (EventPipelineGrokParser) super.getActualInstance();
  }

  /**
   * Get the actual instance of `EventPipelineLookupProcessor`. If the actual instance is not
   * `EventPipelineLookupProcessor`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `EventPipelineLookupProcessor`
   * @throws ClassCastException if the instance is not `EventPipelineLookupProcessor`
   */
  public EventPipelineLookupProcessor getEventPipelineLookupProcessor() throws ClassCastException {
    return (EventPipelineLookupProcessor) super.getActualInstance();
  }

  /**
   * Get the actual instance of `EventPipelineReferenceTableLookupProcessor`. If the actual instance
   * is not `EventPipelineReferenceTableLookupProcessor`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `EventPipelineReferenceTableLookupProcessor`
   * @throws ClassCastException if the instance is not `EventPipelineReferenceTableLookupProcessor`
   */
  public EventPipelineReferenceTableLookupProcessor getEventPipelineReferenceTableLookupProcessor()
      throws ClassCastException {
    return (EventPipelineReferenceTableLookupProcessor) super.getActualInstance();
  }

  /**
   * Get the actual instance of `EventPipelineServiceRemapper`. If the actual instance is not
   * `EventPipelineServiceRemapper`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `EventPipelineServiceRemapper`
   * @throws ClassCastException if the instance is not `EventPipelineServiceRemapper`
   */
  public EventPipelineServiceRemapper getEventPipelineServiceRemapper() throws ClassCastException {
    return (EventPipelineServiceRemapper) super.getActualInstance();
  }

  /**
   * Get the actual instance of `EventPipelineStatusRemapper`. If the actual instance is not
   * `EventPipelineStatusRemapper`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `EventPipelineStatusRemapper`
   * @throws ClassCastException if the instance is not `EventPipelineStatusRemapper`
   */
  public EventPipelineStatusRemapper getEventPipelineStatusRemapper() throws ClassCastException {
    return (EventPipelineStatusRemapper) super.getActualInstance();
  }

  /**
   * Get the actual instance of `EventPipelineStringBuilderProcessor`. If the actual instance is not
   * `EventPipelineStringBuilderProcessor`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `EventPipelineStringBuilderProcessor`
   * @throws ClassCastException if the instance is not `EventPipelineStringBuilderProcessor`
   */
  public EventPipelineStringBuilderProcessor getEventPipelineStringBuilderProcessor()
      throws ClassCastException {
    return (EventPipelineStringBuilderProcessor) super.getActualInstance();
  }

  /**
   * Get the actual instance of `EventPipelineVrlProcessor`. If the actual instance is not
   * `EventPipelineVrlProcessor`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `EventPipelineVrlProcessor`
   * @throws ClassCastException if the instance is not `EventPipelineVrlProcessor`
   */
  public EventPipelineVrlProcessor getEventPipelineVrlProcessor() throws ClassCastException {
    return (EventPipelineVrlProcessor) super.getActualInstance();
  }
}

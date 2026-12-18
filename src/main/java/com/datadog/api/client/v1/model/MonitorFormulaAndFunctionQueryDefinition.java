/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1.model;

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
@JsonDeserialize(
    using =
        MonitorFormulaAndFunctionQueryDefinition
            .MonitorFormulaAndFunctionQueryDefinitionDeserializer.class)
@JsonSerialize(
    using =
        MonitorFormulaAndFunctionQueryDefinition.MonitorFormulaAndFunctionQueryDefinitionSerializer
            .class)
public class MonitorFormulaAndFunctionQueryDefinition extends AbstractOpenApiSchema {
  private static final Logger log =
      Logger.getLogger(MonitorFormulaAndFunctionQueryDefinition.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class MonitorFormulaAndFunctionQueryDefinitionSerializer
      extends StdSerializer<MonitorFormulaAndFunctionQueryDefinition> {
    public MonitorFormulaAndFunctionQueryDefinitionSerializer(
        Class<MonitorFormulaAndFunctionQueryDefinition> t) {
      super(t);
    }

    public MonitorFormulaAndFunctionQueryDefinitionSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MonitorFormulaAndFunctionQueryDefinition value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class MonitorFormulaAndFunctionQueryDefinitionDeserializer
      extends StdDeserializer<MonitorFormulaAndFunctionQueryDefinition> {
    public MonitorFormulaAndFunctionQueryDefinitionDeserializer() {
      this(MonitorFormulaAndFunctionQueryDefinition.class);
    }

    public MonitorFormulaAndFunctionQueryDefinitionDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public MonitorFormulaAndFunctionQueryDefinition deserialize(
        JsonParser jp, DeserializationContext ctxt) throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize MonitorFormulaAndFunctionEventQueryDefinition
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (MonitorFormulaAndFunctionEventQueryDefinition.class.equals(Integer.class)
            || MonitorFormulaAndFunctionEventQueryDefinition.class.equals(Long.class)
            || MonitorFormulaAndFunctionEventQueryDefinition.class.equals(Float.class)
            || MonitorFormulaAndFunctionEventQueryDefinition.class.equals(Double.class)
            || MonitorFormulaAndFunctionEventQueryDefinition.class.equals(Boolean.class)
            || MonitorFormulaAndFunctionEventQueryDefinition.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((MonitorFormulaAndFunctionEventQueryDefinition.class.equals(Integer.class)
                        || MonitorFormulaAndFunctionEventQueryDefinition.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((MonitorFormulaAndFunctionEventQueryDefinition.class.equals(Float.class)
                        || MonitorFormulaAndFunctionEventQueryDefinition.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (MonitorFormulaAndFunctionEventQueryDefinition.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (MonitorFormulaAndFunctionEventQueryDefinition.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(MonitorFormulaAndFunctionEventQueryDefinition.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((MonitorFormulaAndFunctionEventQueryDefinition) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'MonitorFormulaAndFunctionEventQueryDefinition'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'MonitorFormulaAndFunctionEventQueryDefinition'",
            e);
      }

      // deserialize MonitorFormulaAndFunctionCostQueryDefinition
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (MonitorFormulaAndFunctionCostQueryDefinition.class.equals(Integer.class)
            || MonitorFormulaAndFunctionCostQueryDefinition.class.equals(Long.class)
            || MonitorFormulaAndFunctionCostQueryDefinition.class.equals(Float.class)
            || MonitorFormulaAndFunctionCostQueryDefinition.class.equals(Double.class)
            || MonitorFormulaAndFunctionCostQueryDefinition.class.equals(Boolean.class)
            || MonitorFormulaAndFunctionCostQueryDefinition.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((MonitorFormulaAndFunctionCostQueryDefinition.class.equals(Integer.class)
                        || MonitorFormulaAndFunctionCostQueryDefinition.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((MonitorFormulaAndFunctionCostQueryDefinition.class.equals(Float.class)
                        || MonitorFormulaAndFunctionCostQueryDefinition.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (MonitorFormulaAndFunctionCostQueryDefinition.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (MonitorFormulaAndFunctionCostQueryDefinition.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(MonitorFormulaAndFunctionCostQueryDefinition.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((MonitorFormulaAndFunctionCostQueryDefinition) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'MonitorFormulaAndFunctionCostQueryDefinition'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'MonitorFormulaAndFunctionCostQueryDefinition'",
            e);
      }

      // deserialize MonitorFormulaAndFunctionDataQualityQueryDefinition
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (MonitorFormulaAndFunctionDataQualityQueryDefinition.class.equals(Integer.class)
            || MonitorFormulaAndFunctionDataQualityQueryDefinition.class.equals(Long.class)
            || MonitorFormulaAndFunctionDataQualityQueryDefinition.class.equals(Float.class)
            || MonitorFormulaAndFunctionDataQualityQueryDefinition.class.equals(Double.class)
            || MonitorFormulaAndFunctionDataQualityQueryDefinition.class.equals(Boolean.class)
            || MonitorFormulaAndFunctionDataQualityQueryDefinition.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((MonitorFormulaAndFunctionDataQualityQueryDefinition.class.equals(Integer.class)
                        || MonitorFormulaAndFunctionDataQualityQueryDefinition.class.equals(
                            Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((MonitorFormulaAndFunctionDataQualityQueryDefinition.class.equals(Float.class)
                        || MonitorFormulaAndFunctionDataQualityQueryDefinition.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (MonitorFormulaAndFunctionDataQualityQueryDefinition.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (MonitorFormulaAndFunctionDataQualityQueryDefinition.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(MonitorFormulaAndFunctionDataQualityQueryDefinition.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((MonitorFormulaAndFunctionDataQualityQueryDefinition) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'MonitorFormulaAndFunctionDataQualityQueryDefinition'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema"
                + " 'MonitorFormulaAndFunctionDataQualityQueryDefinition'",
            e);
      }

      // deserialize MonitorFormulaAndFunctionDataJobsQueryDefinition
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (MonitorFormulaAndFunctionDataJobsQueryDefinition.class.equals(Integer.class)
            || MonitorFormulaAndFunctionDataJobsQueryDefinition.class.equals(Long.class)
            || MonitorFormulaAndFunctionDataJobsQueryDefinition.class.equals(Float.class)
            || MonitorFormulaAndFunctionDataJobsQueryDefinition.class.equals(Double.class)
            || MonitorFormulaAndFunctionDataJobsQueryDefinition.class.equals(Boolean.class)
            || MonitorFormulaAndFunctionDataJobsQueryDefinition.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((MonitorFormulaAndFunctionDataJobsQueryDefinition.class.equals(Integer.class)
                        || MonitorFormulaAndFunctionDataJobsQueryDefinition.class.equals(
                            Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((MonitorFormulaAndFunctionDataJobsQueryDefinition.class.equals(Float.class)
                        || MonitorFormulaAndFunctionDataJobsQueryDefinition.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (MonitorFormulaAndFunctionDataJobsQueryDefinition.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (MonitorFormulaAndFunctionDataJobsQueryDefinition.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(MonitorFormulaAndFunctionDataJobsQueryDefinition.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((MonitorFormulaAndFunctionDataJobsQueryDefinition) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'MonitorFormulaAndFunctionDataJobsQueryDefinition'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'MonitorFormulaAndFunctionDataJobsQueryDefinition'",
            e);
      }

      // deserialize MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition.class.equals(Integer.class)
            || MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition.class.equals(Long.class)
            || MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition.class.equals(Float.class)
            || MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition.class.equals(Double.class)
            || MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition.class.equals(
                Boolean.class)
            || MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition.class.equals(
                String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition.class.equals(
                            Integer.class)
                        || MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition.class.equals(
                            Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition.class.equals(
                            Float.class)
                        || MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition.class.equals(
                        Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition.class.equals(
                        String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema"
                  + " 'MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema"
                + " 'MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition'",
            e);
      }

      // deserialize MonitorFormulaAndFunctionAggregateFilteredQueryDefinition
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (MonitorFormulaAndFunctionAggregateFilteredQueryDefinition.class.equals(Integer.class)
            || MonitorFormulaAndFunctionAggregateFilteredQueryDefinition.class.equals(Long.class)
            || MonitorFormulaAndFunctionAggregateFilteredQueryDefinition.class.equals(Float.class)
            || MonitorFormulaAndFunctionAggregateFilteredQueryDefinition.class.equals(Double.class)
            || MonitorFormulaAndFunctionAggregateFilteredQueryDefinition.class.equals(Boolean.class)
            || MonitorFormulaAndFunctionAggregateFilteredQueryDefinition.class.equals(
                String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((MonitorFormulaAndFunctionAggregateFilteredQueryDefinition.class.equals(
                            Integer.class)
                        || MonitorFormulaAndFunctionAggregateFilteredQueryDefinition.class.equals(
                            Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((MonitorFormulaAndFunctionAggregateFilteredQueryDefinition.class.equals(
                            Float.class)
                        || MonitorFormulaAndFunctionAggregateFilteredQueryDefinition.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (MonitorFormulaAndFunctionAggregateFilteredQueryDefinition.class.equals(
                        Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (MonitorFormulaAndFunctionAggregateFilteredQueryDefinition.class.equals(
                        String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(MonitorFormulaAndFunctionAggregateFilteredQueryDefinition.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((MonitorFormulaAndFunctionAggregateFilteredQueryDefinition) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema"
                  + " 'MonitorFormulaAndFunctionAggregateFilteredQueryDefinition'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema"
                + " 'MonitorFormulaAndFunctionAggregateFilteredQueryDefinition'",
            e);
      }

      // deserialize MonitorFormulaAndFunctionMetricQueryDefinition
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (MonitorFormulaAndFunctionMetricQueryDefinition.class.equals(Integer.class)
            || MonitorFormulaAndFunctionMetricQueryDefinition.class.equals(Long.class)
            || MonitorFormulaAndFunctionMetricQueryDefinition.class.equals(Float.class)
            || MonitorFormulaAndFunctionMetricQueryDefinition.class.equals(Double.class)
            || MonitorFormulaAndFunctionMetricQueryDefinition.class.equals(Boolean.class)
            || MonitorFormulaAndFunctionMetricQueryDefinition.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((MonitorFormulaAndFunctionMetricQueryDefinition.class.equals(Integer.class)
                        || MonitorFormulaAndFunctionMetricQueryDefinition.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((MonitorFormulaAndFunctionMetricQueryDefinition.class.equals(Float.class)
                        || MonitorFormulaAndFunctionMetricQueryDefinition.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (MonitorFormulaAndFunctionMetricQueryDefinition.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (MonitorFormulaAndFunctionMetricQueryDefinition.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(MonitorFormulaAndFunctionMetricQueryDefinition.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((MonitorFormulaAndFunctionMetricQueryDefinition) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'MonitorFormulaAndFunctionMetricQueryDefinition'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'MonitorFormulaAndFunctionMetricQueryDefinition'",
            e);
      }

      // deserialize MonitorFormulaAndFunctionApmMetricQueryDefinition
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (MonitorFormulaAndFunctionApmMetricQueryDefinition.class.equals(Integer.class)
            || MonitorFormulaAndFunctionApmMetricQueryDefinition.class.equals(Long.class)
            || MonitorFormulaAndFunctionApmMetricQueryDefinition.class.equals(Float.class)
            || MonitorFormulaAndFunctionApmMetricQueryDefinition.class.equals(Double.class)
            || MonitorFormulaAndFunctionApmMetricQueryDefinition.class.equals(Boolean.class)
            || MonitorFormulaAndFunctionApmMetricQueryDefinition.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((MonitorFormulaAndFunctionApmMetricQueryDefinition.class.equals(Integer.class)
                        || MonitorFormulaAndFunctionApmMetricQueryDefinition.class.equals(
                            Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((MonitorFormulaAndFunctionApmMetricQueryDefinition.class.equals(Float.class)
                        || MonitorFormulaAndFunctionApmMetricQueryDefinition.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (MonitorFormulaAndFunctionApmMetricQueryDefinition.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (MonitorFormulaAndFunctionApmMetricQueryDefinition.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(MonitorFormulaAndFunctionApmMetricQueryDefinition.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((MonitorFormulaAndFunctionApmMetricQueryDefinition) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'MonitorFormulaAndFunctionApmMetricQueryDefinition'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'MonitorFormulaAndFunctionApmMetricQueryDefinition'",
            e);
      }

      MonitorFormulaAndFunctionQueryDefinition ret = new MonitorFormulaAndFunctionQueryDefinition();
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
    public MonitorFormulaAndFunctionQueryDefinition getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "MonitorFormulaAndFunctionQueryDefinition cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public MonitorFormulaAndFunctionQueryDefinition() {
    super("oneOf", Boolean.FALSE);
  }

  public MonitorFormulaAndFunctionQueryDefinition(MonitorFormulaAndFunctionEventQueryDefinition o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public MonitorFormulaAndFunctionQueryDefinition(MonitorFormulaAndFunctionCostQueryDefinition o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public MonitorFormulaAndFunctionQueryDefinition(
      MonitorFormulaAndFunctionDataQualityQueryDefinition o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public MonitorFormulaAndFunctionQueryDefinition(
      MonitorFormulaAndFunctionDataJobsQueryDefinition o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public MonitorFormulaAndFunctionQueryDefinition(
      MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public MonitorFormulaAndFunctionQueryDefinition(
      MonitorFormulaAndFunctionAggregateFilteredQueryDefinition o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public MonitorFormulaAndFunctionQueryDefinition(
      MonitorFormulaAndFunctionMetricQueryDefinition o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public MonitorFormulaAndFunctionQueryDefinition(
      MonitorFormulaAndFunctionApmMetricQueryDefinition o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "MonitorFormulaAndFunctionEventQueryDefinition",
        new GenericType<MonitorFormulaAndFunctionEventQueryDefinition>() {});
    schemas.put(
        "MonitorFormulaAndFunctionCostQueryDefinition",
        new GenericType<MonitorFormulaAndFunctionCostQueryDefinition>() {});
    schemas.put(
        "MonitorFormulaAndFunctionDataQualityQueryDefinition",
        new GenericType<MonitorFormulaAndFunctionDataQualityQueryDefinition>() {});
    schemas.put(
        "MonitorFormulaAndFunctionDataJobsQueryDefinition",
        new GenericType<MonitorFormulaAndFunctionDataJobsQueryDefinition>() {});
    schemas.put(
        "MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition",
        new GenericType<MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition>() {});
    schemas.put(
        "MonitorFormulaAndFunctionAggregateFilteredQueryDefinition",
        new GenericType<MonitorFormulaAndFunctionAggregateFilteredQueryDefinition>() {});
    schemas.put(
        "MonitorFormulaAndFunctionMetricQueryDefinition",
        new GenericType<MonitorFormulaAndFunctionMetricQueryDefinition>() {});
    schemas.put(
        "MonitorFormulaAndFunctionApmMetricQueryDefinition",
        new GenericType<MonitorFormulaAndFunctionApmMetricQueryDefinition>() {});
    JSON.registerDescendants(
        MonitorFormulaAndFunctionQueryDefinition.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return MonitorFormulaAndFunctionQueryDefinition.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: MonitorFormulaAndFunctionEventQueryDefinition,
   * MonitorFormulaAndFunctionCostQueryDefinition,
   * MonitorFormulaAndFunctionDataQualityQueryDefinition,
   * MonitorFormulaAndFunctionDataJobsQueryDefinition,
   * MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition,
   * MonitorFormulaAndFunctionAggregateFilteredQueryDefinition,
   * MonitorFormulaAndFunctionMetricQueryDefinition,
   * MonitorFormulaAndFunctionApmMetricQueryDefinition
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        MonitorFormulaAndFunctionEventQueryDefinition.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        MonitorFormulaAndFunctionCostQueryDefinition.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        MonitorFormulaAndFunctionDataQualityQueryDefinition.class,
        instance,
        new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        MonitorFormulaAndFunctionDataJobsQueryDefinition.class,
        instance,
        new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition.class,
        instance,
        new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        MonitorFormulaAndFunctionAggregateFilteredQueryDefinition.class,
        instance,
        new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        MonitorFormulaAndFunctionMetricQueryDefinition.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        MonitorFormulaAndFunctionApmMetricQueryDefinition.class,
        instance,
        new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be MonitorFormulaAndFunctionEventQueryDefinition,"
            + " MonitorFormulaAndFunctionCostQueryDefinition,"
            + " MonitorFormulaAndFunctionDataQualityQueryDefinition,"
            + " MonitorFormulaAndFunctionDataJobsQueryDefinition,"
            + " MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition,"
            + " MonitorFormulaAndFunctionAggregateFilteredQueryDefinition,"
            + " MonitorFormulaAndFunctionMetricQueryDefinition,"
            + " MonitorFormulaAndFunctionApmMetricQueryDefinition");
  }

  /**
   * Get the actual instance, which can be the following:
   * MonitorFormulaAndFunctionEventQueryDefinition, MonitorFormulaAndFunctionCostQueryDefinition,
   * MonitorFormulaAndFunctionDataQualityQueryDefinition,
   * MonitorFormulaAndFunctionDataJobsQueryDefinition,
   * MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition,
   * MonitorFormulaAndFunctionAggregateFilteredQueryDefinition,
   * MonitorFormulaAndFunctionMetricQueryDefinition,
   * MonitorFormulaAndFunctionApmMetricQueryDefinition
   *
   * @return The actual instance (MonitorFormulaAndFunctionEventQueryDefinition,
   *     MonitorFormulaAndFunctionCostQueryDefinition,
   *     MonitorFormulaAndFunctionDataQualityQueryDefinition,
   *     MonitorFormulaAndFunctionDataJobsQueryDefinition,
   *     MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition,
   *     MonitorFormulaAndFunctionAggregateFilteredQueryDefinition,
   *     MonitorFormulaAndFunctionMetricQueryDefinition,
   *     MonitorFormulaAndFunctionApmMetricQueryDefinition)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `MonitorFormulaAndFunctionEventQueryDefinition`. If the actual
   * instance is not `MonitorFormulaAndFunctionEventQueryDefinition`, the ClassCastException will be
   * thrown.
   *
   * @return The actual instance of `MonitorFormulaAndFunctionEventQueryDefinition`
   * @throws ClassCastException if the instance is not
   *     `MonitorFormulaAndFunctionEventQueryDefinition`
   */
  public MonitorFormulaAndFunctionEventQueryDefinition
      getMonitorFormulaAndFunctionEventQueryDefinition() throws ClassCastException {
    return (MonitorFormulaAndFunctionEventQueryDefinition) super.getActualInstance();
  }

  /**
   * Get the actual instance of `MonitorFormulaAndFunctionCostQueryDefinition`. If the actual
   * instance is not `MonitorFormulaAndFunctionCostQueryDefinition`, the ClassCastException will be
   * thrown.
   *
   * @return The actual instance of `MonitorFormulaAndFunctionCostQueryDefinition`
   * @throws ClassCastException if the instance is not
   *     `MonitorFormulaAndFunctionCostQueryDefinition`
   */
  public MonitorFormulaAndFunctionCostQueryDefinition
      getMonitorFormulaAndFunctionCostQueryDefinition() throws ClassCastException {
    return (MonitorFormulaAndFunctionCostQueryDefinition) super.getActualInstance();
  }

  /**
   * Get the actual instance of `MonitorFormulaAndFunctionDataQualityQueryDefinition`. If the actual
   * instance is not `MonitorFormulaAndFunctionDataQualityQueryDefinition`, the ClassCastException
   * will be thrown.
   *
   * @return The actual instance of `MonitorFormulaAndFunctionDataQualityQueryDefinition`
   * @throws ClassCastException if the instance is not
   *     `MonitorFormulaAndFunctionDataQualityQueryDefinition`
   */
  public MonitorFormulaAndFunctionDataQualityQueryDefinition
      getMonitorFormulaAndFunctionDataQualityQueryDefinition() throws ClassCastException {
    return (MonitorFormulaAndFunctionDataQualityQueryDefinition) super.getActualInstance();
  }

  /**
   * Get the actual instance of `MonitorFormulaAndFunctionDataJobsQueryDefinition`. If the actual
   * instance is not `MonitorFormulaAndFunctionDataJobsQueryDefinition`, the ClassCastException will
   * be thrown.
   *
   * @return The actual instance of `MonitorFormulaAndFunctionDataJobsQueryDefinition`
   * @throws ClassCastException if the instance is not
   *     `MonitorFormulaAndFunctionDataJobsQueryDefinition`
   */
  public MonitorFormulaAndFunctionDataJobsQueryDefinition
      getMonitorFormulaAndFunctionDataJobsQueryDefinition() throws ClassCastException {
    return (MonitorFormulaAndFunctionDataJobsQueryDefinition) super.getActualInstance();
  }

  /**
   * Get the actual instance of `MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition`. If the
   * actual instance is not `MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition`
   * @throws ClassCastException if the instance is not
   *     `MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition`
   */
  public MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition
      getMonitorFormulaAndFunctionAggregateAugmentedQueryDefinition() throws ClassCastException {
    return (MonitorFormulaAndFunctionAggregateAugmentedQueryDefinition) super.getActualInstance();
  }

  /**
   * Get the actual instance of `MonitorFormulaAndFunctionAggregateFilteredQueryDefinition`. If the
   * actual instance is not `MonitorFormulaAndFunctionAggregateFilteredQueryDefinition`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `MonitorFormulaAndFunctionAggregateFilteredQueryDefinition`
   * @throws ClassCastException if the instance is not
   *     `MonitorFormulaAndFunctionAggregateFilteredQueryDefinition`
   */
  public MonitorFormulaAndFunctionAggregateFilteredQueryDefinition
      getMonitorFormulaAndFunctionAggregateFilteredQueryDefinition() throws ClassCastException {
    return (MonitorFormulaAndFunctionAggregateFilteredQueryDefinition) super.getActualInstance();
  }

  /**
   * Get the actual instance of `MonitorFormulaAndFunctionMetricQueryDefinition`. If the actual
   * instance is not `MonitorFormulaAndFunctionMetricQueryDefinition`, the ClassCastException will
   * be thrown.
   *
   * @return The actual instance of `MonitorFormulaAndFunctionMetricQueryDefinition`
   * @throws ClassCastException if the instance is not
   *     `MonitorFormulaAndFunctionMetricQueryDefinition`
   */
  public MonitorFormulaAndFunctionMetricQueryDefinition
      getMonitorFormulaAndFunctionMetricQueryDefinition() throws ClassCastException {
    return (MonitorFormulaAndFunctionMetricQueryDefinition) super.getActualInstance();
  }

  /**
   * Get the actual instance of `MonitorFormulaAndFunctionApmMetricQueryDefinition`. If the actual
   * instance is not `MonitorFormulaAndFunctionApmMetricQueryDefinition`, the ClassCastException
   * will be thrown.
   *
   * @return The actual instance of `MonitorFormulaAndFunctionApmMetricQueryDefinition`
   * @throws ClassCastException if the instance is not
   *     `MonitorFormulaAndFunctionApmMetricQueryDefinition`
   */
  public MonitorFormulaAndFunctionApmMetricQueryDefinition
      getMonitorFormulaAndFunctionApmMetricQueryDefinition() throws ClassCastException {
    return (MonitorFormulaAndFunctionApmMetricQueryDefinition) super.getActualInstance();
  }
}

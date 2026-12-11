/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.observabilitypipelines.v2.model;

import com.datadog.api.client.core.AbstractOpenApiSchema;
import com.datadog.api.client.core.JSON;
import com.datadog.api.client.core.UnparsedObject;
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
        ObservabilityPipelineMetricEnrichmentTableProcessor
            .ObservabilityPipelineMetricEnrichmentTableProcessorDeserializer.class)
@JsonSerialize(
    using =
        ObservabilityPipelineMetricEnrichmentTableProcessor
            .ObservabilityPipelineMetricEnrichmentTableProcessorSerializer.class)
public class ObservabilityPipelineMetricEnrichmentTableProcessor extends AbstractOpenApiSchema {
  private static final Logger log =
      Logger.getLogger(ObservabilityPipelineMetricEnrichmentTableProcessor.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class ObservabilityPipelineMetricEnrichmentTableProcessorSerializer
      extends StdSerializer<ObservabilityPipelineMetricEnrichmentTableProcessor> {
    public ObservabilityPipelineMetricEnrichmentTableProcessorSerializer(
        Class<ObservabilityPipelineMetricEnrichmentTableProcessor> t) {
      super(t);
    }

    public ObservabilityPipelineMetricEnrichmentTableProcessorSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ObservabilityPipelineMetricEnrichmentTableProcessor value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class ObservabilityPipelineMetricEnrichmentTableProcessorDeserializer
      extends StdDeserializer<ObservabilityPipelineMetricEnrichmentTableProcessor> {
    public ObservabilityPipelineMetricEnrichmentTableProcessorDeserializer() {
      this(ObservabilityPipelineMetricEnrichmentTableProcessor.class);
    }

    public ObservabilityPipelineMetricEnrichmentTableProcessorDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public ObservabilityPipelineMetricEnrichmentTableProcessor deserialize(
        JsonParser jp, DeserializationContext ctxt) throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize ObservabilityPipelineMetricEnrichmentTableFileProcessor
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ObservabilityPipelineMetricEnrichmentTableFileProcessor.class.equals(Integer.class)
            || ObservabilityPipelineMetricEnrichmentTableFileProcessor.class.equals(Long.class)
            || ObservabilityPipelineMetricEnrichmentTableFileProcessor.class.equals(Float.class)
            || ObservabilityPipelineMetricEnrichmentTableFileProcessor.class.equals(Double.class)
            || ObservabilityPipelineMetricEnrichmentTableFileProcessor.class.equals(Boolean.class)
            || ObservabilityPipelineMetricEnrichmentTableFileProcessor.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ObservabilityPipelineMetricEnrichmentTableFileProcessor.class.equals(
                            Integer.class)
                        || ObservabilityPipelineMetricEnrichmentTableFileProcessor.class.equals(
                            Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ObservabilityPipelineMetricEnrichmentTableFileProcessor.class.equals(Float.class)
                        || ObservabilityPipelineMetricEnrichmentTableFileProcessor.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ObservabilityPipelineMetricEnrichmentTableFileProcessor.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ObservabilityPipelineMetricEnrichmentTableFileProcessor.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(ObservabilityPipelineMetricEnrichmentTableFileProcessor.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ObservabilityPipelineMetricEnrichmentTableFileProcessor) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema"
                  + " 'ObservabilityPipelineMetricEnrichmentTableFileProcessor'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema"
                + " 'ObservabilityPipelineMetricEnrichmentTableFileProcessor'",
            e);
      }

      // deserialize ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor.class.equals(
                Integer.class)
            || ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor.class.equals(
                Long.class)
            || ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor.class.equals(
                Float.class)
            || ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor.class.equals(
                Double.class)
            || ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor.class.equals(
                Boolean.class)
            || ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor.class.equals(
                String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor.class.equals(
                            Integer.class)
                        || ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor.class
                            .equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor.class.equals(
                            Float.class)
                        || ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor.class
                            .equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor.class.equals(
                        Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor.class.equals(
                        String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(
                      ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema"
                  + " 'ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema"
                + " 'ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor'",
            e);
      }

      ObservabilityPipelineMetricEnrichmentTableProcessor ret =
          new ObservabilityPipelineMetricEnrichmentTableProcessor();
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
    public ObservabilityPipelineMetricEnrichmentTableProcessor getNullValue(
        DeserializationContext ctxt) throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "ObservabilityPipelineMetricEnrichmentTableProcessor cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public ObservabilityPipelineMetricEnrichmentTableProcessor() {
    super("oneOf", Boolean.FALSE);
  }

  public ObservabilityPipelineMetricEnrichmentTableProcessor(
      ObservabilityPipelineMetricEnrichmentTableFileProcessor o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ObservabilityPipelineMetricEnrichmentTableProcessor(
      ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "ObservabilityPipelineMetricEnrichmentTableFileProcessor",
        new GenericType<ObservabilityPipelineMetricEnrichmentTableFileProcessor>() {});
    schemas.put(
        "ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor",
        new GenericType<ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor>() {});
    JSON.registerDescendants(
        ObservabilityPipelineMetricEnrichmentTableProcessor.class,
        Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return ObservabilityPipelineMetricEnrichmentTableProcessor.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: ObservabilityPipelineMetricEnrichmentTableFileProcessor,
   * ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        ObservabilityPipelineMetricEnrichmentTableFileProcessor.class,
        instance,
        new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor.class,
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
        "Invalid instance type. Must be ObservabilityPipelineMetricEnrichmentTableFileProcessor,"
            + " ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor");
  }

  /**
   * Get the actual instance, which can be the following:
   * ObservabilityPipelineMetricEnrichmentTableFileProcessor,
   * ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor
   *
   * @return The actual instance (ObservabilityPipelineMetricEnrichmentTableFileProcessor,
   *     ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `ObservabilityPipelineMetricEnrichmentTableFileProcessor`. If the
   * actual instance is not `ObservabilityPipelineMetricEnrichmentTableFileProcessor`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `ObservabilityPipelineMetricEnrichmentTableFileProcessor`
   * @throws ClassCastException if the instance is not
   *     `ObservabilityPipelineMetricEnrichmentTableFileProcessor`
   */
  public ObservabilityPipelineMetricEnrichmentTableFileProcessor
      getObservabilityPipelineMetricEnrichmentTableFileProcessor() throws ClassCastException {
    return (ObservabilityPipelineMetricEnrichmentTableFileProcessor) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor`.
   * If the actual instance is not
   * `ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor`, the ClassCastException
   * will be thrown.
   *
   * @return The actual instance of
   *     `ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor`
   * @throws ClassCastException if the instance is not
   *     `ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor`
   */
  public ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor
      getObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor()
          throws ClassCastException {
    return (ObservabilityPipelineMetricEnrichmentTableReferenceTableProcessor)
        super.getActualInstance();
  }
}

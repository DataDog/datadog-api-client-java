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
@JsonDeserialize(using = DatasetSortAggregation.DatasetSortAggregationDeserializer.class)
@JsonSerialize(using = DatasetSortAggregation.DatasetSortAggregationSerializer.class)
public class DatasetSortAggregation extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(DatasetSortAggregation.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class DatasetSortAggregationSerializer
      extends StdSerializer<DatasetSortAggregation> {
    public DatasetSortAggregationSerializer(Class<DatasetSortAggregation> t) {
      super(t);
    }

    public DatasetSortAggregationSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        DatasetSortAggregation value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class DatasetSortAggregationDeserializer
      extends StdDeserializer<DatasetSortAggregation> {
    public DatasetSortAggregationDeserializer() {
      this(DatasetSortAggregation.class);
    }

    public DatasetSortAggregationDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public DatasetSortAggregation deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize DatasetSortAggregationEnum
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DatasetSortAggregationEnum.class.equals(Integer.class)
            || DatasetSortAggregationEnum.class.equals(Long.class)
            || DatasetSortAggregationEnum.class.equals(Float.class)
            || DatasetSortAggregationEnum.class.equals(Double.class)
            || DatasetSortAggregationEnum.class.equals(Boolean.class)
            || DatasetSortAggregationEnum.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DatasetSortAggregationEnum.class.equals(Integer.class)
                        || DatasetSortAggregationEnum.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DatasetSortAggregationEnum.class.equals(Float.class)
                        || DatasetSortAggregationEnum.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DatasetSortAggregationEnum.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DatasetSortAggregationEnum.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(DatasetSortAggregationEnum.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          deserialized = tmp;
          match++;

          log.log(Level.FINER, "Input data matches schema 'DatasetSortAggregationEnum'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'DatasetSortAggregationEnum'", e);
      }

      // deserialize EventsAggregator
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (EventsAggregator.class.equals(Integer.class)
            || EventsAggregator.class.equals(Long.class)
            || EventsAggregator.class.equals(Float.class)
            || EventsAggregator.class.equals(Double.class)
            || EventsAggregator.class.equals(Boolean.class)
            || EventsAggregator.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((EventsAggregator.class.equals(Integer.class)
                        || EventsAggregator.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((EventsAggregator.class.equals(Float.class)
                        || EventsAggregator.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (EventsAggregator.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (EventsAggregator.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(EventsAggregator.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((EventsAggregator) tmp).unparsed
              && !(((EventsAggregator) tmp).getActualInstance() instanceof UnparsedObject)) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'EventsAggregator'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'EventsAggregator'", e);
      }

      DatasetSortAggregation ret = new DatasetSortAggregation();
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
    public DatasetSortAggregation getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "DatasetSortAggregation cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public DatasetSortAggregation() {
    super("oneOf", Boolean.FALSE);
  }

  public DatasetSortAggregation(DatasetSortAggregationEnum o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DatasetSortAggregation(EventsAggregator o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("DatasetSortAggregationEnum", new GenericType<DatasetSortAggregationEnum>() {});
    schemas.put("EventsAggregator", new GenericType<EventsAggregator>() {});
    JSON.registerDescendants(DatasetSortAggregation.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return DatasetSortAggregation.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: DatasetSortAggregationEnum, EventsAggregator
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(DatasetSortAggregationEnum.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(EventsAggregator.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be DatasetSortAggregationEnum, EventsAggregator");
  }

  /**
   * Get the actual instance, which can be the following: DatasetSortAggregationEnum,
   * EventsAggregator
   *
   * @return The actual instance (DatasetSortAggregationEnum, EventsAggregator)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `DatasetSortAggregationEnum`. If the actual instance is not
   * `DatasetSortAggregationEnum`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DatasetSortAggregationEnum`
   * @throws ClassCastException if the instance is not `DatasetSortAggregationEnum`
   */
  public DatasetSortAggregationEnum getDatasetSortAggregationEnum() throws ClassCastException {
    return (DatasetSortAggregationEnum) super.getActualInstance();
  }

  /**
   * Get the actual instance of `EventsAggregator`. If the actual instance is not
   * `EventsAggregator`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `EventsAggregator`
   * @throws ClassCastException if the instance is not `EventsAggregator`
   */
  public EventsAggregator getEventsAggregator() throws ClassCastException {
    return (EventsAggregator) super.getActualInstance();
  }
}

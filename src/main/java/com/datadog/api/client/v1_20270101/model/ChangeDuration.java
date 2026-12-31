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
@JsonDeserialize(using = ChangeDuration.ChangeDurationDeserializer.class)
@JsonSerialize(using = ChangeDuration.ChangeDurationSerializer.class)
public class ChangeDuration extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(ChangeDuration.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class ChangeDurationSerializer extends StdSerializer<ChangeDuration> {
    public ChangeDurationSerializer(Class<ChangeDuration> t) {
      super(t);
    }

    public ChangeDurationSerializer() {
      this(null);
    }

    @Override
    public void serialize(ChangeDuration value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class ChangeDurationDeserializer extends StdDeserializer<ChangeDuration> {
    public ChangeDurationDeserializer() {
      this(ChangeDuration.class);
    }

    public ChangeDurationDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public ChangeDuration deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize ChangeDurationCustomTimeframe
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ChangeDurationCustomTimeframe.class.equals(Integer.class)
            || ChangeDurationCustomTimeframe.class.equals(Long.class)
            || ChangeDurationCustomTimeframe.class.equals(Float.class)
            || ChangeDurationCustomTimeframe.class.equals(Double.class)
            || ChangeDurationCustomTimeframe.class.equals(Boolean.class)
            || ChangeDurationCustomTimeframe.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ChangeDurationCustomTimeframe.class.equals(Integer.class)
                        || ChangeDurationCustomTimeframe.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ChangeDurationCustomTimeframe.class.equals(Float.class)
                        || ChangeDurationCustomTimeframe.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ChangeDurationCustomTimeframe.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ChangeDurationCustomTimeframe.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ChangeDurationCustomTimeframe.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ChangeDurationCustomTimeframe) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ChangeDurationCustomTimeframe'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'ChangeDurationCustomTimeframe'", e);
      }

      // deserialize ChangeDurationType
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ChangeDurationType.class.equals(Integer.class)
            || ChangeDurationType.class.equals(Long.class)
            || ChangeDurationType.class.equals(Float.class)
            || ChangeDurationType.class.equals(Double.class)
            || ChangeDurationType.class.equals(Boolean.class)
            || ChangeDurationType.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ChangeDurationType.class.equals(Integer.class)
                        || ChangeDurationType.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ChangeDurationType.class.equals(Float.class)
                        || ChangeDurationType.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ChangeDurationType.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ChangeDurationType.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ChangeDurationType.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ChangeDurationType) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ChangeDurationType'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'ChangeDurationType'", e);
      }

      ChangeDuration ret = new ChangeDuration();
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
    public ChangeDuration getNullValue(DeserializationContext ctxt) throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "ChangeDuration cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public ChangeDuration() {
    super("oneOf", Boolean.FALSE);
  }

  public ChangeDuration(ChangeDurationCustomTimeframe o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ChangeDuration(ChangeDurationType o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "ChangeDurationCustomTimeframe", new GenericType<ChangeDurationCustomTimeframe>() {});
    schemas.put("ChangeDurationType", new GenericType<ChangeDurationType>() {});
    JSON.registerDescendants(ChangeDuration.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return ChangeDuration.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: ChangeDurationCustomTimeframe, ChangeDurationType
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(ChangeDurationCustomTimeframe.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(ChangeDurationType.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be ChangeDurationCustomTimeframe, ChangeDurationType");
  }

  /**
   * Get the actual instance, which can be the following: ChangeDurationCustomTimeframe,
   * ChangeDurationType
   *
   * @return The actual instance (ChangeDurationCustomTimeframe, ChangeDurationType)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `ChangeDurationCustomTimeframe`. If the actual instance is not
   * `ChangeDurationCustomTimeframe`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ChangeDurationCustomTimeframe`
   * @throws ClassCastException if the instance is not `ChangeDurationCustomTimeframe`
   */
  public ChangeDurationCustomTimeframe getChangeDurationCustomTimeframe()
      throws ClassCastException {
    return (ChangeDurationCustomTimeframe) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ChangeDurationType`. If the actual instance is not
   * `ChangeDurationType`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ChangeDurationType`
   * @throws ClassCastException if the instance is not `ChangeDurationType`
   */
  public ChangeDurationType getChangeDurationType() throws ClassCastException {
    return (ChangeDurationType) super.getActualInstance();
  }
}

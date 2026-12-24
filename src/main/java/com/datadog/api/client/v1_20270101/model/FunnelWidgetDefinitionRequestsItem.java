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
@JsonDeserialize(
    using = FunnelWidgetDefinitionRequestsItem.FunnelWidgetDefinitionRequestsItemDeserializer.class)
@JsonSerialize(
    using = FunnelWidgetDefinitionRequestsItem.FunnelWidgetDefinitionRequestsItemSerializer.class)
public class FunnelWidgetDefinitionRequestsItem extends AbstractOpenApiSchema {
  private static final Logger log =
      Logger.getLogger(FunnelWidgetDefinitionRequestsItem.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class FunnelWidgetDefinitionRequestsItemSerializer
      extends StdSerializer<FunnelWidgetDefinitionRequestsItem> {
    public FunnelWidgetDefinitionRequestsItemSerializer(
        Class<FunnelWidgetDefinitionRequestsItem> t) {
      super(t);
    }

    public FunnelWidgetDefinitionRequestsItemSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        FunnelWidgetDefinitionRequestsItem value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class FunnelWidgetDefinitionRequestsItemDeserializer
      extends StdDeserializer<FunnelWidgetDefinitionRequestsItem> {
    public FunnelWidgetDefinitionRequestsItemDeserializer() {
      this(FunnelWidgetDefinitionRequestsItem.class);
    }

    public FunnelWidgetDefinitionRequestsItemDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public FunnelWidgetDefinitionRequestsItem deserialize(
        JsonParser jp, DeserializationContext ctxt) throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize LegacyFunnelRequest
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (LegacyFunnelRequest.class.equals(Integer.class)
            || LegacyFunnelRequest.class.equals(Long.class)
            || LegacyFunnelRequest.class.equals(Float.class)
            || LegacyFunnelRequest.class.equals(Double.class)
            || LegacyFunnelRequest.class.equals(Boolean.class)
            || LegacyFunnelRequest.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((LegacyFunnelRequest.class.equals(Integer.class)
                        || LegacyFunnelRequest.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((LegacyFunnelRequest.class.equals(Float.class)
                        || LegacyFunnelRequest.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (LegacyFunnelRequest.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (LegacyFunnelRequest.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(LegacyFunnelRequest.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((LegacyFunnelRequest) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'LegacyFunnelRequest'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'LegacyFunnelRequest'", e);
      }

      // deserialize UserJourneyFunnelRequest
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (UserJourneyFunnelRequest.class.equals(Integer.class)
            || UserJourneyFunnelRequest.class.equals(Long.class)
            || UserJourneyFunnelRequest.class.equals(Float.class)
            || UserJourneyFunnelRequest.class.equals(Double.class)
            || UserJourneyFunnelRequest.class.equals(Boolean.class)
            || UserJourneyFunnelRequest.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((UserJourneyFunnelRequest.class.equals(Integer.class)
                        || UserJourneyFunnelRequest.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((UserJourneyFunnelRequest.class.equals(Float.class)
                        || UserJourneyFunnelRequest.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (UserJourneyFunnelRequest.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (UserJourneyFunnelRequest.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(UserJourneyFunnelRequest.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((UserJourneyFunnelRequest) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'UserJourneyFunnelRequest'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'UserJourneyFunnelRequest'", e);
      }

      FunnelWidgetDefinitionRequestsItem ret = new FunnelWidgetDefinitionRequestsItem();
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
    public FunnelWidgetDefinitionRequestsItem getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "FunnelWidgetDefinitionRequestsItem cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public FunnelWidgetDefinitionRequestsItem() {
    super("oneOf", Boolean.FALSE);
  }

  public FunnelWidgetDefinitionRequestsItem(LegacyFunnelRequest o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public FunnelWidgetDefinitionRequestsItem(UserJourneyFunnelRequest o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("LegacyFunnelRequest", new GenericType<LegacyFunnelRequest>() {});
    schemas.put("UserJourneyFunnelRequest", new GenericType<UserJourneyFunnelRequest>() {});
    JSON.registerDescendants(
        FunnelWidgetDefinitionRequestsItem.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return FunnelWidgetDefinitionRequestsItem.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: LegacyFunnelRequest, UserJourneyFunnelRequest
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(LegacyFunnelRequest.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(UserJourneyFunnelRequest.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be LegacyFunnelRequest, UserJourneyFunnelRequest");
  }

  /**
   * Get the actual instance, which can be the following: LegacyFunnelRequest,
   * UserJourneyFunnelRequest
   *
   * @return The actual instance (LegacyFunnelRequest, UserJourneyFunnelRequest)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `LegacyFunnelRequest`. If the actual instance is not
   * `LegacyFunnelRequest`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `LegacyFunnelRequest`
   * @throws ClassCastException if the instance is not `LegacyFunnelRequest`
   */
  public LegacyFunnelRequest getLegacyFunnelRequest() throws ClassCastException {
    return (LegacyFunnelRequest) super.getActualInstance();
  }

  /**
   * Get the actual instance of `UserJourneyFunnelRequest`. If the actual instance is not
   * `UserJourneyFunnelRequest`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `UserJourneyFunnelRequest`
   * @throws ClassCastException if the instance is not `UserJourneyFunnelRequest`
   */
  public UserJourneyFunnelRequest getUserJourneyFunnelRequest() throws ClassCastException {
    return (UserJourneyFunnelRequest) super.getActualInstance();
  }
}

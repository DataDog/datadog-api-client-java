/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.errortracking.v2.model;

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
@JsonDeserialize(using = IssueIncluded.IssueIncludedDeserializer.class)
@JsonSerialize(using = IssueIncluded.IssueIncludedSerializer.class)
public class IssueIncluded extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(IssueIncluded.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class IssueIncludedSerializer extends StdSerializer<IssueIncluded> {
    public IssueIncludedSerializer(Class<IssueIncluded> t) {
      super(t);
    }

    public IssueIncludedSerializer() {
      this(null);
    }

    @Override
    public void serialize(IssueIncluded value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class IssueIncludedDeserializer extends StdDeserializer<IssueIncluded> {
    public IssueIncludedDeserializer() {
      this(IssueIncluded.class);
    }

    public IssueIncludedDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public IssueIncluded deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize IssueCase
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueCase.class.equals(Integer.class)
            || IssueCase.class.equals(Long.class)
            || IssueCase.class.equals(Float.class)
            || IssueCase.class.equals(Double.class)
            || IssueCase.class.equals(Boolean.class)
            || IssueCase.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueCase.class.equals(Integer.class) || IssueCase.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueCase.class.equals(Float.class) || IssueCase.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueCase.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueCase.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(IssueCase.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueCase) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'IssueCase'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'IssueCase'", e);
      }

      // deserialize IssueUser
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueUser.class.equals(Integer.class)
            || IssueUser.class.equals(Long.class)
            || IssueUser.class.equals(Float.class)
            || IssueUser.class.equals(Double.class)
            || IssueUser.class.equals(Boolean.class)
            || IssueUser.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueUser.class.equals(Integer.class) || IssueUser.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueUser.class.equals(Float.class) || IssueUser.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueUser.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueUser.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(IssueUser.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueUser) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'IssueUser'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'IssueUser'", e);
      }

      // deserialize IssueTeam
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueTeam.class.equals(Integer.class)
            || IssueTeam.class.equals(Long.class)
            || IssueTeam.class.equals(Float.class)
            || IssueTeam.class.equals(Double.class)
            || IssueTeam.class.equals(Boolean.class)
            || IssueTeam.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueTeam.class.equals(Integer.class) || IssueTeam.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueTeam.class.equals(Float.class) || IssueTeam.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueTeam.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueTeam.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(IssueTeam.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueTeam) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'IssueTeam'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'IssueTeam'", e);
      }

      // deserialize IssuePullRequest
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssuePullRequest.class.equals(Integer.class)
            || IssuePullRequest.class.equals(Long.class)
            || IssuePullRequest.class.equals(Float.class)
            || IssuePullRequest.class.equals(Double.class)
            || IssuePullRequest.class.equals(Boolean.class)
            || IssuePullRequest.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssuePullRequest.class.equals(Integer.class)
                        || IssuePullRequest.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssuePullRequest.class.equals(Float.class)
                        || IssuePullRequest.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssuePullRequest.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssuePullRequest.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(IssuePullRequest.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssuePullRequest) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'IssuePullRequest'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'IssuePullRequest'", e);
      }

      // deserialize IssueWatch
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueWatch.class.equals(Integer.class)
            || IssueWatch.class.equals(Long.class)
            || IssueWatch.class.equals(Float.class)
            || IssueWatch.class.equals(Double.class)
            || IssueWatch.class.equals(Boolean.class)
            || IssueWatch.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueWatch.class.equals(Integer.class) || IssueWatch.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueWatch.class.equals(Float.class) || IssueWatch.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueWatch.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueWatch.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(IssueWatch.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueWatch) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'IssueWatch'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'IssueWatch'", e);
      }

      // deserialize IssueSample
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueSample.class.equals(Integer.class)
            || IssueSample.class.equals(Long.class)
            || IssueSample.class.equals(Float.class)
            || IssueSample.class.equals(Double.class)
            || IssueSample.class.equals(Boolean.class)
            || IssueSample.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueSample.class.equals(Integer.class) || IssueSample.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueSample.class.equals(Float.class) || IssueSample.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueSample.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueSample.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(IssueSample.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueSample) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'IssueSample'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'IssueSample'", e);
      }

      // deserialize IssueStateChange
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueStateChange.class.equals(Integer.class)
            || IssueStateChange.class.equals(Long.class)
            || IssueStateChange.class.equals(Float.class)
            || IssueStateChange.class.equals(Double.class)
            || IssueStateChange.class.equals(Boolean.class)
            || IssueStateChange.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueStateChange.class.equals(Integer.class)
                        || IssueStateChange.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueStateChange.class.equals(Float.class)
                        || IssueStateChange.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueStateChange.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueStateChange.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(IssueStateChange.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueStateChange) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'IssueStateChange'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'IssueStateChange'", e);
      }

      IssueIncluded ret = new IssueIncluded();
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
    public IssueIncluded getNullValue(DeserializationContext ctxt) throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "IssueIncluded cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public IssueIncluded() {
    super("oneOf", Boolean.FALSE);
  }

  public IssueIncluded(IssueCase o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueIncluded(IssueUser o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueIncluded(IssueTeam o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueIncluded(IssuePullRequest o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueIncluded(IssueWatch o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueIncluded(IssueSample o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueIncluded(IssueStateChange o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("IssueCase", new GenericType<IssueCase>() {});
    schemas.put("IssueUser", new GenericType<IssueUser>() {});
    schemas.put("IssueTeam", new GenericType<IssueTeam>() {});
    schemas.put("IssuePullRequest", new GenericType<IssuePullRequest>() {});
    schemas.put("IssueWatch", new GenericType<IssueWatch>() {});
    schemas.put("IssueSample", new GenericType<IssueSample>() {});
    schemas.put("IssueStateChange", new GenericType<IssueStateChange>() {});
    JSON.registerDescendants(IssueIncluded.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return IssueIncluded.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: IssueCase, IssueUser, IssueTeam, IssuePullRequest, IssueWatch,
   * IssueSample, IssueStateChange
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(IssueCase.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(IssueUser.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(IssueTeam.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(IssuePullRequest.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(IssueWatch.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(IssueSample.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(IssueStateChange.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be IssueCase, IssueUser, IssueTeam, IssuePullRequest,"
            + " IssueWatch, IssueSample, IssueStateChange");
  }

  /**
   * Get the actual instance, which can be the following: IssueCase, IssueUser, IssueTeam,
   * IssuePullRequest, IssueWatch, IssueSample, IssueStateChange
   *
   * @return The actual instance (IssueCase, IssueUser, IssueTeam, IssuePullRequest, IssueWatch,
   *     IssueSample, IssueStateChange)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueCase`. If the actual instance is not `IssueCase`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `IssueCase`
   * @throws ClassCastException if the instance is not `IssueCase`
   */
  public IssueCase getIssueCase() throws ClassCastException {
    return (IssueCase) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueUser`. If the actual instance is not `IssueUser`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `IssueUser`
   * @throws ClassCastException if the instance is not `IssueUser`
   */
  public IssueUser getIssueUser() throws ClassCastException {
    return (IssueUser) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueTeam`. If the actual instance is not `IssueTeam`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `IssueTeam`
   * @throws ClassCastException if the instance is not `IssueTeam`
   */
  public IssueTeam getIssueTeam() throws ClassCastException {
    return (IssueTeam) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssuePullRequest`. If the actual instance is not
   * `IssuePullRequest`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `IssuePullRequest`
   * @throws ClassCastException if the instance is not `IssuePullRequest`
   */
  public IssuePullRequest getIssuePullRequest() throws ClassCastException {
    return (IssuePullRequest) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueWatch`. If the actual instance is not `IssueWatch`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `IssueWatch`
   * @throws ClassCastException if the instance is not `IssueWatch`
   */
  public IssueWatch getIssueWatch() throws ClassCastException {
    return (IssueWatch) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueSample`. If the actual instance is not `IssueSample`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `IssueSample`
   * @throws ClassCastException if the instance is not `IssueSample`
   */
  public IssueSample getIssueSample() throws ClassCastException {
    return (IssueSample) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueStateChange`. If the actual instance is not
   * `IssueStateChange`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `IssueStateChange`
   * @throws ClassCastException if the instance is not `IssueStateChange`
   */
  public IssueStateChange getIssueStateChange() throws ClassCastException {
    return (IssueStateChange) super.getActualInstance();
  }
}

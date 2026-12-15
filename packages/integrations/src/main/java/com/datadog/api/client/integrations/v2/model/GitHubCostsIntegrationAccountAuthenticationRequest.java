/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.integrations.v2.model;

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
        GitHubCostsIntegrationAccountAuthenticationRequest
            .GitHubCostsIntegrationAccountAuthenticationRequestDeserializer.class)
@JsonSerialize(
    using =
        GitHubCostsIntegrationAccountAuthenticationRequest
            .GitHubCostsIntegrationAccountAuthenticationRequestSerializer.class)
public class GitHubCostsIntegrationAccountAuthenticationRequest extends AbstractOpenApiSchema {
  private static final Logger log =
      Logger.getLogger(GitHubCostsIntegrationAccountAuthenticationRequest.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class GitHubCostsIntegrationAccountAuthenticationRequestSerializer
      extends StdSerializer<GitHubCostsIntegrationAccountAuthenticationRequest> {
    public GitHubCostsIntegrationAccountAuthenticationRequestSerializer(
        Class<GitHubCostsIntegrationAccountAuthenticationRequest> t) {
      super(t);
    }

    public GitHubCostsIntegrationAccountAuthenticationRequestSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GitHubCostsIntegrationAccountAuthenticationRequest value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class GitHubCostsIntegrationAccountAuthenticationRequestDeserializer
      extends StdDeserializer<GitHubCostsIntegrationAccountAuthenticationRequest> {
    public GitHubCostsIntegrationAccountAuthenticationRequestDeserializer() {
      this(GitHubCostsIntegrationAccountAuthenticationRequest.class);
    }

    public GitHubCostsIntegrationAccountAuthenticationRequestDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public GitHubCostsIntegrationAccountAuthenticationRequest deserialize(
        JsonParser jp, DeserializationContext ctxt) throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize GitHubCostsIntegrationAccountBearerTokenAuthRequest
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (GitHubCostsIntegrationAccountBearerTokenAuthRequest.class.equals(Integer.class)
            || GitHubCostsIntegrationAccountBearerTokenAuthRequest.class.equals(Long.class)
            || GitHubCostsIntegrationAccountBearerTokenAuthRequest.class.equals(Float.class)
            || GitHubCostsIntegrationAccountBearerTokenAuthRequest.class.equals(Double.class)
            || GitHubCostsIntegrationAccountBearerTokenAuthRequest.class.equals(Boolean.class)
            || GitHubCostsIntegrationAccountBearerTokenAuthRequest.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((GitHubCostsIntegrationAccountBearerTokenAuthRequest.class.equals(Integer.class)
                        || GitHubCostsIntegrationAccountBearerTokenAuthRequest.class.equals(
                            Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((GitHubCostsIntegrationAccountBearerTokenAuthRequest.class.equals(Float.class)
                        || GitHubCostsIntegrationAccountBearerTokenAuthRequest.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (GitHubCostsIntegrationAccountBearerTokenAuthRequest.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (GitHubCostsIntegrationAccountBearerTokenAuthRequest.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(GitHubCostsIntegrationAccountBearerTokenAuthRequest.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((GitHubCostsIntegrationAccountBearerTokenAuthRequest) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'GitHubCostsIntegrationAccountBearerTokenAuthRequest'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema"
                + " 'GitHubCostsIntegrationAccountBearerTokenAuthRequest'",
            e);
      }

      GitHubCostsIntegrationAccountAuthenticationRequest ret =
          new GitHubCostsIntegrationAccountAuthenticationRequest();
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
    public GitHubCostsIntegrationAccountAuthenticationRequest getNullValue(
        DeserializationContext ctxt) throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "GitHubCostsIntegrationAccountAuthenticationRequest cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public GitHubCostsIntegrationAccountAuthenticationRequest() {
    super("oneOf", Boolean.FALSE);
  }

  public GitHubCostsIntegrationAccountAuthenticationRequest(
      GitHubCostsIntegrationAccountBearerTokenAuthRequest o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "GitHubCostsIntegrationAccountBearerTokenAuthRequest",
        new GenericType<GitHubCostsIntegrationAccountBearerTokenAuthRequest>() {});
    JSON.registerDescendants(
        GitHubCostsIntegrationAccountAuthenticationRequest.class,
        Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return GitHubCostsIntegrationAccountAuthenticationRequest.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: GitHubCostsIntegrationAccountBearerTokenAuthRequest
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        GitHubCostsIntegrationAccountBearerTokenAuthRequest.class,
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
        "Invalid instance type. Must be GitHubCostsIntegrationAccountBearerTokenAuthRequest");
  }

  /**
   * Get the actual instance, which can be the following:
   * GitHubCostsIntegrationAccountBearerTokenAuthRequest
   *
   * @return The actual instance (GitHubCostsIntegrationAccountBearerTokenAuthRequest)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `GitHubCostsIntegrationAccountBearerTokenAuthRequest`. If the actual
   * instance is not `GitHubCostsIntegrationAccountBearerTokenAuthRequest`, the ClassCastException
   * will be thrown.
   *
   * @return The actual instance of `GitHubCostsIntegrationAccountBearerTokenAuthRequest`
   * @throws ClassCastException if the instance is not
   *     `GitHubCostsIntegrationAccountBearerTokenAuthRequest`
   */
  public GitHubCostsIntegrationAccountBearerTokenAuthRequest
      getGitHubCostsIntegrationAccountBearerTokenAuthRequest() throws ClassCastException {
    return (GitHubCostsIntegrationAccountBearerTokenAuthRequest) super.getActualInstance();
  }
}

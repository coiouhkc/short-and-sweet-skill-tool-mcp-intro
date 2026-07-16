///usr/bin/env jbang "$0" "$@" ; exit $?
//JAVA 25+
//DEPS io.quarkus:quarkus-rest-client-jackson:3.33.2.1
//DEPS io.quarkiverse.mcp:quarkus-mcp-server-stdio:2.0.0.Beta1

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import io.quarkiverse.mcp.server.Tool;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;

@QuarkusMain
public class mcp_cat_fact {

    @RestClient
    CatFactClient catFactClient;

    public void main(String... args) {
        Quarkus.run(args);
    }

    @Tool(name = "catfact_ninja_mcp_get_fact", description = "Get cat fact from the API.")
    public String getCatFact() {
        return catFactClient.getCatFact(200).fact;
    }

    @RegisterRestClient(baseUri = "https://catfact.ninja")
    public interface CatFactClient {
        @GET
        @Path("/fact")
        CatFact getCatFact(@QueryParam("max_length") Integer maxLength);
    }

    public record CatFact(
            String fact,
            Integer length) {
    }

}

package com.example.simulation;

import io.gatling.javaapi.core.*;
import io.gatling.javaapi.http.*;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

public class BasicSimulation extends Simulation {

    HttpProtocolBuilder httpProtocol = http
            .baseUrl(System.getProperty("baseUrl", "https://httpbin.org"))
            .acceptHeader("application/json");

    // Scenario: simple GET + pause
    ScenarioBuilder scn = scenario("Basic scenario")
            .exec(http("GET /get")
                    .get("/get"))
            .pause(1);

    {
        setUp(
                scn.injectOpen(constantUsersPerSec(5).during(5)) // 5 req/s for 30s
        ).protocols(httpProtocol)
                .assertions(
                        global().successfulRequests().percent().is(100.0)
                );
    }
}

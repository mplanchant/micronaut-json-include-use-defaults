package com.example;

import com.example.model.MyClass;
import com.example.model.MyClassTwo;
import io.micronaut.json.JsonMapper;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.HashMap;

import static org.assertj.core.api.Assertions.assertThat;

@MicronautTest
class MyClientTest {

    @Inject
    private MyClient myClient;

    @Test
    void testItWorks(JsonMapper jsonMapper) throws Exception {
        var response1 = myClient.post(new MyClass(LocalDate.now(), null)).body();
        var response2 = myClient.post(new MyClassTwo(LocalDate.now(), null)).body();

        var body1 = jsonMapper.readValue(response1, HashMap.class);
        var body2 = jsonMapper.readValue(response2, HashMap.class);

        var data1 = body1.get("parsedBody").toString();
        var data2 = body2.get("parsedBody").toString();

        assertThat(data1).isEqualTo(data2);
    }
}

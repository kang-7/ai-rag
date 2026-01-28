package ollama;

import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.ai.ollama.api.OllamaApi;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author kq
 * @description:
 * @date 2026/1/28 10:43
 */
@Slf4j
@SpringBootTest
public class OllamaTest {

    @Test
    public void test(){

        OllamaApi ollamaApi = new OllamaApi();
        OllamaApi.GenerateResponse response = ollamaApi.generate(new OllamaApi.GenerateRequest("deepseek-r1:1.5b", "武则天", false));

        log.info("response:{}",response);

    }

}

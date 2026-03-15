package io.jmeta.ui.showcase;

import io.jmeta.ui.engine.TemplateEngine;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;

@SpringBootApplication
public class JmetaUiShowcaseApplication {

    public static void main(String[] args) {
        SpringApplication.run(JmetaUiShowcaseApplication.class, args);
    }

}

@Controller
class ShowcaseController {

    @GetMapping("/")
    public void showcase(HttpServletResponse response) throws IOException {
        TemplateEngine engine = TemplateEngine.create();
        engine.render(new ShowcasePage(), new ShowcasePage.Props(), response.getOutputStream());
    }
}
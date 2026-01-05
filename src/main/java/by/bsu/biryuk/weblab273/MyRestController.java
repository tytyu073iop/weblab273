package by.bsu.biryuk.weblab273;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class MyRestController {
    @GetMapping("/accounts")
    public String getAccounts(@RequestParam String param) {
        return new String();
    }
    
}

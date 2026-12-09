package crmtheater.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/heartbeat")
public class HeartBeatController {

//@RequestAttribute(NeedAuthInterceptor.AUTHENTICATED_USER_ATTRIBUTE) UserEntity userEntity

    @GetMapping("/beat")
    public String heartbeat() {
        return null;
    }
}

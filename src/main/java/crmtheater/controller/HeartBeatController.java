package crmtheater.controller;

import crmtheater.attribute.NeedAuth;
import crmtheater.layer.domain.entity.UserEntity;
import crmtheater.security.NeedAuthInterceptor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/heartbeat")
public class HeartBeatController {

    @GetMapping("/beat")
    @NeedAuth
    public String heartbeat(
            @RequestAttribute(NeedAuthInterceptor.AUTHENTICATED_USER_ATTRIBUTE) UserEntity userEntity
    ) {
        System.out.println(userEntity.getEmail());
        return null;
    }
}

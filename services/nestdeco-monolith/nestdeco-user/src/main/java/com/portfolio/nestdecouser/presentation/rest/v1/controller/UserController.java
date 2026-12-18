package com.portfolio.nestdecouser.presentation.rest.v1.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/{version}/users", version = "v1")
public class UserController {
}

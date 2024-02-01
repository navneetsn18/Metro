package com.project.metro.dmrc.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;

@OpenAPIDefinition(info = @Info(contact = @Contact(name = "Navneet Singh Negi", email = "navneetsn18@gmail.com", url = "http://navneetsn18.codes/"), description = "OpenApi Documentation for the Bharat Metro Backend", title = "OpenApi Specification - Bharat Metro", version = "1.0", termsOfService = "Terms of Service"), servers = {@Server(description = "Local ENV", url = "http://localhost:8081" )})
public class OpenApiConfig {

}

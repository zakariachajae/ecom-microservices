package ecom.projectEcom;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class ClientInterfaceServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ClientInterfaceServiceApplication.class, args);
    }
}
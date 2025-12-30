package ecom.projectEcom.ClientInterfaceService.controller;

import ecom.projectEcom.ClientInterfaceService.client.OrderProxy;
import ecom.projectEcom.ClientInterfaceService.client.ProductProxy;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/client")
@RequiredArgsConstructor
public class ClientController {

    private final ProductProxy productProxy;
    private final OrderProxy orderProxy;

    @GetMapping("/dashboard/{orderId}")
    public Map<String, Object> getDashboard(@PathVariable Long orderId) {
        Map<String, Object> response = new HashMap<>();

        response.put("message", "Bienvenue sur votre interface client");
        response.put("availableProducts", productProxy.getAllProducts());
        response.put("yourLatestOrder", orderProxy.getOrderDetails(orderId));

        return response;
    }
}

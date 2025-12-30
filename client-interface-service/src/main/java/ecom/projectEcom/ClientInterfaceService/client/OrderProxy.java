package ecom.projectEcom.ClientInterfaceService.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "order-service")
public interface OrderProxy {
    @GetMapping("/api/orders/{id}")
    Object getOrderDetails(@PathVariable Long id);
}

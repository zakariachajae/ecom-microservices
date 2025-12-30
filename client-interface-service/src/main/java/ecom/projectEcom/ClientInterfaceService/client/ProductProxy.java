package ecom.projectEcom.ClientInterfaceService.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "product-service")
public interface ProductProxy {
    @GetMapping("/api/products")
    List<Object> getAllProducts();
}

package cl.duoc.app.clients;

import cl.duoc.app.model.InitTransaction;
import cl.duoc.app.model.InitTransactionResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@FeignClient(name = "svc-ventas-bs", url = "http://localhost:8181")
public interface IWebPayAmbFeignClient {

    @PostMapping("/bs/init-transaction")
    InitTransactionResponse initTransacion(@RequestBody InitTransaction initTransaction);

    @GetMapping("/bs/venta")
    List<Object> listarVentasBs();

    @GetMapping("/bs/venta/{id}")
    Object buscarVentaBs(@PathVariable("id") Long id);

    @PutMapping("/bs/venta")
    Object actualizarVentaBs(@RequestBody Object venta);

    @DeleteMapping("/bs/venta/{id}")
    boolean eliminarVentaBs(@PathVariable("id") Long id);

    @PostMapping("/bs/registro-ventas")
    Object guardarRegistroBs(@RequestBody Object registro);

    @GetMapping("/bs/registro-ventas")
    List<Object> listarRegistrosBs();

    @GetMapping("/bs/registro-ventas/{id}")
    Object buscarRegistroBs(@PathVariable("id") Long id);

    @DeleteMapping("/bs/registro-ventas/{id}")
    boolean eliminarRegistroBs(@PathVariable("id") Long id);
}
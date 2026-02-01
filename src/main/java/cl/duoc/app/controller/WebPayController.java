package cl.duoc.app.controller;

import cl.duoc.app.model.InitTransaction;
import cl.duoc.app.model.InitTransactionResponse;
import cl.duoc.app.services.WebPayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin("*")
public class WebPayController {

    @Autowired
    WebPayService webPayService;

    @PostMapping("/bff/init-transaction")
    public InitTransactionResponse initTransacion(@RequestBody InitTransaction initTransaction){
        return webPayService.initTransaction(initTransaction);
    }

    @GetMapping("/bff/venta")
    public List<Object> listarVentas() { return webPayService.listarVentas(); }

    @GetMapping("/bff/venta/{id}")
    public Object buscarVenta(@PathVariable Long id) { return webPayService.buscarVenta(id); }

    @PutMapping("/bff/venta")
    public Object actualizarVenta(@RequestBody Object venta) { return webPayService.actualizarVenta(venta); }

    @DeleteMapping("/bff/eliminar-venta/{id}")
    public boolean borrarVenta(@PathVariable Long id) { return webPayService.borrarVenta(id); }


    @PostMapping("/bff/registro-ventas")
    public Object guardarRegistro(@RequestBody Object registro) {
        return webPayService.guardarRegistro(registro);
    }

    @GetMapping("/bff/registro-ventas")
    public List<Object> listarRegistros() { return webPayService.listarRegistros(); }

    @GetMapping("/bff/registro-ventas/{id}")
    public Object buscarRegistro(@PathVariable Long id) { return webPayService.buscarRegistro(id); }

    @DeleteMapping("/bff/eliminar-registro/{id}")
    public boolean borrarRegistro(@PathVariable Long id) {
        return webPayService.borrarRegistro(id);
    }
}
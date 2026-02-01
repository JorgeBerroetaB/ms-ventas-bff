package cl.duoc.app.services;

import cl.duoc.app.clients.IWebPayAmbFeignClient;
import cl.duoc.app.model.InitTransaction;
import cl.duoc.app.model.InitTransactionResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WebPayService {

    @Autowired
    IWebPayAmbFeignClient iWebPayAmbFeignClient;

    public InitTransactionResponse initTransaction(InitTransaction initTransaction){
        return iWebPayAmbFeignClient.initTransacion(initTransaction);
    }

    // --- CRUD VENTA ---
    public List<Object> listarVentas() {
        return iWebPayAmbFeignClient.listarVentasBs();
    }
    public Object buscarVenta(Long id) {
        return iWebPayAmbFeignClient.buscarVentaBs(id);
    }
    public Object actualizarVenta(Object venta) {
        return iWebPayAmbFeignClient.actualizarVentaBs(venta);
    }
    public boolean borrarVenta(Long id) {
        return iWebPayAmbFeignClient.eliminarVentaBs(id);
    }

    // --- CRUD REGISTRO VENTAS ---
    public Object guardarRegistro(Object registro) {
        return iWebPayAmbFeignClient.guardarRegistroBs(registro);
    }
    public List<Object> listarRegistros() {
        return iWebPayAmbFeignClient.listarRegistrosBs();
    }
    public Object buscarRegistro(Long id) {
        return iWebPayAmbFeignClient.buscarRegistroBs(id);
    }
    public boolean borrarRegistro(Long id) {
        return iWebPayAmbFeignClient.eliminarRegistroBs(id);
    }
}
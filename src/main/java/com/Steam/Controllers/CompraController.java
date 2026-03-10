package com.Steam.Controllers;

import com.Steam.Domain.entities.Compra;
import com.Steam.Domain.entities.Player;
import com.Steam.Services.CompraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/compra")
public class CompraController {

    @Autowired
    private CompraService compraService;

    @PostMapping("/realizarCompra")
    public ResponseEntity<?> realizarCompra(@RequestBody Compra compra) {
        compraService.realizarCompra(compra);
        return ResponseEntity.ok("Compra realizada exitosamente");
    }

    @GetMapping("/{idPlayer}/verCompras")
    public ResponseEntity<List<Compra>> verCompras(@PathVariable Long idPlayer) {
        List<Compra> compras = compraService.verCompras(idPlayer);
        return ResponseEntity.ok(compras);
    }

}

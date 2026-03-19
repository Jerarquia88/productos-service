package com.shopsmart.productos_service.controller;

import com.shopsmart.productos_service.model.Producto;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private List<Producto> productos = new ArrayList<>(List.of(
            new Producto(1L, "Laptop", "Laptop gaming 16GB RAM", 899990),
            new Producto(2L, "Mouse", "Mouse inalámbrico", 19990),
            new Producto(3L, "Teclado", "Teclado mecánico RGB", 49990)
    ));

    @GetMapping
    public List<Producto> getProductos() {
        return productos;
    }

    @PostMapping
    public Producto agregarProducto(@RequestBody Producto producto) {
        producto.setId((long) (productos.size() + 1));
        productos.add(producto);
        return producto;
    }
}
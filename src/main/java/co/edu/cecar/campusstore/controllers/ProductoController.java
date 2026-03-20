package co.edu.cecar.campusstore.controllers;


import co.edu.cecar.campusstore.dtos.ProductoRequest;
import co.edu.cecar.campusstore.dtos.ProductoResponse;
import co.edu.cecar.campusstore.entities.Producto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RequestMapping("api/productos")
@RestController
public class ProductoController {

    private static final List<Producto> productos = new ArrayList<>();

    @GetMapping
    public ResponseEntity<String> listar(){

        return ResponseEntity.ok("Listar");
    }

    @PostMapping
    public ResponseEntity<ProductoResponse> crear(@RequestBody ProductoRequest dto){

        //DT0 -> Entidad
        Producto pdt = new Producto(dto.nombre(),dto.precio(),dto.stock());
        productos.add(pdt);

        //Entidad -> DTO
        ProductoResponse respuesta = new ProductoResponse("El producto "+pdt.getCodigo()+" fue creado de forma exitosa",pdt.getNombre(),pdt.getPrecio(),pdt.getStock(),pdt.getEstado());
        return ResponseEntity.created(URI.create("")).body(respuesta);
    }


    @GetMapping("{codigo}")
    public ResponseEntity<ProductoResponse> buscar(@PathVariable int codigo){

        var encontrado =  productos.stream().filter(p->p.getCodigo()==codigo).findFirst();

        if (encontrado.isPresent()){
            Producto pdt = encontrado.get();
            ProductoResponse respuesta = new ProductoResponse("Producto creado de forma exitosa",pdt.getNombre(),pdt.getPrecio(),pdt.getStock(),pdt.getEstado());

            return ResponseEntity.ok(respuesta);
        }

        return ResponseEntity.notFound().build();
    }



    @DeleteMapping
    public ResponseEntity<String> eliminar(){

        return ResponseEntity.noContent().build();
    }

}

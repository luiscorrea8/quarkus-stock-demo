package com.example.stock.resource;

import com.example.stock.dto.StockProductoResponse;
import com.example.stock.entity.Producto;
import com.example.stock.repository.ProductoRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;
import java.util.stream.Collectors;

@Path("/api/productos")
@Produces(MediaType.APPLICATION_JSON)
public class ProductoResource {

    @Inject
    ProductoRepository productoRepository;

    @GET
    public List<Producto> listarProductos() {
        return productoRepository.listAll();
    }

    @GET
    @Path("/{sku}/stock")
    public StockProductoResponse consultarStockPorSku(@PathParam("sku") String sku) {
        Producto producto = productoRepository.buscarPorSku(sku)
                .orElseThrow(() -> new NotFoundException("Producto con SKU '" + sku + "' no encontrado."));

        return new StockProductoResponse(producto.getSku(), producto.getNombre(), producto.getStock(), producto.getPrecio());
    }

    @GET
    @Path("/stock-bajo/{umbral}")
    public List<StockProductoResponse> listarStockBajo(@PathParam("umbral") Integer umbral) {
        List<Producto> productos = productoRepository.listarConStockMenorIgualA(umbral);

        return productos.stream()
                .map(p -> new StockProductoResponse(p.getSku(), p.getNombre(), p.getStock(), p.getPrecio()))
                .collect(Collectors.toList());
    }
    @GET
    @Path("/disponibles")
    public List<StockProductoResponse> listarProductosDisponibles() {
        List<Producto> productos = productoRepository.list("stock > 0");

        return productos.stream()
                .map(p -> new StockProductoResponse(p.getSku(), p.getNombre(), p.getStock(), p.getPrecio()))
                .collect(Collectors.toList());
    }
    @GET
    @Path("/agotados")
    public List<StockProductoResponse> listarProductosAgotados() {
        List<Producto> productos = productoRepository.list("stock = 0");

        return productos.stream()
                .map(p -> new StockProductoResponse(p.getSku(), p.getNombre(), p.getStock(), p.getPrecio()))
                .collect(Collectors.toList());
    }
}

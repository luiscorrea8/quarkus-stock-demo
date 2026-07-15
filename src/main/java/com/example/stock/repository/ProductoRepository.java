package com.example.stock.repository;

import com.example.stock.entity.Producto;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ProductoRepository implements PanacheRepository<Producto> {

    public Optional<Producto> buscarPorSku(String sku) {
        return find("sku", sku).firstResultOptional();
    }

    public List<Producto> listarConStockMenorIgualA(Integer umbral) {
        return list("stock <= ?1", umbral);
    }
}

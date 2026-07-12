package com.XP_Shop.Bloque_Producto;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.XP_Shop.Bloque_Producto.model.Categoria;
import com.XP_Shop.Bloque_Producto.model.Categorias;
import com.XP_Shop.Bloque_Producto.model.Imagen;
import com.XP_Shop.Bloque_Producto.model.Marca;
import com.XP_Shop.Bloque_Producto.model.Marcas;
import com.XP_Shop.Bloque_Producto.model.Producto;
import com.XP_Shop.Bloque_Producto.model.Productos;
import com.XP_Shop.Bloque_Producto.repository.CategoriaRepository;
import com.XP_Shop.Bloque_Producto.repository.CategoriasRepository;
import com.XP_Shop.Bloque_Producto.repository.ImagenRepository;
import com.XP_Shop.Bloque_Producto.repository.MarcaRepository;
import com.XP_Shop.Bloque_Producto.repository.MarcasRepository;
import com.XP_Shop.Bloque_Producto.repository.ProductoRepository;
import com.XP_Shop.Bloque_Producto.repository.ProductosRepository;

import net.datafaker.Faker;

@Profile("dev")
@Component
public class DataLoader implements CommandLineRunner{

    @Autowired
    private CategoriaRepository categoriaRepository;
    @Autowired
    private CategoriasRepository categoriasRepository;
    @Autowired
    private ImagenRepository imagenRepository;
    @Autowired 
    private MarcaRepository marcaRepository;
    @Autowired
    private MarcasRepository marcasRepository;
    @Autowired
    private ProductoRepository productoRepository;
    @Autowired
    private ProductosRepository productosRepository;

    @Override
    public void run(String... args) throws Exception{
    Faker faker = new Faker();

        for (int i = 0; i < 3; i++) {
            Categorias categorias = new Categorias();

            List<Categoria> categorias1 = new ArrayList<>();
            List<Producto> productos1 = new ArrayList<>();

            categorias.setCategoria(categorias1);
            categorias.setProducto(productos1);
            categorias = categoriasRepository.save(categorias);

            Categoria categoria = new Categoria();

            categoria.setNombreCategoria(faker.commerce().department());
            categoria.setCategorias(categorias);

            categoriaRepository.save(categoria);
        }

        for (int i = 0; i < 3; i++) {
            Categorias categorias = new Categorias();

            List<Categoria> categorias1 = new ArrayList<>();
            List<Producto> productos1 = new ArrayList<>();

            categorias.setCategoria(categorias1);
            categorias.setProducto(productos1);

            categoriasRepository.save(categorias);
        }

        List<Marcas> marcasGuardadas = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            Marcas marcas = new Marcas();

            List<Marca> marcas1 = new ArrayList<>();
            List<Producto> productos1 = new ArrayList<>();

            marcas.setMarcas(marcas1);
            marcas.setProductos(productos1);

            marcas = marcasRepository.save(marcas);
            marcasGuardadas.add(marcas);

            Marca marca = new Marca();

            marca.setNombreMarca(faker.commerce().brand());
            marca.setMarcas(marcas);

            marcaRepository.save(marca);
        }

        List<Categorias> categoriasGuardadas = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            Marcas marcas = new Marcas();

            List<Marca> marcas1 = new ArrayList<>();
            List<Producto> productos1 = new ArrayList<>();

            marcas.setMarcas(marcas1);
            marcas.setProductos(productos1);

            marcasRepository.save(marcas);

            Categorias categorias = new Categorias();
            List<Categoria> categorias1 = new ArrayList<>();
            List<Producto> productosCat = new ArrayList<>();
            categorias.setCategoria(categorias1);
            categorias.setProducto(productosCat);
            categorias = categoriasRepository.save(categorias);
            categoriasGuardadas.add(categorias);
        }

        List<Productos> productosGuardados = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            Productos productos = new Productos();
            List<Producto> productos1 = new ArrayList<>();
            productos.setProducto(productos1);
            productos.setId_detalleBoletas(6);
            productos = productosRepository.save(productos);
            productosGuardados.add(productos);
        }

        for (int i = 0; i < 3; i++) {
            Imagen imagen = new Imagen();
            Producto producto = new Producto();
            producto.setNombreProducto(faker.commerce().productName());
            producto.setPrecio(342859.0);
            producto.setDescripcionProducto(faker.famousLastWords().lastWords());
            producto.setStock(631);
            producto.setMarcas(marcasGuardadas.get(i));
            producto.setCategorias(categoriasGuardadas.get(i));
            producto.setProductos(productosGuardados.get(i));
            producto.setImagenes(new ArrayList<>());
            producto = productoRepository.save(producto);

            imagen.setNombreImagen(faker.animal().name());
            imagen.setProducto(producto);
            imagenRepository.save(imagen);
        }
    }
}

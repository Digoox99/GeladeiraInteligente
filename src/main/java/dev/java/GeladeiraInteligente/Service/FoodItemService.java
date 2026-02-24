package dev.java.GeladeiraInteligente.Service;

import dev.java.GeladeiraInteligente.Model.FoodItem;
import dev.java.GeladeiraInteligente.Repository.FoodItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class FoodItemService {

    private FoodItemRepository repository;

    public FoodItemService(FoodItemRepository repository) {
        this.repository = repository;
    }

    // LISTAR TODOS
    public List<FoodItem> listarTodos() {
        return repository.findAll();
    }

    // SALVAR (CRIAR)
    public FoodItem salvar(FoodItem foodItem) {
        return repository.save(foodItem);
    }

    // ATUALIZAR
    public FoodItem atualizar(Long id, FoodItem foodItemAtualizado) {
        if (repository.existsById(id)) {
            foodItemAtualizado.setId(id); // Garante que vai atualizar o ID correto
            return repository.save(foodItemAtualizado);
        }
        return null; // Retorna nulo para o Controller saber que não achou
    }

    // EXCLUIR
    public boolean excluir(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
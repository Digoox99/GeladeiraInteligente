import dev.java.GeladeiraInteligente.Model.FoodItem;

import dev.java.GeladeiraInteligente.Service.FoodItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodItemController {

    private FoodItemService service;

    public FoodItemController(FoodItemService foodItemService) {
        this.service = foodItemService;
    }


    // LISTAR
    @GetMapping("/listar")
    public ResponseEntity<List<FoodItem>> listar() {
        List<FoodItem> lista = service.listarTodos();
        return ResponseEntity.ok(lista);
    }

    // CRIAR
    @PostMapping("/criar")
    public ResponseEntity<FoodItem> criar(@RequestBody FoodItem foodItem) {
        FoodItem salvo = service.salvar(foodItem);
        return ResponseEntity.ok(salvo);
    }

    // ALTERAR
    @PutMapping("/alterar/{id}")
    public ResponseEntity<FoodItem> alterar(@PathVariable Long id, @RequestBody FoodItem foodItem) {
        FoodItem atualizado = service.atualizar(id, foodItem);
        if (atualizado != null) {
            return ResponseEntity.ok(atualizado);
        }
        return ResponseEntity.notFound().build();
    }

    // DELETAR
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean deletado = service.excluir(id);
        if (deletado) {
            return ResponseEntity.noContent().build(); // Retorna 204 No Content (sucesso sem corpo)
        }
        return ResponseEntity.notFound().build();
    }
}
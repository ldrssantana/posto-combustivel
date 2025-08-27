package com.leandro.posto_combustivel.controller;

import com.leandro.posto_combustivel.infrasctruture.entities.Abastecimento;
import com.leandro.posto_combustivel.infrasctruture.entities.TiposDeCombustivel;
import com.leandro.posto_combustivel.service.TiposDeCombustivelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tiposdeCombustivel")
public class TiposDeCombustivelController {
    private final TiposDeCombustivelService tiposDeCombustivelService;

    @PostMapping
    public ResponseEntity<Void> criar(@RequestBody TiposDeCombustivel tiposDeCombustivel) {

        tiposDeCombustivelService.criar(tiposDeCombustivel);
        return ResponseEntity.accepted().build();
    }

    @GetMapping
    public ResponseEntity<List<TiposDeCombustivel>> buscarTiposDeCombustivel() {
        return ResponseEntity.ok(tiposDeCombustivelService.buscarTipoCombustivel());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TiposDeCombustivel> buscarTiposDeCombustivelPorId(@PathVariable(name = "id") Integer id) {
        return ResponseEntity.ok(tiposDeCombustivelService.buscarTiposDeCombustivelPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTiposDeCombustivelPorid(@PathVariable(name = "id") Integer id) {
        tiposDeCombustivelService.deletarTipoDeCombustivel(id);
        return ResponseEntity.ok().build();

    }

    @PutMapping
    public ResponseEntity<Void> alterarTiposDeCombustivel(@RequestParam(name = "id") Integer id,
                                                          @RequestBody TiposDeCombustivel tiposDeCombustivel) {

        tiposDeCombustivelService.alterarTipoCombustivel(id, tiposDeCombustivel);
        return ResponseEntity.ok().build();
    }


}

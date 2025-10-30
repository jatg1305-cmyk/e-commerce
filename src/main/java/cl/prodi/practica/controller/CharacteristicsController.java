package cl.prodi.practica.controller;

import cl.prodi.practica.dto.CharacteristicsRequestDto;
import cl.prodi.practica.dto.CharacteristicsResponseDto;
import cl.prodi.practica.entity.CharacteristicsEntity;
import cl.prodi.practica.service.CharacteristicsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/characteristics")
@RequiredArgsConstructor
public class CharacteristicsController {

    private final CharacteristicsService characteristicsService;

    @PostMapping
    public ResponseEntity<CharacteristicsResponseDto> addCharacteristics
            (@RequestBody CharacteristicsRequestDto characteristicsRequestDto) {
        CharacteristicsResponseDto characteristicsResponseDto = characteristicsService.create(characteristicsRequestDto);
        return ResponseEntity.ok(characteristicsResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<CharacteristicsResponseDto>> getAllCharacteristics() {
        List<CharacteristicsResponseDto> characteristicsResponseDto= characteristicsService.fyndAll();
        return ResponseEntity.ok(characteristicsResponseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CharacteristicsResponseDto> getCharacteristicsById(@RequestParam Long id){
        CharacteristicsResponseDto characteristicsResponseDto = characteristicsService.getCharacteristicsById(id);
        return ResponseEntity.ok(characteristicsResponseDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CharacteristicsResponseDto> updateCharacteristics(
            @PathVariable Long id, @RequestBody CharacteristicsRequestDto characteristicsRequestDto){
        CharacteristicsResponseDto characteristicsupdated = characteristicsService.update(id, characteristicsRequestDto);
        return ResponseEntity.ok(characteristicsupdated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deleteCharacteristics(@PathVariable Long id){
        characteristicsService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}

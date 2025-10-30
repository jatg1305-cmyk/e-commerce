package cl.prodi.practica.service;

import cl.prodi.practica.dto.CharacteristicsRequestDto;
import cl.prodi.practica.dto.CharacteristicsResponseDto;
import cl.prodi.practica.entity.CharacteristicsEntity;
import cl.prodi.practica.mapper.CharacteristicMapper;
import cl.prodi.practica.repository.CharacteristicsEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CharacteristicsServiceImpl implements CharacteristicsService {

    private CharacteristicMapper characteristicMapper;
    private CharacteristicsEntityRepository characteristicsEntityRepository;

    @Override
    public CharacteristicsResponseDto create(CharacteristicsRequestDto characteristicsRequestDto) {
        CharacteristicsEntity characteristicsmapperd = characteristicMapper.mapToEntity(characteristicsRequestDto);
        CharacteristicsEntity characteristicsEntitysaved = characteristicsEntityRepository.save(characteristicsmapperd);
        return  characteristicMapper.mapToResponseDto(characteristicsEntitysaved);
    }

    @Override
    public CharacteristicsResponseDto getCharacteristicsById(Long id){
        Optional<CharacteristicsEntity> characteristicsEntityList = characteristicsEntityRepository.findById(id);
        return  characteristicMapper.mapToResponseDto(characteristicsEntityList.orElse(null));
    }

    public List<CharacteristicsResponseDto> fyndAll(){
        List<CharacteristicsEntity> characteristicsEntityList = characteristicsEntityRepository.findAll();
        return  characteristicMapper.mapToResponseDto(characteristicsEntityList);
    }

    @Override
    public CharacteristicsResponseDto update(Long id, CharacteristicsRequestDto characteristicsRequestDto) {
        CharacteristicsEntity characteristicsfounded= characteristicsEntityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not founded"));
        characteristicsfounded.setName(characteristicsRequestDto.getCharacteristics());
        CharacteristicsEntity characteristicsEntityUpdated = characteristicsEntityRepository.saveAndFlush(characteristicsfounded);
        return characteristicMapper.mapToResponseDto(characteristicsEntityUpdated);
    }

    @Override
    public void delete(Long id){
            characteristicsEntityRepository.deleteById(id);
    }

}

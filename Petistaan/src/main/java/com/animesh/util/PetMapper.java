package com.animesh.util;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.animesh.dto.DomesticPetDTO;
import com.animesh.dto.PetDTO;
import com.animesh.dto.WildPetDTO;
import com.animesh.entity.DomesticPet;
import com.animesh.entity.Pet;
import com.animesh.entity.WildPet;

@Mapper(componentModel = "spring")
public interface PetMapper {
	
	String UNSUPPORTED_PET_INSTANCE = "Unsupported pet instance: %s";

	default PetDTO petToPetDTO(Pet pet) {
		return switch (pet) {
		case DomesticPet domesticPet -> domesticPetToDomesticPetDTO(domesticPet);
		case WildPet wildPet -> wildPetToWildPetDTO(wildPet);
		default -> throw new IllegalArgumentException(String.format(UNSUPPORTED_PET_INSTANCE, pet.getClass()));
		};
	}

	@Mapping(source = "domesticPet.owner", target = "ownerDTO")
	@Mapping(target = "ownerDTO.petDTO", ignore = true)
	DomesticPetDTO domesticPetToDomesticPetDTO(DomesticPet domesticPet);

	@Mapping(source = "wildPet.owner", target = "ownerDTO")
	@Mapping(target = "ownerDTO.petDTO", ignore = true)
	WildPetDTO wildPetToWildPetDTO(WildPet wildPet);
	
}

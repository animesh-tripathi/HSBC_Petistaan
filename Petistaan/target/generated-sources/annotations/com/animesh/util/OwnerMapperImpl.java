package com.animesh.util;

import com.animesh.dto.DomesticPetDTO;
import com.animesh.dto.OwnerDTO;
import com.animesh.dto.WildPetDTO;
import com.animesh.entity.DomesticPet;
import com.animesh.entity.Owner;
import com.animesh.entity.WildPet;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-19T13:30:47+0530",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.43.0.v20250819-1513, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class OwnerMapperImpl implements OwnerMapper {

    @Override
    public Owner ownerDTOToOwner(OwnerDTO ownerDTO) {
        if ( ownerDTO == null ) {
            return null;
        }

        Owner owner = new Owner();

        owner.setPet( petDTOToPet( ownerDTO.getPetDTO() ) );
        owner.setCity( ownerDTO.getCity() );
        owner.setEmailId( ownerDTO.getEmailId() );
        owner.setFirstName( ownerDTO.getFirstName() );
        owner.setGender( ownerDTO.getGender() );
        owner.setLastName( ownerDTO.getLastName() );
        owner.setMobileNumber( ownerDTO.getMobileNumber() );
        owner.setState( ownerDTO.getState() );

        return owner;
    }

    @Override
    public DomesticPet domesticPetDTOToDomesticPet(DomesticPetDTO domesticPetDTO) {
        if ( domesticPetDTO == null ) {
            return null;
        }

        DomesticPet domesticPet = new DomesticPet();

        domesticPet.setGender( domesticPetDTO.getGender() );
        domesticPet.setName( domesticPetDTO.getName() );
        domesticPet.setType( domesticPetDTO.getType() );
        domesticPet.setBirthDate( domesticPetDTO.getBirthDate() );

        return domesticPet;
    }

    @Override
    public WildPet wildPetDTOToWildPet(WildPetDTO wildPetDTO) {
        if ( wildPetDTO == null ) {
            return null;
        }

        WildPet wildPet = new WildPet();

        wildPet.setGender( wildPetDTO.getGender() );
        wildPet.setName( wildPetDTO.getName() );
        wildPet.setType( wildPetDTO.getType() );
        wildPet.setBirthPlace( wildPetDTO.getBirthPlace() );

        return wildPet;
    }

    @Override
    public OwnerDTO ownerToOwnerDTO(Owner owner) {
        if ( owner == null ) {
            return null;
        }

        OwnerDTO.OwnerDTOBuilder ownerDTO = OwnerDTO.builder();

        ownerDTO.petDTO( petToPetDTO( owner.getPet() ) );
        ownerDTO.city( owner.getCity() );
        ownerDTO.emailId( owner.getEmailId() );
        ownerDTO.firstName( owner.getFirstName() );
        ownerDTO.gender( owner.getGender() );
        ownerDTO.id( owner.getId() );
        ownerDTO.lastName( owner.getLastName() );
        ownerDTO.mobileNumber( owner.getMobileNumber() );
        ownerDTO.state( owner.getState() );

        return ownerDTO.build();
    }

    @Override
    public DomesticPetDTO domesticPetToDomesticPetDTO(DomesticPet domesticPet) {
        if ( domesticPet == null ) {
            return null;
        }

        DomesticPetDTO.DomesticPetDTOBuilder domesticPetDTO = DomesticPetDTO.builder();

        domesticPetDTO.birthDate( domesticPet.getBirthDate() );
        domesticPetDTO.gender( domesticPet.getGender() );
        domesticPetDTO.id( domesticPet.getId() );
        domesticPetDTO.name( domesticPet.getName() );
        domesticPetDTO.type( domesticPet.getType() );

        return domesticPetDTO.build();
    }

    @Override
    public WildPetDTO wildPetToWildPetDTO(WildPet wildPet) {
        if ( wildPet == null ) {
            return null;
        }

        WildPetDTO.WildPetDTOBuilder wildPetDTO = WildPetDTO.builder();

        wildPetDTO.birthPlace( wildPet.getBirthPlace() );
        wildPetDTO.gender( wildPet.getGender() );
        wildPetDTO.id( wildPet.getId() );
        wildPetDTO.name( wildPet.getName() );
        wildPetDTO.type( wildPet.getType() );

        return wildPetDTO.build();
    }
}

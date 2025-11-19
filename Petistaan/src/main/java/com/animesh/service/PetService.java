package com.animesh.service;

import com.animesh.dto.PetDTO;
import com.animesh.exception.PetNotFoundException;

public interface PetService {
	
	PetDTO findPet(int petId) throws PetNotFoundException;
	
	Double findAverageAgeOfPet();
	
}

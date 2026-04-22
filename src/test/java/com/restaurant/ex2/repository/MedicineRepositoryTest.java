package com.restaurant.ex2.repository;

import com.restaurant.ex2.entity.Medicine;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class MedicineRepositoryTest {

    @Autowired
    private MedicineRepository medicineRepository;

    @Test
    void shouldSaveAndLoadMedicineByCode() {
        Medicine medicine = new Medicine("TH001", "Paracetamol", "vien");

        medicineRepository.save(medicine);

        Optional<Medicine> savedMedicine = medicineRepository.findById("TH001");

        assertThat(savedMedicine).isPresent();
        assertThat(savedMedicine.get().getMedicineName()).isEqualTo("Paracetamol");
        assertThat(savedMedicine.get().getUnit()).isEqualTo("vien");
    }
}

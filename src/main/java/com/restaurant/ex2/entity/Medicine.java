package com.restaurant.ex2.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "medicines")
public class Medicine {

    @Id
    @Column(name = "medicine_code", nullable = false, length = 50)
    private String medicineCode;

    @Column(name = "medicine_name", nullable = false, length = 255)
    private String medicineName;

    @Column(name = "unit", nullable = false, length = 100)
    private String unit;

    public Medicine() {
    }

    public Medicine(String medicineCode, String medicineName, String unit) {
        this.medicineCode = medicineCode;
        this.medicineName = medicineName;
        this.unit = unit;
    }

    public String getMedicineCode() {
        return medicineCode;
    }

    public void setMedicineCode(String medicineCode) {
        this.medicineCode = medicineCode;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}

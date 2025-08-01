package com.farhanhanif.xtramile_solutions_internship_test.infrastructure;

import com.farhanhanif.xtramile_solutions_internship_test.domain.model.Mahasiswa;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "mahasiswa")
@Data
public class JpaMahasiswa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int nim;
    @NotBlank
    private String namaDepan;
    private String namaBelakang;
    @Past
    private LocalDate tanggalLahir;

    public Mahasiswa toDomain() {
        return new Mahasiswa(
                nim,
                namaDepan,
                namaBelakang,
                tanggalLahir
        );
    }

    public static JpaMahasiswa fromDomain(Mahasiswa m) {
        JpaMahasiswa entity = new JpaMahasiswa();
        entity.setNim(m.getNim());
        entity.setNamaDepan(m.getNamaDepan());
        entity.setNamaBelakang(m.getNamaBelakang());
        entity.setTanggalLahir(m.getTanggalLahir());
        return entity;
    }
}
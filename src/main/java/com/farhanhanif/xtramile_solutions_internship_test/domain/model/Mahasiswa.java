package com.farhanhanif.xtramile_solutions_internship_test.domain.model;

import com.farhanhanif.xtramile_solutions_internship_test.domain.model.dto.MahasiswaDetailResponse;
import com.farhanhanif.xtramile_solutions_internship_test.domain.model.dto.MahasiswaRequest;
import com.farhanhanif.xtramile_solutions_internship_test.domain.model.dto.MahasiswaResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.Period;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mahasiswa {
    private int nim;
    private String namaDepan;
    private String namaBelakang;
    private LocalDate tanggalLahir;

    public String getNamaLengkap() {
        return !namaBelakang.isBlank() ? namaDepan + " " + namaBelakang : namaDepan;
    }
    public int getUsia() {
        return Period.between(tanggalLahir, LocalDate.now()).getYears();
    }

    public MahasiswaResponse toResponse() {
        String namaLengkap = getNamaLengkap();
        int usia = getUsia();
        return new MahasiswaResponse(nim, namaLengkap, usia);
    }

    public MahasiswaDetailResponse toDetailResponse() {
        return new MahasiswaDetailResponse(
                nim,
                namaDepan,
                namaBelakang,
                tanggalLahir
        );
    }

    public static Mahasiswa fromRequest(MahasiswaRequest request) {
        Mahasiswa m = new Mahasiswa();
        m.setNamaDepan(request.namaDepan());
        m.setNamaBelakang(request.namaBelakang());
        m.setTanggalLahir(request.tanggalLahir());
        return m;
    }
}
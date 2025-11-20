package com.example.examenpractico;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface EmpresaService {
    @GET("api/all")
    Call<List<Empresa>> getALLEmpresas();
}

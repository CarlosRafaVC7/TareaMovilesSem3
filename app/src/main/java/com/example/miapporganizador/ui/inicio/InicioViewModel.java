package com.example.miapporganizador.ui.inicio;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class InicioViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public InicioViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("Bienvenido a Mi App Organizador"); // TEXTO ACTUALIZADO
    }

    public LiveData<String> getText() {
        return mText;
    }
}
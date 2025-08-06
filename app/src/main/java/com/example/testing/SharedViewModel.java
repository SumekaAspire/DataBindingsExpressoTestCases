package com.example.testing;


import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModel;

public class SharedViewModel extends ViewModel {

    public final ObservableField<String> username = new ObservableField<>("");
    public final ObservableField<String> email = new ObservableField<>("");
}

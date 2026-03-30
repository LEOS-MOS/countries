package com.example.countries.ui.list;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.countries.data.model.Country;
import com.example.countries.data.repository.CountryRepository;

import java.util.List;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class CountryViewModel extends ViewModel {

    private final CountryRepository repository = new CountryRepository();
    private final CompositeDisposable disposables = new CompositeDisposable();

    private final MutableLiveData<List<Country>> countriesLiveData = new MutableLiveData<>();
    private final MutableLiveData<String> errorLiveData = new MutableLiveData<>();
    private final MutableLiveData<Boolean> loadingLiveData = new MutableLiveData<>();

    public LiveData<List<Country>> getCountries() {
        return countriesLiveData;
    }

    public LiveData<String> getError() {
        return errorLiveData;
    }

    public LiveData<Boolean> isLoading() {
        return loadingLiveData;
    }

    public void loadCountries() {
        loadingLiveData.setValue(true);

        Disposable disposable = repository.getAllCountries()
                .subscribe(
                        countries -> {
                            loadingLiveData.setValue(false);
                            countriesLiveData.setValue(countries);
                        },
                        throwable -> {
                            loadingLiveData.setValue(false);
                            errorLiveData.setValue(throwable.getMessage());
                        }
                );

        disposables.add(disposable);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        disposables.clear();
    }
}

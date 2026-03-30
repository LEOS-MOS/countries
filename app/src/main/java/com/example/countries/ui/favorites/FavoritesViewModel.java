package com.example.countries.ui.favorites;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.example.countries.data.db.CountryEntity;
import com.example.countries.data.repository.FavoritesRepository;

import java.util.List;

import io.reactivex.disposables.CompositeDisposable;

public class FavoritesViewModel extends AndroidViewModel {

    private final FavoritesRepository repository;
    private final CompositeDisposable disposables = new CompositeDisposable();

    public MutableLiveData<List<CountryEntity>> favorites = new MutableLiveData<>();

    public FavoritesViewModel(@NonNull Application application) {
        super(application);
        repository = new FavoritesRepository(application);
    }

    public void loadFavorites() {
        disposables.add(
                repository.getAll()
                        .subscribe(list -> favorites.setValue(list))
        );
    }

    public void add(CountryEntity entity) {
        disposables.add(
                repository.add(entity)
                        .andThen(repository.getAll())
                        .subscribe(list -> favorites.setValue(list))
        );
    }

    public void remove(CountryEntity entity) {
        disposables.add(
                repository.remove(entity)
                        .andThen(repository.getAll())
                        .subscribe(list -> favorites.setValue(list))
        );
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        disposables.clear();
    }
}

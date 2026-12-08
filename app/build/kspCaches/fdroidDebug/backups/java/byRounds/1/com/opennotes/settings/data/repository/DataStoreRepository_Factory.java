package com.opennotes.settings.data.repository;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class DataStoreRepository_Factory implements Factory<DataStoreRepository> {
  private final Provider<DataStore<Preferences>> dataStoreProvider;

  public DataStoreRepository_Factory(Provider<DataStore<Preferences>> dataStoreProvider) {
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public DataStoreRepository get() {
    return newInstance(dataStoreProvider.get());
  }

  public static DataStoreRepository_Factory create(
      Provider<DataStore<Preferences>> dataStoreProvider) {
    return new DataStoreRepository_Factory(dataStoreProvider);
  }

  public static DataStoreRepository newInstance(DataStore<Preferences> dataStore) {
    return new DataStoreRepository(dataStore);
  }
}

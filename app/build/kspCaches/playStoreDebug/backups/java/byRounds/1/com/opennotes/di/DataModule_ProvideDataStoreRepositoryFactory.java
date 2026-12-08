package com.opennotes.di;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import com.opennotes.settings.data.repository.DataStoreRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DataModule_ProvideDataStoreRepositoryFactory implements Factory<DataStoreRepository> {
  private final Provider<DataStore<Preferences>> dataStoreProvider;

  public DataModule_ProvideDataStoreRepositoryFactory(
      Provider<DataStore<Preferences>> dataStoreProvider) {
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public DataStoreRepository get() {
    return provideDataStoreRepository(dataStoreProvider.get());
  }

  public static DataModule_ProvideDataStoreRepositoryFactory create(
      Provider<DataStore<Preferences>> dataStoreProvider) {
    return new DataModule_ProvideDataStoreRepositoryFactory(dataStoreProvider);
  }

  public static DataStoreRepository provideDataStoreRepository(DataStore<Preferences> dataStore) {
    return Preconditions.checkNotNullFromProvides(DataModule.INSTANCE.provideDataStoreRepository(dataStore));
  }
}

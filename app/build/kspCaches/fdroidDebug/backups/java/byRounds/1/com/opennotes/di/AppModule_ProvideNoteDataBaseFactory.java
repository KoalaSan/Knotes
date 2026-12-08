package com.opennotes.di;

import android.app.Application;
import com.opennotes.notes.data.datasource.NoteDatabase;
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
public final class AppModule_ProvideNoteDataBaseFactory implements Factory<NoteDatabase> {
  private final Provider<Application> appProvider;

  public AppModule_ProvideNoteDataBaseFactory(Provider<Application> appProvider) {
    this.appProvider = appProvider;
  }

  @Override
  public NoteDatabase get() {
    return provideNoteDataBase(appProvider.get());
  }

  public static AppModule_ProvideNoteDataBaseFactory create(Provider<Application> appProvider) {
    return new AppModule_ProvideNoteDataBaseFactory(appProvider);
  }

  public static NoteDatabase provideNoteDataBase(Application app) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideNoteDataBase(app));
  }
}

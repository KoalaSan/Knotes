package com.opennotes.di;

import com.opennotes.notes.data.repository.FileHandler;
import com.opennotes.notes.data.repository.JsonHandler;
import com.opennotes.notes.domain.repository.NoteRepository;
import com.opennotes.notes.domain.usecase.NoteUseCases;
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
public final class AppModule_ProvideNoteUseCaseIdFactory implements Factory<NoteUseCases> {
  private final Provider<NoteRepository> repositoryProvider;

  private final Provider<JsonHandler> jsonHandlerProvider;

  private final Provider<FileHandler> fileHandlerProvider;

  public AppModule_ProvideNoteUseCaseIdFactory(Provider<NoteRepository> repositoryProvider,
      Provider<JsonHandler> jsonHandlerProvider, Provider<FileHandler> fileHandlerProvider) {
    this.repositoryProvider = repositoryProvider;
    this.jsonHandlerProvider = jsonHandlerProvider;
    this.fileHandlerProvider = fileHandlerProvider;
  }

  @Override
  public NoteUseCases get() {
    return provideNoteUseCaseId(repositoryProvider.get(), jsonHandlerProvider.get(), fileHandlerProvider.get());
  }

  public static AppModule_ProvideNoteUseCaseIdFactory create(
      Provider<NoteRepository> repositoryProvider, Provider<JsonHandler> jsonHandlerProvider,
      Provider<FileHandler> fileHandlerProvider) {
    return new AppModule_ProvideNoteUseCaseIdFactory(repositoryProvider, jsonHandlerProvider, fileHandlerProvider);
  }

  public static NoteUseCases provideNoteUseCaseId(NoteRepository repository,
      JsonHandler jsonHandler, FileHandler fileHandler) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideNoteUseCaseId(repository, jsonHandler, fileHandler));
  }
}

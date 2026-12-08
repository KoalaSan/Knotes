package com.opennotes.notes.presentation.addEditNote;

import android.app.Application;
import androidx.lifecycle.SavedStateHandle;
import com.opennotes.notes.data.repository.FileHandler;
import com.opennotes.notes.domain.usecase.NoteUseCases;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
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
public final class AddEditNoteViewModel_Factory implements Factory<AddEditNoteViewModel> {
  private final Provider<NoteUseCases> noteUseCasesProvider;

  private final Provider<FileHandler> fileHandlerProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<Application> applicationProvider;

  public AddEditNoteViewModel_Factory(Provider<NoteUseCases> noteUseCasesProvider,
      Provider<FileHandler> fileHandlerProvider,
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<Application> applicationProvider) {
    this.noteUseCasesProvider = noteUseCasesProvider;
    this.fileHandlerProvider = fileHandlerProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.applicationProvider = applicationProvider;
  }

  @Override
  public AddEditNoteViewModel get() {
    return newInstance(noteUseCasesProvider.get(), fileHandlerProvider.get(), savedStateHandleProvider.get(), applicationProvider.get());
  }

  public static AddEditNoteViewModel_Factory create(Provider<NoteUseCases> noteUseCasesProvider,
      Provider<FileHandler> fileHandlerProvider,
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<Application> applicationProvider) {
    return new AddEditNoteViewModel_Factory(noteUseCasesProvider, fileHandlerProvider, savedStateHandleProvider, applicationProvider);
  }

  public static AddEditNoteViewModel newInstance(NoteUseCases noteUseCases, FileHandler fileHandler,
      SavedStateHandle savedStateHandle, Application application) {
    return new AddEditNoteViewModel(noteUseCases, fileHandler, savedStateHandle, application);
  }
}

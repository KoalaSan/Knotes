package com.opennotes.notes.presentation.notes;

import androidx.lifecycle.SavedStateHandle;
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
public final class NotesViewModel_Factory implements Factory<NotesViewModel> {
  private final Provider<NoteUseCases> noteUseCasesProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public NotesViewModel_Factory(Provider<NoteUseCases> noteUseCasesProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.noteUseCasesProvider = noteUseCasesProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public NotesViewModel get() {
    return newInstance(noteUseCasesProvider.get(), savedStateHandleProvider.get());
  }

  public static NotesViewModel_Factory create(Provider<NoteUseCases> noteUseCasesProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new NotesViewModel_Factory(noteUseCasesProvider, savedStateHandleProvider);
  }

  public static NotesViewModel newInstance(NoteUseCases noteUseCases,
      SavedStateHandle savedStateHandle) {
    return new NotesViewModel(noteUseCases, savedStateHandle);
  }
}

package com.opennotes.widget;

import com.opennotes.notes.domain.usecase.NoteUseCases;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;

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
public final class NotesWidgetConfigActivity_MembersInjector implements MembersInjector<NotesWidgetConfigActivity> {
  private final Provider<NoteUseCases> noteUseCasesProvider;

  public NotesWidgetConfigActivity_MembersInjector(Provider<NoteUseCases> noteUseCasesProvider) {
    this.noteUseCasesProvider = noteUseCasesProvider;
  }

  public static MembersInjector<NotesWidgetConfigActivity> create(
      Provider<NoteUseCases> noteUseCasesProvider) {
    return new NotesWidgetConfigActivity_MembersInjector(noteUseCasesProvider);
  }

  @Override
  public void injectMembers(NotesWidgetConfigActivity instance) {
    injectNoteUseCases(instance, noteUseCasesProvider.get());
  }

  @InjectedFieldSignature("com.opennotes.widget.NotesWidgetConfigActivity.noteUseCases")
  public static void injectNoteUseCases(NotesWidgetConfigActivity instance,
      NoteUseCases noteUseCases) {
    instance.noteUseCases = noteUseCases;
  }
}

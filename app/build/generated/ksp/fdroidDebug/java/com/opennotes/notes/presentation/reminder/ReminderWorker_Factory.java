package com.opennotes.notes.presentation.reminder;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.opennotes.notes.domain.usecase.NoteUseCases;
import dagger.internal.DaggerGenerated;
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
public final class ReminderWorker_Factory {
  private final Provider<NoteUseCases> noteUseCasesProvider;

  public ReminderWorker_Factory(Provider<NoteUseCases> noteUseCasesProvider) {
    this.noteUseCasesProvider = noteUseCasesProvider;
  }

  public ReminderWorker get(Context context, WorkerParameters workerParams) {
    return newInstance(context, workerParams, noteUseCasesProvider.get());
  }

  public static ReminderWorker_Factory create(Provider<NoteUseCases> noteUseCasesProvider) {
    return new ReminderWorker_Factory(noteUseCasesProvider);
  }

  public static ReminderWorker newInstance(Context context, WorkerParameters workerParams,
      NoteUseCases noteUseCases) {
    return new ReminderWorker(context, workerParams, noteUseCases);
  }
}

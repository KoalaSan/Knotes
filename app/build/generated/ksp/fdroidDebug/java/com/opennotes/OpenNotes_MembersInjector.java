package com.opennotes;

import androidx.hilt.work.HiltWorkerFactory;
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
public final class OpenNotes_MembersInjector implements MembersInjector<OpenNotes> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public OpenNotes_MembersInjector(Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<OpenNotes> create(
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new OpenNotes_MembersInjector(workerFactoryProvider);
  }

  @Override
  public void injectMembers(OpenNotes instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("com.opennotes.OpenNotes.workerFactory")
  public static void injectWorkerFactory(OpenNotes instance, HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}

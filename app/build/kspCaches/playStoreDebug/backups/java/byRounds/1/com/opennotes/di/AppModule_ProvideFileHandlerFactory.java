package com.opennotes.di;

import android.app.Application;
import com.opennotes.notes.data.repository.FileHandler;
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
public final class AppModule_ProvideFileHandlerFactory implements Factory<FileHandler> {
  private final Provider<Application> appProvider;

  public AppModule_ProvideFileHandlerFactory(Provider<Application> appProvider) {
    this.appProvider = appProvider;
  }

  @Override
  public FileHandler get() {
    return provideFileHandler(appProvider.get());
  }

  public static AppModule_ProvideFileHandlerFactory create(Provider<Application> appProvider) {
    return new AppModule_ProvideFileHandlerFactory(appProvider);
  }

  public static FileHandler provideFileHandler(Application app) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideFileHandler(app));
  }
}

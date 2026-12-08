package com.opennotes.di;

import com.opennotes.notes.data.repository.JsonHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideJsonHandlerFactory implements Factory<JsonHandler> {
  @Override
  public JsonHandler get() {
    return provideJsonHandler();
  }

  public static AppModule_ProvideJsonHandlerFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static JsonHandler provideJsonHandler() {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideJsonHandler());
  }

  private static final class InstanceHolder {
    static final AppModule_ProvideJsonHandlerFactory INSTANCE = new AppModule_ProvideJsonHandlerFactory();
  }
}

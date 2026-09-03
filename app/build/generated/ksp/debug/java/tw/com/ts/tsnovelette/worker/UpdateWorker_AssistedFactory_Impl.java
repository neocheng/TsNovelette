package tw.com.ts.tsnovelette.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;
import dagger.internal.InstanceFactory;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class UpdateWorker_AssistedFactory_Impl implements UpdateWorker_AssistedFactory {
  private final UpdateWorker_Factory delegateFactory;

  UpdateWorker_AssistedFactory_Impl(UpdateWorker_Factory delegateFactory) {
    this.delegateFactory = delegateFactory;
  }

  @Override
  public UpdateWorker create(Context p0, WorkerParameters p1) {
    return delegateFactory.get(p0, p1);
  }

  public static Provider<UpdateWorker_AssistedFactory> create(
      UpdateWorker_Factory delegateFactory) {
    return InstanceFactory.create(new UpdateWorker_AssistedFactory_Impl(delegateFactory));
  }

  public static dagger.internal.Provider<UpdateWorker_AssistedFactory> createFactoryProvider(
      UpdateWorker_Factory delegateFactory) {
    return InstanceFactory.create(new UpdateWorker_AssistedFactory_Impl(delegateFactory));
  }
}

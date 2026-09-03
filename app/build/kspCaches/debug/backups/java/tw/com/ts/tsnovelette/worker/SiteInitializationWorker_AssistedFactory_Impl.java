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
public final class SiteInitializationWorker_AssistedFactory_Impl implements SiteInitializationWorker_AssistedFactory {
  private final SiteInitializationWorker_Factory delegateFactory;

  SiteInitializationWorker_AssistedFactory_Impl(SiteInitializationWorker_Factory delegateFactory) {
    this.delegateFactory = delegateFactory;
  }

  @Override
  public SiteInitializationWorker create(Context p0, WorkerParameters p1) {
    return delegateFactory.get(p0, p1);
  }

  public static Provider<SiteInitializationWorker_AssistedFactory> create(
      SiteInitializationWorker_Factory delegateFactory) {
    return InstanceFactory.create(new SiteInitializationWorker_AssistedFactory_Impl(delegateFactory));
  }

  public static dagger.internal.Provider<SiteInitializationWorker_AssistedFactory> createFactoryProvider(
      SiteInitializationWorker_Factory delegateFactory) {
    return InstanceFactory.create(new SiteInitializationWorker_AssistedFactory_Impl(delegateFactory));
  }
}

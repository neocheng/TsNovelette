package tw.com.ts.tsnovelette.worker;

import androidx.hilt.work.WorkerAssistedFactory;
import androidx.work.ListenableWorker;
import dagger.Binds;
import dagger.Module;
import dagger.hilt.InstallIn;
import dagger.hilt.codegen.OriginatingElement;
import dagger.hilt.components.SingletonComponent;
import dagger.multibindings.IntoMap;
import dagger.multibindings.StringKey;
import javax.annotation.processing.Generated;

@Generated("androidx.hilt.AndroidXHiltProcessor")
@Module
@InstallIn(SingletonComponent.class)
@OriginatingElement(
    topLevelClass = SiteInitializationWorker.class
)
public interface SiteInitializationWorker_HiltModule {
  @Binds
  @IntoMap
  @StringKey("tw.com.ts.tsnovelette.worker.SiteInitializationWorker")
  WorkerAssistedFactory<? extends ListenableWorker> bind(
      SiteInitializationWorker_AssistedFactory factory);
}

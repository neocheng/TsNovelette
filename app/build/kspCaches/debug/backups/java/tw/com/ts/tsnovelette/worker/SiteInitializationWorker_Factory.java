package tw.com.ts.tsnovelette.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import tw.com.ts.tsnovelette.domain.NovelSiteRepository;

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
public final class SiteInitializationWorker_Factory {
  private final Provider<NovelSiteRepository> repositoryProvider;

  private SiteInitializationWorker_Factory(Provider<NovelSiteRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  public SiteInitializationWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params, repositoryProvider.get());
  }

  public static SiteInitializationWorker_Factory create(
      Provider<NovelSiteRepository> repositoryProvider) {
    return new SiteInitializationWorker_Factory(repositoryProvider);
  }

  public static SiteInitializationWorker newInstance(Context context, WorkerParameters params,
      NovelSiteRepository repository) {
    return new SiteInitializationWorker(context, params, repository);
  }
}

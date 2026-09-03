package tw.com.ts.tsnovelette.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import tw.com.ts.tsnovelette.domain.NovelRepository;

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
public final class UpdateWorker_Factory {
  private final Provider<NovelRepository> repositoryProvider;

  private UpdateWorker_Factory(Provider<NovelRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  public UpdateWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params, repositoryProvider.get());
  }

  public static UpdateWorker_Factory create(Provider<NovelRepository> repositoryProvider) {
    return new UpdateWorker_Factory(repositoryProvider);
  }

  public static UpdateWorker newInstance(Context context, WorkerParameters params,
      NovelRepository repository) {
    return new UpdateWorker(context, params, repository);
  }
}

package tw.com.ts.tsnovelette.domain;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class SearchNovelsUseCase_Factory implements Factory<SearchNovelsUseCase> {
  private final Provider<NovelRepository> repositoryProvider;

  private SearchNovelsUseCase_Factory(Provider<NovelRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public SearchNovelsUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static SearchNovelsUseCase_Factory create(Provider<NovelRepository> repositoryProvider) {
    return new SearchNovelsUseCase_Factory(repositoryProvider);
  }

  public static SearchNovelsUseCase newInstance(NovelRepository repository) {
    return new SearchNovelsUseCase(repository);
  }
}

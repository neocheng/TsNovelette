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
public final class SearchByAuthorUseCase_Factory implements Factory<SearchByAuthorUseCase> {
  private final Provider<NovelRepository> repositoryProvider;

  private SearchByAuthorUseCase_Factory(Provider<NovelRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public SearchByAuthorUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static SearchByAuthorUseCase_Factory create(Provider<NovelRepository> repositoryProvider) {
    return new SearchByAuthorUseCase_Factory(repositoryProvider);
  }

  public static SearchByAuthorUseCase newInstance(NovelRepository repository) {
    return new SearchByAuthorUseCase(repository);
  }
}

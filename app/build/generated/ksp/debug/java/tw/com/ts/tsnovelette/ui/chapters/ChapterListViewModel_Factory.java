package tw.com.ts.tsnovelette.ui.chapters;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class ChapterListViewModel_Factory implements Factory<ChapterListViewModel> {
  private final Provider<NovelRepository> repositoryProvider;

  private ChapterListViewModel_Factory(Provider<NovelRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ChapterListViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static ChapterListViewModel_Factory create(Provider<NovelRepository> repositoryProvider) {
    return new ChapterListViewModel_Factory(repositoryProvider);
  }

  public static ChapterListViewModel newInstance(NovelRepository repository) {
    return new ChapterListViewModel(repository);
  }
}

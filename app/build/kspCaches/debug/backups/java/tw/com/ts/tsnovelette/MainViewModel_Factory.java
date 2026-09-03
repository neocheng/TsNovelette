package tw.com.ts.tsnovelette;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class MainViewModel_Factory implements Factory<MainViewModel> {
  private final Provider<NovelSiteRepository> novelSiteRepositoryProvider;

  private MainViewModel_Factory(Provider<NovelSiteRepository> novelSiteRepositoryProvider) {
    this.novelSiteRepositoryProvider = novelSiteRepositoryProvider;
  }

  @Override
  public MainViewModel get() {
    return newInstance(novelSiteRepositoryProvider.get());
  }

  public static MainViewModel_Factory create(
      Provider<NovelSiteRepository> novelSiteRepositoryProvider) {
    return new MainViewModel_Factory(novelSiteRepositoryProvider);
  }

  public static MainViewModel newInstance(NovelSiteRepository novelSiteRepository) {
    return new MainViewModel(novelSiteRepository);
  }
}

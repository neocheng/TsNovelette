package tw.com.ts.tsnovelette.ui.search;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import tw.com.ts.tsnovelette.data.CloudflareSolver;
import tw.com.ts.tsnovelette.data.RemoteDataSource;
import tw.com.ts.tsnovelette.domain.NovelRepository;
import tw.com.ts.tsnovelette.domain.NovelSiteRepository;
import tw.com.ts.tsnovelette.domain.UserPreferencesRepository;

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
public final class SearchViewModel_Factory implements Factory<SearchViewModel> {
  private final Provider<RemoteDataSource> remoteDataSourceProvider;

  private final Provider<NovelSiteRepository> novelSiteRepositoryProvider;

  private final Provider<NovelRepository> repositoryProvider;

  private final Provider<CloudflareSolver> cloudflareSolverProvider;

  private final Provider<UserPreferencesRepository> userPrefsProvider;

  private SearchViewModel_Factory(Provider<RemoteDataSource> remoteDataSourceProvider,
      Provider<NovelSiteRepository> novelSiteRepositoryProvider,
      Provider<NovelRepository> repositoryProvider,
      Provider<CloudflareSolver> cloudflareSolverProvider,
      Provider<UserPreferencesRepository> userPrefsProvider) {
    this.remoteDataSourceProvider = remoteDataSourceProvider;
    this.novelSiteRepositoryProvider = novelSiteRepositoryProvider;
    this.repositoryProvider = repositoryProvider;
    this.cloudflareSolverProvider = cloudflareSolverProvider;
    this.userPrefsProvider = userPrefsProvider;
  }

  @Override
  public SearchViewModel get() {
    return newInstance(remoteDataSourceProvider.get(), novelSiteRepositoryProvider.get(), repositoryProvider.get(), cloudflareSolverProvider.get(), userPrefsProvider.get());
  }

  public static SearchViewModel_Factory create(Provider<RemoteDataSource> remoteDataSourceProvider,
      Provider<NovelSiteRepository> novelSiteRepositoryProvider,
      Provider<NovelRepository> repositoryProvider,
      Provider<CloudflareSolver> cloudflareSolverProvider,
      Provider<UserPreferencesRepository> userPrefsProvider) {
    return new SearchViewModel_Factory(remoteDataSourceProvider, novelSiteRepositoryProvider, repositoryProvider, cloudflareSolverProvider, userPrefsProvider);
  }

  public static SearchViewModel newInstance(RemoteDataSource remoteDataSource,
      NovelSiteRepository novelSiteRepository, NovelRepository repository,
      CloudflareSolver cloudflareSolver, UserPreferencesRepository userPrefs) {
    return new SearchViewModel(remoteDataSource, novelSiteRepository, repository, cloudflareSolver, userPrefs);
  }
}

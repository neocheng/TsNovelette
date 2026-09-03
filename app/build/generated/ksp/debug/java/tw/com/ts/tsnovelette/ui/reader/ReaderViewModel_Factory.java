package tw.com.ts.tsnovelette.ui.reader;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import tw.com.ts.tsnovelette.data.RemoteDataSource;
import tw.com.ts.tsnovelette.domain.NovelRepository;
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
public final class ReaderViewModel_Factory implements Factory<ReaderViewModel> {
  private final Provider<NovelRepository> repositoryProvider;

  private final Provider<UserPreferencesRepository> userPrefsProvider;

  private final Provider<RemoteDataSource> remoteDataSourceProvider;

  private ReaderViewModel_Factory(Provider<NovelRepository> repositoryProvider,
      Provider<UserPreferencesRepository> userPrefsProvider,
      Provider<RemoteDataSource> remoteDataSourceProvider) {
    this.repositoryProvider = repositoryProvider;
    this.userPrefsProvider = userPrefsProvider;
    this.remoteDataSourceProvider = remoteDataSourceProvider;
  }

  @Override
  public ReaderViewModel get() {
    return newInstance(repositoryProvider.get(), userPrefsProvider.get(), remoteDataSourceProvider.get());
  }

  public static ReaderViewModel_Factory create(Provider<NovelRepository> repositoryProvider,
      Provider<UserPreferencesRepository> userPrefsProvider,
      Provider<RemoteDataSource> remoteDataSourceProvider) {
    return new ReaderViewModel_Factory(repositoryProvider, userPrefsProvider, remoteDataSourceProvider);
  }

  public static ReaderViewModel newInstance(NovelRepository repository,
      UserPreferencesRepository userPrefs, RemoteDataSource remoteDataSource) {
    return new ReaderViewModel(repository, userPrefs, remoteDataSource);
  }
}

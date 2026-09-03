package tw.com.ts.tsnovelette.ui.sites;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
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
public final class SiteManagementViewModel_Factory implements Factory<SiteManagementViewModel> {
  private final Provider<NovelSiteRepository> repositoryProvider;

  private final Provider<UserPreferencesRepository> userPrefsProvider;

  private SiteManagementViewModel_Factory(Provider<NovelSiteRepository> repositoryProvider,
      Provider<UserPreferencesRepository> userPrefsProvider) {
    this.repositoryProvider = repositoryProvider;
    this.userPrefsProvider = userPrefsProvider;
  }

  @Override
  public SiteManagementViewModel get() {
    return newInstance(repositoryProvider.get(), userPrefsProvider.get());
  }

  public static SiteManagementViewModel_Factory create(
      Provider<NovelSiteRepository> repositoryProvider,
      Provider<UserPreferencesRepository> userPrefsProvider) {
    return new SiteManagementViewModel_Factory(repositoryProvider, userPrefsProvider);
  }

  public static SiteManagementViewModel newInstance(NovelSiteRepository repository,
      UserPreferencesRepository userPrefs) {
    return new SiteManagementViewModel(repository, userPrefs);
  }
}

package tw.com.ts.tsnovelette.data;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import tw.com.ts.tsnovelette.data.local.NovelSiteDao;

@ScopeMetadata("javax.inject.Singleton")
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
public final class RemoteDataSource_Factory implements Factory<RemoteDataSource> {
  private final Provider<SecurityFilter> securityFilterProvider;

  private final Provider<NovelSiteDao> novelSiteDaoProvider;

  private final Provider<CloudflareSolver> cloudflareSolverProvider;

  private RemoteDataSource_Factory(Provider<SecurityFilter> securityFilterProvider,
      Provider<NovelSiteDao> novelSiteDaoProvider,
      Provider<CloudflareSolver> cloudflareSolverProvider) {
    this.securityFilterProvider = securityFilterProvider;
    this.novelSiteDaoProvider = novelSiteDaoProvider;
    this.cloudflareSolverProvider = cloudflareSolverProvider;
  }

  @Override
  public RemoteDataSource get() {
    return newInstance(securityFilterProvider.get(), novelSiteDaoProvider.get(), cloudflareSolverProvider.get());
  }

  public static RemoteDataSource_Factory create(Provider<SecurityFilter> securityFilterProvider,
      Provider<NovelSiteDao> novelSiteDaoProvider,
      Provider<CloudflareSolver> cloudflareSolverProvider) {
    return new RemoteDataSource_Factory(securityFilterProvider, novelSiteDaoProvider, cloudflareSolverProvider);
  }

  public static RemoteDataSource newInstance(SecurityFilter securityFilter,
      NovelSiteDao novelSiteDao, CloudflareSolver cloudflareSolver) {
    return new RemoteDataSource(securityFilter, novelSiteDao, cloudflareSolver);
  }
}

package tw.com.ts.tsnovelette.data;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import tw.com.ts.tsnovelette.data.local.NovelSiteDao;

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
public final class NovelSiteRepositoryImpl_Factory implements Factory<NovelSiteRepositoryImpl> {
  private final Provider<NovelSiteDao> novelSiteDaoProvider;

  private NovelSiteRepositoryImpl_Factory(Provider<NovelSiteDao> novelSiteDaoProvider) {
    this.novelSiteDaoProvider = novelSiteDaoProvider;
  }

  @Override
  public NovelSiteRepositoryImpl get() {
    return newInstance(novelSiteDaoProvider.get());
  }

  public static NovelSiteRepositoryImpl_Factory create(
      Provider<NovelSiteDao> novelSiteDaoProvider) {
    return new NovelSiteRepositoryImpl_Factory(novelSiteDaoProvider);
  }

  public static NovelSiteRepositoryImpl newInstance(NovelSiteDao novelSiteDao) {
    return new NovelSiteRepositoryImpl(novelSiteDao);
  }
}

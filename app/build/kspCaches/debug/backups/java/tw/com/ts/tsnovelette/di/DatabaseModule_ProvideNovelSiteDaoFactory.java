package tw.com.ts.tsnovelette.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import tw.com.ts.tsnovelette.data.local.NovelDatabase;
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
public final class DatabaseModule_ProvideNovelSiteDaoFactory implements Factory<NovelSiteDao> {
  private final Provider<NovelDatabase> databaseProvider;

  private DatabaseModule_ProvideNovelSiteDaoFactory(Provider<NovelDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public NovelSiteDao get() {
    return provideNovelSiteDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideNovelSiteDaoFactory create(
      Provider<NovelDatabase> databaseProvider) {
    return new DatabaseModule_ProvideNovelSiteDaoFactory(databaseProvider);
  }

  public static NovelSiteDao provideNovelSiteDao(NovelDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideNovelSiteDao(database));
  }
}

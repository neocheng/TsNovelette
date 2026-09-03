package tw.com.ts.tsnovelette.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import tw.com.ts.tsnovelette.data.local.NovelDao;
import tw.com.ts.tsnovelette.data.local.NovelDatabase;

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
public final class DatabaseModule_ProvideNovelDaoFactory implements Factory<NovelDao> {
  private final Provider<NovelDatabase> databaseProvider;

  private DatabaseModule_ProvideNovelDaoFactory(Provider<NovelDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public NovelDao get() {
    return provideNovelDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideNovelDaoFactory create(
      Provider<NovelDatabase> databaseProvider) {
    return new DatabaseModule_ProvideNovelDaoFactory(databaseProvider);
  }

  public static NovelDao provideNovelDao(NovelDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideNovelDao(database));
  }
}

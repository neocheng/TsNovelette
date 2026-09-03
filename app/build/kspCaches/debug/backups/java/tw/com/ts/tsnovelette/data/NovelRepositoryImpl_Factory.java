package tw.com.ts.tsnovelette.data;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import tw.com.ts.tsnovelette.data.local.NovelDao;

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
public final class NovelRepositoryImpl_Factory implements Factory<NovelRepositoryImpl> {
  private final Provider<RemoteDataSource> remoteDataSourceProvider;

  private final Provider<NovelDao> novelDaoProvider;

  private NovelRepositoryImpl_Factory(Provider<RemoteDataSource> remoteDataSourceProvider,
      Provider<NovelDao> novelDaoProvider) {
    this.remoteDataSourceProvider = remoteDataSourceProvider;
    this.novelDaoProvider = novelDaoProvider;
  }

  @Override
  public NovelRepositoryImpl get() {
    return newInstance(remoteDataSourceProvider.get(), novelDaoProvider.get());
  }

  public static NovelRepositoryImpl_Factory create(
      Provider<RemoteDataSource> remoteDataSourceProvider, Provider<NovelDao> novelDaoProvider) {
    return new NovelRepositoryImpl_Factory(remoteDataSourceProvider, novelDaoProvider);
  }

  public static NovelRepositoryImpl newInstance(RemoteDataSource remoteDataSource,
      NovelDao novelDao) {
    return new NovelRepositoryImpl(remoteDataSource, novelDao);
  }
}

package tw.com.ts.tsnovelette.data;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class SecurityFilter_Factory implements Factory<SecurityFilter> {
  @Override
  public SecurityFilter get() {
    return newInstance();
  }

  public static SecurityFilter_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static SecurityFilter newInstance() {
    return new SecurityFilter();
  }

  private static final class InstanceHolder {
    static final SecurityFilter_Factory INSTANCE = new SecurityFilter_Factory();
  }
}

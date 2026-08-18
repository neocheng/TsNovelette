# Hilt
-keep class dagger.hilt.** { *; }
-keep @dagger.hilt.* class *
-keep class * extends androidx.lifecycle.ViewModel

# Room
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-keep @androidx.room.Dao class *

# Jsoup
-keep class org.jsoup.** { *; }

# Coil
-keep class coil.** { *; }

# OpenCC4J (繁簡轉換)
-keep class com.github.houbb.opencc4j.** { *; }
-keep class com.github.houbb.heaven.** { *; }

# 防止 R8 刪除 OpenCC4J 需要的字典資源
-keepdirectories dictionary/**
-keepdirectories opencc/**

# 保持本地數據與領域模型
-keep class tw.com.ts.tsnovelette.domain.** { *; }
-keep class tw.com.ts.tsnovelette.data.local.** { *; }
-keep class tw.com.ts.tsnovelette.data.RemoteDataSource* { *; }

# 忽略不重要的警告
-dontwarn com.github.houbb.**
-dontwarn org.jsoup.**
-dontwarn javax.annotation.**

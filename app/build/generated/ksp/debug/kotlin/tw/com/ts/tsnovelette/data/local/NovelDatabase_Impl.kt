package tw.com.ts.tsnovelette.`data`.local

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class NovelDatabase_Impl : NovelDatabase() {
  private val _novelDao: Lazy<NovelDao> = lazy {
    NovelDao_Impl(this)
  }

  private val _novelSiteDao: Lazy<NovelSiteDao> = lazy {
    NovelSiteDao_Impl(this)
  }

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(5, "ec6d578610707243c4d1415c15c25454", "af6860d10f4f9716b1d71f3515405455") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `fav_novels` (`url` TEXT NOT NULL, `title` TEXT NOT NULL, `author` TEXT NOT NULL, `coverUrl` TEXT NOT NULL, `source` TEXT NOT NULL, `lastChapter` TEXT NOT NULL, `lastReadChapterUrl` TEXT NOT NULL, `lastReadPosition` INTEGER NOT NULL, `lastReadTime` INTEGER NOT NULL, `isFavorite` INTEGER NOT NULL, PRIMARY KEY(`url`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `fav_authors` (`name` TEXT NOT NULL, `source` TEXT NOT NULL, `latestNovelTitle` TEXT NOT NULL, `latestChapter` TEXT NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`name`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `novel_sites` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `description` TEXT NOT NULL, `url` TEXT NOT NULL, `isEnabled` INTEGER NOT NULL, `searchUrl` TEXT NOT NULL, `encoding` TEXT NOT NULL)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `search_history` (`keyword` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, PRIMARY KEY(`keyword`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'ec6d578610707243c4d1415c15c25454')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `fav_novels`")
        connection.execSQL("DROP TABLE IF EXISTS `fav_authors`")
        connection.execSQL("DROP TABLE IF EXISTS `novel_sites`")
        connection.execSQL("DROP TABLE IF EXISTS `search_history`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection): RoomOpenDelegate.ValidationResult {
        val _columnsFavNovels: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsFavNovels.put("url", TableInfo.Column("url", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFavNovels.put("title", TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFavNovels.put("author", TableInfo.Column("author", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFavNovels.put("coverUrl", TableInfo.Column("coverUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFavNovels.put("source", TableInfo.Column("source", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFavNovels.put("lastChapter", TableInfo.Column("lastChapter", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFavNovels.put("lastReadChapterUrl", TableInfo.Column("lastReadChapterUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFavNovels.put("lastReadPosition", TableInfo.Column("lastReadPosition", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFavNovels.put("lastReadTime", TableInfo.Column("lastReadTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFavNovels.put("isFavorite", TableInfo.Column("isFavorite", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysFavNovels: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesFavNovels: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoFavNovels: TableInfo = TableInfo("fav_novels", _columnsFavNovels, _foreignKeysFavNovels, _indicesFavNovels)
        val _existingFavNovels: TableInfo = read(connection, "fav_novels")
        if (!_infoFavNovels.equals(_existingFavNovels)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |fav_novels(tw.com.ts.tsnovelette.data.local.NovelEntity).
              | Expected:
              |""".trimMargin() + _infoFavNovels + """
              |
              | Found:
              |""".trimMargin() + _existingFavNovels)
        }
        val _columnsFavAuthors: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsFavAuthors.put("name", TableInfo.Column("name", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFavAuthors.put("source", TableInfo.Column("source", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFavAuthors.put("latestNovelTitle", TableInfo.Column("latestNovelTitle", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFavAuthors.put("latestChapter", TableInfo.Column("latestChapter", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFavAuthors.put("updateTime", TableInfo.Column("updateTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysFavAuthors: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesFavAuthors: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoFavAuthors: TableInfo = TableInfo("fav_authors", _columnsFavAuthors, _foreignKeysFavAuthors, _indicesFavAuthors)
        val _existingFavAuthors: TableInfo = read(connection, "fav_authors")
        if (!_infoFavAuthors.equals(_existingFavAuthors)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |fav_authors(tw.com.ts.tsnovelette.data.local.AuthorEntity).
              | Expected:
              |""".trimMargin() + _infoFavAuthors + """
              |
              | Found:
              |""".trimMargin() + _existingFavAuthors)
        }
        val _columnsNovelSites: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsNovelSites.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsNovelSites.put("name", TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsNovelSites.put("description", TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsNovelSites.put("url", TableInfo.Column("url", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsNovelSites.put("isEnabled", TableInfo.Column("isEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsNovelSites.put("searchUrl", TableInfo.Column("searchUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsNovelSites.put("encoding", TableInfo.Column("encoding", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysNovelSites: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesNovelSites: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoNovelSites: TableInfo = TableInfo("novel_sites", _columnsNovelSites, _foreignKeysNovelSites, _indicesNovelSites)
        val _existingNovelSites: TableInfo = read(connection, "novel_sites")
        if (!_infoNovelSites.equals(_existingNovelSites)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |novel_sites(tw.com.ts.tsnovelette.data.local.NovelSiteEntity).
              | Expected:
              |""".trimMargin() + _infoNovelSites + """
              |
              | Found:
              |""".trimMargin() + _existingNovelSites)
        }
        val _columnsSearchHistory: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsSearchHistory.put("keyword", TableInfo.Column("keyword", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSearchHistory.put("timestamp", TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysSearchHistory: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesSearchHistory: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoSearchHistory: TableInfo = TableInfo("search_history", _columnsSearchHistory, _foreignKeysSearchHistory, _indicesSearchHistory)
        val _existingSearchHistory: TableInfo = read(connection, "search_history")
        if (!_infoSearchHistory.equals(_existingSearchHistory)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |search_history(tw.com.ts.tsnovelette.data.local.SearchHistoryEntity).
              | Expected:
              |""".trimMargin() + _infoSearchHistory + """
              |
              | Found:
              |""".trimMargin() + _existingSearchHistory)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "fav_novels", "fav_authors", "novel_sites", "search_history")
  }

  public override fun clearAllTables() {
    super.performClear(false, "fav_novels", "fav_authors", "novel_sites", "search_history")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(NovelDao::class, NovelDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(NovelSiteDao::class, NovelSiteDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>): List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }

  public override fun novelDao(): NovelDao = _novelDao.value

  public override fun novelSiteDao(): NovelSiteDao = _novelSiteDao.value
}

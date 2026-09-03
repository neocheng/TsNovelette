package tw.com.ts.tsnovelette.`data`.local

import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class NovelSiteDao_Impl(
  __db: RoomDatabase,
) : NovelSiteDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfNovelSiteEntity: EntityInsertAdapter<NovelSiteEntity>

  private val __insertAdapterOfSearchHistoryEntity: EntityInsertAdapter<SearchHistoryEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfNovelSiteEntity = object : EntityInsertAdapter<NovelSiteEntity>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `novel_sites` (`id`,`name`,`description`,`url`,`isEnabled`,`searchUrl`,`encoding`) VALUES (nullif(?, 0),?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: NovelSiteEntity) {
        statement.bindLong(1, entity.id.toLong())
        statement.bindText(2, entity.name)
        statement.bindText(3, entity.description)
        statement.bindText(4, entity.url)
        val _tmp: Int = if (entity.isEnabled) 1 else 0
        statement.bindLong(5, _tmp.toLong())
        statement.bindText(6, entity.searchUrl)
        statement.bindText(7, entity.encoding)
      }
    }
    this.__insertAdapterOfSearchHistoryEntity = object : EntityInsertAdapter<SearchHistoryEntity>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `search_history` (`keyword`,`timestamp`) VALUES (?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: SearchHistoryEntity) {
        statement.bindText(1, entity.keyword)
        statement.bindLong(2, entity.timestamp)
      }
    }
  }

  public override suspend fun insertSites(sites: List<NovelSiteEntity>): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfNovelSiteEntity.insert(_connection, sites)
  }

  public override suspend fun insertSearchHistory(history: SearchHistoryEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfSearchHistoryEntity.insert(_connection, history)
  }

  public override fun getAllSites(): Flow<List<NovelSiteEntity>> {
    val _sql: String = "SELECT * FROM novel_sites ORDER BY name ASC"
    return createFlow(__db, false, arrayOf("novel_sites")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfUrl: Int = getColumnIndexOrThrow(_stmt, "url")
        val _columnIndexOfIsEnabled: Int = getColumnIndexOrThrow(_stmt, "isEnabled")
        val _columnIndexOfSearchUrl: Int = getColumnIndexOrThrow(_stmt, "searchUrl")
        val _columnIndexOfEncoding: Int = getColumnIndexOrThrow(_stmt, "encoding")
        val _result: MutableList<NovelSiteEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: NovelSiteEntity
          val _tmpId: Int
          _tmpId = _stmt.getLong(_columnIndexOfId).toInt()
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpDescription: String
          _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          val _tmpUrl: String
          _tmpUrl = _stmt.getText(_columnIndexOfUrl)
          val _tmpIsEnabled: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsEnabled).toInt()
          _tmpIsEnabled = _tmp != 0
          val _tmpSearchUrl: String
          _tmpSearchUrl = _stmt.getText(_columnIndexOfSearchUrl)
          val _tmpEncoding: String
          _tmpEncoding = _stmt.getText(_columnIndexOfEncoding)
          _item = NovelSiteEntity(_tmpId,_tmpName,_tmpDescription,_tmpUrl,_tmpIsEnabled,_tmpSearchUrl,_tmpEncoding)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getEnabledSites(): List<NovelSiteEntity> {
    val _sql: String = "SELECT * FROM novel_sites WHERE isEnabled = 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfUrl: Int = getColumnIndexOrThrow(_stmt, "url")
        val _columnIndexOfIsEnabled: Int = getColumnIndexOrThrow(_stmt, "isEnabled")
        val _columnIndexOfSearchUrl: Int = getColumnIndexOrThrow(_stmt, "searchUrl")
        val _columnIndexOfEncoding: Int = getColumnIndexOrThrow(_stmt, "encoding")
        val _result: MutableList<NovelSiteEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: NovelSiteEntity
          val _tmpId: Int
          _tmpId = _stmt.getLong(_columnIndexOfId).toInt()
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpDescription: String
          _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          val _tmpUrl: String
          _tmpUrl = _stmt.getText(_columnIndexOfUrl)
          val _tmpIsEnabled: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsEnabled).toInt()
          _tmpIsEnabled = _tmp != 0
          val _tmpSearchUrl: String
          _tmpSearchUrl = _stmt.getText(_columnIndexOfSearchUrl)
          val _tmpEncoding: String
          _tmpEncoding = _stmt.getText(_columnIndexOfEncoding)
          _item = NovelSiteEntity(_tmpId,_tmpName,_tmpDescription,_tmpUrl,_tmpIsEnabled,_tmpSearchUrl,_tmpEncoding)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getCount(): Int {
    val _sql: String = "SELECT COUNT(*) FROM novel_sites"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getSearchHistory(): Flow<List<SearchHistoryEntity>> {
    val _sql: String = "SELECT * FROM search_history ORDER BY timestamp DESC LIMIT 10"
    return createFlow(__db, false, arrayOf("search_history")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfKeyword: Int = getColumnIndexOrThrow(_stmt, "keyword")
        val _columnIndexOfTimestamp: Int = getColumnIndexOrThrow(_stmt, "timestamp")
        val _result: MutableList<SearchHistoryEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: SearchHistoryEntity
          val _tmpKeyword: String
          _tmpKeyword = _stmt.getText(_columnIndexOfKeyword)
          val _tmpTimestamp: Long
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp)
          _item = SearchHistoryEntity(_tmpKeyword,_tmpTimestamp)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateSiteStatus(id: Int, enabled: Boolean) {
    val _sql: String = "UPDATE novel_sites SET isEnabled = ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Int = if (enabled) 1 else 0
        _stmt.bindLong(_argIndex, _tmp.toLong())
        _argIndex = 2
        _stmt.bindLong(_argIndex, id.toLong())
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun clearHistory() {
    val _sql: String = "DELETE FROM search_history"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}

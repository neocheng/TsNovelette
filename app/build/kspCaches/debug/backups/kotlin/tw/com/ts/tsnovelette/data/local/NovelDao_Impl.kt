package tw.com.ts.tsnovelette.`data`.local

import androidx.room.EntityDeleteOrUpdateAdapter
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
public class NovelDao_Impl(
  __db: RoomDatabase,
) : NovelDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfNovelEntity: EntityInsertAdapter<NovelEntity>

  private val __updateAdapterOfNovelEntity: EntityDeleteOrUpdateAdapter<NovelEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfNovelEntity = object : EntityInsertAdapter<NovelEntity>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `fav_novels` (`url`,`title`,`author`,`coverUrl`,`source`,`lastChapter`,`lastReadChapterUrl`,`lastReadPosition`,`lastReadTime`,`isFavorite`) VALUES (?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: NovelEntity) {
        statement.bindText(1, entity.url)
        statement.bindText(2, entity.title)
        statement.bindText(3, entity.author)
        statement.bindText(4, entity.coverUrl)
        statement.bindText(5, entity.source)
        statement.bindText(6, entity.lastChapter)
        statement.bindText(7, entity.lastReadChapterUrl)
        statement.bindLong(8, entity.lastReadPosition.toLong())
        statement.bindLong(9, entity.lastReadTime)
        val _tmp: Int = if (entity.isFavorite) 1 else 0
        statement.bindLong(10, _tmp.toLong())
      }
    }
    this.__updateAdapterOfNovelEntity = object : EntityDeleteOrUpdateAdapter<NovelEntity>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `fav_novels` SET `url` = ?,`title` = ?,`author` = ?,`coverUrl` = ?,`source` = ?,`lastChapter` = ?,`lastReadChapterUrl` = ?,`lastReadPosition` = ?,`lastReadTime` = ?,`isFavorite` = ? WHERE `url` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: NovelEntity) {
        statement.bindText(1, entity.url)
        statement.bindText(2, entity.title)
        statement.bindText(3, entity.author)
        statement.bindText(4, entity.coverUrl)
        statement.bindText(5, entity.source)
        statement.bindText(6, entity.lastChapter)
        statement.bindText(7, entity.lastReadChapterUrl)
        statement.bindLong(8, entity.lastReadPosition.toLong())
        statement.bindLong(9, entity.lastReadTime)
        val _tmp: Int = if (entity.isFavorite) 1 else 0
        statement.bindLong(10, _tmp.toLong())
        statement.bindText(11, entity.url)
      }
    }
  }

  public override suspend fun insertNovel(novel: NovelEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfNovelEntity.insert(_connection, novel)
  }

  public override suspend fun updateNovel(novel: NovelEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfNovelEntity.handle(_connection, novel)
  }

  public override fun getFavorites(): Flow<List<NovelEntity>> {
    val _sql: String = "SELECT * FROM fav_novels WHERE isFavorite = 1"
    return createFlow(__db, false, arrayOf("fav_novels")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfUrl: Int = getColumnIndexOrThrow(_stmt, "url")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfAuthor: Int = getColumnIndexOrThrow(_stmt, "author")
        val _columnIndexOfCoverUrl: Int = getColumnIndexOrThrow(_stmt, "coverUrl")
        val _columnIndexOfSource: Int = getColumnIndexOrThrow(_stmt, "source")
        val _columnIndexOfLastChapter: Int = getColumnIndexOrThrow(_stmt, "lastChapter")
        val _columnIndexOfLastReadChapterUrl: Int = getColumnIndexOrThrow(_stmt, "lastReadChapterUrl")
        val _columnIndexOfLastReadPosition: Int = getColumnIndexOrThrow(_stmt, "lastReadPosition")
        val _columnIndexOfLastReadTime: Int = getColumnIndexOrThrow(_stmt, "lastReadTime")
        val _columnIndexOfIsFavorite: Int = getColumnIndexOrThrow(_stmt, "isFavorite")
        val _result: MutableList<NovelEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: NovelEntity
          val _tmpUrl: String
          _tmpUrl = _stmt.getText(_columnIndexOfUrl)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpAuthor: String
          _tmpAuthor = _stmt.getText(_columnIndexOfAuthor)
          val _tmpCoverUrl: String
          _tmpCoverUrl = _stmt.getText(_columnIndexOfCoverUrl)
          val _tmpSource: String
          _tmpSource = _stmt.getText(_columnIndexOfSource)
          val _tmpLastChapter: String
          _tmpLastChapter = _stmt.getText(_columnIndexOfLastChapter)
          val _tmpLastReadChapterUrl: String
          _tmpLastReadChapterUrl = _stmt.getText(_columnIndexOfLastReadChapterUrl)
          val _tmpLastReadPosition: Int
          _tmpLastReadPosition = _stmt.getLong(_columnIndexOfLastReadPosition).toInt()
          val _tmpLastReadTime: Long
          _tmpLastReadTime = _stmt.getLong(_columnIndexOfLastReadTime)
          val _tmpIsFavorite: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsFavorite).toInt()
          _tmpIsFavorite = _tmp != 0
          _item = NovelEntity(_tmpUrl,_tmpTitle,_tmpAuthor,_tmpCoverUrl,_tmpSource,_tmpLastChapter,_tmpLastReadChapterUrl,_tmpLastReadPosition,_tmpLastReadTime,_tmpIsFavorite)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getReadingHistory(): Flow<List<NovelEntity>> {
    val _sql: String = "SELECT * FROM fav_novels WHERE lastReadChapterUrl != '' ORDER BY lastReadTime DESC"
    return createFlow(__db, false, arrayOf("fav_novels")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfUrl: Int = getColumnIndexOrThrow(_stmt, "url")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfAuthor: Int = getColumnIndexOrThrow(_stmt, "author")
        val _columnIndexOfCoverUrl: Int = getColumnIndexOrThrow(_stmt, "coverUrl")
        val _columnIndexOfSource: Int = getColumnIndexOrThrow(_stmt, "source")
        val _columnIndexOfLastChapter: Int = getColumnIndexOrThrow(_stmt, "lastChapter")
        val _columnIndexOfLastReadChapterUrl: Int = getColumnIndexOrThrow(_stmt, "lastReadChapterUrl")
        val _columnIndexOfLastReadPosition: Int = getColumnIndexOrThrow(_stmt, "lastReadPosition")
        val _columnIndexOfLastReadTime: Int = getColumnIndexOrThrow(_stmt, "lastReadTime")
        val _columnIndexOfIsFavorite: Int = getColumnIndexOrThrow(_stmt, "isFavorite")
        val _result: MutableList<NovelEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: NovelEntity
          val _tmpUrl: String
          _tmpUrl = _stmt.getText(_columnIndexOfUrl)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpAuthor: String
          _tmpAuthor = _stmt.getText(_columnIndexOfAuthor)
          val _tmpCoverUrl: String
          _tmpCoverUrl = _stmt.getText(_columnIndexOfCoverUrl)
          val _tmpSource: String
          _tmpSource = _stmt.getText(_columnIndexOfSource)
          val _tmpLastChapter: String
          _tmpLastChapter = _stmt.getText(_columnIndexOfLastChapter)
          val _tmpLastReadChapterUrl: String
          _tmpLastReadChapterUrl = _stmt.getText(_columnIndexOfLastReadChapterUrl)
          val _tmpLastReadPosition: Int
          _tmpLastReadPosition = _stmt.getLong(_columnIndexOfLastReadPosition).toInt()
          val _tmpLastReadTime: Long
          _tmpLastReadTime = _stmt.getLong(_columnIndexOfLastReadTime)
          val _tmpIsFavorite: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsFavorite).toInt()
          _tmpIsFavorite = _tmp != 0
          _item = NovelEntity(_tmpUrl,_tmpTitle,_tmpAuthor,_tmpCoverUrl,_tmpSource,_tmpLastChapter,_tmpLastReadChapterUrl,_tmpLastReadPosition,_tmpLastReadTime,_tmpIsFavorite)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getNovelByUrl(url: String): NovelEntity? {
    val _sql: String = "SELECT * FROM fav_novels WHERE url = ? LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, url)
        val _columnIndexOfUrl: Int = getColumnIndexOrThrow(_stmt, "url")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfAuthor: Int = getColumnIndexOrThrow(_stmt, "author")
        val _columnIndexOfCoverUrl: Int = getColumnIndexOrThrow(_stmt, "coverUrl")
        val _columnIndexOfSource: Int = getColumnIndexOrThrow(_stmt, "source")
        val _columnIndexOfLastChapter: Int = getColumnIndexOrThrow(_stmt, "lastChapter")
        val _columnIndexOfLastReadChapterUrl: Int = getColumnIndexOrThrow(_stmt, "lastReadChapterUrl")
        val _columnIndexOfLastReadPosition: Int = getColumnIndexOrThrow(_stmt, "lastReadPosition")
        val _columnIndexOfLastReadTime: Int = getColumnIndexOrThrow(_stmt, "lastReadTime")
        val _columnIndexOfIsFavorite: Int = getColumnIndexOrThrow(_stmt, "isFavorite")
        val _result: NovelEntity?
        if (_stmt.step()) {
          val _tmpUrl: String
          _tmpUrl = _stmt.getText(_columnIndexOfUrl)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpAuthor: String
          _tmpAuthor = _stmt.getText(_columnIndexOfAuthor)
          val _tmpCoverUrl: String
          _tmpCoverUrl = _stmt.getText(_columnIndexOfCoverUrl)
          val _tmpSource: String
          _tmpSource = _stmt.getText(_columnIndexOfSource)
          val _tmpLastChapter: String
          _tmpLastChapter = _stmt.getText(_columnIndexOfLastChapter)
          val _tmpLastReadChapterUrl: String
          _tmpLastReadChapterUrl = _stmt.getText(_columnIndexOfLastReadChapterUrl)
          val _tmpLastReadPosition: Int
          _tmpLastReadPosition = _stmt.getLong(_columnIndexOfLastReadPosition).toInt()
          val _tmpLastReadTime: Long
          _tmpLastReadTime = _stmt.getLong(_columnIndexOfLastReadTime)
          val _tmpIsFavorite: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsFavorite).toInt()
          _tmpIsFavorite = _tmp != 0
          _result = NovelEntity(_tmpUrl,_tmpTitle,_tmpAuthor,_tmpCoverUrl,_tmpSource,_tmpLastChapter,_tmpLastReadChapterUrl,_tmpLastReadPosition,_tmpLastReadTime,_tmpIsFavorite)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getAllTrackedNovels(): Flow<List<NovelEntity>> {
    val _sql: String = "SELECT * FROM fav_novels"
    return createFlow(__db, false, arrayOf("fav_novels")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfUrl: Int = getColumnIndexOrThrow(_stmt, "url")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfAuthor: Int = getColumnIndexOrThrow(_stmt, "author")
        val _columnIndexOfCoverUrl: Int = getColumnIndexOrThrow(_stmt, "coverUrl")
        val _columnIndexOfSource: Int = getColumnIndexOrThrow(_stmt, "source")
        val _columnIndexOfLastChapter: Int = getColumnIndexOrThrow(_stmt, "lastChapter")
        val _columnIndexOfLastReadChapterUrl: Int = getColumnIndexOrThrow(_stmt, "lastReadChapterUrl")
        val _columnIndexOfLastReadPosition: Int = getColumnIndexOrThrow(_stmt, "lastReadPosition")
        val _columnIndexOfLastReadTime: Int = getColumnIndexOrThrow(_stmt, "lastReadTime")
        val _columnIndexOfIsFavorite: Int = getColumnIndexOrThrow(_stmt, "isFavorite")
        val _result: MutableList<NovelEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: NovelEntity
          val _tmpUrl: String
          _tmpUrl = _stmt.getText(_columnIndexOfUrl)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpAuthor: String
          _tmpAuthor = _stmt.getText(_columnIndexOfAuthor)
          val _tmpCoverUrl: String
          _tmpCoverUrl = _stmt.getText(_columnIndexOfCoverUrl)
          val _tmpSource: String
          _tmpSource = _stmt.getText(_columnIndexOfSource)
          val _tmpLastChapter: String
          _tmpLastChapter = _stmt.getText(_columnIndexOfLastChapter)
          val _tmpLastReadChapterUrl: String
          _tmpLastReadChapterUrl = _stmt.getText(_columnIndexOfLastReadChapterUrl)
          val _tmpLastReadPosition: Int
          _tmpLastReadPosition = _stmt.getLong(_columnIndexOfLastReadPosition).toInt()
          val _tmpLastReadTime: Long
          _tmpLastReadTime = _stmt.getLong(_columnIndexOfLastReadTime)
          val _tmpIsFavorite: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsFavorite).toInt()
          _tmpIsFavorite = _tmp != 0
          _item = NovelEntity(_tmpUrl,_tmpTitle,_tmpAuthor,_tmpCoverUrl,_tmpSource,_tmpLastChapter,_tmpLastReadChapterUrl,_tmpLastReadPosition,_tmpLastReadTime,_tmpIsFavorite)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateReadingProgress(
    novelUrl: String,
    chapterUrl: String,
    position: Int,
    timestamp: Long,
  ) {
    val _sql: String = "UPDATE fav_novels SET lastReadChapterUrl = ?, lastReadPosition = ?, lastReadTime = ? WHERE url = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, chapterUrl)
        _argIndex = 2
        _stmt.bindLong(_argIndex, position.toLong())
        _argIndex = 3
        _stmt.bindLong(_argIndex, timestamp)
        _argIndex = 4
        _stmt.bindText(_argIndex, novelUrl)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateFavoriteStatus(url: String, isFavorite: Boolean) {
    val _sql: String = "UPDATE fav_novels SET isFavorite = ? WHERE url = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Int = if (isFavorite) 1 else 0
        _stmt.bindLong(_argIndex, _tmp.toLong())
        _argIndex = 2
        _stmt.bindText(_argIndex, url)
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

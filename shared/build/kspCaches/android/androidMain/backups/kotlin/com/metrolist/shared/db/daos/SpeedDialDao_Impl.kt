package com.metrolist.shared.db.daos

import androidx.room3.EntityInsertAdapter
import androidx.room3.RoomDatabase
import androidx.room3.coroutines.createFlow
import androidx.room3.util.getColumnIndexOrThrow
import androidx.room3.util.performInTransactionSuspending
import androidx.room3.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.metrolist.shared.db.entities.SpeedDialItem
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

@Generated(value = ["androidx.room3.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL", "MemberExtensionConflict"])
internal class SpeedDialDao_Impl(
  __db: RoomDatabase,
) : SpeedDialDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfSpeedDialItem: EntityInsertAdapter<SpeedDialItem>
  init {
    this.__db = __db
    this.__insertAdapterOfSpeedDialItem = object : EntityInsertAdapter<SpeedDialItem>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `speed_dial` (`id`,`secondaryId`,`title`,`subtitle`,`subtitleIds`,`thumbnailUrl`,`type`,`explicit`,`index`,`createDate`,`albumId`,`albumName`,`musicVideoType`,`explicitness`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: SpeedDialItem) {
        statement.bindText(1, entity.id)
        val _tmpSecondaryId: String? = entity.secondaryId
        if (_tmpSecondaryId == null) {
          statement.bindNull(2)
        } else {
          statement.bindText(2, _tmpSecondaryId)
        }
        statement.bindText(3, entity.title)
        val _tmpSubtitle: String? = entity.subtitle
        if (_tmpSubtitle == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpSubtitle)
        }
        val _tmpSubtitleIds: String? = entity.subtitleIds
        if (_tmpSubtitleIds == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpSubtitleIds)
        }
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpThumbnailUrl)
        }
        statement.bindText(7, entity.type)
        val _tmp: Int = if (entity.explicit) 1 else 0
        statement.bindLong(8, _tmp.toLong())
        statement.bindLong(9, entity.index.toLong())
        statement.bindLong(10, entity.createDate)
        val _tmpAlbumId: String? = entity.albumId
        if (_tmpAlbumId == null) {
          statement.bindNull(11)
        } else {
          statement.bindText(11, _tmpAlbumId)
        }
        val _tmpAlbumName: String? = entity.albumName
        if (_tmpAlbumName == null) {
          statement.bindNull(12)
        } else {
          statement.bindText(12, _tmpAlbumName)
        }
        val _tmpMusicVideoType: String? = entity.musicVideoType
        if (_tmpMusicVideoType == null) {
          statement.bindNull(13)
        } else {
          statement.bindText(13, _tmpMusicVideoType)
        }
        val _tmpExplicitness: Boolean? = entity.explicitness
        val _tmp_1: Int? = _tmpExplicitness?.let { if (it) 1 else 0 }
        if (_tmp_1 == null) {
          statement.bindNull(14)
        } else {
          statement.bindLong(14, _tmp_1.toLong())
        }
      }
    }
  }

  public override suspend fun insert(item: SpeedDialItem): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfSpeedDialItem.insert(_connection, item)
  }

  public override suspend fun pin(item: SpeedDialItem): Unit = performInTransactionSuspending(__db) {
    super@SpeedDialDao_Impl.pin(item)
  }

  public override suspend fun unpin(id: String): Unit = performInTransactionSuspending(__db) {
    super@SpeedDialDao_Impl.unpin(id)
  }

  public override suspend fun moveEarlier(id: String): Unit = performInTransactionSuspending(__db) {
    super@SpeedDialDao_Impl.moveEarlier(id)
  }

  public override suspend fun moveLater(id: String): Unit = performInTransactionSuspending(__db) {
    super@SpeedDialDao_Impl.moveLater(id)
  }

  public override fun getAll(): Flow<List<SpeedDialItem>> {
    val _sql: String = "SELECT * FROM speed_dial ORDER BY `index` ASC, createDate ASC, id ASC"
    return createFlow(__db, false, arrayOf("speed_dial")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfSecondaryId: Int = getColumnIndexOrThrow(_stmt, "secondaryId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfSubtitle: Int = getColumnIndexOrThrow(_stmt, "subtitle")
        val _columnIndexOfSubtitleIds: Int = getColumnIndexOrThrow(_stmt, "subtitleIds")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfType: Int = getColumnIndexOrThrow(_stmt, "type")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfIndex: Int = getColumnIndexOrThrow(_stmt, "index")
        val _columnIndexOfCreateDate: Int = getColumnIndexOrThrow(_stmt, "createDate")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfMusicVideoType: Int = getColumnIndexOrThrow(_stmt, "musicVideoType")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _result: MutableList<SpeedDialItem> = mutableListOf()
        while (_stmt.step()) {
          val _item: SpeedDialItem
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpSecondaryId: String?
          if (_stmt.isNull(_columnIndexOfSecondaryId)) {
            _tmpSecondaryId = null
          } else {
            _tmpSecondaryId = _stmt.getText(_columnIndexOfSecondaryId)
          }
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpSubtitle: String?
          if (_stmt.isNull(_columnIndexOfSubtitle)) {
            _tmpSubtitle = null
          } else {
            _tmpSubtitle = _stmt.getText(_columnIndexOfSubtitle)
          }
          val _tmpSubtitleIds: String?
          if (_stmt.isNull(_columnIndexOfSubtitleIds)) {
            _tmpSubtitleIds = null
          } else {
            _tmpSubtitleIds = _stmt.getText(_columnIndexOfSubtitleIds)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpType: String
          _tmpType = _stmt.getText(_columnIndexOfType)
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpIndex: Int
          _tmpIndex = _stmt.getLong(_columnIndexOfIndex).toInt()
          val _tmpCreateDate: Long
          _tmpCreateDate = _stmt.getLong(_columnIndexOfCreateDate)
          val _tmpAlbumId: String?
          if (_stmt.isNull(_columnIndexOfAlbumId)) {
            _tmpAlbumId = null
          } else {
            _tmpAlbumId = _stmt.getText(_columnIndexOfAlbumId)
          }
          val _tmpAlbumName: String?
          if (_stmt.isNull(_columnIndexOfAlbumName)) {
            _tmpAlbumName = null
          } else {
            _tmpAlbumName = _stmt.getText(_columnIndexOfAlbumName)
          }
          val _tmpMusicVideoType: String?
          if (_stmt.isNull(_columnIndexOfMusicVideoType)) {
            _tmpMusicVideoType = null
          } else {
            _tmpMusicVideoType = _stmt.getText(_columnIndexOfMusicVideoType)
          }
          val _tmpExplicitness: Boolean?
          val _tmp_1: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_1?.let { it != 0 }
          _item = SpeedDialItem(_tmpId,_tmpSecondaryId,_tmpTitle,_tmpSubtitle,_tmpSubtitleIds,_tmpThumbnailUrl,_tmpType,_tmpExplicit,_tmpIndex,_tmpCreateDate,_tmpAlbumId,_tmpAlbumName,_tmpMusicVideoType,_tmpExplicitness)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getAllOnce(): List<SpeedDialItem> {
    val _sql: String = "SELECT * FROM speed_dial ORDER BY `index` ASC, createDate ASC, id ASC"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfSecondaryId: Int = getColumnIndexOrThrow(_stmt, "secondaryId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfSubtitle: Int = getColumnIndexOrThrow(_stmt, "subtitle")
        val _columnIndexOfSubtitleIds: Int = getColumnIndexOrThrow(_stmt, "subtitleIds")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfType: Int = getColumnIndexOrThrow(_stmt, "type")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfIndex: Int = getColumnIndexOrThrow(_stmt, "index")
        val _columnIndexOfCreateDate: Int = getColumnIndexOrThrow(_stmt, "createDate")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfMusicVideoType: Int = getColumnIndexOrThrow(_stmt, "musicVideoType")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _result: MutableList<SpeedDialItem> = mutableListOf()
        while (_stmt.step()) {
          val _item: SpeedDialItem
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpSecondaryId: String?
          if (_stmt.isNull(_columnIndexOfSecondaryId)) {
            _tmpSecondaryId = null
          } else {
            _tmpSecondaryId = _stmt.getText(_columnIndexOfSecondaryId)
          }
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpSubtitle: String?
          if (_stmt.isNull(_columnIndexOfSubtitle)) {
            _tmpSubtitle = null
          } else {
            _tmpSubtitle = _stmt.getText(_columnIndexOfSubtitle)
          }
          val _tmpSubtitleIds: String?
          if (_stmt.isNull(_columnIndexOfSubtitleIds)) {
            _tmpSubtitleIds = null
          } else {
            _tmpSubtitleIds = _stmt.getText(_columnIndexOfSubtitleIds)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpType: String
          _tmpType = _stmt.getText(_columnIndexOfType)
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpIndex: Int
          _tmpIndex = _stmt.getLong(_columnIndexOfIndex).toInt()
          val _tmpCreateDate: Long
          _tmpCreateDate = _stmt.getLong(_columnIndexOfCreateDate)
          val _tmpAlbumId: String?
          if (_stmt.isNull(_columnIndexOfAlbumId)) {
            _tmpAlbumId = null
          } else {
            _tmpAlbumId = _stmt.getText(_columnIndexOfAlbumId)
          }
          val _tmpAlbumName: String?
          if (_stmt.isNull(_columnIndexOfAlbumName)) {
            _tmpAlbumName = null
          } else {
            _tmpAlbumName = _stmt.getText(_columnIndexOfAlbumName)
          }
          val _tmpMusicVideoType: String?
          if (_stmt.isNull(_columnIndexOfMusicVideoType)) {
            _tmpMusicVideoType = null
          } else {
            _tmpMusicVideoType = _stmt.getText(_columnIndexOfMusicVideoType)
          }
          val _tmpExplicitness: Boolean?
          val _tmp_1: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_1?.let { it != 0 }
          _item = SpeedDialItem(_tmpId,_tmpSecondaryId,_tmpTitle,_tmpSubtitle,_tmpSubtitleIds,_tmpThumbnailUrl,_tmpType,_tmpExplicit,_tmpIndex,_tmpCreateDate,_tmpAlbumId,_tmpAlbumName,_tmpMusicVideoType,_tmpExplicitness)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun isPinned(id: String): Flow<Boolean> {
    val _sql: String = "SELECT EXISTS(SELECT 1 FROM speed_dial WHERE id = ?)"
    return createFlow(__db, false, arrayOf("speed_dial")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        val _result: Boolean
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp != 0
        } else {
          _result = false
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun delete(id: String) {
    val _sql: String = "DELETE FROM speed_dial WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteAll() {
    val _sql: String = "DELETE FROM speed_dial"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updatePlaylistTitle(id: String, title: String) {
    val _sql: String = "UPDATE speed_dial SET title = ? WHERE id = ? AND type IN ('PLAYLIST', 'LOCAL_PLAYLIST')"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, title)
        _argIndex = 2
        _stmt.bindText(_argIndex, id)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updatePlaylistThumbnail(id: String, thumbnail: String) {
    val _sql: String = "UPDATE speed_dial SET thumbnailUrl = ? WHERE id = ? AND type = 'PLAYLIST'"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, thumbnail)
        _argIndex = 2
        _stmt.bindText(_argIndex, id)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredColumnConverters(): List<KClass<*>> = emptyList()

    public fun getRequiredDaoReturnTypeConverters(): List<KClass<*>> = emptyList()
  }
}

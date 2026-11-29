package com.metrolist.shared.db.daos

import androidx.room3.EntityDeleteOrUpdateAdapter
import androidx.room3.EntityInsertAdapter
import androidx.room3.EntityUpsertAdapter
import androidx.room3.RoomDatabase
import androidx.room3.util.getColumnIndexOrThrow
import androidx.room3.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.metrolist.shared.scrobble.PendingScrobble
import com.metrolist.shared.scrobble.ScrobbleProvider
import javax.`annotation`.processing.Generated
import kotlin.IllegalArgumentException
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room3.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL", "MemberExtensionConflict"])
internal class PendingScrobbleDao_Impl(
  __db: RoomDatabase,
) : PendingScrobbleDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfPendingScrobble: EntityInsertAdapter<PendingScrobble>

  private val __upsertAdapterOfPendingScrobble: EntityUpsertAdapter<PendingScrobble>
  init {
    this.__db = __db
    this.__insertAdapterOfPendingScrobble = object : EntityInsertAdapter<PendingScrobble>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `pending_scrobble` (`id`,`provider`,`account`,`track`,`artist`,`album`,`albumArtist`,`duration`,`timestamp`,`attemptCount`,`nextAttemptAtMs`) VALUES (?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PendingScrobble) {
        statement.bindText(1, entity.id)
        statement.bindText(2, __ScrobbleProvider_enumToString(entity.provider))
        statement.bindText(3, entity.account)
        statement.bindText(4, entity.track)
        statement.bindText(5, entity.artist)
        val _tmpAlbum: String? = entity.album
        if (_tmpAlbum == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpAlbum)
        }
        val _tmpAlbumArtist: String? = entity.albumArtist
        if (_tmpAlbumArtist == null) {
          statement.bindNull(7)
        } else {
          statement.bindText(7, _tmpAlbumArtist)
        }
        val _tmpDuration: Long? = entity.duration
        if (_tmpDuration == null) {
          statement.bindNull(8)
        } else {
          statement.bindLong(8, _tmpDuration)
        }
        statement.bindLong(9, entity.timestamp)
        statement.bindLong(10, entity.attemptCount.toLong())
        statement.bindLong(11, entity.nextAttemptAtMs)
      }
    }
    this.__upsertAdapterOfPendingScrobble = EntityUpsertAdapter<PendingScrobble>(object : EntityInsertAdapter<PendingScrobble>() {
      protected override fun createQuery(): String = "INSERT INTO `pending_scrobble` (`id`,`provider`,`account`,`track`,`artist`,`album`,`albumArtist`,`duration`,`timestamp`,`attemptCount`,`nextAttemptAtMs`) VALUES (?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PendingScrobble) {
        statement.bindText(1, entity.id)
        statement.bindText(2, __ScrobbleProvider_enumToString(entity.provider))
        statement.bindText(3, entity.account)
        statement.bindText(4, entity.track)
        statement.bindText(5, entity.artist)
        val _tmpAlbum: String? = entity.album
        if (_tmpAlbum == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpAlbum)
        }
        val _tmpAlbumArtist: String? = entity.albumArtist
        if (_tmpAlbumArtist == null) {
          statement.bindNull(7)
        } else {
          statement.bindText(7, _tmpAlbumArtist)
        }
        val _tmpDuration: Long? = entity.duration
        if (_tmpDuration == null) {
          statement.bindNull(8)
        } else {
          statement.bindLong(8, _tmpDuration)
        }
        statement.bindLong(9, entity.timestamp)
        statement.bindLong(10, entity.attemptCount.toLong())
        statement.bindLong(11, entity.nextAttemptAtMs)
      }
    }, object : EntityDeleteOrUpdateAdapter<PendingScrobble>() {
      protected override fun createQuery(): String = "UPDATE `pending_scrobble` SET `id` = ?,`provider` = ?,`account` = ?,`track` = ?,`artist` = ?,`album` = ?,`albumArtist` = ?,`duration` = ?,`timestamp` = ?,`attemptCount` = ?,`nextAttemptAtMs` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: PendingScrobble) {
        statement.bindText(1, entity.id)
        statement.bindText(2, __ScrobbleProvider_enumToString(entity.provider))
        statement.bindText(3, entity.account)
        statement.bindText(4, entity.track)
        statement.bindText(5, entity.artist)
        val _tmpAlbum: String? = entity.album
        if (_tmpAlbum == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpAlbum)
        }
        val _tmpAlbumArtist: String? = entity.albumArtist
        if (_tmpAlbumArtist == null) {
          statement.bindNull(7)
        } else {
          statement.bindText(7, _tmpAlbumArtist)
        }
        val _tmpDuration: Long? = entity.duration
        if (_tmpDuration == null) {
          statement.bindNull(8)
        } else {
          statement.bindLong(8, _tmpDuration)
        }
        statement.bindLong(9, entity.timestamp)
        statement.bindLong(10, entity.attemptCount.toLong())
        statement.bindLong(11, entity.nextAttemptAtMs)
        statement.bindText(12, entity.id)
      }
    })
  }

  public override suspend fun importLegacy(scrobbles: List<PendingScrobble>): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfPendingScrobble.insert(_connection, scrobbles)
  }

  public override suspend fun upsert(scrobbles: List<PendingScrobble>): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfPendingScrobble.upsert(_connection, scrobbles)
  }

  public override suspend fun all(): List<PendingScrobble> {
    val _sql: String = "SELECT * FROM pending_scrobble ORDER BY rowid"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfProvider: Int = getColumnIndexOrThrow(_stmt, "provider")
        val _columnIndexOfAccount: Int = getColumnIndexOrThrow(_stmt, "account")
        val _columnIndexOfTrack: Int = getColumnIndexOrThrow(_stmt, "track")
        val _columnIndexOfArtist: Int = getColumnIndexOrThrow(_stmt, "artist")
        val _columnIndexOfAlbum: Int = getColumnIndexOrThrow(_stmt, "album")
        val _columnIndexOfAlbumArtist: Int = getColumnIndexOrThrow(_stmt, "albumArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfTimestamp: Int = getColumnIndexOrThrow(_stmt, "timestamp")
        val _columnIndexOfAttemptCount: Int = getColumnIndexOrThrow(_stmt, "attemptCount")
        val _columnIndexOfNextAttemptAtMs: Int = getColumnIndexOrThrow(_stmt, "nextAttemptAtMs")
        val _result: MutableList<PendingScrobble> = mutableListOf()
        while (_stmt.step()) {
          val _item: PendingScrobble
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpProvider: ScrobbleProvider
          _tmpProvider = __ScrobbleProvider_stringToEnum(_stmt.getText(_columnIndexOfProvider))
          val _tmpAccount: String
          _tmpAccount = _stmt.getText(_columnIndexOfAccount)
          val _tmpTrack: String
          _tmpTrack = _stmt.getText(_columnIndexOfTrack)
          val _tmpArtist: String
          _tmpArtist = _stmt.getText(_columnIndexOfArtist)
          val _tmpAlbum: String?
          if (_stmt.isNull(_columnIndexOfAlbum)) {
            _tmpAlbum = null
          } else {
            _tmpAlbum = _stmt.getText(_columnIndexOfAlbum)
          }
          val _tmpAlbumArtist: String?
          if (_stmt.isNull(_columnIndexOfAlbumArtist)) {
            _tmpAlbumArtist = null
          } else {
            _tmpAlbumArtist = _stmt.getText(_columnIndexOfAlbumArtist)
          }
          val _tmpDuration: Long?
          if (_stmt.isNull(_columnIndexOfDuration)) {
            _tmpDuration = null
          } else {
            _tmpDuration = _stmt.getLong(_columnIndexOfDuration)
          }
          val _tmpTimestamp: Long
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp)
          val _tmpAttemptCount: Int
          _tmpAttemptCount = _stmt.getLong(_columnIndexOfAttemptCount).toInt()
          val _tmpNextAttemptAtMs: Long
          _tmpNextAttemptAtMs = _stmt.getLong(_columnIndexOfNextAttemptAtMs)
          _item = PendingScrobble(_tmpId,_tmpProvider,_tmpAccount,_tmpTrack,_tmpArtist,_tmpAlbum,_tmpAlbumArtist,_tmpDuration,_tmpTimestamp,_tmpAttemptCount,_tmpNextAttemptAtMs)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun `get`(id: String): PendingScrobble? {
    val _sql: String = "SELECT * FROM pending_scrobble WHERE id = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfProvider: Int = getColumnIndexOrThrow(_stmt, "provider")
        val _columnIndexOfAccount: Int = getColumnIndexOrThrow(_stmt, "account")
        val _columnIndexOfTrack: Int = getColumnIndexOrThrow(_stmt, "track")
        val _columnIndexOfArtist: Int = getColumnIndexOrThrow(_stmt, "artist")
        val _columnIndexOfAlbum: Int = getColumnIndexOrThrow(_stmt, "album")
        val _columnIndexOfAlbumArtist: Int = getColumnIndexOrThrow(_stmt, "albumArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfTimestamp: Int = getColumnIndexOrThrow(_stmt, "timestamp")
        val _columnIndexOfAttemptCount: Int = getColumnIndexOrThrow(_stmt, "attemptCount")
        val _columnIndexOfNextAttemptAtMs: Int = getColumnIndexOrThrow(_stmt, "nextAttemptAtMs")
        val _result: PendingScrobble?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpProvider: ScrobbleProvider
          _tmpProvider = __ScrobbleProvider_stringToEnum(_stmt.getText(_columnIndexOfProvider))
          val _tmpAccount: String
          _tmpAccount = _stmt.getText(_columnIndexOfAccount)
          val _tmpTrack: String
          _tmpTrack = _stmt.getText(_columnIndexOfTrack)
          val _tmpArtist: String
          _tmpArtist = _stmt.getText(_columnIndexOfArtist)
          val _tmpAlbum: String?
          if (_stmt.isNull(_columnIndexOfAlbum)) {
            _tmpAlbum = null
          } else {
            _tmpAlbum = _stmt.getText(_columnIndexOfAlbum)
          }
          val _tmpAlbumArtist: String?
          if (_stmt.isNull(_columnIndexOfAlbumArtist)) {
            _tmpAlbumArtist = null
          } else {
            _tmpAlbumArtist = _stmt.getText(_columnIndexOfAlbumArtist)
          }
          val _tmpDuration: Long?
          if (_stmt.isNull(_columnIndexOfDuration)) {
            _tmpDuration = null
          } else {
            _tmpDuration = _stmt.getLong(_columnIndexOfDuration)
          }
          val _tmpTimestamp: Long
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp)
          val _tmpAttemptCount: Int
          _tmpAttemptCount = _stmt.getLong(_columnIndexOfAttemptCount).toInt()
          val _tmpNextAttemptAtMs: Long
          _tmpNextAttemptAtMs = _stmt.getLong(_columnIndexOfNextAttemptAtMs)
          _result = PendingScrobble(_tmpId,_tmpProvider,_tmpAccount,_tmpTrack,_tmpArtist,_tmpAlbum,_tmpAlbumArtist,_tmpDuration,_tmpTimestamp,_tmpAttemptCount,_tmpNextAttemptAtMs)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun remove(id: String) {
    val _sql: String = "DELETE FROM pending_scrobble WHERE id = ?"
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

  public override suspend fun clear(provider: ScrobbleProvider) {
    val _sql: String = "DELETE FROM pending_scrobble WHERE provider = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, __ScrobbleProvider_enumToString(provider))
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  private fun __ScrobbleProvider_enumToString(_value: ScrobbleProvider): String = when (_value) {
    ScrobbleProvider.LAST_FM -> "LAST_FM"
    ScrobbleProvider.LISTEN_BRAINZ -> "LISTEN_BRAINZ"
  }

  private fun __ScrobbleProvider_stringToEnum(_value: String): ScrobbleProvider = when (_value) {
    "LAST_FM" -> ScrobbleProvider.LAST_FM
    "LISTEN_BRAINZ" -> ScrobbleProvider.LISTEN_BRAINZ
    else -> throw IllegalArgumentException("Can't convert value to enum, unknown value: " + _value)
  }

  public companion object {
    public fun getRequiredColumnConverters(): List<KClass<*>> = emptyList()

    public fun getRequiredDaoReturnTypeConverters(): List<KClass<*>> = emptyList()
  }
}

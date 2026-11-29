package com.metrolist.shared.db.daos

import androidx.room3.EntityDeleteOrUpdateAdapter
import androidx.room3.EntityInsertAdapter
import androidx.room3.EntityUpsertAdapter
import androidx.room3.RoomDatabase
import androidx.room3.util.getColumnIndexOrThrow
import androidx.room3.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.metrolist.shared.db.entities.ImportTrackMatch
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room3.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL", "MemberExtensionConflict"])
internal class ImportTrackMatchDao_Impl(
  __db: RoomDatabase,
) : ImportTrackMatchDao {
  private val __db: RoomDatabase

  private val __upsertAdapterOfImportTrackMatch: EntityUpsertAdapter<ImportTrackMatch>
  init {
    this.__db = __db
    this.__upsertAdapterOfImportTrackMatch = EntityUpsertAdapter<ImportTrackMatch>(object : EntityInsertAdapter<ImportTrackMatch>() {
      protected override fun createQuery(): String = "INSERT INTO `import_track_match` (`playlistId`,`provider`,`trackKey`,`songId`) VALUES (?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: ImportTrackMatch) {
        statement.bindText(1, entity.playlistId)
        statement.bindText(2, entity.provider)
        statement.bindText(3, entity.trackKey)
        statement.bindText(4, entity.songId)
      }
    }, object : EntityDeleteOrUpdateAdapter<ImportTrackMatch>() {
      protected override fun createQuery(): String = "UPDATE `import_track_match` SET `playlistId` = ?,`provider` = ?,`trackKey` = ?,`songId` = ? WHERE `playlistId` = ? AND `provider` = ? AND `trackKey` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: ImportTrackMatch) {
        statement.bindText(1, entity.playlistId)
        statement.bindText(2, entity.provider)
        statement.bindText(3, entity.trackKey)
        statement.bindText(4, entity.songId)
        statement.bindText(5, entity.playlistId)
        statement.bindText(6, entity.provider)
        statement.bindText(7, entity.trackKey)
      }
    })
  }

  public override suspend fun upsert(matches: List<ImportTrackMatch>): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfImportTrackMatch.upsert(_connection, matches)
  }

  public override suspend fun importTrackMatches(playlistId: String, provider: String): List<ImportTrackMatch> {
    val _sql: String = "SELECT DISTINCT import_track_match.* FROM import_track_match JOIN playlist_song_map ON playlist_song_map.playlistId = import_track_match.playlistId AND playlist_song_map.songId = import_track_match.songId WHERE import_track_match.playlistId = ? AND provider = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, playlistId)
        _argIndex = 2
        _stmt.bindText(_argIndex, provider)
        val _columnIndexOfPlaylistId: Int = getColumnIndexOrThrow(_stmt, "playlistId")
        val _columnIndexOfProvider: Int = getColumnIndexOrThrow(_stmt, "provider")
        val _columnIndexOfTrackKey: Int = getColumnIndexOrThrow(_stmt, "trackKey")
        val _columnIndexOfSongId: Int = getColumnIndexOrThrow(_stmt, "songId")
        val _result: MutableList<ImportTrackMatch> = mutableListOf()
        while (_stmt.step()) {
          val _item: ImportTrackMatch
          val _tmpPlaylistId: String
          _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          val _tmpProvider: String
          _tmpProvider = _stmt.getText(_columnIndexOfProvider)
          val _tmpTrackKey: String
          _tmpTrackKey = _stmt.getText(_columnIndexOfTrackKey)
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          _item = ImportTrackMatch(_tmpPlaylistId,_tmpProvider,_tmpTrackKey,_tmpSongId)
          _result.add(_item)
        }
        _result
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

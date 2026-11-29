package com.metrolist.shared.db

import androidx.room3.InvalidationTracker
import androidx.room3.RoomOpenDelegate
import androidx.room3.migration.AutoMigrationSpec
import androidx.room3.migration.Migration
import androidx.room3.util.TableInfo
import androidx.room3.util.ViewInfo
import androidx.room3.util.dropFtsSyncTriggers
import androidx.room3.util.performClear
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import com.metrolist.shared.db.daos.DatabaseDao
import com.metrolist.shared.db.daos.DatabaseDao_Impl
import com.metrolist.shared.db.daos.ImportTrackMatchDao
import com.metrolist.shared.db.daos.ImportTrackMatchDao_Impl
import com.metrolist.shared.db.daos.PendingScrobbleDao
import com.metrolist.shared.db.daos.PendingScrobbleDao_Impl
import com.metrolist.shared.db.daos.SpeedDialDao
import com.metrolist.shared.db.daos.SpeedDialDao_Impl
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
import androidx.room3.util.TableInfo.Companion.read as tableInfoRead
import androidx.room3.util.ViewInfo.Companion.read as viewInfoRead

@Generated(value = ["androidx.room3.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL", "MemberExtensionConflict"])
internal class MusicDatabase_Impl : MusicDatabase() {
  private val _pendingScrobbleDao: Lazy<PendingScrobbleDao> = lazy {
    PendingScrobbleDao_Impl(this)
  }

  private val _databaseDao: Lazy<DatabaseDao> = lazy {
    DatabaseDao_Impl(this)
  }

  private val _importTrackMatchDao: Lazy<ImportTrackMatchDao> = lazy {
    ImportTrackMatchDao_Impl(this)
  }

  private val _speedDialDao: Lazy<SpeedDialDao> = lazy {
    SpeedDialDao_Impl(this)
  }

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(68, "0831837f24ebb6bd585e8f159fbc8e5b", "24e884ba3158dc174fe6f9272b746b2d") {
      public override suspend fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `song` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `customTitle` TEXT DEFAULT NULL, `customArtist` TEXT DEFAULT NULL, `duration` INTEGER NOT NULL, `thumbnailUrl` TEXT, `albumId` TEXT, `albumName` TEXT, `explicit` INTEGER NOT NULL DEFAULT 0, `year` INTEGER, `date` INTEGER, `dateModified` INTEGER, `liked` INTEGER NOT NULL, `likedDate` INTEGER, `totalPlayTime` INTEGER NOT NULL, `inLibrary` INTEGER, `dateDownload` INTEGER, `isLocal` INTEGER NOT NULL DEFAULT 0, `libraryAddToken` TEXT, `libraryRemoveToken` TEXT, `lyricsOffset` INTEGER NOT NULL DEFAULT 0, `romanizeLyrics` INTEGER NOT NULL DEFAULT 1, `isDownloaded` INTEGER NOT NULL DEFAULT 0, `isUploaded` INTEGER NOT NULL DEFAULT 0, `isVideo` INTEGER NOT NULL DEFAULT 0, `isEpisode` INTEGER NOT NULL DEFAULT 0, `playbackPosition` INTEGER DEFAULT NULL, `uploadEntityId` TEXT DEFAULT NULL, `isCached` INTEGER NOT NULL DEFAULT 0, `explicitness` INTEGER DEFAULT NULL, `isUnavailable` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_song_inLibrary` ON `song` (`inLibrary`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_song_albumId` ON `song` (`albumId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `artist` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `thumbnailUrl` TEXT, `channelId` TEXT, `lastUpdateTime` INTEGER NOT NULL, `bookmarkedAt` INTEGER, `isLocal` INTEGER NOT NULL DEFAULT 0, `isPodcastChannel` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `album` (`id` TEXT NOT NULL, `playlistId` TEXT, `title` TEXT NOT NULL, `year` INTEGER, `thumbnailUrl` TEXT, `themeColor` INTEGER, `songCount` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `explicit` INTEGER NOT NULL DEFAULT 0, `lastUpdateTime` INTEGER NOT NULL, `bookmarkedAt` INTEGER, `likedDate` INTEGER, `inLibrary` INTEGER, `isLocal` INTEGER NOT NULL DEFAULT 0, `isUploaded` INTEGER NOT NULL DEFAULT 0, `description` TEXT, `otherVersions` TEXT, `tracksComplete` INTEGER, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `playlist` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `browseId` TEXT, `createdAt` INTEGER, `lastUpdateTime` INTEGER, `isEditable` INTEGER NOT NULL DEFAULT 1, `bookmarkedAt` INTEGER, `remoteSongCount` INTEGER, `playEndpointParams` TEXT, `thumbnailUrl` TEXT, `shuffleEndpointParams` TEXT, `radioEndpointParams` TEXT, `isLocal` INTEGER NOT NULL DEFAULT 0, `isAutoSync` INTEGER NOT NULL DEFAULT 0, `description` TEXT, `customThumbnailUrl` TEXT, `remoteHeader` TEXT, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_playlist_browseId` ON `playlist` (`browseId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `song_artist_map` (`songId` TEXT NOT NULL, `artistId` TEXT NOT NULL, `position` INTEGER NOT NULL, PRIMARY KEY(`songId`, `artistId`), FOREIGN KEY(`songId`) REFERENCES `song`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`artistId`) REFERENCES `artist`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_song_artist_map_songId` ON `song_artist_map` (`songId`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_song_artist_map_artistId` ON `song_artist_map` (`artistId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `song_album_map` (`songId` TEXT NOT NULL, `albumId` TEXT NOT NULL, `index` INTEGER NOT NULL, PRIMARY KEY(`songId`, `albumId`), FOREIGN KEY(`songId`) REFERENCES `song`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`albumId`) REFERENCES `album`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_song_album_map_songId` ON `song_album_map` (`songId`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_song_album_map_albumId` ON `song_album_map` (`albumId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `album_artist_map` (`albumId` TEXT NOT NULL, `artistId` TEXT NOT NULL, `order` INTEGER NOT NULL, PRIMARY KEY(`albumId`, `artistId`), FOREIGN KEY(`albumId`) REFERENCES `album`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`artistId`) REFERENCES `artist`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_album_artist_map_albumId` ON `album_artist_map` (`albumId`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_album_artist_map_artistId` ON `album_artist_map` (`artistId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `playlist_song_map` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `playlistId` TEXT NOT NULL, `songId` TEXT NOT NULL, `position` INTEGER NOT NULL, `setVideoId` TEXT, FOREIGN KEY(`playlistId`) REFERENCES `playlist`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`songId`) REFERENCES `song`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_playlist_song_map_playlistId_position` ON `playlist_song_map` (`playlistId`, `position`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_playlist_song_map_playlistId` ON `playlist_song_map` (`playlistId`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_playlist_song_map_songId` ON `playlist_song_map` (`songId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `import_track_match` (`playlistId` TEXT NOT NULL, `provider` TEXT NOT NULL, `trackKey` TEXT NOT NULL, `songId` TEXT NOT NULL, PRIMARY KEY(`playlistId`, `provider`, `trackKey`), FOREIGN KEY(`playlistId`) REFERENCES `playlist`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`songId`) REFERENCES `song`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_import_track_match_songId` ON `import_track_match` (`songId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `search_history` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `query` TEXT NOT NULL)")
        connection.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_search_history_query` ON `search_history` (`query`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `format` (`id` TEXT NOT NULL, `itag` INTEGER NOT NULL, `mimeType` TEXT NOT NULL, `codecs` TEXT NOT NULL, `bitrate` INTEGER NOT NULL, `sampleRate` INTEGER, `contentLength` INTEGER NOT NULL, `loudnessDb` REAL, `perceptualLoudnessDb` REAL, `playbackUrl` TEXT, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `lyrics` (`id` TEXT NOT NULL, `lyrics` TEXT NOT NULL, `provider` TEXT NOT NULL DEFAULT 'Unknown', `translatedLyrics` TEXT NOT NULL DEFAULT '', `translationLanguage` TEXT NOT NULL DEFAULT '', `translationMode` TEXT NOT NULL DEFAULT '', `translationSourceHash` TEXT NOT NULL DEFAULT '', `translationConfigKey` TEXT NOT NULL DEFAULT '', `translationNotNeeded` INTEGER NOT NULL DEFAULT 0, `offsetMs` INTEGER NOT NULL DEFAULT 0, `isUserSelected` INTEGER NOT NULL DEFAULT 0, `isLegacyProtected` INTEGER NOT NULL DEFAULT 0, `userLyrics` TEXT, `userLyricsDraft` TEXT, `stashedUserLyrics` TEXT, `stashedUserLyricsDraft` TEXT, `missLookupKey` TEXT, `missExpiresAt` INTEGER, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `event` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `songId` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `playTime` INTEGER NOT NULL, `playTimeKnown` INTEGER NOT NULL DEFAULT 1, `source` TEXT NOT NULL DEFAULT 'LOCAL', `remoteFeedbackToken` TEXT, `remoteSynced` INTEGER NOT NULL DEFAULT 0, `remoteDateLabel` TEXT, `remoteAccountKey` TEXT, `remoteOrder` INTEGER NOT NULL DEFAULT 0, FOREIGN KEY(`songId`) REFERENCES `song`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
        connection.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_event_remoteFeedbackToken` ON `event` (`remoteFeedbackToken`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_event_timestamp` ON `event` (`timestamp`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_event_songId_timestamp_remoteOrder_id` ON `event` (`songId`, `timestamp`, `remoteOrder`, `id`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_event_songId` ON `event` (`songId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `history_snapshot` (`eventId` INTEGER NOT NULL, `title` TEXT NOT NULL, `artists` TEXT NOT NULL, `album` TEXT, `duration` INTEGER, `thumbnailUrl` TEXT, `remoteFeedbackToken` TEXT, `artistNamesJson` TEXT, `albumId` TEXT, PRIMARY KEY(`eventId`), FOREIGN KEY(`eventId`) REFERENCES `event`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
        connection.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_history_snapshot_eventId` ON `history_snapshot` (`eventId`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_history_snapshot_remoteFeedbackToken` ON `history_snapshot` (`remoteFeedbackToken`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `history_stat_exclusion` (`kind` TEXT NOT NULL, `value` TEXT NOT NULL, `encodedValue` TEXT NOT NULL, PRIMARY KEY(`kind`, `value`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `history_provenance` (`source` TEXT NOT NULL, `legacyId` INTEGER NOT NULL, `songId` TEXT NOT NULL, `playedAt` INTEGER NOT NULL, `remoteFeedbackToken` TEXT, `eventId` INTEGER, PRIMARY KEY(`source`, `legacyId`), FOREIGN KEY(`eventId`) REFERENCES `event`(`id`) ON UPDATE NO ACTION ON DELETE SET NULL )")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_history_provenance_eventId` ON `history_provenance` (`eventId`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_history_provenance_legacyId_songId` ON `history_provenance` (`legacyId`, `songId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `history_import_policy` (`id` INTEGER NOT NULL, `enabled` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `related_song_map` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `songId` TEXT NOT NULL, `relatedSongId` TEXT NOT NULL, FOREIGN KEY(`songId`) REFERENCES `song`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`relatedSongId`) REFERENCES `song`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_related_song_map_songId` ON `related_song_map` (`songId`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_related_song_map_relatedSongId` ON `related_song_map` (`relatedSongId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `set_video_id` (`videoId` TEXT NOT NULL, `setVideoId` TEXT, PRIMARY KEY(`videoId`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `playCount` (`song` TEXT NOT NULL, `year` INTEGER NOT NULL, `month` INTEGER NOT NULL, `count` INTEGER NOT NULL, PRIMARY KEY(`song`, `year`, `month`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `recognition_history` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `trackId` TEXT NOT NULL, `title` TEXT NOT NULL, `artist` TEXT NOT NULL, `album` TEXT, `coverArtUrl` TEXT, `coverArtHqUrl` TEXT, `genre` TEXT, `releaseDate` TEXT, `label` TEXT, `shazamUrl` TEXT, `appleMusicUrl` TEXT, `spotifyUrl` TEXT, `isrc` TEXT, `youtubeVideoId` TEXT, `recognizedAt` INTEGER NOT NULL, `liked` INTEGER NOT NULL)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_recognition_history_trackId` ON `recognition_history` (`trackId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `speed_dial` (`id` TEXT NOT NULL, `secondaryId` TEXT, `title` TEXT NOT NULL, `subtitle` TEXT, `subtitleIds` TEXT, `thumbnailUrl` TEXT, `type` TEXT NOT NULL, `explicit` INTEGER NOT NULL, `index` INTEGER NOT NULL, `createDate` INTEGER NOT NULL, `albumId` TEXT, `albumName` TEXT, `musicVideoType` TEXT, `explicitness` INTEGER, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `podcast` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `author` TEXT, `thumbnailUrl` TEXT, `channelId` TEXT, `bookmarkedAt` INTEGER, `lastUpdateTime` INTEGER NOT NULL, `libraryAddToken` TEXT, `libraryRemoveToken` TEXT, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `cached_audio` (`songId` TEXT NOT NULL, `title` TEXT NOT NULL, `artist` TEXT NOT NULL, `album` TEXT, `thumbnailUrl` TEXT, `filePath` TEXT NOT NULL, `mimeType` TEXT, `fileSize` INTEGER NOT NULL, `cachedAt` INTEGER NOT NULL, `lastAccessedAt` INTEGER NOT NULL, `cacheLocation` TEXT NOT NULL, `kind` TEXT NOT NULL, PRIMARY KEY(`songId`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `pending_scrobble` (`id` TEXT NOT NULL, `provider` TEXT NOT NULL, `account` TEXT NOT NULL, `track` TEXT NOT NULL, `artist` TEXT NOT NULL, `album` TEXT, `albumArtist` TEXT, `duration` INTEGER, `timestamp` INTEGER NOT NULL, `attemptCount` INTEGER NOT NULL, `nextAttemptAtMs` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE VIEW `sorted_song_artist_map` AS SELECT * FROM song_artist_map ORDER BY position")
        connection.execSQL("CREATE VIEW `sorted_song_album_map` AS SELECT * FROM song_album_map ORDER BY `index`")
        connection.execSQL("CREATE VIEW `playlist_song_map_preview` AS SELECT * FROM playlist_song_map WHERE position <= 3 ORDER BY position")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '0831837f24ebb6bd585e8f159fbc8e5b')")
      }

      public override suspend fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `song`")
        connection.execSQL("DROP TABLE IF EXISTS `artist`")
        connection.execSQL("DROP TABLE IF EXISTS `album`")
        connection.execSQL("DROP TABLE IF EXISTS `playlist`")
        connection.execSQL("DROP TABLE IF EXISTS `song_artist_map`")
        connection.execSQL("DROP TABLE IF EXISTS `song_album_map`")
        connection.execSQL("DROP TABLE IF EXISTS `album_artist_map`")
        connection.execSQL("DROP TABLE IF EXISTS `playlist_song_map`")
        connection.execSQL("DROP TABLE IF EXISTS `import_track_match`")
        connection.execSQL("DROP TABLE IF EXISTS `search_history`")
        connection.execSQL("DROP TABLE IF EXISTS `format`")
        connection.execSQL("DROP TABLE IF EXISTS `lyrics`")
        connection.execSQL("DROP TABLE IF EXISTS `event`")
        connection.execSQL("DROP TABLE IF EXISTS `history_snapshot`")
        connection.execSQL("DROP TABLE IF EXISTS `history_stat_exclusion`")
        connection.execSQL("DROP TABLE IF EXISTS `history_provenance`")
        connection.execSQL("DROP TABLE IF EXISTS `history_import_policy`")
        connection.execSQL("DROP TABLE IF EXISTS `related_song_map`")
        connection.execSQL("DROP TABLE IF EXISTS `set_video_id`")
        connection.execSQL("DROP TABLE IF EXISTS `playCount`")
        connection.execSQL("DROP TABLE IF EXISTS `recognition_history`")
        connection.execSQL("DROP TABLE IF EXISTS `speed_dial`")
        connection.execSQL("DROP TABLE IF EXISTS `podcast`")
        connection.execSQL("DROP TABLE IF EXISTS `cached_audio`")
        connection.execSQL("DROP TABLE IF EXISTS `pending_scrobble`")
        connection.execSQL("DROP VIEW IF EXISTS `sorted_song_artist_map`")
        connection.execSQL("DROP VIEW IF EXISTS `sorted_song_album_map`")
        connection.execSQL("DROP VIEW IF EXISTS `playlist_song_map_preview`")
      }

      public override suspend fun onCreate(connection: SQLiteConnection) {
      }

      public override suspend fun onOpen(connection: SQLiteConnection) {
        connection.execSQL("PRAGMA foreign_keys = ON")
        internalInitInvalidationTracker(connection)
      }

      public override suspend fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override suspend fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override suspend fun onValidateSchema(connection: SQLiteConnection): RoomOpenDelegate.ValidationResult {
        val _columnsSong: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsSong.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("title", TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("customTitle", TableInfo.Column("customTitle", "TEXT", false, 0, "NULL", TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("customArtist", TableInfo.Column("customArtist", "TEXT", false, 0, "NULL", TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("duration", TableInfo.Column("duration", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("thumbnailUrl", TableInfo.Column("thumbnailUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("albumId", TableInfo.Column("albumId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("albumName", TableInfo.Column("albumName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("explicit", TableInfo.Column("explicit", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("year", TableInfo.Column("year", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("date", TableInfo.Column("date", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("dateModified", TableInfo.Column("dateModified", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("liked", TableInfo.Column("liked", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("likedDate", TableInfo.Column("likedDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("totalPlayTime", TableInfo.Column("totalPlayTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("inLibrary", TableInfo.Column("inLibrary", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("dateDownload", TableInfo.Column("dateDownload", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("isLocal", TableInfo.Column("isLocal", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("libraryAddToken", TableInfo.Column("libraryAddToken", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("libraryRemoveToken", TableInfo.Column("libraryRemoveToken", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("lyricsOffset", TableInfo.Column("lyricsOffset", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("romanizeLyrics", TableInfo.Column("romanizeLyrics", "INTEGER", true, 0, "1", TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("isDownloaded", TableInfo.Column("isDownloaded", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("isUploaded", TableInfo.Column("isUploaded", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("isVideo", TableInfo.Column("isVideo", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("isEpisode", TableInfo.Column("isEpisode", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("playbackPosition", TableInfo.Column("playbackPosition", "INTEGER", false, 0, "NULL", TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("uploadEntityId", TableInfo.Column("uploadEntityId", "TEXT", false, 0, "NULL", TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("isCached", TableInfo.Column("isCached", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("explicitness", TableInfo.Column("explicitness", "INTEGER", false, 0, "NULL", TableInfo.CREATED_FROM_ENTITY))
        _columnsSong.put("isUnavailable", TableInfo.Column("isUnavailable", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysSong: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesSong: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesSong.add(TableInfo.Index("index_song_inLibrary", false, listOf("inLibrary"), listOf("ASC")))
        _indicesSong.add(TableInfo.Index("index_song_albumId", false, listOf("albumId"), listOf("ASC")))
        val _infoSong: TableInfo = TableInfo("song", _columnsSong, _foreignKeysSong, _indicesSong)
        val _existingSong: TableInfo = tableInfoRead(connection, "song")
        if (!_infoSong.equals(_existingSong)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |song(com.metrolist.shared.db.entities.SongEntity).
              | Expected:
              |""".trimMargin() + _infoSong + """
              |
              | Found:
              |""".trimMargin() + _existingSong)
        }
        val _columnsArtist: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsArtist.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsArtist.put("name", TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsArtist.put("thumbnailUrl", TableInfo.Column("thumbnailUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsArtist.put("channelId", TableInfo.Column("channelId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsArtist.put("lastUpdateTime", TableInfo.Column("lastUpdateTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsArtist.put("bookmarkedAt", TableInfo.Column("bookmarkedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsArtist.put("isLocal", TableInfo.Column("isLocal", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsArtist.put("isPodcastChannel", TableInfo.Column("isPodcastChannel", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysArtist: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesArtist: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoArtist: TableInfo = TableInfo("artist", _columnsArtist, _foreignKeysArtist, _indicesArtist)
        val _existingArtist: TableInfo = tableInfoRead(connection, "artist")
        if (!_infoArtist.equals(_existingArtist)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |artist(com.metrolist.shared.db.entities.ArtistEntity).
              | Expected:
              |""".trimMargin() + _infoArtist + """
              |
              | Found:
              |""".trimMargin() + _existingArtist)
        }
        val _columnsAlbum: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsAlbum.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbum.put("playlistId", TableInfo.Column("playlistId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbum.put("title", TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbum.put("year", TableInfo.Column("year", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbum.put("thumbnailUrl", TableInfo.Column("thumbnailUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbum.put("themeColor", TableInfo.Column("themeColor", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbum.put("songCount", TableInfo.Column("songCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbum.put("duration", TableInfo.Column("duration", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbum.put("explicit", TableInfo.Column("explicit", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbum.put("lastUpdateTime", TableInfo.Column("lastUpdateTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbum.put("bookmarkedAt", TableInfo.Column("bookmarkedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbum.put("likedDate", TableInfo.Column("likedDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbum.put("inLibrary", TableInfo.Column("inLibrary", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbum.put("isLocal", TableInfo.Column("isLocal", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbum.put("isUploaded", TableInfo.Column("isUploaded", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbum.put("description", TableInfo.Column("description", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbum.put("otherVersions", TableInfo.Column("otherVersions", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbum.put("tracksComplete", TableInfo.Column("tracksComplete", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysAlbum: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesAlbum: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoAlbum: TableInfo = TableInfo("album", _columnsAlbum, _foreignKeysAlbum, _indicesAlbum)
        val _existingAlbum: TableInfo = tableInfoRead(connection, "album")
        if (!_infoAlbum.equals(_existingAlbum)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |album(com.metrolist.shared.db.entities.AlbumEntity).
              | Expected:
              |""".trimMargin() + _infoAlbum + """
              |
              | Found:
              |""".trimMargin() + _existingAlbum)
        }
        val _columnsPlaylist: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsPlaylist.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylist.put("name", TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylist.put("browseId", TableInfo.Column("browseId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylist.put("createdAt", TableInfo.Column("createdAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylist.put("lastUpdateTime", TableInfo.Column("lastUpdateTime", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylist.put("isEditable", TableInfo.Column("isEditable", "INTEGER", true, 0, "1", TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylist.put("bookmarkedAt", TableInfo.Column("bookmarkedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylist.put("remoteSongCount", TableInfo.Column("remoteSongCount", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylist.put("playEndpointParams", TableInfo.Column("playEndpointParams", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylist.put("thumbnailUrl", TableInfo.Column("thumbnailUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylist.put("shuffleEndpointParams", TableInfo.Column("shuffleEndpointParams", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylist.put("radioEndpointParams", TableInfo.Column("radioEndpointParams", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylist.put("isLocal", TableInfo.Column("isLocal", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylist.put("isAutoSync", TableInfo.Column("isAutoSync", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylist.put("description", TableInfo.Column("description", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylist.put("customThumbnailUrl", TableInfo.Column("customThumbnailUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylist.put("remoteHeader", TableInfo.Column("remoteHeader", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysPlaylist: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesPlaylist: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesPlaylist.add(TableInfo.Index("index_playlist_browseId", false, listOf("browseId"), listOf("ASC")))
        val _infoPlaylist: TableInfo = TableInfo("playlist", _columnsPlaylist, _foreignKeysPlaylist, _indicesPlaylist)
        val _existingPlaylist: TableInfo = tableInfoRead(connection, "playlist")
        if (!_infoPlaylist.equals(_existingPlaylist)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |playlist(com.metrolist.shared.db.entities.PlaylistEntity).
              | Expected:
              |""".trimMargin() + _infoPlaylist + """
              |
              | Found:
              |""".trimMargin() + _existingPlaylist)
        }
        val _columnsSongArtistMap: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsSongArtistMap.put("songId", TableInfo.Column("songId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSongArtistMap.put("artistId", TableInfo.Column("artistId", "TEXT", true, 2, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSongArtistMap.put("position", TableInfo.Column("position", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysSongArtistMap: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysSongArtistMap.add(TableInfo.ForeignKey("song", "CASCADE", "NO ACTION", listOf("songId"), listOf("id")))
        _foreignKeysSongArtistMap.add(TableInfo.ForeignKey("artist", "CASCADE", "NO ACTION", listOf("artistId"), listOf("id")))
        val _indicesSongArtistMap: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesSongArtistMap.add(TableInfo.Index("index_song_artist_map_songId", false, listOf("songId"), listOf("ASC")))
        _indicesSongArtistMap.add(TableInfo.Index("index_song_artist_map_artistId", false, listOf("artistId"), listOf("ASC")))
        val _infoSongArtistMap: TableInfo = TableInfo("song_artist_map", _columnsSongArtistMap, _foreignKeysSongArtistMap, _indicesSongArtistMap)
        val _existingSongArtistMap: TableInfo = tableInfoRead(connection, "song_artist_map")
        if (!_infoSongArtistMap.equals(_existingSongArtistMap)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |song_artist_map(com.metrolist.shared.db.entities.SongArtistMap).
              | Expected:
              |""".trimMargin() + _infoSongArtistMap + """
              |
              | Found:
              |""".trimMargin() + _existingSongArtistMap)
        }
        val _columnsSongAlbumMap: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsSongAlbumMap.put("songId", TableInfo.Column("songId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSongAlbumMap.put("albumId", TableInfo.Column("albumId", "TEXT", true, 2, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSongAlbumMap.put("index", TableInfo.Column("index", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysSongAlbumMap: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysSongAlbumMap.add(TableInfo.ForeignKey("song", "CASCADE", "NO ACTION", listOf("songId"), listOf("id")))
        _foreignKeysSongAlbumMap.add(TableInfo.ForeignKey("album", "CASCADE", "NO ACTION", listOf("albumId"), listOf("id")))
        val _indicesSongAlbumMap: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesSongAlbumMap.add(TableInfo.Index("index_song_album_map_songId", false, listOf("songId"), listOf("ASC")))
        _indicesSongAlbumMap.add(TableInfo.Index("index_song_album_map_albumId", false, listOf("albumId"), listOf("ASC")))
        val _infoSongAlbumMap: TableInfo = TableInfo("song_album_map", _columnsSongAlbumMap, _foreignKeysSongAlbumMap, _indicesSongAlbumMap)
        val _existingSongAlbumMap: TableInfo = tableInfoRead(connection, "song_album_map")
        if (!_infoSongAlbumMap.equals(_existingSongAlbumMap)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |song_album_map(com.metrolist.shared.db.entities.SongAlbumMap).
              | Expected:
              |""".trimMargin() + _infoSongAlbumMap + """
              |
              | Found:
              |""".trimMargin() + _existingSongAlbumMap)
        }
        val _columnsAlbumArtistMap: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsAlbumArtistMap.put("albumId", TableInfo.Column("albumId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbumArtistMap.put("artistId", TableInfo.Column("artistId", "TEXT", true, 2, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAlbumArtistMap.put("order", TableInfo.Column("order", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysAlbumArtistMap: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysAlbumArtistMap.add(TableInfo.ForeignKey("album", "CASCADE", "NO ACTION", listOf("albumId"), listOf("id")))
        _foreignKeysAlbumArtistMap.add(TableInfo.ForeignKey("artist", "CASCADE", "NO ACTION", listOf("artistId"), listOf("id")))
        val _indicesAlbumArtistMap: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesAlbumArtistMap.add(TableInfo.Index("index_album_artist_map_albumId", false, listOf("albumId"), listOf("ASC")))
        _indicesAlbumArtistMap.add(TableInfo.Index("index_album_artist_map_artistId", false, listOf("artistId"), listOf("ASC")))
        val _infoAlbumArtistMap: TableInfo = TableInfo("album_artist_map", _columnsAlbumArtistMap, _foreignKeysAlbumArtistMap, _indicesAlbumArtistMap)
        val _existingAlbumArtistMap: TableInfo = tableInfoRead(connection, "album_artist_map")
        if (!_infoAlbumArtistMap.equals(_existingAlbumArtistMap)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |album_artist_map(com.metrolist.shared.db.entities.AlbumArtistMap).
              | Expected:
              |""".trimMargin() + _infoAlbumArtistMap + """
              |
              | Found:
              |""".trimMargin() + _existingAlbumArtistMap)
        }
        val _columnsPlaylistSongMap: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsPlaylistSongMap.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylistSongMap.put("playlistId", TableInfo.Column("playlistId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylistSongMap.put("songId", TableInfo.Column("songId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylistSongMap.put("position", TableInfo.Column("position", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaylistSongMap.put("setVideoId", TableInfo.Column("setVideoId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysPlaylistSongMap: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysPlaylistSongMap.add(TableInfo.ForeignKey("playlist", "CASCADE", "NO ACTION", listOf("playlistId"), listOf("id")))
        _foreignKeysPlaylistSongMap.add(TableInfo.ForeignKey("song", "CASCADE", "NO ACTION", listOf("songId"), listOf("id")))
        val _indicesPlaylistSongMap: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesPlaylistSongMap.add(TableInfo.Index("index_playlist_song_map_playlistId_position", false, listOf("playlistId", "position"), listOf("ASC", "ASC")))
        _indicesPlaylistSongMap.add(TableInfo.Index("index_playlist_song_map_playlistId", false, listOf("playlistId"), listOf("ASC")))
        _indicesPlaylistSongMap.add(TableInfo.Index("index_playlist_song_map_songId", false, listOf("songId"), listOf("ASC")))
        val _infoPlaylistSongMap: TableInfo = TableInfo("playlist_song_map", _columnsPlaylistSongMap, _foreignKeysPlaylistSongMap, _indicesPlaylistSongMap)
        val _existingPlaylistSongMap: TableInfo = tableInfoRead(connection, "playlist_song_map")
        if (!_infoPlaylistSongMap.equals(_existingPlaylistSongMap)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |playlist_song_map(com.metrolist.shared.db.entities.PlaylistSongMap).
              | Expected:
              |""".trimMargin() + _infoPlaylistSongMap + """
              |
              | Found:
              |""".trimMargin() + _existingPlaylistSongMap)
        }
        val _columnsImportTrackMatch: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsImportTrackMatch.put("playlistId", TableInfo.Column("playlistId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsImportTrackMatch.put("provider", TableInfo.Column("provider", "TEXT", true, 2, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsImportTrackMatch.put("trackKey", TableInfo.Column("trackKey", "TEXT", true, 3, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsImportTrackMatch.put("songId", TableInfo.Column("songId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysImportTrackMatch: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysImportTrackMatch.add(TableInfo.ForeignKey("playlist", "CASCADE", "NO ACTION", listOf("playlistId"), listOf("id")))
        _foreignKeysImportTrackMatch.add(TableInfo.ForeignKey("song", "CASCADE", "NO ACTION", listOf("songId"), listOf("id")))
        val _indicesImportTrackMatch: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesImportTrackMatch.add(TableInfo.Index("index_import_track_match_songId", false, listOf("songId"), listOf("ASC")))
        val _infoImportTrackMatch: TableInfo = TableInfo("import_track_match", _columnsImportTrackMatch, _foreignKeysImportTrackMatch, _indicesImportTrackMatch)
        val _existingImportTrackMatch: TableInfo = tableInfoRead(connection, "import_track_match")
        if (!_infoImportTrackMatch.equals(_existingImportTrackMatch)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |import_track_match(com.metrolist.shared.db.entities.ImportTrackMatch).
              | Expected:
              |""".trimMargin() + _infoImportTrackMatch + """
              |
              | Found:
              |""".trimMargin() + _existingImportTrackMatch)
        }
        val _columnsSearchHistory: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsSearchHistory.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSearchHistory.put("query", TableInfo.Column("query", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysSearchHistory: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesSearchHistory: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesSearchHistory.add(TableInfo.Index("index_search_history_query", true, listOf("query"), listOf("ASC")))
        val _infoSearchHistory: TableInfo = TableInfo("search_history", _columnsSearchHistory, _foreignKeysSearchHistory, _indicesSearchHistory)
        val _existingSearchHistory: TableInfo = tableInfoRead(connection, "search_history")
        if (!_infoSearchHistory.equals(_existingSearchHistory)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |search_history(com.metrolist.shared.db.entities.SearchHistory).
              | Expected:
              |""".trimMargin() + _infoSearchHistory + """
              |
              | Found:
              |""".trimMargin() + _existingSearchHistory)
        }
        val _columnsFormat: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsFormat.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFormat.put("itag", TableInfo.Column("itag", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFormat.put("mimeType", TableInfo.Column("mimeType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFormat.put("codecs", TableInfo.Column("codecs", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFormat.put("bitrate", TableInfo.Column("bitrate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFormat.put("sampleRate", TableInfo.Column("sampleRate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFormat.put("contentLength", TableInfo.Column("contentLength", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFormat.put("loudnessDb", TableInfo.Column("loudnessDb", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFormat.put("perceptualLoudnessDb", TableInfo.Column("perceptualLoudnessDb", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsFormat.put("playbackUrl", TableInfo.Column("playbackUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysFormat: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesFormat: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoFormat: TableInfo = TableInfo("format", _columnsFormat, _foreignKeysFormat, _indicesFormat)
        val _existingFormat: TableInfo = tableInfoRead(connection, "format")
        if (!_infoFormat.equals(_existingFormat)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |format(com.metrolist.shared.db.entities.FormatEntity).
              | Expected:
              |""".trimMargin() + _infoFormat + """
              |
              | Found:
              |""".trimMargin() + _existingFormat)
        }
        val _columnsLyrics: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsLyrics.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsLyrics.put("lyrics", TableInfo.Column("lyrics", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsLyrics.put("provider", TableInfo.Column("provider", "TEXT", true, 0, "'Unknown'", TableInfo.CREATED_FROM_ENTITY))
        _columnsLyrics.put("translatedLyrics", TableInfo.Column("translatedLyrics", "TEXT", true, 0, "''", TableInfo.CREATED_FROM_ENTITY))
        _columnsLyrics.put("translationLanguage", TableInfo.Column("translationLanguage", "TEXT", true, 0, "''", TableInfo.CREATED_FROM_ENTITY))
        _columnsLyrics.put("translationMode", TableInfo.Column("translationMode", "TEXT", true, 0, "''", TableInfo.CREATED_FROM_ENTITY))
        _columnsLyrics.put("translationSourceHash", TableInfo.Column("translationSourceHash", "TEXT", true, 0, "''", TableInfo.CREATED_FROM_ENTITY))
        _columnsLyrics.put("translationConfigKey", TableInfo.Column("translationConfigKey", "TEXT", true, 0, "''", TableInfo.CREATED_FROM_ENTITY))
        _columnsLyrics.put("translationNotNeeded", TableInfo.Column("translationNotNeeded", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsLyrics.put("offsetMs", TableInfo.Column("offsetMs", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsLyrics.put("isUserSelected", TableInfo.Column("isUserSelected", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsLyrics.put("isLegacyProtected", TableInfo.Column("isLegacyProtected", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsLyrics.put("userLyrics", TableInfo.Column("userLyrics", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsLyrics.put("userLyricsDraft", TableInfo.Column("userLyricsDraft", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsLyrics.put("stashedUserLyrics", TableInfo.Column("stashedUserLyrics", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsLyrics.put("stashedUserLyricsDraft", TableInfo.Column("stashedUserLyricsDraft", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsLyrics.put("missLookupKey", TableInfo.Column("missLookupKey", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsLyrics.put("missExpiresAt", TableInfo.Column("missExpiresAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysLyrics: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesLyrics: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoLyrics: TableInfo = TableInfo("lyrics", _columnsLyrics, _foreignKeysLyrics, _indicesLyrics)
        val _existingLyrics: TableInfo = tableInfoRead(connection, "lyrics")
        if (!_infoLyrics.equals(_existingLyrics)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |lyrics(com.metrolist.shared.db.entities.LyricsEntity).
              | Expected:
              |""".trimMargin() + _infoLyrics + """
              |
              | Found:
              |""".trimMargin() + _existingLyrics)
        }
        val _columnsEvent: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsEvent.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsEvent.put("songId", TableInfo.Column("songId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsEvent.put("timestamp", TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsEvent.put("playTime", TableInfo.Column("playTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsEvent.put("playTimeKnown", TableInfo.Column("playTimeKnown", "INTEGER", true, 0, "1", TableInfo.CREATED_FROM_ENTITY))
        _columnsEvent.put("source", TableInfo.Column("source", "TEXT", true, 0, "'LOCAL'", TableInfo.CREATED_FROM_ENTITY))
        _columnsEvent.put("remoteFeedbackToken", TableInfo.Column("remoteFeedbackToken", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsEvent.put("remoteSynced", TableInfo.Column("remoteSynced", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        _columnsEvent.put("remoteDateLabel", TableInfo.Column("remoteDateLabel", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsEvent.put("remoteAccountKey", TableInfo.Column("remoteAccountKey", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsEvent.put("remoteOrder", TableInfo.Column("remoteOrder", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysEvent: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysEvent.add(TableInfo.ForeignKey("song", "CASCADE", "NO ACTION", listOf("songId"), listOf("id")))
        val _indicesEvent: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesEvent.add(TableInfo.Index("index_event_remoteFeedbackToken", true, listOf("remoteFeedbackToken"), listOf("ASC")))
        _indicesEvent.add(TableInfo.Index("index_event_timestamp", false, listOf("timestamp"), listOf("ASC")))
        _indicesEvent.add(TableInfo.Index("index_event_songId_timestamp_remoteOrder_id", false, listOf("songId", "timestamp", "remoteOrder", "id"), listOf("ASC", "ASC", "ASC", "ASC")))
        _indicesEvent.add(TableInfo.Index("index_event_songId", false, listOf("songId"), listOf("ASC")))
        val _infoEvent: TableInfo = TableInfo("event", _columnsEvent, _foreignKeysEvent, _indicesEvent)
        val _existingEvent: TableInfo = tableInfoRead(connection, "event")
        if (!_infoEvent.equals(_existingEvent)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |event(com.metrolist.shared.db.entities.Event).
              | Expected:
              |""".trimMargin() + _infoEvent + """
              |
              | Found:
              |""".trimMargin() + _existingEvent)
        }
        val _columnsHistorySnapshot: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsHistorySnapshot.put("eventId", TableInfo.Column("eventId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistorySnapshot.put("title", TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistorySnapshot.put("artists", TableInfo.Column("artists", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistorySnapshot.put("album", TableInfo.Column("album", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistorySnapshot.put("duration", TableInfo.Column("duration", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistorySnapshot.put("thumbnailUrl", TableInfo.Column("thumbnailUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistorySnapshot.put("remoteFeedbackToken", TableInfo.Column("remoteFeedbackToken", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistorySnapshot.put("artistNamesJson", TableInfo.Column("artistNamesJson", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistorySnapshot.put("albumId", TableInfo.Column("albumId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysHistorySnapshot: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysHistorySnapshot.add(TableInfo.ForeignKey("event", "CASCADE", "NO ACTION", listOf("eventId"), listOf("id")))
        val _indicesHistorySnapshot: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesHistorySnapshot.add(TableInfo.Index("index_history_snapshot_eventId", true, listOf("eventId"), listOf("ASC")))
        _indicesHistorySnapshot.add(TableInfo.Index("index_history_snapshot_remoteFeedbackToken", false, listOf("remoteFeedbackToken"), listOf("ASC")))
        val _infoHistorySnapshot: TableInfo = TableInfo("history_snapshot", _columnsHistorySnapshot, _foreignKeysHistorySnapshot, _indicesHistorySnapshot)
        val _existingHistorySnapshot: TableInfo = tableInfoRead(connection, "history_snapshot")
        if (!_infoHistorySnapshot.equals(_existingHistorySnapshot)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |history_snapshot(com.metrolist.shared.db.entities.HistorySnapshot).
              | Expected:
              |""".trimMargin() + _infoHistorySnapshot + """
              |
              | Found:
              |""".trimMargin() + _existingHistorySnapshot)
        }
        val _columnsHistoryStatExclusion: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsHistoryStatExclusion.put("kind", TableInfo.Column("kind", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistoryStatExclusion.put("value", TableInfo.Column("value", "TEXT", true, 2, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistoryStatExclusion.put("encodedValue", TableInfo.Column("encodedValue", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysHistoryStatExclusion: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesHistoryStatExclusion: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoHistoryStatExclusion: TableInfo = TableInfo("history_stat_exclusion", _columnsHistoryStatExclusion, _foreignKeysHistoryStatExclusion, _indicesHistoryStatExclusion)
        val _existingHistoryStatExclusion: TableInfo = tableInfoRead(connection, "history_stat_exclusion")
        if (!_infoHistoryStatExclusion.equals(_existingHistoryStatExclusion)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |history_stat_exclusion(com.metrolist.shared.db.entities.HistoryStatExclusion).
              | Expected:
              |""".trimMargin() + _infoHistoryStatExclusion + """
              |
              | Found:
              |""".trimMargin() + _existingHistoryStatExclusion)
        }
        val _columnsHistoryProvenance: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsHistoryProvenance.put("source", TableInfo.Column("source", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistoryProvenance.put("legacyId", TableInfo.Column("legacyId", "INTEGER", true, 2, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistoryProvenance.put("songId", TableInfo.Column("songId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistoryProvenance.put("playedAt", TableInfo.Column("playedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistoryProvenance.put("remoteFeedbackToken", TableInfo.Column("remoteFeedbackToken", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistoryProvenance.put("eventId", TableInfo.Column("eventId", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysHistoryProvenance: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysHistoryProvenance.add(TableInfo.ForeignKey("event", "SET NULL", "NO ACTION", listOf("eventId"), listOf("id")))
        val _indicesHistoryProvenance: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesHistoryProvenance.add(TableInfo.Index("index_history_provenance_eventId", false, listOf("eventId"), listOf("ASC")))
        _indicesHistoryProvenance.add(TableInfo.Index("index_history_provenance_legacyId_songId", false, listOf("legacyId", "songId"), listOf("ASC", "ASC")))
        val _infoHistoryProvenance: TableInfo = TableInfo("history_provenance", _columnsHistoryProvenance, _foreignKeysHistoryProvenance, _indicesHistoryProvenance)
        val _existingHistoryProvenance: TableInfo = tableInfoRead(connection, "history_provenance")
        if (!_infoHistoryProvenance.equals(_existingHistoryProvenance)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |history_provenance(com.metrolist.shared.db.entities.HistoryProvenance).
              | Expected:
              |""".trimMargin() + _infoHistoryProvenance + """
              |
              | Found:
              |""".trimMargin() + _existingHistoryProvenance)
        }
        val _columnsHistoryImportPolicy: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsHistoryImportPolicy.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistoryImportPolicy.put("enabled", TableInfo.Column("enabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysHistoryImportPolicy: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesHistoryImportPolicy: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoHistoryImportPolicy: TableInfo = TableInfo("history_import_policy", _columnsHistoryImportPolicy, _foreignKeysHistoryImportPolicy, _indicesHistoryImportPolicy)
        val _existingHistoryImportPolicy: TableInfo = tableInfoRead(connection, "history_import_policy")
        if (!_infoHistoryImportPolicy.equals(_existingHistoryImportPolicy)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |history_import_policy(com.metrolist.shared.db.entities.HistoryImportPolicy).
              | Expected:
              |""".trimMargin() + _infoHistoryImportPolicy + """
              |
              | Found:
              |""".trimMargin() + _existingHistoryImportPolicy)
        }
        val _columnsRelatedSongMap: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsRelatedSongMap.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRelatedSongMap.put("songId", TableInfo.Column("songId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRelatedSongMap.put("relatedSongId", TableInfo.Column("relatedSongId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysRelatedSongMap: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysRelatedSongMap.add(TableInfo.ForeignKey("song", "CASCADE", "NO ACTION", listOf("songId"), listOf("id")))
        _foreignKeysRelatedSongMap.add(TableInfo.ForeignKey("song", "CASCADE", "NO ACTION", listOf("relatedSongId"), listOf("id")))
        val _indicesRelatedSongMap: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesRelatedSongMap.add(TableInfo.Index("index_related_song_map_songId", false, listOf("songId"), listOf("ASC")))
        _indicesRelatedSongMap.add(TableInfo.Index("index_related_song_map_relatedSongId", false, listOf("relatedSongId"), listOf("ASC")))
        val _infoRelatedSongMap: TableInfo = TableInfo("related_song_map", _columnsRelatedSongMap, _foreignKeysRelatedSongMap, _indicesRelatedSongMap)
        val _existingRelatedSongMap: TableInfo = tableInfoRead(connection, "related_song_map")
        if (!_infoRelatedSongMap.equals(_existingRelatedSongMap)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |related_song_map(com.metrolist.shared.db.entities.RelatedSongMap).
              | Expected:
              |""".trimMargin() + _infoRelatedSongMap + """
              |
              | Found:
              |""".trimMargin() + _existingRelatedSongMap)
        }
        val _columnsSetVideoId: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsSetVideoId.put("videoId", TableInfo.Column("videoId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSetVideoId.put("setVideoId", TableInfo.Column("setVideoId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysSetVideoId: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesSetVideoId: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoSetVideoId: TableInfo = TableInfo("set_video_id", _columnsSetVideoId, _foreignKeysSetVideoId, _indicesSetVideoId)
        val _existingSetVideoId: TableInfo = tableInfoRead(connection, "set_video_id")
        if (!_infoSetVideoId.equals(_existingSetVideoId)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |set_video_id(com.metrolist.shared.db.entities.SetVideoIdEntity).
              | Expected:
              |""".trimMargin() + _infoSetVideoId + """
              |
              | Found:
              |""".trimMargin() + _existingSetVideoId)
        }
        val _columnsPlayCount: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsPlayCount.put("song", TableInfo.Column("song", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlayCount.put("year", TableInfo.Column("year", "INTEGER", true, 2, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlayCount.put("month", TableInfo.Column("month", "INTEGER", true, 3, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlayCount.put("count", TableInfo.Column("count", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysPlayCount: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesPlayCount: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoPlayCount: TableInfo = TableInfo("playCount", _columnsPlayCount, _foreignKeysPlayCount, _indicesPlayCount)
        val _existingPlayCount: TableInfo = tableInfoRead(connection, "playCount")
        if (!_infoPlayCount.equals(_existingPlayCount)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |playCount(com.metrolist.shared.db.entities.PlayCountEntity).
              | Expected:
              |""".trimMargin() + _infoPlayCount + """
              |
              | Found:
              |""".trimMargin() + _existingPlayCount)
        }
        val _columnsRecognitionHistory: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsRecognitionHistory.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRecognitionHistory.put("trackId", TableInfo.Column("trackId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRecognitionHistory.put("title", TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRecognitionHistory.put("artist", TableInfo.Column("artist", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRecognitionHistory.put("album", TableInfo.Column("album", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRecognitionHistory.put("coverArtUrl", TableInfo.Column("coverArtUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRecognitionHistory.put("coverArtHqUrl", TableInfo.Column("coverArtHqUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRecognitionHistory.put("genre", TableInfo.Column("genre", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRecognitionHistory.put("releaseDate", TableInfo.Column("releaseDate", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRecognitionHistory.put("label", TableInfo.Column("label", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRecognitionHistory.put("shazamUrl", TableInfo.Column("shazamUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRecognitionHistory.put("appleMusicUrl", TableInfo.Column("appleMusicUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRecognitionHistory.put("spotifyUrl", TableInfo.Column("spotifyUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRecognitionHistory.put("isrc", TableInfo.Column("isrc", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRecognitionHistory.put("youtubeVideoId", TableInfo.Column("youtubeVideoId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRecognitionHistory.put("recognizedAt", TableInfo.Column("recognizedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRecognitionHistory.put("liked", TableInfo.Column("liked", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysRecognitionHistory: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesRecognitionHistory: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesRecognitionHistory.add(TableInfo.Index("index_recognition_history_trackId", false, listOf("trackId"), listOf("ASC")))
        val _infoRecognitionHistory: TableInfo = TableInfo("recognition_history", _columnsRecognitionHistory, _foreignKeysRecognitionHistory, _indicesRecognitionHistory)
        val _existingRecognitionHistory: TableInfo = tableInfoRead(connection, "recognition_history")
        if (!_infoRecognitionHistory.equals(_existingRecognitionHistory)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |recognition_history(com.metrolist.shared.db.entities.RecognitionHistory).
              | Expected:
              |""".trimMargin() + _infoRecognitionHistory + """
              |
              | Found:
              |""".trimMargin() + _existingRecognitionHistory)
        }
        val _columnsSpeedDial: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsSpeedDial.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSpeedDial.put("secondaryId", TableInfo.Column("secondaryId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSpeedDial.put("title", TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSpeedDial.put("subtitle", TableInfo.Column("subtitle", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSpeedDial.put("subtitleIds", TableInfo.Column("subtitleIds", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSpeedDial.put("thumbnailUrl", TableInfo.Column("thumbnailUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSpeedDial.put("type", TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSpeedDial.put("explicit", TableInfo.Column("explicit", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSpeedDial.put("index", TableInfo.Column("index", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSpeedDial.put("createDate", TableInfo.Column("createDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSpeedDial.put("albumId", TableInfo.Column("albumId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSpeedDial.put("albumName", TableInfo.Column("albumName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSpeedDial.put("musicVideoType", TableInfo.Column("musicVideoType", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSpeedDial.put("explicitness", TableInfo.Column("explicitness", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysSpeedDial: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesSpeedDial: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoSpeedDial: TableInfo = TableInfo("speed_dial", _columnsSpeedDial, _foreignKeysSpeedDial, _indicesSpeedDial)
        val _existingSpeedDial: TableInfo = tableInfoRead(connection, "speed_dial")
        if (!_infoSpeedDial.equals(_existingSpeedDial)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |speed_dial(com.metrolist.shared.db.entities.SpeedDialItem).
              | Expected:
              |""".trimMargin() + _infoSpeedDial + """
              |
              | Found:
              |""".trimMargin() + _existingSpeedDial)
        }
        val _columnsPodcast: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsPodcast.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPodcast.put("title", TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPodcast.put("author", TableInfo.Column("author", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPodcast.put("thumbnailUrl", TableInfo.Column("thumbnailUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPodcast.put("channelId", TableInfo.Column("channelId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPodcast.put("bookmarkedAt", TableInfo.Column("bookmarkedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPodcast.put("lastUpdateTime", TableInfo.Column("lastUpdateTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPodcast.put("libraryAddToken", TableInfo.Column("libraryAddToken", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPodcast.put("libraryRemoveToken", TableInfo.Column("libraryRemoveToken", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysPodcast: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesPodcast: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoPodcast: TableInfo = TableInfo("podcast", _columnsPodcast, _foreignKeysPodcast, _indicesPodcast)
        val _existingPodcast: TableInfo = tableInfoRead(connection, "podcast")
        if (!_infoPodcast.equals(_existingPodcast)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |podcast(com.metrolist.shared.db.entities.PodcastEntity).
              | Expected:
              |""".trimMargin() + _infoPodcast + """
              |
              | Found:
              |""".trimMargin() + _existingPodcast)
        }
        val _columnsCachedAudio: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsCachedAudio.put("songId", TableInfo.Column("songId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCachedAudio.put("title", TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCachedAudio.put("artist", TableInfo.Column("artist", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCachedAudio.put("album", TableInfo.Column("album", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCachedAudio.put("thumbnailUrl", TableInfo.Column("thumbnailUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCachedAudio.put("filePath", TableInfo.Column("filePath", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCachedAudio.put("mimeType", TableInfo.Column("mimeType", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCachedAudio.put("fileSize", TableInfo.Column("fileSize", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCachedAudio.put("cachedAt", TableInfo.Column("cachedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCachedAudio.put("lastAccessedAt", TableInfo.Column("lastAccessedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCachedAudio.put("cacheLocation", TableInfo.Column("cacheLocation", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCachedAudio.put("kind", TableInfo.Column("kind", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysCachedAudio: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesCachedAudio: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoCachedAudio: TableInfo = TableInfo("cached_audio", _columnsCachedAudio, _foreignKeysCachedAudio, _indicesCachedAudio)
        val _existingCachedAudio: TableInfo = tableInfoRead(connection, "cached_audio")
        if (!_infoCachedAudio.equals(_existingCachedAudio)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |cached_audio(com.metrolist.shared.db.entities.CachedAudioEntity).
              | Expected:
              |""".trimMargin() + _infoCachedAudio + """
              |
              | Found:
              |""".trimMargin() + _existingCachedAudio)
        }
        var _result: RoomOpenDelegate.ValidationResult
        _result = onValidateSchema2(connection)
        if (!_result.isValid) {
          return _result
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }

      private suspend fun onValidateSchema2(connection: SQLiteConnection): RoomOpenDelegate.ValidationResult {
        val _columnsPendingScrobble: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsPendingScrobble.put("id", TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPendingScrobble.put("provider", TableInfo.Column("provider", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPendingScrobble.put("account", TableInfo.Column("account", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPendingScrobble.put("track", TableInfo.Column("track", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPendingScrobble.put("artist", TableInfo.Column("artist", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPendingScrobble.put("album", TableInfo.Column("album", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPendingScrobble.put("albumArtist", TableInfo.Column("albumArtist", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPendingScrobble.put("duration", TableInfo.Column("duration", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPendingScrobble.put("timestamp", TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPendingScrobble.put("attemptCount", TableInfo.Column("attemptCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPendingScrobble.put("nextAttemptAtMs", TableInfo.Column("nextAttemptAtMs", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysPendingScrobble: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesPendingScrobble: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoPendingScrobble: TableInfo = TableInfo("pending_scrobble", _columnsPendingScrobble, _foreignKeysPendingScrobble, _indicesPendingScrobble)
        val _existingPendingScrobble: TableInfo = tableInfoRead(connection, "pending_scrobble")
        if (!_infoPendingScrobble.equals(_existingPendingScrobble)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |pending_scrobble(com.metrolist.shared.scrobble.PendingScrobble).
              | Expected:
              |""".trimMargin() + _infoPendingScrobble + """
              |
              | Found:
              |""".trimMargin() + _existingPendingScrobble)
        }
        val _infoSortedSongArtistMap: ViewInfo = ViewInfo("sorted_song_artist_map", "CREATE VIEW `sorted_song_artist_map` AS SELECT * FROM song_artist_map ORDER BY position")
        val _existingSortedSongArtistMap: ViewInfo = viewInfoRead(connection, "sorted_song_artist_map")
        if (!_infoSortedSongArtistMap.equals(_existingSortedSongArtistMap)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |sorted_song_artist_map(com.metrolist.shared.db.entities.SortedSongArtistMap).
              | Expected:
              |""".trimMargin() + _infoSortedSongArtistMap + """
              |
              | Found:
              |""".trimMargin() + _existingSortedSongArtistMap)
        }
        val _infoSortedSongAlbumMap: ViewInfo = ViewInfo("sorted_song_album_map", "CREATE VIEW `sorted_song_album_map` AS SELECT * FROM song_album_map ORDER BY `index`")
        val _existingSortedSongAlbumMap: ViewInfo = viewInfoRead(connection, "sorted_song_album_map")
        if (!_infoSortedSongAlbumMap.equals(_existingSortedSongAlbumMap)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |sorted_song_album_map(com.metrolist.shared.db.entities.SortedSongAlbumMap).
              | Expected:
              |""".trimMargin() + _infoSortedSongAlbumMap + """
              |
              | Found:
              |""".trimMargin() + _existingSortedSongAlbumMap)
        }
        val _infoPlaylistSongMapPreview: ViewInfo = ViewInfo("playlist_song_map_preview", "CREATE VIEW `playlist_song_map_preview` AS SELECT * FROM playlist_song_map WHERE position <= 3 ORDER BY position")
        val _existingPlaylistSongMapPreview: ViewInfo = viewInfoRead(connection, "playlist_song_map_preview")
        if (!_infoPlaylistSongMapPreview.equals(_existingPlaylistSongMapPreview)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |playlist_song_map_preview(com.metrolist.shared.db.entities.PlaylistSongMapPreview).
              | Expected:
              |""".trimMargin() + _infoPlaylistSongMapPreview + """
              |
              | Found:
              |""".trimMargin() + _existingPlaylistSongMapPreview)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    val _tables: MutableSet<String> = mutableSetOf()
    _tables.add("song_artist_map")
    _viewTables.put("sorted_song_artist_map", _tables)
    val _tables_1: MutableSet<String> = mutableSetOf()
    _tables_1.add("song_album_map")
    _viewTables.put("sorted_song_album_map", _tables_1)
    val _tables_2: MutableSet<String> = mutableSetOf()
    _tables_2.add("playlist_song_map")
    _viewTables.put("playlist_song_map_preview", _tables_2)
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "song", "artist", "album", "playlist", "song_artist_map", "song_album_map", "album_artist_map", "playlist_song_map", "import_track_match", "search_history", "format", "lyrics", "event", "history_snapshot", "history_stat_exclusion", "history_provenance", "history_import_policy", "related_song_map", "set_video_id", "playCount", "recognition_history", "speed_dial", "podcast", "cached_audio", "pending_scrobble")
  }

  public override suspend fun clearAllTables() {
    performClear(this, true, "song", "artist", "album", "playlist", "song_artist_map", "song_album_map", "album_artist_map", "playlist_song_map", "import_track_match", "search_history", "format", "lyrics", "event", "history_snapshot", "history_stat_exclusion", "history_provenance", "history_import_policy", "related_song_map", "set_video_id", "playCount", "recognition_history", "speed_dial", "podcast", "cached_audio", "pending_scrobble")
  }

  protected override fun getRequiredColumnTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _columnTypeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _columnTypeConvertersMap.put(PendingScrobbleDao::class, PendingScrobbleDao_Impl.getRequiredColumnConverters())
    _columnTypeConvertersMap.put(DatabaseDao::class, DatabaseDao_Impl.getRequiredColumnConverters())
    _columnTypeConvertersMap.put(ImportTrackMatchDao::class, ImportTrackMatchDao_Impl.getRequiredColumnConverters())
    _columnTypeConvertersMap.put(SpeedDialDao::class, SpeedDialDao_Impl.getRequiredColumnConverters())
    return _columnTypeConvertersMap
  }

  protected override fun getRequiredDaoReturnTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _daoReturnTypeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _daoReturnTypeConvertersMap.put(PendingScrobbleDao::class, PendingScrobbleDao_Impl.getRequiredDaoReturnTypeConverters())
    _daoReturnTypeConvertersMap.put(DatabaseDao::class, DatabaseDao_Impl.getRequiredDaoReturnTypeConverters())
    _daoReturnTypeConvertersMap.put(ImportTrackMatchDao::class, ImportTrackMatchDao_Impl.getRequiredDaoReturnTypeConverters())
    _daoReturnTypeConvertersMap.put(SpeedDialDao::class, SpeedDialDao_Impl.getRequiredDaoReturnTypeConverters())
    return _daoReturnTypeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>): List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }

  public override fun pendingScrobbleDao(): PendingScrobbleDao = _pendingScrobbleDao.value

  public override fun dao(): DatabaseDao = _databaseDao.value

  public override fun importTrackMatchDao(): ImportTrackMatchDao = _importTrackMatchDao.value

  public override fun speedDialDao(): SpeedDialDao = _speedDialDao.value
}

package com.metrolist.shared.db.daos

import androidx.collection.ArrayMap
import androidx.collection.LongSparseArray
import androidx.room3.EntityDeleteOrUpdateAdapter
import androidx.room3.EntityInsertAdapter
import androidx.room3.EntityUpsertAdapter
import androidx.room3.RoomDatabase
import androidx.room3.RoomRawQuery
import androidx.room3.coroutines.createFlow
import androidx.room3.util.appendPlaceholders
import androidx.room3.util.getColumnIndex
import androidx.room3.util.getColumnIndexOrThrow
import androidx.room3.util.getTotalChangedRows
import androidx.room3.util.performInTransactionSuspending
import androidx.room3.util.performSuspending
import androidx.room3.util.recursiveFetchArrayMap
import androidx.room3.util.recursiveFetchLongSparseArray
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.SQLiteStatement
import com.metrolist.shared.db.Converters
import com.metrolist.shared.db.HistoryArtistCredit
import com.metrolist.shared.db.HistoryBucket
import com.metrolist.shared.db.HistoryCatalogNames
import com.metrolist.shared.db.HistoryOrderRow
import com.metrolist.shared.db.HistorySnapshotCredit
import com.metrolist.shared.db.HistorySongCount
import com.metrolist.shared.db.HistoryStatGroup
import com.metrolist.shared.db.HistorySyncRow
import com.metrolist.shared.db.HistoryTotals
import com.metrolist.shared.db.entities.Album
import com.metrolist.shared.db.entities.AlbumArtistMap
import com.metrolist.shared.db.entities.AlbumEntity
import com.metrolist.shared.db.entities.Artist
import com.metrolist.shared.db.entities.ArtistEntity
import com.metrolist.shared.db.entities.CachedAudioEntity
import com.metrolist.shared.db.entities.EpisodeListeningProgress
import com.metrolist.shared.db.entities.Event
import com.metrolist.shared.db.entities.EventWithSong
import com.metrolist.shared.db.entities.FormatEntity
import com.metrolist.shared.db.entities.HistoryProvenance
import com.metrolist.shared.db.entities.HistorySnapshot
import com.metrolist.shared.db.entities.HistoryStatExclusion
import com.metrolist.shared.db.entities.LyricsEntity
import com.metrolist.shared.db.entities.Playlist
import com.metrolist.shared.db.entities.PlaylistEntity
import com.metrolist.shared.db.entities.PlaylistSong
import com.metrolist.shared.db.entities.PlaylistSongMap
import com.metrolist.shared.db.entities.PodcastEntity
import com.metrolist.shared.db.entities.RecognitionHistory
import com.metrolist.shared.db.entities.RelatedSongMap
import com.metrolist.shared.db.entities.SearchHistory
import com.metrolist.shared.db.entities.SetVideoIdEntity
import com.metrolist.shared.db.entities.Song
import com.metrolist.shared.db.entities.SongAlbumMap
import com.metrolist.shared.db.entities.SongArtistMap
import com.metrolist.shared.db.entities.SongEntity
import com.metrolist.shared.model.AlbumItem
import com.metrolist.shared.model.PlaylistItem
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Double
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlin.text.StringBuilder
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDateTime

@Generated(value = ["androidx.room3.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL", "MemberExtensionConflict"])
internal class DatabaseDao_Impl(
  __db: RoomDatabase,
) : DatabaseDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfPodcastEntity: EntityInsertAdapter<PodcastEntity>

  private val __converters: Converters = Converters()

  private val __insertAdapterOfSongEntity: EntityInsertAdapter<SongEntity>

  private val __insertAdapterOfRelatedSongMap: EntityInsertAdapter<RelatedSongMap>

  private val __insertAdapterOfPlaylistEntity: EntityInsertAdapter<PlaylistEntity>

  private val __insertAdapterOfPlaylistSongMap: EntityInsertAdapter<PlaylistSongMap>

  private val __insertAdapterOfRecognitionHistory: EntityInsertAdapter<RecognitionHistory>

  private val __insertAdapterOfEvent: EntityInsertAdapter<Event>

  private val __insertAdapterOfHistorySnapshot: EntityInsertAdapter<HistorySnapshot>

  private val __insertAdapterOfHistoryProvenance: EntityInsertAdapter<HistoryProvenance>

  private val __insertAdapterOfSearchHistory: EntityInsertAdapter<SearchHistory>

  private val __insertAdapterOfSetVideoIdEntity: EntityInsertAdapter<SetVideoIdEntity>

  private val __insertAdapterOfHistoryStatExclusion: EntityInsertAdapter<HistoryStatExclusion>

  private val __deleteAdapterOfPodcastEntity: EntityDeleteOrUpdateAdapter<PodcastEntity>

  private val __deleteAdapterOfSongEntity: EntityDeleteOrUpdateAdapter<SongEntity>

  private val __deleteAdapterOfSongArtistMap: EntityDeleteOrUpdateAdapter<SongArtistMap>

  private val __deleteAdapterOfArtistEntity: EntityDeleteOrUpdateAdapter<ArtistEntity>

  private val __deleteAdapterOfAlbumEntity: EntityDeleteOrUpdateAdapter<AlbumEntity>

  private val __deleteAdapterOfAlbumArtistMap: EntityDeleteOrUpdateAdapter<AlbumArtistMap>

  private val __deleteAdapterOfPlaylistEntity: EntityDeleteOrUpdateAdapter<PlaylistEntity>

  private val __deleteAdapterOfPlaylistSongMap: EntityDeleteOrUpdateAdapter<PlaylistSongMap>

  private val __deleteAdapterOfRecognitionHistory: EntityDeleteOrUpdateAdapter<RecognitionHistory>

  private val __deleteAdapterOfSearchHistory: EntityDeleteOrUpdateAdapter<SearchHistory>

  private val __deleteAdapterOfEvent: EntityDeleteOrUpdateAdapter<Event>

  private val __deleteAdapterOfLyricsEntity: EntityDeleteOrUpdateAdapter<LyricsEntity>

  private val __updateAdapterOfPodcastEntity: EntityDeleteOrUpdateAdapter<PodcastEntity>

  private val __updateAdapterOfSongEntity: EntityDeleteOrUpdateAdapter<SongEntity>

  private val __updateAdapterOfArtistEntity: EntityDeleteOrUpdateAdapter<ArtistEntity>

  private val __updateAdapterOfAlbumEntity: EntityDeleteOrUpdateAdapter<AlbumEntity>

  private val __updateAdapterOfPlaylistSongMap: EntityDeleteOrUpdateAdapter<PlaylistSongMap>

  private val __updateAdapterOfPlaylistEntity: EntityDeleteOrUpdateAdapter<PlaylistEntity>

  private val __upsertAdapterOfSongEntity: EntityUpsertAdapter<SongEntity>

  private val __upsertAdapterOfArtistEntity: EntityUpsertAdapter<ArtistEntity>

  private val __upsertAdapterOfAlbumEntity: EntityUpsertAdapter<AlbumEntity>

  private val __upsertAdapterOfSongArtistMap: EntityUpsertAdapter<SongArtistMap>

  private val __upsertAdapterOfAlbumArtistMap: EntityUpsertAdapter<AlbumArtistMap>

  private val __upsertAdapterOfPodcastEntity: EntityUpsertAdapter<PodcastEntity>

  private val __upsertAdapterOfSongAlbumMap: EntityUpsertAdapter<SongAlbumMap>

  private val __upsertAdapterOfPlaylistEntity: EntityUpsertAdapter<PlaylistEntity>

  private val __upsertAdapterOfLyricsEntity: EntityUpsertAdapter<LyricsEntity>

  private val __upsertAdapterOfFormatEntity: EntityUpsertAdapter<FormatEntity>

  private val __upsertAdapterOfCachedAudioEntity: EntityUpsertAdapter<CachedAudioEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfPodcastEntity = object : EntityInsertAdapter<PodcastEntity>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `podcast` (`id`,`title`,`author`,`thumbnailUrl`,`channelId`,`bookmarkedAt`,`lastUpdateTime`,`libraryAddToken`,`libraryRemoveToken`) VALUES (?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PodcastEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.title)
        val _tmpAuthor: String? = entity.author
        if (_tmpAuthor == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpAuthor)
        }
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpThumbnailUrl)
        }
        val _tmpChannelId: String? = entity.channelId
        if (_tmpChannelId == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpChannelId)
        }
        val _tmpBookmarkedAt: LocalDateTime? = entity.bookmarkedAt
        val _tmp: Long? = __converters.dateToTimestamp(_tmpBookmarkedAt)
        if (_tmp == null) {
          statement.bindNull(6)
        } else {
          statement.bindLong(6, _tmp)
        }
        val _tmp_1: Long? = __converters.dateToTimestamp(entity.lastUpdateTime)
        if (_tmp_1 == null) {
          statement.bindNull(7)
        } else {
          statement.bindLong(7, _tmp_1)
        }
        val _tmpLibraryAddToken: String? = entity.libraryAddToken
        if (_tmpLibraryAddToken == null) {
          statement.bindNull(8)
        } else {
          statement.bindText(8, _tmpLibraryAddToken)
        }
        val _tmpLibraryRemoveToken: String? = entity.libraryRemoveToken
        if (_tmpLibraryRemoveToken == null) {
          statement.bindNull(9)
        } else {
          statement.bindText(9, _tmpLibraryRemoveToken)
        }
      }
    }
    this.__insertAdapterOfSongEntity = object : EntityInsertAdapter<SongEntity>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `song` (`id`,`title`,`customTitle`,`customArtist`,`duration`,`thumbnailUrl`,`albumId`,`albumName`,`explicit`,`year`,`date`,`dateModified`,`liked`,`likedDate`,`totalPlayTime`,`inLibrary`,`dateDownload`,`isLocal`,`libraryAddToken`,`libraryRemoveToken`,`lyricsOffset`,`romanizeLyrics`,`isDownloaded`,`isUploaded`,`isVideo`,`isEpisode`,`playbackPosition`,`uploadEntityId`,`isCached`,`explicitness`,`isUnavailable`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: SongEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.title)
        val _tmpCustomTitle: String? = entity.customTitle
        if (_tmpCustomTitle == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpCustomTitle)
        }
        val _tmpCustomArtist: String? = entity.customArtist
        if (_tmpCustomArtist == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpCustomArtist)
        }
        statement.bindLong(5, entity.duration.toLong())
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpThumbnailUrl)
        }
        val _tmpAlbumId: String? = entity.albumId
        if (_tmpAlbumId == null) {
          statement.bindNull(7)
        } else {
          statement.bindText(7, _tmpAlbumId)
        }
        val _tmpAlbumName: String? = entity.albumName
        if (_tmpAlbumName == null) {
          statement.bindNull(8)
        } else {
          statement.bindText(8, _tmpAlbumName)
        }
        val _tmp: Int = if (entity.explicit) 1 else 0
        statement.bindLong(9, _tmp.toLong())
        val _tmpYear: Int? = entity.year
        if (_tmpYear == null) {
          statement.bindNull(10)
        } else {
          statement.bindLong(10, _tmpYear.toLong())
        }
        val _tmpDate: LocalDateTime? = entity.date
        val _tmp_1: Long? = __converters.dateToTimestamp(_tmpDate)
        if (_tmp_1 == null) {
          statement.bindNull(11)
        } else {
          statement.bindLong(11, _tmp_1)
        }
        val _tmpDateModified: LocalDateTime? = entity.dateModified
        val _tmp_2: Long? = __converters.dateToTimestamp(_tmpDateModified)
        if (_tmp_2 == null) {
          statement.bindNull(12)
        } else {
          statement.bindLong(12, _tmp_2)
        }
        val _tmp_3: Int = if (entity.liked) 1 else 0
        statement.bindLong(13, _tmp_3.toLong())
        val _tmpLikedDate: LocalDateTime? = entity.likedDate
        val _tmp_4: Long? = __converters.dateToTimestamp(_tmpLikedDate)
        if (_tmp_4 == null) {
          statement.bindNull(14)
        } else {
          statement.bindLong(14, _tmp_4)
        }
        statement.bindLong(15, entity.totalPlayTime)
        val _tmpInLibrary: LocalDateTime? = entity.inLibrary
        val _tmp_5: Long? = __converters.dateToTimestamp(_tmpInLibrary)
        if (_tmp_5 == null) {
          statement.bindNull(16)
        } else {
          statement.bindLong(16, _tmp_5)
        }
        val _tmpDateDownload: LocalDateTime? = entity.dateDownload
        val _tmp_6: Long? = __converters.dateToTimestamp(_tmpDateDownload)
        if (_tmp_6 == null) {
          statement.bindNull(17)
        } else {
          statement.bindLong(17, _tmp_6)
        }
        val _tmp_7: Int = if (entity.isLocal) 1 else 0
        statement.bindLong(18, _tmp_7.toLong())
        val _tmpLibraryAddToken: String? = entity.libraryAddToken
        if (_tmpLibraryAddToken == null) {
          statement.bindNull(19)
        } else {
          statement.bindText(19, _tmpLibraryAddToken)
        }
        val _tmpLibraryRemoveToken: String? = entity.libraryRemoveToken
        if (_tmpLibraryRemoveToken == null) {
          statement.bindNull(20)
        } else {
          statement.bindText(20, _tmpLibraryRemoveToken)
        }
        statement.bindLong(21, entity.lyricsOffset.toLong())
        val _tmp_8: Int = if (entity.romanizeLyrics) 1 else 0
        statement.bindLong(22, _tmp_8.toLong())
        val _tmp_9: Int = if (entity.isDownloaded) 1 else 0
        statement.bindLong(23, _tmp_9.toLong())
        val _tmp_10: Int = if (entity.isUploaded) 1 else 0
        statement.bindLong(24, _tmp_10.toLong())
        val _tmp_11: Int = if (entity.isVideo) 1 else 0
        statement.bindLong(25, _tmp_11.toLong())
        val _tmp_12: Int = if (entity.isEpisode) 1 else 0
        statement.bindLong(26, _tmp_12.toLong())
        val _tmpPlaybackPosition: Long? = entity.playbackPosition
        if (_tmpPlaybackPosition == null) {
          statement.bindNull(27)
        } else {
          statement.bindLong(27, _tmpPlaybackPosition)
        }
        val _tmpUploadEntityId: String? = entity.uploadEntityId
        if (_tmpUploadEntityId == null) {
          statement.bindNull(28)
        } else {
          statement.bindText(28, _tmpUploadEntityId)
        }
        val _tmp_13: Int = if (entity.isCached) 1 else 0
        statement.bindLong(29, _tmp_13.toLong())
        val _tmpExplicitness: Boolean? = entity.explicitness
        val _tmp_14: Int? = _tmpExplicitness?.let { if (it) 1 else 0 }
        if (_tmp_14 == null) {
          statement.bindNull(30)
        } else {
          statement.bindLong(30, _tmp_14.toLong())
        }
        val _tmp_15: Int = if (entity.isUnavailable) 1 else 0
        statement.bindLong(31, _tmp_15.toLong())
      }
    }
    this.__insertAdapterOfRelatedSongMap = object : EntityInsertAdapter<RelatedSongMap>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `related_song_map` (`id`,`songId`,`relatedSongId`) VALUES (nullif(?, 0),?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: RelatedSongMap) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.songId)
        statement.bindText(3, entity.relatedSongId)
      }
    }
    this.__insertAdapterOfPlaylistEntity = object : EntityInsertAdapter<PlaylistEntity>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `playlist` (`id`,`name`,`browseId`,`createdAt`,`lastUpdateTime`,`isEditable`,`bookmarkedAt`,`remoteSongCount`,`playEndpointParams`,`thumbnailUrl`,`shuffleEndpointParams`,`radioEndpointParams`,`isLocal`,`isAutoSync`,`description`,`customThumbnailUrl`,`remoteHeader`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PlaylistEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmpBrowseId: String? = entity.browseId
        if (_tmpBrowseId == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpBrowseId)
        }
        val _tmpCreatedAt: LocalDateTime? = entity.createdAt
        val _tmp: Long? = __converters.dateToTimestamp(_tmpCreatedAt)
        if (_tmp == null) {
          statement.bindNull(4)
        } else {
          statement.bindLong(4, _tmp)
        }
        val _tmpLastUpdateTime: LocalDateTime? = entity.lastUpdateTime
        val _tmp_1: Long? = __converters.dateToTimestamp(_tmpLastUpdateTime)
        if (_tmp_1 == null) {
          statement.bindNull(5)
        } else {
          statement.bindLong(5, _tmp_1)
        }
        val _tmp_2: Int = if (entity.isEditable) 1 else 0
        statement.bindLong(6, _tmp_2.toLong())
        val _tmpBookmarkedAt: LocalDateTime? = entity.bookmarkedAt
        val _tmp_3: Long? = __converters.dateToTimestamp(_tmpBookmarkedAt)
        if (_tmp_3 == null) {
          statement.bindNull(7)
        } else {
          statement.bindLong(7, _tmp_3)
        }
        val _tmpRemoteSongCount: Int? = entity.remoteSongCount
        if (_tmpRemoteSongCount == null) {
          statement.bindNull(8)
        } else {
          statement.bindLong(8, _tmpRemoteSongCount.toLong())
        }
        val _tmpPlayEndpointParams: String? = entity.playEndpointParams
        if (_tmpPlayEndpointParams == null) {
          statement.bindNull(9)
        } else {
          statement.bindText(9, _tmpPlayEndpointParams)
        }
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(10)
        } else {
          statement.bindText(10, _tmpThumbnailUrl)
        }
        val _tmpShuffleEndpointParams: String? = entity.shuffleEndpointParams
        if (_tmpShuffleEndpointParams == null) {
          statement.bindNull(11)
        } else {
          statement.bindText(11, _tmpShuffleEndpointParams)
        }
        val _tmpRadioEndpointParams: String? = entity.radioEndpointParams
        if (_tmpRadioEndpointParams == null) {
          statement.bindNull(12)
        } else {
          statement.bindText(12, _tmpRadioEndpointParams)
        }
        val _tmp_4: Int = if (entity.isLocal) 1 else 0
        statement.bindLong(13, _tmp_4.toLong())
        val _tmp_5: Int = if (entity.isAutoSync) 1 else 0
        statement.bindLong(14, _tmp_5.toLong())
        val _tmpDescription: String? = entity.description
        if (_tmpDescription == null) {
          statement.bindNull(15)
        } else {
          statement.bindText(15, _tmpDescription)
        }
        val _tmpCustomThumbnailUrl: String? = entity.customThumbnailUrl
        if (_tmpCustomThumbnailUrl == null) {
          statement.bindNull(16)
        } else {
          statement.bindText(16, _tmpCustomThumbnailUrl)
        }
        val _tmpRemoteHeader: PlaylistItem? = entity.remoteHeader
        val _tmp_6: String? = __converters.playlistHeaderToJson(_tmpRemoteHeader)
        if (_tmp_6 == null) {
          statement.bindNull(17)
        } else {
          statement.bindText(17, _tmp_6)
        }
      }
    }
    this.__insertAdapterOfPlaylistSongMap = object : EntityInsertAdapter<PlaylistSongMap>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `playlist_song_map` (`id`,`playlistId`,`songId`,`position`,`setVideoId`) VALUES (nullif(?, 0),?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PlaylistSongMap) {
        statement.bindLong(1, entity.id.toLong())
        statement.bindText(2, entity.playlistId)
        statement.bindText(3, entity.songId)
        statement.bindLong(4, entity.position.toLong())
        val _tmpSetVideoId: String? = entity.setVideoId
        if (_tmpSetVideoId == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpSetVideoId)
        }
      }
    }
    this.__insertAdapterOfRecognitionHistory = object : EntityInsertAdapter<RecognitionHistory>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `recognition_history` (`id`,`trackId`,`title`,`artist`,`album`,`coverArtUrl`,`coverArtHqUrl`,`genre`,`releaseDate`,`label`,`shazamUrl`,`appleMusicUrl`,`spotifyUrl`,`isrc`,`youtubeVideoId`,`recognizedAt`,`liked`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: RecognitionHistory) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.trackId)
        statement.bindText(3, entity.title)
        statement.bindText(4, entity.artist)
        val _tmpAlbum: String? = entity.album
        if (_tmpAlbum == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpAlbum)
        }
        val _tmpCoverArtUrl: String? = entity.coverArtUrl
        if (_tmpCoverArtUrl == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpCoverArtUrl)
        }
        val _tmpCoverArtHqUrl: String? = entity.coverArtHqUrl
        if (_tmpCoverArtHqUrl == null) {
          statement.bindNull(7)
        } else {
          statement.bindText(7, _tmpCoverArtHqUrl)
        }
        val _tmpGenre: String? = entity.genre
        if (_tmpGenre == null) {
          statement.bindNull(8)
        } else {
          statement.bindText(8, _tmpGenre)
        }
        val _tmpReleaseDate: String? = entity.releaseDate
        if (_tmpReleaseDate == null) {
          statement.bindNull(9)
        } else {
          statement.bindText(9, _tmpReleaseDate)
        }
        val _tmpLabel: String? = entity.label
        if (_tmpLabel == null) {
          statement.bindNull(10)
        } else {
          statement.bindText(10, _tmpLabel)
        }
        val _tmpShazamUrl: String? = entity.shazamUrl
        if (_tmpShazamUrl == null) {
          statement.bindNull(11)
        } else {
          statement.bindText(11, _tmpShazamUrl)
        }
        val _tmpAppleMusicUrl: String? = entity.appleMusicUrl
        if (_tmpAppleMusicUrl == null) {
          statement.bindNull(12)
        } else {
          statement.bindText(12, _tmpAppleMusicUrl)
        }
        val _tmpSpotifyUrl: String? = entity.spotifyUrl
        if (_tmpSpotifyUrl == null) {
          statement.bindNull(13)
        } else {
          statement.bindText(13, _tmpSpotifyUrl)
        }
        val _tmpIsrc: String? = entity.isrc
        if (_tmpIsrc == null) {
          statement.bindNull(14)
        } else {
          statement.bindText(14, _tmpIsrc)
        }
        val _tmpYoutubeVideoId: String? = entity.youtubeVideoId
        if (_tmpYoutubeVideoId == null) {
          statement.bindNull(15)
        } else {
          statement.bindText(15, _tmpYoutubeVideoId)
        }
        val _tmp: Long? = __converters.dateToTimestamp(entity.recognizedAt)
        if (_tmp == null) {
          statement.bindNull(16)
        } else {
          statement.bindLong(16, _tmp)
        }
        val _tmp_1: Int = if (entity.liked) 1 else 0
        statement.bindLong(17, _tmp_1.toLong())
      }
    }
    this.__insertAdapterOfEvent = object : EntityInsertAdapter<Event>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `event` (`id`,`songId`,`timestamp`,`playTime`,`playTimeKnown`,`source`,`remoteFeedbackToken`,`remoteSynced`,`remoteDateLabel`,`remoteAccountKey`,`remoteOrder`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: Event) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.songId)
        val _tmp: Long? = __converters.dateToTimestamp(entity.timestamp)
        if (_tmp == null) {
          statement.bindNull(3)
        } else {
          statement.bindLong(3, _tmp)
        }
        statement.bindLong(4, entity.playTime)
        val _tmp_1: Int = if (entity.playTimeKnown) 1 else 0
        statement.bindLong(5, _tmp_1.toLong())
        statement.bindText(6, entity.source)
        val _tmpRemoteFeedbackToken: String? = entity.remoteFeedbackToken
        if (_tmpRemoteFeedbackToken == null) {
          statement.bindNull(7)
        } else {
          statement.bindText(7, _tmpRemoteFeedbackToken)
        }
        val _tmp_2: Int = if (entity.remoteSynced) 1 else 0
        statement.bindLong(8, _tmp_2.toLong())
        val _tmpRemoteDateLabel: String? = entity.remoteDateLabel
        if (_tmpRemoteDateLabel == null) {
          statement.bindNull(9)
        } else {
          statement.bindText(9, _tmpRemoteDateLabel)
        }
        val _tmpRemoteAccountKey: String? = entity.remoteAccountKey
        if (_tmpRemoteAccountKey == null) {
          statement.bindNull(10)
        } else {
          statement.bindText(10, _tmpRemoteAccountKey)
        }
        statement.bindLong(11, entity.remoteOrder.toLong())
      }
    }
    this.__insertAdapterOfHistorySnapshot = object : EntityInsertAdapter<HistorySnapshot>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `history_snapshot` (`eventId`,`title`,`artists`,`album`,`duration`,`thumbnailUrl`,`remoteFeedbackToken`,`artistNamesJson`,`albumId`) VALUES (?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: HistorySnapshot) {
        statement.bindLong(1, entity.eventId)
        statement.bindText(2, entity.title)
        statement.bindText(3, entity.artists)
        val _tmpAlbum: String? = entity.album
        if (_tmpAlbum == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpAlbum)
        }
        val _tmpDuration: Long? = entity.duration
        if (_tmpDuration == null) {
          statement.bindNull(5)
        } else {
          statement.bindLong(5, _tmpDuration)
        }
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpThumbnailUrl)
        }
        val _tmpRemoteFeedbackToken: String? = entity.remoteFeedbackToken
        if (_tmpRemoteFeedbackToken == null) {
          statement.bindNull(7)
        } else {
          statement.bindText(7, _tmpRemoteFeedbackToken)
        }
        val _tmpArtistNamesJson: String? = entity.artistNamesJson
        if (_tmpArtistNamesJson == null) {
          statement.bindNull(8)
        } else {
          statement.bindText(8, _tmpArtistNamesJson)
        }
        val _tmpAlbumId: String? = entity.albumId
        if (_tmpAlbumId == null) {
          statement.bindNull(9)
        } else {
          statement.bindText(9, _tmpAlbumId)
        }
      }
    }
    this.__insertAdapterOfHistoryProvenance = object : EntityInsertAdapter<HistoryProvenance>() {
      protected override fun createQuery(): String = "INSERT OR ABORT INTO `history_provenance` (`source`,`legacyId`,`songId`,`playedAt`,`remoteFeedbackToken`,`eventId`) VALUES (?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: HistoryProvenance) {
        statement.bindText(1, entity.source)
        statement.bindLong(2, entity.legacyId)
        statement.bindText(3, entity.songId)
        statement.bindLong(4, entity.playedAt)
        val _tmpRemoteFeedbackToken: String? = entity.remoteFeedbackToken
        if (_tmpRemoteFeedbackToken == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpRemoteFeedbackToken)
        }
        val _tmpEventId: Long? = entity.eventId
        if (_tmpEventId == null) {
          statement.bindNull(6)
        } else {
          statement.bindLong(6, _tmpEventId)
        }
      }
    }
    this.__insertAdapterOfSearchHistory = object : EntityInsertAdapter<SearchHistory>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `search_history` (`id`,`query`) VALUES (nullif(?, 0),?)"

      protected override fun bind(statement: SQLiteStatement, entity: SearchHistory) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.query)
      }
    }
    this.__insertAdapterOfSetVideoIdEntity = object : EntityInsertAdapter<SetVideoIdEntity>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `set_video_id` (`videoId`,`setVideoId`) VALUES (?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: SetVideoIdEntity) {
        statement.bindText(1, entity.videoId)
        val _tmpSetVideoId: String? = entity.setVideoId
        if (_tmpSetVideoId == null) {
          statement.bindNull(2)
        } else {
          statement.bindText(2, _tmpSetVideoId)
        }
      }
    }
    this.__insertAdapterOfHistoryStatExclusion = object : EntityInsertAdapter<HistoryStatExclusion>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `history_stat_exclusion` (`kind`,`value`,`encodedValue`) VALUES (?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: HistoryStatExclusion) {
        statement.bindText(1, entity.kind)
        statement.bindText(2, entity.value)
        statement.bindText(3, entity.encodedValue)
      }
    }
    this.__deleteAdapterOfPodcastEntity = object : EntityDeleteOrUpdateAdapter<PodcastEntity>() {
      protected override fun createQuery(): String = "DELETE FROM `podcast` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: PodcastEntity) {
        statement.bindText(1, entity.id)
      }
    }
    this.__deleteAdapterOfSongEntity = object : EntityDeleteOrUpdateAdapter<SongEntity>() {
      protected override fun createQuery(): String = "DELETE FROM `song` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: SongEntity) {
        statement.bindText(1, entity.id)
      }
    }
    this.__deleteAdapterOfSongArtistMap = object : EntityDeleteOrUpdateAdapter<SongArtistMap>() {
      protected override fun createQuery(): String = "DELETE FROM `song_artist_map` WHERE `songId` = ? AND `artistId` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: SongArtistMap) {
        statement.bindText(1, entity.songId)
        statement.bindText(2, entity.artistId)
      }
    }
    this.__deleteAdapterOfArtistEntity = object : EntityDeleteOrUpdateAdapter<ArtistEntity>() {
      protected override fun createQuery(): String = "DELETE FROM `artist` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: ArtistEntity) {
        statement.bindText(1, entity.id)
      }
    }
    this.__deleteAdapterOfAlbumEntity = object : EntityDeleteOrUpdateAdapter<AlbumEntity>() {
      protected override fun createQuery(): String = "DELETE FROM `album` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: AlbumEntity) {
        statement.bindText(1, entity.id)
      }
    }
    this.__deleteAdapterOfAlbumArtistMap = object : EntityDeleteOrUpdateAdapter<AlbumArtistMap>() {
      protected override fun createQuery(): String = "DELETE FROM `album_artist_map` WHERE `albumId` = ? AND `artistId` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: AlbumArtistMap) {
        statement.bindText(1, entity.albumId)
        statement.bindText(2, entity.artistId)
      }
    }
    this.__deleteAdapterOfPlaylistEntity = object : EntityDeleteOrUpdateAdapter<PlaylistEntity>() {
      protected override fun createQuery(): String = "DELETE FROM `playlist` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: PlaylistEntity) {
        statement.bindText(1, entity.id)
      }
    }
    this.__deleteAdapterOfPlaylistSongMap = object : EntityDeleteOrUpdateAdapter<PlaylistSongMap>() {
      protected override fun createQuery(): String = "DELETE FROM `playlist_song_map` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: PlaylistSongMap) {
        statement.bindLong(1, entity.id.toLong())
      }
    }
    this.__deleteAdapterOfRecognitionHistory = object : EntityDeleteOrUpdateAdapter<RecognitionHistory>() {
      protected override fun createQuery(): String = "DELETE FROM `recognition_history` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: RecognitionHistory) {
        statement.bindLong(1, entity.id)
      }
    }
    this.__deleteAdapterOfSearchHistory = object : EntityDeleteOrUpdateAdapter<SearchHistory>() {
      protected override fun createQuery(): String = "DELETE FROM `search_history` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: SearchHistory) {
        statement.bindLong(1, entity.id)
      }
    }
    this.__deleteAdapterOfEvent = object : EntityDeleteOrUpdateAdapter<Event>() {
      protected override fun createQuery(): String = "DELETE FROM `event` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: Event) {
        statement.bindLong(1, entity.id)
      }
    }
    this.__deleteAdapterOfLyricsEntity = object : EntityDeleteOrUpdateAdapter<LyricsEntity>() {
      protected override fun createQuery(): String = "DELETE FROM `lyrics` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: LyricsEntity) {
        statement.bindText(1, entity.id)
      }
    }
    this.__updateAdapterOfPodcastEntity = object : EntityDeleteOrUpdateAdapter<PodcastEntity>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `podcast` SET `id` = ?,`title` = ?,`author` = ?,`thumbnailUrl` = ?,`channelId` = ?,`bookmarkedAt` = ?,`lastUpdateTime` = ?,`libraryAddToken` = ?,`libraryRemoveToken` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: PodcastEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.title)
        val _tmpAuthor: String? = entity.author
        if (_tmpAuthor == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpAuthor)
        }
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpThumbnailUrl)
        }
        val _tmpChannelId: String? = entity.channelId
        if (_tmpChannelId == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpChannelId)
        }
        val _tmpBookmarkedAt: LocalDateTime? = entity.bookmarkedAt
        val _tmp: Long? = __converters.dateToTimestamp(_tmpBookmarkedAt)
        if (_tmp == null) {
          statement.bindNull(6)
        } else {
          statement.bindLong(6, _tmp)
        }
        val _tmp_1: Long? = __converters.dateToTimestamp(entity.lastUpdateTime)
        if (_tmp_1 == null) {
          statement.bindNull(7)
        } else {
          statement.bindLong(7, _tmp_1)
        }
        val _tmpLibraryAddToken: String? = entity.libraryAddToken
        if (_tmpLibraryAddToken == null) {
          statement.bindNull(8)
        } else {
          statement.bindText(8, _tmpLibraryAddToken)
        }
        val _tmpLibraryRemoveToken: String? = entity.libraryRemoveToken
        if (_tmpLibraryRemoveToken == null) {
          statement.bindNull(9)
        } else {
          statement.bindText(9, _tmpLibraryRemoveToken)
        }
        statement.bindText(10, entity.id)
      }
    }
    this.__updateAdapterOfSongEntity = object : EntityDeleteOrUpdateAdapter<SongEntity>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `song` SET `id` = ?,`title` = ?,`customTitle` = ?,`customArtist` = ?,`duration` = ?,`thumbnailUrl` = ?,`albumId` = ?,`albumName` = ?,`explicit` = ?,`year` = ?,`date` = ?,`dateModified` = ?,`liked` = ?,`likedDate` = ?,`totalPlayTime` = ?,`inLibrary` = ?,`dateDownload` = ?,`isLocal` = ?,`libraryAddToken` = ?,`libraryRemoveToken` = ?,`lyricsOffset` = ?,`romanizeLyrics` = ?,`isDownloaded` = ?,`isUploaded` = ?,`isVideo` = ?,`isEpisode` = ?,`playbackPosition` = ?,`uploadEntityId` = ?,`isCached` = ?,`explicitness` = ?,`isUnavailable` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: SongEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.title)
        val _tmpCustomTitle: String? = entity.customTitle
        if (_tmpCustomTitle == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpCustomTitle)
        }
        val _tmpCustomArtist: String? = entity.customArtist
        if (_tmpCustomArtist == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpCustomArtist)
        }
        statement.bindLong(5, entity.duration.toLong())
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpThumbnailUrl)
        }
        val _tmpAlbumId: String? = entity.albumId
        if (_tmpAlbumId == null) {
          statement.bindNull(7)
        } else {
          statement.bindText(7, _tmpAlbumId)
        }
        val _tmpAlbumName: String? = entity.albumName
        if (_tmpAlbumName == null) {
          statement.bindNull(8)
        } else {
          statement.bindText(8, _tmpAlbumName)
        }
        val _tmp: Int = if (entity.explicit) 1 else 0
        statement.bindLong(9, _tmp.toLong())
        val _tmpYear: Int? = entity.year
        if (_tmpYear == null) {
          statement.bindNull(10)
        } else {
          statement.bindLong(10, _tmpYear.toLong())
        }
        val _tmpDate: LocalDateTime? = entity.date
        val _tmp_1: Long? = __converters.dateToTimestamp(_tmpDate)
        if (_tmp_1 == null) {
          statement.bindNull(11)
        } else {
          statement.bindLong(11, _tmp_1)
        }
        val _tmpDateModified: LocalDateTime? = entity.dateModified
        val _tmp_2: Long? = __converters.dateToTimestamp(_tmpDateModified)
        if (_tmp_2 == null) {
          statement.bindNull(12)
        } else {
          statement.bindLong(12, _tmp_2)
        }
        val _tmp_3: Int = if (entity.liked) 1 else 0
        statement.bindLong(13, _tmp_3.toLong())
        val _tmpLikedDate: LocalDateTime? = entity.likedDate
        val _tmp_4: Long? = __converters.dateToTimestamp(_tmpLikedDate)
        if (_tmp_4 == null) {
          statement.bindNull(14)
        } else {
          statement.bindLong(14, _tmp_4)
        }
        statement.bindLong(15, entity.totalPlayTime)
        val _tmpInLibrary: LocalDateTime? = entity.inLibrary
        val _tmp_5: Long? = __converters.dateToTimestamp(_tmpInLibrary)
        if (_tmp_5 == null) {
          statement.bindNull(16)
        } else {
          statement.bindLong(16, _tmp_5)
        }
        val _tmpDateDownload: LocalDateTime? = entity.dateDownload
        val _tmp_6: Long? = __converters.dateToTimestamp(_tmpDateDownload)
        if (_tmp_6 == null) {
          statement.bindNull(17)
        } else {
          statement.bindLong(17, _tmp_6)
        }
        val _tmp_7: Int = if (entity.isLocal) 1 else 0
        statement.bindLong(18, _tmp_7.toLong())
        val _tmpLibraryAddToken: String? = entity.libraryAddToken
        if (_tmpLibraryAddToken == null) {
          statement.bindNull(19)
        } else {
          statement.bindText(19, _tmpLibraryAddToken)
        }
        val _tmpLibraryRemoveToken: String? = entity.libraryRemoveToken
        if (_tmpLibraryRemoveToken == null) {
          statement.bindNull(20)
        } else {
          statement.bindText(20, _tmpLibraryRemoveToken)
        }
        statement.bindLong(21, entity.lyricsOffset.toLong())
        val _tmp_8: Int = if (entity.romanizeLyrics) 1 else 0
        statement.bindLong(22, _tmp_8.toLong())
        val _tmp_9: Int = if (entity.isDownloaded) 1 else 0
        statement.bindLong(23, _tmp_9.toLong())
        val _tmp_10: Int = if (entity.isUploaded) 1 else 0
        statement.bindLong(24, _tmp_10.toLong())
        val _tmp_11: Int = if (entity.isVideo) 1 else 0
        statement.bindLong(25, _tmp_11.toLong())
        val _tmp_12: Int = if (entity.isEpisode) 1 else 0
        statement.bindLong(26, _tmp_12.toLong())
        val _tmpPlaybackPosition: Long? = entity.playbackPosition
        if (_tmpPlaybackPosition == null) {
          statement.bindNull(27)
        } else {
          statement.bindLong(27, _tmpPlaybackPosition)
        }
        val _tmpUploadEntityId: String? = entity.uploadEntityId
        if (_tmpUploadEntityId == null) {
          statement.bindNull(28)
        } else {
          statement.bindText(28, _tmpUploadEntityId)
        }
        val _tmp_13: Int = if (entity.isCached) 1 else 0
        statement.bindLong(29, _tmp_13.toLong())
        val _tmpExplicitness: Boolean? = entity.explicitness
        val _tmp_14: Int? = _tmpExplicitness?.let { if (it) 1 else 0 }
        if (_tmp_14 == null) {
          statement.bindNull(30)
        } else {
          statement.bindLong(30, _tmp_14.toLong())
        }
        val _tmp_15: Int = if (entity.isUnavailable) 1 else 0
        statement.bindLong(31, _tmp_15.toLong())
        statement.bindText(32, entity.id)
      }
    }
    this.__updateAdapterOfArtistEntity = object : EntityDeleteOrUpdateAdapter<ArtistEntity>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `artist` SET `id` = ?,`name` = ?,`thumbnailUrl` = ?,`channelId` = ?,`lastUpdateTime` = ?,`bookmarkedAt` = ?,`isLocal` = ?,`isPodcastChannel` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: ArtistEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpThumbnailUrl)
        }
        val _tmpChannelId: String? = entity.channelId
        if (_tmpChannelId == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpChannelId)
        }
        val _tmp: Long? = __converters.dateToTimestamp(entity.lastUpdateTime)
        if (_tmp == null) {
          statement.bindNull(5)
        } else {
          statement.bindLong(5, _tmp)
        }
        val _tmpBookmarkedAt: LocalDateTime? = entity.bookmarkedAt
        val _tmp_1: Long? = __converters.dateToTimestamp(_tmpBookmarkedAt)
        if (_tmp_1 == null) {
          statement.bindNull(6)
        } else {
          statement.bindLong(6, _tmp_1)
        }
        val _tmp_2: Int = if (entity.isLocal) 1 else 0
        statement.bindLong(7, _tmp_2.toLong())
        val _tmp_3: Int = if (entity.isPodcastChannel) 1 else 0
        statement.bindLong(8, _tmp_3.toLong())
        statement.bindText(9, entity.id)
      }
    }
    this.__updateAdapterOfAlbumEntity = object : EntityDeleteOrUpdateAdapter<AlbumEntity>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `album` SET `id` = ?,`playlistId` = ?,`title` = ?,`year` = ?,`thumbnailUrl` = ?,`themeColor` = ?,`songCount` = ?,`duration` = ?,`explicit` = ?,`lastUpdateTime` = ?,`bookmarkedAt` = ?,`likedDate` = ?,`inLibrary` = ?,`isLocal` = ?,`isUploaded` = ?,`description` = ?,`otherVersions` = ?,`tracksComplete` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: AlbumEntity) {
        statement.bindText(1, entity.id)
        val _tmpPlaylistId: String? = entity.playlistId
        if (_tmpPlaylistId == null) {
          statement.bindNull(2)
        } else {
          statement.bindText(2, _tmpPlaylistId)
        }
        statement.bindText(3, entity.title)
        val _tmpYear: Int? = entity.year
        if (_tmpYear == null) {
          statement.bindNull(4)
        } else {
          statement.bindLong(4, _tmpYear.toLong())
        }
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpThumbnailUrl)
        }
        val _tmpThemeColor: Int? = entity.themeColor
        if (_tmpThemeColor == null) {
          statement.bindNull(6)
        } else {
          statement.bindLong(6, _tmpThemeColor.toLong())
        }
        statement.bindLong(7, entity.songCount.toLong())
        statement.bindLong(8, entity.duration.toLong())
        val _tmp: Int = if (entity.explicit) 1 else 0
        statement.bindLong(9, _tmp.toLong())
        val _tmp_1: Long? = __converters.dateToTimestamp(entity.lastUpdateTime)
        if (_tmp_1 == null) {
          statement.bindNull(10)
        } else {
          statement.bindLong(10, _tmp_1)
        }
        val _tmpBookmarkedAt: LocalDateTime? = entity.bookmarkedAt
        val _tmp_2: Long? = __converters.dateToTimestamp(_tmpBookmarkedAt)
        if (_tmp_2 == null) {
          statement.bindNull(11)
        } else {
          statement.bindLong(11, _tmp_2)
        }
        val _tmpLikedDate: LocalDateTime? = entity.likedDate
        val _tmp_3: Long? = __converters.dateToTimestamp(_tmpLikedDate)
        if (_tmp_3 == null) {
          statement.bindNull(12)
        } else {
          statement.bindLong(12, _tmp_3)
        }
        val _tmpInLibrary: LocalDateTime? = entity.inLibrary
        val _tmp_4: Long? = __converters.dateToTimestamp(_tmpInLibrary)
        if (_tmp_4 == null) {
          statement.bindNull(13)
        } else {
          statement.bindLong(13, _tmp_4)
        }
        val _tmp_5: Int = if (entity.isLocal) 1 else 0
        statement.bindLong(14, _tmp_5.toLong())
        val _tmp_6: Int = if (entity.isUploaded) 1 else 0
        statement.bindLong(15, _tmp_6.toLong())
        val _tmpDescription: String? = entity.description
        if (_tmpDescription == null) {
          statement.bindNull(16)
        } else {
          statement.bindText(16, _tmpDescription)
        }
        val _tmpOtherVersions: List<AlbumItem>? = entity.otherVersions
        val _tmp_7: String? = __converters.albumListToJson(_tmpOtherVersions)
        if (_tmp_7 == null) {
          statement.bindNull(17)
        } else {
          statement.bindText(17, _tmp_7)
        }
        val _tmpTracksComplete: Boolean? = entity.tracksComplete
        val _tmp_8: Int? = _tmpTracksComplete?.let { if (it) 1 else 0 }
        if (_tmp_8 == null) {
          statement.bindNull(18)
        } else {
          statement.bindLong(18, _tmp_8.toLong())
        }
        statement.bindText(19, entity.id)
      }
    }
    this.__updateAdapterOfPlaylistSongMap = object : EntityDeleteOrUpdateAdapter<PlaylistSongMap>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `playlist_song_map` SET `id` = ?,`playlistId` = ?,`songId` = ?,`position` = ?,`setVideoId` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: PlaylistSongMap) {
        statement.bindLong(1, entity.id.toLong())
        statement.bindText(2, entity.playlistId)
        statement.bindText(3, entity.songId)
        statement.bindLong(4, entity.position.toLong())
        val _tmpSetVideoId: String? = entity.setVideoId
        if (_tmpSetVideoId == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpSetVideoId)
        }
        statement.bindLong(6, entity.id.toLong())
      }
    }
    this.__updateAdapterOfPlaylistEntity = object : EntityDeleteOrUpdateAdapter<PlaylistEntity>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `playlist` SET `id` = ?,`name` = ?,`browseId` = ?,`createdAt` = ?,`lastUpdateTime` = ?,`isEditable` = ?,`bookmarkedAt` = ?,`remoteSongCount` = ?,`playEndpointParams` = ?,`thumbnailUrl` = ?,`shuffleEndpointParams` = ?,`radioEndpointParams` = ?,`isLocal` = ?,`isAutoSync` = ?,`description` = ?,`customThumbnailUrl` = ?,`remoteHeader` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: PlaylistEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmpBrowseId: String? = entity.browseId
        if (_tmpBrowseId == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpBrowseId)
        }
        val _tmpCreatedAt: LocalDateTime? = entity.createdAt
        val _tmp: Long? = __converters.dateToTimestamp(_tmpCreatedAt)
        if (_tmp == null) {
          statement.bindNull(4)
        } else {
          statement.bindLong(4, _tmp)
        }
        val _tmpLastUpdateTime: LocalDateTime? = entity.lastUpdateTime
        val _tmp_1: Long? = __converters.dateToTimestamp(_tmpLastUpdateTime)
        if (_tmp_1 == null) {
          statement.bindNull(5)
        } else {
          statement.bindLong(5, _tmp_1)
        }
        val _tmp_2: Int = if (entity.isEditable) 1 else 0
        statement.bindLong(6, _tmp_2.toLong())
        val _tmpBookmarkedAt: LocalDateTime? = entity.bookmarkedAt
        val _tmp_3: Long? = __converters.dateToTimestamp(_tmpBookmarkedAt)
        if (_tmp_3 == null) {
          statement.bindNull(7)
        } else {
          statement.bindLong(7, _tmp_3)
        }
        val _tmpRemoteSongCount: Int? = entity.remoteSongCount
        if (_tmpRemoteSongCount == null) {
          statement.bindNull(8)
        } else {
          statement.bindLong(8, _tmpRemoteSongCount.toLong())
        }
        val _tmpPlayEndpointParams: String? = entity.playEndpointParams
        if (_tmpPlayEndpointParams == null) {
          statement.bindNull(9)
        } else {
          statement.bindText(9, _tmpPlayEndpointParams)
        }
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(10)
        } else {
          statement.bindText(10, _tmpThumbnailUrl)
        }
        val _tmpShuffleEndpointParams: String? = entity.shuffleEndpointParams
        if (_tmpShuffleEndpointParams == null) {
          statement.bindNull(11)
        } else {
          statement.bindText(11, _tmpShuffleEndpointParams)
        }
        val _tmpRadioEndpointParams: String? = entity.radioEndpointParams
        if (_tmpRadioEndpointParams == null) {
          statement.bindNull(12)
        } else {
          statement.bindText(12, _tmpRadioEndpointParams)
        }
        val _tmp_4: Int = if (entity.isLocal) 1 else 0
        statement.bindLong(13, _tmp_4.toLong())
        val _tmp_5: Int = if (entity.isAutoSync) 1 else 0
        statement.bindLong(14, _tmp_5.toLong())
        val _tmpDescription: String? = entity.description
        if (_tmpDescription == null) {
          statement.bindNull(15)
        } else {
          statement.bindText(15, _tmpDescription)
        }
        val _tmpCustomThumbnailUrl: String? = entity.customThumbnailUrl
        if (_tmpCustomThumbnailUrl == null) {
          statement.bindNull(16)
        } else {
          statement.bindText(16, _tmpCustomThumbnailUrl)
        }
        val _tmpRemoteHeader: PlaylistItem? = entity.remoteHeader
        val _tmp_6: String? = __converters.playlistHeaderToJson(_tmpRemoteHeader)
        if (_tmp_6 == null) {
          statement.bindNull(17)
        } else {
          statement.bindText(17, _tmp_6)
        }
        statement.bindText(18, entity.id)
      }
    }
    this.__upsertAdapterOfSongEntity = EntityUpsertAdapter<SongEntity>(object : EntityInsertAdapter<SongEntity>() {
      protected override fun createQuery(): String = "INSERT INTO `song` (`id`,`title`,`customTitle`,`customArtist`,`duration`,`thumbnailUrl`,`albumId`,`albumName`,`explicit`,`year`,`date`,`dateModified`,`liked`,`likedDate`,`totalPlayTime`,`inLibrary`,`dateDownload`,`isLocal`,`libraryAddToken`,`libraryRemoveToken`,`lyricsOffset`,`romanizeLyrics`,`isDownloaded`,`isUploaded`,`isVideo`,`isEpisode`,`playbackPosition`,`uploadEntityId`,`isCached`,`explicitness`,`isUnavailable`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: SongEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.title)
        val _tmpCustomTitle: String? = entity.customTitle
        if (_tmpCustomTitle == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpCustomTitle)
        }
        val _tmpCustomArtist: String? = entity.customArtist
        if (_tmpCustomArtist == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpCustomArtist)
        }
        statement.bindLong(5, entity.duration.toLong())
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpThumbnailUrl)
        }
        val _tmpAlbumId: String? = entity.albumId
        if (_tmpAlbumId == null) {
          statement.bindNull(7)
        } else {
          statement.bindText(7, _tmpAlbumId)
        }
        val _tmpAlbumName: String? = entity.albumName
        if (_tmpAlbumName == null) {
          statement.bindNull(8)
        } else {
          statement.bindText(8, _tmpAlbumName)
        }
        val _tmp: Int = if (entity.explicit) 1 else 0
        statement.bindLong(9, _tmp.toLong())
        val _tmpYear: Int? = entity.year
        if (_tmpYear == null) {
          statement.bindNull(10)
        } else {
          statement.bindLong(10, _tmpYear.toLong())
        }
        val _tmpDate: LocalDateTime? = entity.date
        val _tmp_1: Long? = __converters.dateToTimestamp(_tmpDate)
        if (_tmp_1 == null) {
          statement.bindNull(11)
        } else {
          statement.bindLong(11, _tmp_1)
        }
        val _tmpDateModified: LocalDateTime? = entity.dateModified
        val _tmp_2: Long? = __converters.dateToTimestamp(_tmpDateModified)
        if (_tmp_2 == null) {
          statement.bindNull(12)
        } else {
          statement.bindLong(12, _tmp_2)
        }
        val _tmp_3: Int = if (entity.liked) 1 else 0
        statement.bindLong(13, _tmp_3.toLong())
        val _tmpLikedDate: LocalDateTime? = entity.likedDate
        val _tmp_4: Long? = __converters.dateToTimestamp(_tmpLikedDate)
        if (_tmp_4 == null) {
          statement.bindNull(14)
        } else {
          statement.bindLong(14, _tmp_4)
        }
        statement.bindLong(15, entity.totalPlayTime)
        val _tmpInLibrary: LocalDateTime? = entity.inLibrary
        val _tmp_5: Long? = __converters.dateToTimestamp(_tmpInLibrary)
        if (_tmp_5 == null) {
          statement.bindNull(16)
        } else {
          statement.bindLong(16, _tmp_5)
        }
        val _tmpDateDownload: LocalDateTime? = entity.dateDownload
        val _tmp_6: Long? = __converters.dateToTimestamp(_tmpDateDownload)
        if (_tmp_6 == null) {
          statement.bindNull(17)
        } else {
          statement.bindLong(17, _tmp_6)
        }
        val _tmp_7: Int = if (entity.isLocal) 1 else 0
        statement.bindLong(18, _tmp_7.toLong())
        val _tmpLibraryAddToken: String? = entity.libraryAddToken
        if (_tmpLibraryAddToken == null) {
          statement.bindNull(19)
        } else {
          statement.bindText(19, _tmpLibraryAddToken)
        }
        val _tmpLibraryRemoveToken: String? = entity.libraryRemoveToken
        if (_tmpLibraryRemoveToken == null) {
          statement.bindNull(20)
        } else {
          statement.bindText(20, _tmpLibraryRemoveToken)
        }
        statement.bindLong(21, entity.lyricsOffset.toLong())
        val _tmp_8: Int = if (entity.romanizeLyrics) 1 else 0
        statement.bindLong(22, _tmp_8.toLong())
        val _tmp_9: Int = if (entity.isDownloaded) 1 else 0
        statement.bindLong(23, _tmp_9.toLong())
        val _tmp_10: Int = if (entity.isUploaded) 1 else 0
        statement.bindLong(24, _tmp_10.toLong())
        val _tmp_11: Int = if (entity.isVideo) 1 else 0
        statement.bindLong(25, _tmp_11.toLong())
        val _tmp_12: Int = if (entity.isEpisode) 1 else 0
        statement.bindLong(26, _tmp_12.toLong())
        val _tmpPlaybackPosition: Long? = entity.playbackPosition
        if (_tmpPlaybackPosition == null) {
          statement.bindNull(27)
        } else {
          statement.bindLong(27, _tmpPlaybackPosition)
        }
        val _tmpUploadEntityId: String? = entity.uploadEntityId
        if (_tmpUploadEntityId == null) {
          statement.bindNull(28)
        } else {
          statement.bindText(28, _tmpUploadEntityId)
        }
        val _tmp_13: Int = if (entity.isCached) 1 else 0
        statement.bindLong(29, _tmp_13.toLong())
        val _tmpExplicitness: Boolean? = entity.explicitness
        val _tmp_14: Int? = _tmpExplicitness?.let { if (it) 1 else 0 }
        if (_tmp_14 == null) {
          statement.bindNull(30)
        } else {
          statement.bindLong(30, _tmp_14.toLong())
        }
        val _tmp_15: Int = if (entity.isUnavailable) 1 else 0
        statement.bindLong(31, _tmp_15.toLong())
      }
    }, object : EntityDeleteOrUpdateAdapter<SongEntity>() {
      protected override fun createQuery(): String = "UPDATE `song` SET `id` = ?,`title` = ?,`customTitle` = ?,`customArtist` = ?,`duration` = ?,`thumbnailUrl` = ?,`albumId` = ?,`albumName` = ?,`explicit` = ?,`year` = ?,`date` = ?,`dateModified` = ?,`liked` = ?,`likedDate` = ?,`totalPlayTime` = ?,`inLibrary` = ?,`dateDownload` = ?,`isLocal` = ?,`libraryAddToken` = ?,`libraryRemoveToken` = ?,`lyricsOffset` = ?,`romanizeLyrics` = ?,`isDownloaded` = ?,`isUploaded` = ?,`isVideo` = ?,`isEpisode` = ?,`playbackPosition` = ?,`uploadEntityId` = ?,`isCached` = ?,`explicitness` = ?,`isUnavailable` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: SongEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.title)
        val _tmpCustomTitle: String? = entity.customTitle
        if (_tmpCustomTitle == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpCustomTitle)
        }
        val _tmpCustomArtist: String? = entity.customArtist
        if (_tmpCustomArtist == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpCustomArtist)
        }
        statement.bindLong(5, entity.duration.toLong())
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpThumbnailUrl)
        }
        val _tmpAlbumId: String? = entity.albumId
        if (_tmpAlbumId == null) {
          statement.bindNull(7)
        } else {
          statement.bindText(7, _tmpAlbumId)
        }
        val _tmpAlbumName: String? = entity.albumName
        if (_tmpAlbumName == null) {
          statement.bindNull(8)
        } else {
          statement.bindText(8, _tmpAlbumName)
        }
        val _tmp: Int = if (entity.explicit) 1 else 0
        statement.bindLong(9, _tmp.toLong())
        val _tmpYear: Int? = entity.year
        if (_tmpYear == null) {
          statement.bindNull(10)
        } else {
          statement.bindLong(10, _tmpYear.toLong())
        }
        val _tmpDate: LocalDateTime? = entity.date
        val _tmp_1: Long? = __converters.dateToTimestamp(_tmpDate)
        if (_tmp_1 == null) {
          statement.bindNull(11)
        } else {
          statement.bindLong(11, _tmp_1)
        }
        val _tmpDateModified: LocalDateTime? = entity.dateModified
        val _tmp_2: Long? = __converters.dateToTimestamp(_tmpDateModified)
        if (_tmp_2 == null) {
          statement.bindNull(12)
        } else {
          statement.bindLong(12, _tmp_2)
        }
        val _tmp_3: Int = if (entity.liked) 1 else 0
        statement.bindLong(13, _tmp_3.toLong())
        val _tmpLikedDate: LocalDateTime? = entity.likedDate
        val _tmp_4: Long? = __converters.dateToTimestamp(_tmpLikedDate)
        if (_tmp_4 == null) {
          statement.bindNull(14)
        } else {
          statement.bindLong(14, _tmp_4)
        }
        statement.bindLong(15, entity.totalPlayTime)
        val _tmpInLibrary: LocalDateTime? = entity.inLibrary
        val _tmp_5: Long? = __converters.dateToTimestamp(_tmpInLibrary)
        if (_tmp_5 == null) {
          statement.bindNull(16)
        } else {
          statement.bindLong(16, _tmp_5)
        }
        val _tmpDateDownload: LocalDateTime? = entity.dateDownload
        val _tmp_6: Long? = __converters.dateToTimestamp(_tmpDateDownload)
        if (_tmp_6 == null) {
          statement.bindNull(17)
        } else {
          statement.bindLong(17, _tmp_6)
        }
        val _tmp_7: Int = if (entity.isLocal) 1 else 0
        statement.bindLong(18, _tmp_7.toLong())
        val _tmpLibraryAddToken: String? = entity.libraryAddToken
        if (_tmpLibraryAddToken == null) {
          statement.bindNull(19)
        } else {
          statement.bindText(19, _tmpLibraryAddToken)
        }
        val _tmpLibraryRemoveToken: String? = entity.libraryRemoveToken
        if (_tmpLibraryRemoveToken == null) {
          statement.bindNull(20)
        } else {
          statement.bindText(20, _tmpLibraryRemoveToken)
        }
        statement.bindLong(21, entity.lyricsOffset.toLong())
        val _tmp_8: Int = if (entity.romanizeLyrics) 1 else 0
        statement.bindLong(22, _tmp_8.toLong())
        val _tmp_9: Int = if (entity.isDownloaded) 1 else 0
        statement.bindLong(23, _tmp_9.toLong())
        val _tmp_10: Int = if (entity.isUploaded) 1 else 0
        statement.bindLong(24, _tmp_10.toLong())
        val _tmp_11: Int = if (entity.isVideo) 1 else 0
        statement.bindLong(25, _tmp_11.toLong())
        val _tmp_12: Int = if (entity.isEpisode) 1 else 0
        statement.bindLong(26, _tmp_12.toLong())
        val _tmpPlaybackPosition: Long? = entity.playbackPosition
        if (_tmpPlaybackPosition == null) {
          statement.bindNull(27)
        } else {
          statement.bindLong(27, _tmpPlaybackPosition)
        }
        val _tmpUploadEntityId: String? = entity.uploadEntityId
        if (_tmpUploadEntityId == null) {
          statement.bindNull(28)
        } else {
          statement.bindText(28, _tmpUploadEntityId)
        }
        val _tmp_13: Int = if (entity.isCached) 1 else 0
        statement.bindLong(29, _tmp_13.toLong())
        val _tmpExplicitness: Boolean? = entity.explicitness
        val _tmp_14: Int? = _tmpExplicitness?.let { if (it) 1 else 0 }
        if (_tmp_14 == null) {
          statement.bindNull(30)
        } else {
          statement.bindLong(30, _tmp_14.toLong())
        }
        val _tmp_15: Int = if (entity.isUnavailable) 1 else 0
        statement.bindLong(31, _tmp_15.toLong())
        statement.bindText(32, entity.id)
      }
    })
    this.__upsertAdapterOfArtistEntity = EntityUpsertAdapter<ArtistEntity>(object : EntityInsertAdapter<ArtistEntity>() {
      protected override fun createQuery(): String = "INSERT INTO `artist` (`id`,`name`,`thumbnailUrl`,`channelId`,`lastUpdateTime`,`bookmarkedAt`,`isLocal`,`isPodcastChannel`) VALUES (?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: ArtistEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpThumbnailUrl)
        }
        val _tmpChannelId: String? = entity.channelId
        if (_tmpChannelId == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpChannelId)
        }
        val _tmp: Long? = __converters.dateToTimestamp(entity.lastUpdateTime)
        if (_tmp == null) {
          statement.bindNull(5)
        } else {
          statement.bindLong(5, _tmp)
        }
        val _tmpBookmarkedAt: LocalDateTime? = entity.bookmarkedAt
        val _tmp_1: Long? = __converters.dateToTimestamp(_tmpBookmarkedAt)
        if (_tmp_1 == null) {
          statement.bindNull(6)
        } else {
          statement.bindLong(6, _tmp_1)
        }
        val _tmp_2: Int = if (entity.isLocal) 1 else 0
        statement.bindLong(7, _tmp_2.toLong())
        val _tmp_3: Int = if (entity.isPodcastChannel) 1 else 0
        statement.bindLong(8, _tmp_3.toLong())
      }
    }, object : EntityDeleteOrUpdateAdapter<ArtistEntity>() {
      protected override fun createQuery(): String = "UPDATE `artist` SET `id` = ?,`name` = ?,`thumbnailUrl` = ?,`channelId` = ?,`lastUpdateTime` = ?,`bookmarkedAt` = ?,`isLocal` = ?,`isPodcastChannel` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: ArtistEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpThumbnailUrl)
        }
        val _tmpChannelId: String? = entity.channelId
        if (_tmpChannelId == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpChannelId)
        }
        val _tmp: Long? = __converters.dateToTimestamp(entity.lastUpdateTime)
        if (_tmp == null) {
          statement.bindNull(5)
        } else {
          statement.bindLong(5, _tmp)
        }
        val _tmpBookmarkedAt: LocalDateTime? = entity.bookmarkedAt
        val _tmp_1: Long? = __converters.dateToTimestamp(_tmpBookmarkedAt)
        if (_tmp_1 == null) {
          statement.bindNull(6)
        } else {
          statement.bindLong(6, _tmp_1)
        }
        val _tmp_2: Int = if (entity.isLocal) 1 else 0
        statement.bindLong(7, _tmp_2.toLong())
        val _tmp_3: Int = if (entity.isPodcastChannel) 1 else 0
        statement.bindLong(8, _tmp_3.toLong())
        statement.bindText(9, entity.id)
      }
    })
    this.__upsertAdapterOfAlbumEntity = EntityUpsertAdapter<AlbumEntity>(object : EntityInsertAdapter<AlbumEntity>() {
      protected override fun createQuery(): String = "INSERT INTO `album` (`id`,`playlistId`,`title`,`year`,`thumbnailUrl`,`themeColor`,`songCount`,`duration`,`explicit`,`lastUpdateTime`,`bookmarkedAt`,`likedDate`,`inLibrary`,`isLocal`,`isUploaded`,`description`,`otherVersions`,`tracksComplete`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: AlbumEntity) {
        statement.bindText(1, entity.id)
        val _tmpPlaylistId: String? = entity.playlistId
        if (_tmpPlaylistId == null) {
          statement.bindNull(2)
        } else {
          statement.bindText(2, _tmpPlaylistId)
        }
        statement.bindText(3, entity.title)
        val _tmpYear: Int? = entity.year
        if (_tmpYear == null) {
          statement.bindNull(4)
        } else {
          statement.bindLong(4, _tmpYear.toLong())
        }
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpThumbnailUrl)
        }
        val _tmpThemeColor: Int? = entity.themeColor
        if (_tmpThemeColor == null) {
          statement.bindNull(6)
        } else {
          statement.bindLong(6, _tmpThemeColor.toLong())
        }
        statement.bindLong(7, entity.songCount.toLong())
        statement.bindLong(8, entity.duration.toLong())
        val _tmp: Int = if (entity.explicit) 1 else 0
        statement.bindLong(9, _tmp.toLong())
        val _tmp_1: Long? = __converters.dateToTimestamp(entity.lastUpdateTime)
        if (_tmp_1 == null) {
          statement.bindNull(10)
        } else {
          statement.bindLong(10, _tmp_1)
        }
        val _tmpBookmarkedAt: LocalDateTime? = entity.bookmarkedAt
        val _tmp_2: Long? = __converters.dateToTimestamp(_tmpBookmarkedAt)
        if (_tmp_2 == null) {
          statement.bindNull(11)
        } else {
          statement.bindLong(11, _tmp_2)
        }
        val _tmpLikedDate: LocalDateTime? = entity.likedDate
        val _tmp_3: Long? = __converters.dateToTimestamp(_tmpLikedDate)
        if (_tmp_3 == null) {
          statement.bindNull(12)
        } else {
          statement.bindLong(12, _tmp_3)
        }
        val _tmpInLibrary: LocalDateTime? = entity.inLibrary
        val _tmp_4: Long? = __converters.dateToTimestamp(_tmpInLibrary)
        if (_tmp_4 == null) {
          statement.bindNull(13)
        } else {
          statement.bindLong(13, _tmp_4)
        }
        val _tmp_5: Int = if (entity.isLocal) 1 else 0
        statement.bindLong(14, _tmp_5.toLong())
        val _tmp_6: Int = if (entity.isUploaded) 1 else 0
        statement.bindLong(15, _tmp_6.toLong())
        val _tmpDescription: String? = entity.description
        if (_tmpDescription == null) {
          statement.bindNull(16)
        } else {
          statement.bindText(16, _tmpDescription)
        }
        val _tmpOtherVersions: List<AlbumItem>? = entity.otherVersions
        val _tmp_7: String? = __converters.albumListToJson(_tmpOtherVersions)
        if (_tmp_7 == null) {
          statement.bindNull(17)
        } else {
          statement.bindText(17, _tmp_7)
        }
        val _tmpTracksComplete: Boolean? = entity.tracksComplete
        val _tmp_8: Int? = _tmpTracksComplete?.let { if (it) 1 else 0 }
        if (_tmp_8 == null) {
          statement.bindNull(18)
        } else {
          statement.bindLong(18, _tmp_8.toLong())
        }
      }
    }, object : EntityDeleteOrUpdateAdapter<AlbumEntity>() {
      protected override fun createQuery(): String = "UPDATE `album` SET `id` = ?,`playlistId` = ?,`title` = ?,`year` = ?,`thumbnailUrl` = ?,`themeColor` = ?,`songCount` = ?,`duration` = ?,`explicit` = ?,`lastUpdateTime` = ?,`bookmarkedAt` = ?,`likedDate` = ?,`inLibrary` = ?,`isLocal` = ?,`isUploaded` = ?,`description` = ?,`otherVersions` = ?,`tracksComplete` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: AlbumEntity) {
        statement.bindText(1, entity.id)
        val _tmpPlaylistId: String? = entity.playlistId
        if (_tmpPlaylistId == null) {
          statement.bindNull(2)
        } else {
          statement.bindText(2, _tmpPlaylistId)
        }
        statement.bindText(3, entity.title)
        val _tmpYear: Int? = entity.year
        if (_tmpYear == null) {
          statement.bindNull(4)
        } else {
          statement.bindLong(4, _tmpYear.toLong())
        }
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpThumbnailUrl)
        }
        val _tmpThemeColor: Int? = entity.themeColor
        if (_tmpThemeColor == null) {
          statement.bindNull(6)
        } else {
          statement.bindLong(6, _tmpThemeColor.toLong())
        }
        statement.bindLong(7, entity.songCount.toLong())
        statement.bindLong(8, entity.duration.toLong())
        val _tmp: Int = if (entity.explicit) 1 else 0
        statement.bindLong(9, _tmp.toLong())
        val _tmp_1: Long? = __converters.dateToTimestamp(entity.lastUpdateTime)
        if (_tmp_1 == null) {
          statement.bindNull(10)
        } else {
          statement.bindLong(10, _tmp_1)
        }
        val _tmpBookmarkedAt: LocalDateTime? = entity.bookmarkedAt
        val _tmp_2: Long? = __converters.dateToTimestamp(_tmpBookmarkedAt)
        if (_tmp_2 == null) {
          statement.bindNull(11)
        } else {
          statement.bindLong(11, _tmp_2)
        }
        val _tmpLikedDate: LocalDateTime? = entity.likedDate
        val _tmp_3: Long? = __converters.dateToTimestamp(_tmpLikedDate)
        if (_tmp_3 == null) {
          statement.bindNull(12)
        } else {
          statement.bindLong(12, _tmp_3)
        }
        val _tmpInLibrary: LocalDateTime? = entity.inLibrary
        val _tmp_4: Long? = __converters.dateToTimestamp(_tmpInLibrary)
        if (_tmp_4 == null) {
          statement.bindNull(13)
        } else {
          statement.bindLong(13, _tmp_4)
        }
        val _tmp_5: Int = if (entity.isLocal) 1 else 0
        statement.bindLong(14, _tmp_5.toLong())
        val _tmp_6: Int = if (entity.isUploaded) 1 else 0
        statement.bindLong(15, _tmp_6.toLong())
        val _tmpDescription: String? = entity.description
        if (_tmpDescription == null) {
          statement.bindNull(16)
        } else {
          statement.bindText(16, _tmpDescription)
        }
        val _tmpOtherVersions: List<AlbumItem>? = entity.otherVersions
        val _tmp_7: String? = __converters.albumListToJson(_tmpOtherVersions)
        if (_tmp_7 == null) {
          statement.bindNull(17)
        } else {
          statement.bindText(17, _tmp_7)
        }
        val _tmpTracksComplete: Boolean? = entity.tracksComplete
        val _tmp_8: Int? = _tmpTracksComplete?.let { if (it) 1 else 0 }
        if (_tmp_8 == null) {
          statement.bindNull(18)
        } else {
          statement.bindLong(18, _tmp_8.toLong())
        }
        statement.bindText(19, entity.id)
      }
    })
    this.__upsertAdapterOfSongArtistMap = EntityUpsertAdapter<SongArtistMap>(object : EntityInsertAdapter<SongArtistMap>() {
      protected override fun createQuery(): String = "INSERT INTO `song_artist_map` (`songId`,`artistId`,`position`) VALUES (?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: SongArtistMap) {
        statement.bindText(1, entity.songId)
        statement.bindText(2, entity.artistId)
        statement.bindLong(3, entity.position.toLong())
      }
    }, object : EntityDeleteOrUpdateAdapter<SongArtistMap>() {
      protected override fun createQuery(): String = "UPDATE `song_artist_map` SET `songId` = ?,`artistId` = ?,`position` = ? WHERE `songId` = ? AND `artistId` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: SongArtistMap) {
        statement.bindText(1, entity.songId)
        statement.bindText(2, entity.artistId)
        statement.bindLong(3, entity.position.toLong())
        statement.bindText(4, entity.songId)
        statement.bindText(5, entity.artistId)
      }
    })
    this.__upsertAdapterOfAlbumArtistMap = EntityUpsertAdapter<AlbumArtistMap>(object : EntityInsertAdapter<AlbumArtistMap>() {
      protected override fun createQuery(): String = "INSERT INTO `album_artist_map` (`albumId`,`artistId`,`order`) VALUES (?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: AlbumArtistMap) {
        statement.bindText(1, entity.albumId)
        statement.bindText(2, entity.artistId)
        statement.bindLong(3, entity.order.toLong())
      }
    }, object : EntityDeleteOrUpdateAdapter<AlbumArtistMap>() {
      protected override fun createQuery(): String = "UPDATE `album_artist_map` SET `albumId` = ?,`artistId` = ?,`order` = ? WHERE `albumId` = ? AND `artistId` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: AlbumArtistMap) {
        statement.bindText(1, entity.albumId)
        statement.bindText(2, entity.artistId)
        statement.bindLong(3, entity.order.toLong())
        statement.bindText(4, entity.albumId)
        statement.bindText(5, entity.artistId)
      }
    })
    this.__upsertAdapterOfPodcastEntity = EntityUpsertAdapter<PodcastEntity>(object : EntityInsertAdapter<PodcastEntity>() {
      protected override fun createQuery(): String = "INSERT INTO `podcast` (`id`,`title`,`author`,`thumbnailUrl`,`channelId`,`bookmarkedAt`,`lastUpdateTime`,`libraryAddToken`,`libraryRemoveToken`) VALUES (?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PodcastEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.title)
        val _tmpAuthor: String? = entity.author
        if (_tmpAuthor == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpAuthor)
        }
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpThumbnailUrl)
        }
        val _tmpChannelId: String? = entity.channelId
        if (_tmpChannelId == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpChannelId)
        }
        val _tmpBookmarkedAt: LocalDateTime? = entity.bookmarkedAt
        val _tmp: Long? = __converters.dateToTimestamp(_tmpBookmarkedAt)
        if (_tmp == null) {
          statement.bindNull(6)
        } else {
          statement.bindLong(6, _tmp)
        }
        val _tmp_1: Long? = __converters.dateToTimestamp(entity.lastUpdateTime)
        if (_tmp_1 == null) {
          statement.bindNull(7)
        } else {
          statement.bindLong(7, _tmp_1)
        }
        val _tmpLibraryAddToken: String? = entity.libraryAddToken
        if (_tmpLibraryAddToken == null) {
          statement.bindNull(8)
        } else {
          statement.bindText(8, _tmpLibraryAddToken)
        }
        val _tmpLibraryRemoveToken: String? = entity.libraryRemoveToken
        if (_tmpLibraryRemoveToken == null) {
          statement.bindNull(9)
        } else {
          statement.bindText(9, _tmpLibraryRemoveToken)
        }
      }
    }, object : EntityDeleteOrUpdateAdapter<PodcastEntity>() {
      protected override fun createQuery(): String = "UPDATE `podcast` SET `id` = ?,`title` = ?,`author` = ?,`thumbnailUrl` = ?,`channelId` = ?,`bookmarkedAt` = ?,`lastUpdateTime` = ?,`libraryAddToken` = ?,`libraryRemoveToken` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: PodcastEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.title)
        val _tmpAuthor: String? = entity.author
        if (_tmpAuthor == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpAuthor)
        }
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpThumbnailUrl)
        }
        val _tmpChannelId: String? = entity.channelId
        if (_tmpChannelId == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpChannelId)
        }
        val _tmpBookmarkedAt: LocalDateTime? = entity.bookmarkedAt
        val _tmp: Long? = __converters.dateToTimestamp(_tmpBookmarkedAt)
        if (_tmp == null) {
          statement.bindNull(6)
        } else {
          statement.bindLong(6, _tmp)
        }
        val _tmp_1: Long? = __converters.dateToTimestamp(entity.lastUpdateTime)
        if (_tmp_1 == null) {
          statement.bindNull(7)
        } else {
          statement.bindLong(7, _tmp_1)
        }
        val _tmpLibraryAddToken: String? = entity.libraryAddToken
        if (_tmpLibraryAddToken == null) {
          statement.bindNull(8)
        } else {
          statement.bindText(8, _tmpLibraryAddToken)
        }
        val _tmpLibraryRemoveToken: String? = entity.libraryRemoveToken
        if (_tmpLibraryRemoveToken == null) {
          statement.bindNull(9)
        } else {
          statement.bindText(9, _tmpLibraryRemoveToken)
        }
        statement.bindText(10, entity.id)
      }
    })
    this.__upsertAdapterOfSongAlbumMap = EntityUpsertAdapter<SongAlbumMap>(object : EntityInsertAdapter<SongAlbumMap>() {
      protected override fun createQuery(): String = "INSERT INTO `song_album_map` (`songId`,`albumId`,`index`) VALUES (?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: SongAlbumMap) {
        statement.bindText(1, entity.songId)
        statement.bindText(2, entity.albumId)
        statement.bindLong(3, entity.index.toLong())
      }
    }, object : EntityDeleteOrUpdateAdapter<SongAlbumMap>() {
      protected override fun createQuery(): String = "UPDATE `song_album_map` SET `songId` = ?,`albumId` = ?,`index` = ? WHERE `songId` = ? AND `albumId` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: SongAlbumMap) {
        statement.bindText(1, entity.songId)
        statement.bindText(2, entity.albumId)
        statement.bindLong(3, entity.index.toLong())
        statement.bindText(4, entity.songId)
        statement.bindText(5, entity.albumId)
      }
    })
    this.__upsertAdapterOfPlaylistEntity = EntityUpsertAdapter<PlaylistEntity>(object : EntityInsertAdapter<PlaylistEntity>() {
      protected override fun createQuery(): String = "INSERT INTO `playlist` (`id`,`name`,`browseId`,`createdAt`,`lastUpdateTime`,`isEditable`,`bookmarkedAt`,`remoteSongCount`,`playEndpointParams`,`thumbnailUrl`,`shuffleEndpointParams`,`radioEndpointParams`,`isLocal`,`isAutoSync`,`description`,`customThumbnailUrl`,`remoteHeader`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PlaylistEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmpBrowseId: String? = entity.browseId
        if (_tmpBrowseId == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpBrowseId)
        }
        val _tmpCreatedAt: LocalDateTime? = entity.createdAt
        val _tmp: Long? = __converters.dateToTimestamp(_tmpCreatedAt)
        if (_tmp == null) {
          statement.bindNull(4)
        } else {
          statement.bindLong(4, _tmp)
        }
        val _tmpLastUpdateTime: LocalDateTime? = entity.lastUpdateTime
        val _tmp_1: Long? = __converters.dateToTimestamp(_tmpLastUpdateTime)
        if (_tmp_1 == null) {
          statement.bindNull(5)
        } else {
          statement.bindLong(5, _tmp_1)
        }
        val _tmp_2: Int = if (entity.isEditable) 1 else 0
        statement.bindLong(6, _tmp_2.toLong())
        val _tmpBookmarkedAt: LocalDateTime? = entity.bookmarkedAt
        val _tmp_3: Long? = __converters.dateToTimestamp(_tmpBookmarkedAt)
        if (_tmp_3 == null) {
          statement.bindNull(7)
        } else {
          statement.bindLong(7, _tmp_3)
        }
        val _tmpRemoteSongCount: Int? = entity.remoteSongCount
        if (_tmpRemoteSongCount == null) {
          statement.bindNull(8)
        } else {
          statement.bindLong(8, _tmpRemoteSongCount.toLong())
        }
        val _tmpPlayEndpointParams: String? = entity.playEndpointParams
        if (_tmpPlayEndpointParams == null) {
          statement.bindNull(9)
        } else {
          statement.bindText(9, _tmpPlayEndpointParams)
        }
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(10)
        } else {
          statement.bindText(10, _tmpThumbnailUrl)
        }
        val _tmpShuffleEndpointParams: String? = entity.shuffleEndpointParams
        if (_tmpShuffleEndpointParams == null) {
          statement.bindNull(11)
        } else {
          statement.bindText(11, _tmpShuffleEndpointParams)
        }
        val _tmpRadioEndpointParams: String? = entity.radioEndpointParams
        if (_tmpRadioEndpointParams == null) {
          statement.bindNull(12)
        } else {
          statement.bindText(12, _tmpRadioEndpointParams)
        }
        val _tmp_4: Int = if (entity.isLocal) 1 else 0
        statement.bindLong(13, _tmp_4.toLong())
        val _tmp_5: Int = if (entity.isAutoSync) 1 else 0
        statement.bindLong(14, _tmp_5.toLong())
        val _tmpDescription: String? = entity.description
        if (_tmpDescription == null) {
          statement.bindNull(15)
        } else {
          statement.bindText(15, _tmpDescription)
        }
        val _tmpCustomThumbnailUrl: String? = entity.customThumbnailUrl
        if (_tmpCustomThumbnailUrl == null) {
          statement.bindNull(16)
        } else {
          statement.bindText(16, _tmpCustomThumbnailUrl)
        }
        val _tmpRemoteHeader: PlaylistItem? = entity.remoteHeader
        val _tmp_6: String? = __converters.playlistHeaderToJson(_tmpRemoteHeader)
        if (_tmp_6 == null) {
          statement.bindNull(17)
        } else {
          statement.bindText(17, _tmp_6)
        }
      }
    }, object : EntityDeleteOrUpdateAdapter<PlaylistEntity>() {
      protected override fun createQuery(): String = "UPDATE `playlist` SET `id` = ?,`name` = ?,`browseId` = ?,`createdAt` = ?,`lastUpdateTime` = ?,`isEditable` = ?,`bookmarkedAt` = ?,`remoteSongCount` = ?,`playEndpointParams` = ?,`thumbnailUrl` = ?,`shuffleEndpointParams` = ?,`radioEndpointParams` = ?,`isLocal` = ?,`isAutoSync` = ?,`description` = ?,`customThumbnailUrl` = ?,`remoteHeader` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: PlaylistEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmpBrowseId: String? = entity.browseId
        if (_tmpBrowseId == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpBrowseId)
        }
        val _tmpCreatedAt: LocalDateTime? = entity.createdAt
        val _tmp: Long? = __converters.dateToTimestamp(_tmpCreatedAt)
        if (_tmp == null) {
          statement.bindNull(4)
        } else {
          statement.bindLong(4, _tmp)
        }
        val _tmpLastUpdateTime: LocalDateTime? = entity.lastUpdateTime
        val _tmp_1: Long? = __converters.dateToTimestamp(_tmpLastUpdateTime)
        if (_tmp_1 == null) {
          statement.bindNull(5)
        } else {
          statement.bindLong(5, _tmp_1)
        }
        val _tmp_2: Int = if (entity.isEditable) 1 else 0
        statement.bindLong(6, _tmp_2.toLong())
        val _tmpBookmarkedAt: LocalDateTime? = entity.bookmarkedAt
        val _tmp_3: Long? = __converters.dateToTimestamp(_tmpBookmarkedAt)
        if (_tmp_3 == null) {
          statement.bindNull(7)
        } else {
          statement.bindLong(7, _tmp_3)
        }
        val _tmpRemoteSongCount: Int? = entity.remoteSongCount
        if (_tmpRemoteSongCount == null) {
          statement.bindNull(8)
        } else {
          statement.bindLong(8, _tmpRemoteSongCount.toLong())
        }
        val _tmpPlayEndpointParams: String? = entity.playEndpointParams
        if (_tmpPlayEndpointParams == null) {
          statement.bindNull(9)
        } else {
          statement.bindText(9, _tmpPlayEndpointParams)
        }
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(10)
        } else {
          statement.bindText(10, _tmpThumbnailUrl)
        }
        val _tmpShuffleEndpointParams: String? = entity.shuffleEndpointParams
        if (_tmpShuffleEndpointParams == null) {
          statement.bindNull(11)
        } else {
          statement.bindText(11, _tmpShuffleEndpointParams)
        }
        val _tmpRadioEndpointParams: String? = entity.radioEndpointParams
        if (_tmpRadioEndpointParams == null) {
          statement.bindNull(12)
        } else {
          statement.bindText(12, _tmpRadioEndpointParams)
        }
        val _tmp_4: Int = if (entity.isLocal) 1 else 0
        statement.bindLong(13, _tmp_4.toLong())
        val _tmp_5: Int = if (entity.isAutoSync) 1 else 0
        statement.bindLong(14, _tmp_5.toLong())
        val _tmpDescription: String? = entity.description
        if (_tmpDescription == null) {
          statement.bindNull(15)
        } else {
          statement.bindText(15, _tmpDescription)
        }
        val _tmpCustomThumbnailUrl: String? = entity.customThumbnailUrl
        if (_tmpCustomThumbnailUrl == null) {
          statement.bindNull(16)
        } else {
          statement.bindText(16, _tmpCustomThumbnailUrl)
        }
        val _tmpRemoteHeader: PlaylistItem? = entity.remoteHeader
        val _tmp_6: String? = __converters.playlistHeaderToJson(_tmpRemoteHeader)
        if (_tmp_6 == null) {
          statement.bindNull(17)
        } else {
          statement.bindText(17, _tmp_6)
        }
        statement.bindText(18, entity.id)
      }
    })
    this.__upsertAdapterOfLyricsEntity = EntityUpsertAdapter<LyricsEntity>(object : EntityInsertAdapter<LyricsEntity>() {
      protected override fun createQuery(): String = "INSERT INTO `lyrics` (`id`,`lyrics`,`provider`,`translatedLyrics`,`translationLanguage`,`translationMode`,`translationSourceHash`,`translationConfigKey`,`translationNotNeeded`,`offsetMs`,`isUserSelected`,`isLegacyProtected`,`userLyrics`,`userLyricsDraft`,`stashedUserLyrics`,`stashedUserLyricsDraft`,`missLookupKey`,`missExpiresAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: LyricsEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.lyrics)
        statement.bindText(3, entity.provider)
        statement.bindText(4, entity.translatedLyrics)
        statement.bindText(5, entity.translationLanguage)
        statement.bindText(6, entity.translationMode)
        statement.bindText(7, entity.translationSourceHash)
        statement.bindText(8, entity.translationConfigKey)
        val _tmp: Int = if (entity.translationNotNeeded) 1 else 0
        statement.bindLong(9, _tmp.toLong())
        statement.bindLong(10, entity.offsetMs.toLong())
        val _tmp_1: Int = if (entity.isUserSelected) 1 else 0
        statement.bindLong(11, _tmp_1.toLong())
        val _tmp_2: Int = if (entity.isLegacyProtected) 1 else 0
        statement.bindLong(12, _tmp_2.toLong())
        val _tmpUserLyrics: String? = entity.userLyrics
        if (_tmpUserLyrics == null) {
          statement.bindNull(13)
        } else {
          statement.bindText(13, _tmpUserLyrics)
        }
        val _tmpUserLyricsDraft: String? = entity.userLyricsDraft
        if (_tmpUserLyricsDraft == null) {
          statement.bindNull(14)
        } else {
          statement.bindText(14, _tmpUserLyricsDraft)
        }
        val _tmpStashedUserLyrics: String? = entity.stashedUserLyrics
        if (_tmpStashedUserLyrics == null) {
          statement.bindNull(15)
        } else {
          statement.bindText(15, _tmpStashedUserLyrics)
        }
        val _tmpStashedUserLyricsDraft: String? = entity.stashedUserLyricsDraft
        if (_tmpStashedUserLyricsDraft == null) {
          statement.bindNull(16)
        } else {
          statement.bindText(16, _tmpStashedUserLyricsDraft)
        }
        val _tmpMissLookupKey: String? = entity.missLookupKey
        if (_tmpMissLookupKey == null) {
          statement.bindNull(17)
        } else {
          statement.bindText(17, _tmpMissLookupKey)
        }
        val _tmpMissExpiresAt: Long? = entity.missExpiresAt
        if (_tmpMissExpiresAt == null) {
          statement.bindNull(18)
        } else {
          statement.bindLong(18, _tmpMissExpiresAt)
        }
      }
    }, object : EntityDeleteOrUpdateAdapter<LyricsEntity>() {
      protected override fun createQuery(): String = "UPDATE `lyrics` SET `id` = ?,`lyrics` = ?,`provider` = ?,`translatedLyrics` = ?,`translationLanguage` = ?,`translationMode` = ?,`translationSourceHash` = ?,`translationConfigKey` = ?,`translationNotNeeded` = ?,`offsetMs` = ?,`isUserSelected` = ?,`isLegacyProtected` = ?,`userLyrics` = ?,`userLyricsDraft` = ?,`stashedUserLyrics` = ?,`stashedUserLyricsDraft` = ?,`missLookupKey` = ?,`missExpiresAt` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: LyricsEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.lyrics)
        statement.bindText(3, entity.provider)
        statement.bindText(4, entity.translatedLyrics)
        statement.bindText(5, entity.translationLanguage)
        statement.bindText(6, entity.translationMode)
        statement.bindText(7, entity.translationSourceHash)
        statement.bindText(8, entity.translationConfigKey)
        val _tmp: Int = if (entity.translationNotNeeded) 1 else 0
        statement.bindLong(9, _tmp.toLong())
        statement.bindLong(10, entity.offsetMs.toLong())
        val _tmp_1: Int = if (entity.isUserSelected) 1 else 0
        statement.bindLong(11, _tmp_1.toLong())
        val _tmp_2: Int = if (entity.isLegacyProtected) 1 else 0
        statement.bindLong(12, _tmp_2.toLong())
        val _tmpUserLyrics: String? = entity.userLyrics
        if (_tmpUserLyrics == null) {
          statement.bindNull(13)
        } else {
          statement.bindText(13, _tmpUserLyrics)
        }
        val _tmpUserLyricsDraft: String? = entity.userLyricsDraft
        if (_tmpUserLyricsDraft == null) {
          statement.bindNull(14)
        } else {
          statement.bindText(14, _tmpUserLyricsDraft)
        }
        val _tmpStashedUserLyrics: String? = entity.stashedUserLyrics
        if (_tmpStashedUserLyrics == null) {
          statement.bindNull(15)
        } else {
          statement.bindText(15, _tmpStashedUserLyrics)
        }
        val _tmpStashedUserLyricsDraft: String? = entity.stashedUserLyricsDraft
        if (_tmpStashedUserLyricsDraft == null) {
          statement.bindNull(16)
        } else {
          statement.bindText(16, _tmpStashedUserLyricsDraft)
        }
        val _tmpMissLookupKey: String? = entity.missLookupKey
        if (_tmpMissLookupKey == null) {
          statement.bindNull(17)
        } else {
          statement.bindText(17, _tmpMissLookupKey)
        }
        val _tmpMissExpiresAt: Long? = entity.missExpiresAt
        if (_tmpMissExpiresAt == null) {
          statement.bindNull(18)
        } else {
          statement.bindLong(18, _tmpMissExpiresAt)
        }
        statement.bindText(19, entity.id)
      }
    })
    this.__upsertAdapterOfFormatEntity = EntityUpsertAdapter<FormatEntity>(object : EntityInsertAdapter<FormatEntity>() {
      protected override fun createQuery(): String = "INSERT INTO `format` (`id`,`itag`,`mimeType`,`codecs`,`bitrate`,`sampleRate`,`contentLength`,`loudnessDb`,`perceptualLoudnessDb`,`playbackUrl`) VALUES (?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: FormatEntity) {
        statement.bindText(1, entity.id)
        statement.bindLong(2, entity.itag.toLong())
        statement.bindText(3, entity.mimeType)
        statement.bindText(4, entity.codecs)
        statement.bindLong(5, entity.bitrate.toLong())
        val _tmpSampleRate: Int? = entity.sampleRate
        if (_tmpSampleRate == null) {
          statement.bindNull(6)
        } else {
          statement.bindLong(6, _tmpSampleRate.toLong())
        }
        statement.bindLong(7, entity.contentLength)
        val _tmpLoudnessDb: Double? = entity.loudnessDb
        if (_tmpLoudnessDb == null) {
          statement.bindNull(8)
        } else {
          statement.bindDouble(8, _tmpLoudnessDb)
        }
        val _tmpPerceptualLoudnessDb: Double? = entity.perceptualLoudnessDb
        if (_tmpPerceptualLoudnessDb == null) {
          statement.bindNull(9)
        } else {
          statement.bindDouble(9, _tmpPerceptualLoudnessDb)
        }
        val _tmpPlaybackUrl: String? = entity.playbackUrl
        if (_tmpPlaybackUrl == null) {
          statement.bindNull(10)
        } else {
          statement.bindText(10, _tmpPlaybackUrl)
        }
      }
    }, object : EntityDeleteOrUpdateAdapter<FormatEntity>() {
      protected override fun createQuery(): String = "UPDATE `format` SET `id` = ?,`itag` = ?,`mimeType` = ?,`codecs` = ?,`bitrate` = ?,`sampleRate` = ?,`contentLength` = ?,`loudnessDb` = ?,`perceptualLoudnessDb` = ?,`playbackUrl` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: FormatEntity) {
        statement.bindText(1, entity.id)
        statement.bindLong(2, entity.itag.toLong())
        statement.bindText(3, entity.mimeType)
        statement.bindText(4, entity.codecs)
        statement.bindLong(5, entity.bitrate.toLong())
        val _tmpSampleRate: Int? = entity.sampleRate
        if (_tmpSampleRate == null) {
          statement.bindNull(6)
        } else {
          statement.bindLong(6, _tmpSampleRate.toLong())
        }
        statement.bindLong(7, entity.contentLength)
        val _tmpLoudnessDb: Double? = entity.loudnessDb
        if (_tmpLoudnessDb == null) {
          statement.bindNull(8)
        } else {
          statement.bindDouble(8, _tmpLoudnessDb)
        }
        val _tmpPerceptualLoudnessDb: Double? = entity.perceptualLoudnessDb
        if (_tmpPerceptualLoudnessDb == null) {
          statement.bindNull(9)
        } else {
          statement.bindDouble(9, _tmpPerceptualLoudnessDb)
        }
        val _tmpPlaybackUrl: String? = entity.playbackUrl
        if (_tmpPlaybackUrl == null) {
          statement.bindNull(10)
        } else {
          statement.bindText(10, _tmpPlaybackUrl)
        }
        statement.bindText(11, entity.id)
      }
    })
    this.__upsertAdapterOfCachedAudioEntity = EntityUpsertAdapter<CachedAudioEntity>(object : EntityInsertAdapter<CachedAudioEntity>() {
      protected override fun createQuery(): String = "INSERT INTO `cached_audio` (`songId`,`title`,`artist`,`album`,`thumbnailUrl`,`filePath`,`mimeType`,`fileSize`,`cachedAt`,`lastAccessedAt`,`cacheLocation`,`kind`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: CachedAudioEntity) {
        statement.bindText(1, entity.songId)
        statement.bindText(2, entity.title)
        statement.bindText(3, entity.artist)
        val _tmpAlbum: String? = entity.album
        if (_tmpAlbum == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpAlbum)
        }
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpThumbnailUrl)
        }
        statement.bindText(6, entity.filePath)
        val _tmpMimeType: String? = entity.mimeType
        if (_tmpMimeType == null) {
          statement.bindNull(7)
        } else {
          statement.bindText(7, _tmpMimeType)
        }
        statement.bindLong(8, entity.fileSize)
        statement.bindLong(9, entity.cachedAt)
        statement.bindLong(10, entity.lastAccessedAt)
        statement.bindText(11, entity.cacheLocation)
        statement.bindText(12, entity.kind)
      }
    }, object : EntityDeleteOrUpdateAdapter<CachedAudioEntity>() {
      protected override fun createQuery(): String = "UPDATE `cached_audio` SET `songId` = ?,`title` = ?,`artist` = ?,`album` = ?,`thumbnailUrl` = ?,`filePath` = ?,`mimeType` = ?,`fileSize` = ?,`cachedAt` = ?,`lastAccessedAt` = ?,`cacheLocation` = ?,`kind` = ? WHERE `songId` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: CachedAudioEntity) {
        statement.bindText(1, entity.songId)
        statement.bindText(2, entity.title)
        statement.bindText(3, entity.artist)
        val _tmpAlbum: String? = entity.album
        if (_tmpAlbum == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpAlbum)
        }
        val _tmpThumbnailUrl: String? = entity.thumbnailUrl
        if (_tmpThumbnailUrl == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpThumbnailUrl)
        }
        statement.bindText(6, entity.filePath)
        val _tmpMimeType: String? = entity.mimeType
        if (_tmpMimeType == null) {
          statement.bindNull(7)
        } else {
          statement.bindText(7, _tmpMimeType)
        }
        statement.bindLong(8, entity.fileSize)
        statement.bindLong(9, entity.cachedAt)
        statement.bindLong(10, entity.lastAccessedAt)
        statement.bindText(11, entity.cacheLocation)
        statement.bindText(12, entity.kind)
        statement.bindText(13, entity.songId)
      }
    })
  }

  public override suspend fun insert(podcast: PodcastEntity): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfPodcastEntity.insertAndReturnId(_connection, podcast)
    _result
  }

  public override suspend fun insert(song: SongEntity): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfSongEntity.insertAndReturnId(_connection, song)
    _result
  }

  public override suspend fun insert(map: RelatedSongMap): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfRelatedSongMap.insertAndReturnId(_connection, map)
    _result
  }

  public override suspend fun insert(playlist: PlaylistEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfPlaylistEntity.insert(_connection, playlist)
  }

  public override suspend fun insert(map: PlaylistSongMap): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfPlaylistSongMap.insert(_connection, map)
  }

  public override suspend fun insert(recognitionHistory: RecognitionHistory): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfRecognitionHistory.insertAndReturnId(_connection, recognitionHistory)
    _result
  }

  public override suspend fun insert(event: Event): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfEvent.insertAndReturnId(_connection, event)
    _result
  }

  public override suspend fun insert(snapshot: HistorySnapshot): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfHistorySnapshot.insert(_connection, snapshot)
  }

  public override suspend fun insert(provenance: HistoryProvenance): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfHistoryProvenance.insert(_connection, provenance)
  }

  public override suspend fun insert(searchHistory: SearchHistory): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfSearchHistory.insert(_connection, searchHistory)
  }

  public override suspend fun insert(setVideoIdEntity: SetVideoIdEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfSetVideoIdEntity.insert(_connection, setVideoIdEntity)
  }

  public override suspend fun insertHistoryStatExclusions(entries: List<HistoryStatExclusion>): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfHistoryStatExclusion.insert(_connection, entries)
  }

  public override suspend fun delete(podcast: PodcastEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfPodcastEntity.handle(_connection, podcast)
  }

  public override suspend fun delete(song: SongEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfSongEntity.handle(_connection, song)
  }

  public override suspend fun delete(songArtistMap: SongArtistMap): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfSongArtistMap.handle(_connection, songArtistMap)
  }

  public override suspend fun delete(artist: ArtistEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfArtistEntity.handle(_connection, artist)
  }

  public override suspend fun delete(album: AlbumEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfAlbumEntity.handle(_connection, album)
  }

  public override suspend fun delete(albumArtistMap: AlbumArtistMap): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfAlbumArtistMap.handle(_connection, albumArtistMap)
  }

  public override suspend fun delete(playlist: PlaylistEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfPlaylistEntity.handle(_connection, playlist)
  }

  public override suspend fun delete(playlistSongMap: PlaylistSongMap): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfPlaylistSongMap.handle(_connection, playlistSongMap)
  }

  public override suspend fun delete(recognitionHistory: RecognitionHistory): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfRecognitionHistory.handle(_connection, recognitionHistory)
  }

  public override suspend fun delete(searchHistory: SearchHistory): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfSearchHistory.handle(_connection, searchHistory)
  }

  public override suspend fun delete(event: Event): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfEvent.handle(_connection, event)
  }

  public override suspend fun delete(lyrics: LyricsEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfLyricsEntity.handle(_connection, lyrics)
  }

  public override suspend fun update(podcast: PodcastEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfPodcastEntity.handle(_connection, podcast)
  }

  public override suspend fun update(song: SongEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfSongEntity.handle(_connection, song)
  }

  public override suspend fun update(artist: ArtistEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfArtistEntity.handle(_connection, artist)
  }

  public override suspend fun update(album: AlbumEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfAlbumEntity.handle(_connection, album)
  }

  public override suspend fun update(map: PlaylistSongMap): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfPlaylistSongMap.handle(_connection, map)
  }

  public override suspend fun update(playlist: PlaylistEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfPlaylistEntity.handle(_connection, playlist)
  }

  public override suspend fun getSongsByIds(songIds: List<String>): List<Song> = performInTransactionSuspending(__db) {
    super@DatabaseDao_Impl.getSongsByIds(songIds)
  }

  public override suspend fun upsert(song: SongEntity): Unit = performInTransactionSuspending(__db) {
    super@DatabaseDao_Impl.upsert(song)
  }

  public override suspend fun addSongToPlaylist(playlist: Playlist, songIds: List<String>): Unit = performInTransactionSuspending(__db) {
    super@DatabaseDao_Impl.addSongToPlaylist(playlist, songIds)
  }

  public override suspend fun playlistLibraryStats(playlistIds: List<String>): List<PlaylistLibraryStats> = performInTransactionSuspending(__db) {
    super@DatabaseDao_Impl.playlistLibraryStats(playlistIds)
  }

  public override suspend fun moveMapping(
    playlistId: String,
    fromMappingId: Int,
    toMappingId: Int,
  ): Unit = performInTransactionSuspending(__db) {
    super@DatabaseDao_Impl.moveMapping(playlistId, fromMappingId, toMappingId)
  }

  public override suspend fun moveMappingBefore(
    playlistId: String,
    mappingId: Int,
    successorMappingId: Int?,
  ): Unit = performInTransactionSuspending(__db) {
    super@DatabaseDao_Impl.moveMappingBefore(playlistId, mappingId, successorMappingId)
  }

  public override suspend fun cacheLyricsIfUnchanged(
    lyrics: LyricsEntity,
    expected: LyricsEntity?,
    allowLegacyOverwrite: Boolean,
  ): LyricsEntity? = performInTransactionSuspending(__db) {
    super@DatabaseDao_Impl.cacheLyricsIfUnchanged(lyrics, expected, allowLegacyOverwrite)
  }

  public override suspend fun clearFetchedLyrics(): Int = performInTransactionSuspending(__db) {
    super@DatabaseDao_Impl.clearFetchedLyrics()
  }

  public override suspend fun saveLyrics(lyrics: LyricsEntity): Unit = performInTransactionSuspending(__db) {
    super@DatabaseDao_Impl.saveLyrics(lyrics)
  }

  public override suspend fun stashUserLyrics(id: String): Unit = performInTransactionSuspending(__db) {
    super@DatabaseDao_Impl.stashUserLyrics(id)
  }

  public override suspend fun restoreStashedUserLyrics(id: String): Unit = performInTransactionSuspending(__db) {
    super@DatabaseDao_Impl.restoreStashedUserLyrics(id)
  }

  public override suspend fun setLyricsOffset(id: String, offsetMs: Int): Unit = performInTransactionSuspending(__db) {
    super@DatabaseDao_Impl.setLyricsOffset(id, offsetMs)
  }

  public override suspend fun saveUserLyrics(
    id: String,
    lyrics: String?,
    draft: String?,
  ): Unit = performInTransactionSuspending(__db) {
    super@DatabaseDao_Impl.saveUserLyrics(id, lyrics, draft)
  }

  public override suspend fun upsertSongEntities(songs: List<SongEntity>): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfSongEntity.upsert(_connection, songs)
  }

  public override suspend fun upsertArtistEntities(artists: List<ArtistEntity>): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfArtistEntity.upsert(_connection, artists)
  }

  public override suspend fun upsertAlbumEntities(albums: List<AlbumEntity>): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfAlbumEntity.upsert(_connection, albums)
  }

  public override suspend fun upsertSongArtists(maps: List<SongArtistMap>): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfSongArtistMap.upsert(_connection, maps)
  }

  public override suspend fun upsertAlbumArtists(maps: List<AlbumArtistMap>): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfAlbumArtistMap.upsert(_connection, maps)
  }

  public override suspend fun upsert(podcast: PodcastEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfPodcastEntity.upsert(_connection, podcast)
  }

  public override suspend fun upsert(artist: ArtistEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfArtistEntity.upsert(_connection, artist)
  }

  public override suspend fun upsert(album: AlbumEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfAlbumEntity.upsert(_connection, album)
  }

  public override suspend fun upsert(map: SongArtistMap): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfSongArtistMap.upsert(_connection, map)
  }

  public override suspend fun upsert(map: SongAlbumMap): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfSongAlbumMap.upsert(_connection, map)
  }

  public override suspend fun upsert(map: AlbumArtistMap): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfAlbumArtistMap.upsert(_connection, map)
  }

  public override suspend fun upsert(playlist: PlaylistEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfPlaylistEntity.upsert(_connection, playlist)
  }

  public override suspend fun upsert(lyrics: LyricsEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfLyricsEntity.upsert(_connection, lyrics)
  }

  public override suspend fun upsert(format: FormatEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfFormatEntity.upsert(_connection, format)
  }

  public override suspend fun upsert(cachedAudio: CachedAudioEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfCachedAudioEntity.upsert(_connection, cachedAudio)
  }

  public override suspend fun upsertSongEntity(song: SongEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfSongEntity.upsert(_connection, song)
  }

  public override fun episodeListeningProgress(): Flow<List<EpisodeListeningProgress>> {
    val _sql: String = """
        |
        |        SELECT id, duration, playbackPosition,
        |            (totalPlayTime > 0 OR EXISTS (SELECT 1 FROM event WHERE songId = song.id AND timestamp > 0)) AS played
        |        FROM song WHERE isEpisode = 1
        |        
        """.trimMargin()
    return createFlow(__db, false, arrayOf("event", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = 0
        val _columnIndexOfDuration: Int = 1
        val _columnIndexOfPlaybackPosition: Int = 2
        val _columnIndexOfPlayed: Int = 3
        val _result: MutableList<EpisodeListeningProgress> = mutableListOf()
        while (_stmt.step()) {
          val _item: EpisodeListeningProgress
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpPlayed: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfPlayed).toInt()
          _tmpPlayed = _tmp != 0
          _item = EpisodeListeningProgress(_tmpId,_tmpDuration,_tmpPlaybackPosition,_tmpPlayed)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun songsByRowIdAsc(): Flow<List<Song>> {
    val _sql: String = "SELECT * FROM song WHERE inLibrary IS NOT NULL ORDER BY rowId"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun songsByCreateDateAsc(): Flow<List<Song>> {
    val _sql: String = "SELECT * FROM song WHERE inLibrary IS NOT NULL ORDER BY inLibrary"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun songsByNameAsc(limit: Int, offset: Int): Flow<List<Song>> {
    val _sql: String = "SELECT * FROM song WHERE inLibrary IS NOT NULL ORDER BY COALESCE(customTitle, title), id LIMIT ? OFFSET ?"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, limit.toLong())
        _argIndex = 2
        _stmt.bindLong(_argIndex, offset.toLong())
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun songsByPlayTimeAsc(): Flow<List<Song>> {
    val _sql: String = "SELECT * FROM song WHERE inLibrary IS NOT NULL ORDER BY totalPlayTime"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun likedSongsByRowIdAsc(): Flow<List<Song>> {
    val _sql: String = "SELECT * FROM song WHERE liked ORDER BY rowId"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun likedWidgetSong(): Flow<List<WidgetSong>> {
    val _sql: String = "SELECT id, thumbnailUrl FROM song WHERE liked ORDER BY likedDate LIMIT 1"
    return createFlow(__db, false, arrayOf("song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = 0
        val _columnIndexOfThumbnailUrl: Int = 1
        val _result: MutableList<WidgetSong> = mutableListOf()
        while (_stmt.step()) {
          val _item: WidgetSong
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          _item = WidgetSong(_tmpId,_tmpThumbnailUrl)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun downloadedWidgetSong(): Flow<List<WidgetSong>> {
    val _sql: String = "SELECT id, thumbnailUrl FROM song WHERE isDownloaded = 1 AND (isEpisode = 0 OR isEpisode IS NULL) ORDER BY dateDownload LIMIT 1"
    return createFlow(__db, false, arrayOf("song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = 0
        val _columnIndexOfThumbnailUrl: Int = 1
        val _result: MutableList<WidgetSong> = mutableListOf()
        while (_stmt.step()) {
          val _item: WidgetSong
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          _item = WidgetSong(_tmpId,_tmpThumbnailUrl)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun topWidgetSongId(): Flow<String?> {
    val _sql: String = "SELECT songId FROM event WHERE timestamp > 0 GROUP BY songId ORDER BY SUM(CASE WHEN playTimeKnown THEN playTime ELSE 0 END) DESC LIMIT 1"
    return createFlow(__db, false, arrayOf("event")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: String?
        if (_stmt.step()) {
          if (_stmt.isNull(0)) {
            _result = null
          } else {
            _result = _stmt.getText(0)
          }
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun widgetSong(songId: String): Flow<List<WidgetSong>> {
    val _sql: String = "SELECT id, thumbnailUrl FROM song WHERE id = ?"
    return createFlow(__db, false, arrayOf("song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, songId)
        val _columnIndexOfId: Int = 0
        val _columnIndexOfThumbnailUrl: Int = 1
        val _result: MutableList<WidgetSong> = mutableListOf()
        while (_stmt.step()) {
          val _item: WidgetSong
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          _item = WidgetSong(_tmpId,_tmpThumbnailUrl)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun likedSongsByCreateDateAsc(): Flow<List<Song>> {
    val _sql: String = "SELECT * FROM song WHERE liked ORDER BY likedDate"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun likedSongsByNameAsc(): Flow<List<Song>> {
    val _sql: String = "SELECT * FROM song WHERE liked ORDER BY COALESCE(customTitle, title), id"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun likedSongsByPlayTimeAsc(): Flow<List<Song>> {
    val _sql: String = "SELECT * FROM song WHERE liked ORDER BY totalPlayTime"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun likedSongsCount(): Flow<Int> {
    val _sql: String = "SELECT COUNT(1) FROM song WHERE liked"
    return createFlow(__db, true, arrayOf("song")) { _connection ->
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

  public override fun albumSongs(albumId: String): Flow<List<Song>> {
    val _sql: String = "SELECT song.* FROM song JOIN song_album_map ON song.id = song_album_map.songId WHERE song_album_map.albumId = ? ORDER BY song_album_map.`index`"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, albumId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun storedAlbumSongs(albumId: String): Flow<List<Song>> {
    val _sql: String = "SELECT song.* FROM (SELECT songId, `index` AS trackIndex FROM song_album_map WHERE albumId = ? UNION ALL SELECT id AS songId, NULL AS trackIndex FROM song WHERE albumId = ? AND NOT EXISTS (SELECT 1 FROM song_album_map m WHERE m.albumId = ? AND m.songId = song.id)) tracks JOIN song ON song.id = tracks.songId ORDER BY tracks.trackIndex IS NULL, tracks.trackIndex, song.rowid"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, albumId)
        _argIndex = 2
        _stmt.bindText(_argIndex, albumId)
        _argIndex = 3
        _stmt.bindText(_argIndex, albumId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun storedArtistSongs(artistId: String): Flow<List<Song>> {
    val _sql: String = "SELECT song.* FROM song JOIN song_artist_map ON song.id = song_artist_map.songId WHERE artistId = ? ORDER BY song.rowid"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, artistId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun storedSearchSongs(query: String): Flow<List<Song>> {
    val _sql: String = """
        |
        |        SELECT song.* FROM song
        |        WHERE instr(lower(song.title), lower(?)) > 0
        |           OR instr(lower(song.customTitle), lower(?)) > 0
        |           OR instr(lower(song.albumName), lower(?)) > 0
        |           OR instr(lower(song.customArtist), lower(?)) > 0
        |           OR EXISTS (
        |               SELECT 1 FROM song_artist_map
        |               JOIN artist ON artist.id = song_artist_map.artistId
        |               WHERE song_artist_map.songId = song.id
        |                 AND instr(lower(artist.name), lower(?)) > 0
        |           )
        |        ORDER BY song.rowid
        |        
        """.trimMargin()
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, query)
        _argIndex = 2
        _stmt.bindText(_argIndex, query)
        _argIndex = 3
        _stmt.bindText(_argIndex, query)
        _argIndex = 4
        _stmt.bindText(_argIndex, query)
        _argIndex = 5
        _stmt.bindText(_argIndex, query)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun albumSongMaps(albumId: String): List<SongAlbumMap> {
    val _sql: String = "SELECT * FROM song_album_map WHERE albumId = ? ORDER BY `index`"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, albumId)
        val _columnIndexOfSongId: Int = getColumnIndexOrThrow(_stmt, "songId")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfIndex: Int = getColumnIndexOrThrow(_stmt, "index")
        val _result: MutableList<SongAlbumMap> = mutableListOf()
        while (_stmt.step()) {
          val _item: SongAlbumMap
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpAlbumId: String
          _tmpAlbumId = _stmt.getText(_columnIndexOfAlbumId)
          val _tmpIndex: Int
          _tmpIndex = _stmt.getLong(_columnIndexOfIndex).toInt()
          _item = SongAlbumMap(_tmpSongId,_tmpAlbumId,_tmpIndex)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun artistSongsByCreateDateAsc(artistId: String): Flow<List<Song>> {
    val _sql: String = "SELECT song.* FROM song_artist_map JOIN song ON song_artist_map.songId = song.id WHERE artistId = ? AND inLibrary IS NOT NULL ORDER BY inLibrary"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, artistId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun artistSongsByNameAsc(artistId: String): Flow<List<Song>> {
    val _sql: String = "SELECT song.* FROM song_artist_map JOIN song ON song_artist_map.songId = song.id WHERE artistId = ? AND inLibrary IS NOT NULL ORDER BY COALESCE(customTitle, title), song.id"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, artistId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun quickPicks(now: Long): Flow<List<Song>> {
    val _sql: String = """
        |
        |        SELECT song.*
        |        FROM (SELECT relatedSongId, COUNT(1) AS referredCount
        |              FROM related_song_map
        |              WHERE songId IN (SELECT songId
        |                         FROM (SELECT songId
        |                               FROM event
        |                               ORDER BY ROWID DESC
        |                               LIMIT 5)
        |                         UNION
        |                         SELECT songId
        |                         FROM (SELECT songId
        |                               FROM event
        |                               WHERE timestamp > ? - 86400000 * 7
        |                               GROUP BY songId
        |                               ORDER BY SUM(CASE WHEN playTimeKnown = 1 THEN playTime ELSE 0 END) DESC
        |                               LIMIT 5)
        |                         UNION
        |                         SELECT id
        |                         FROM (SELECT id
        |                               FROM song
        |                               ORDER BY totalPlayTime DESC
        |                               LIMIT 10))
        |              GROUP BY relatedSongId) map
        |                 JOIN song ON song.id = map.relatedSongId
        |        ORDER BY referredCount DESC
        |        LIMIT 100
        |    
        """.trimMargin()
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "related_song_map", "event", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, now)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun mostPlayedSongs(
    fromTimeStamp: Long,
    limit: Int,
    offset: Int,
    toTimeStamp: Long?,
  ): Flow<List<Song>> {
    val _sql: String = """
        |
        |        SELECT song.*, plays.songCountListened, plays.timeListened
        |        FROM (SELECT songId, COUNT(*) AS songCountListened,
        |                     SUM(CASE WHEN playTimeKnown = 1 THEN playTime ELSE 0 END) AS timeListened
        |              FROM event
        |              WHERE timestamp > ? AND timestamp <= ?
        |              GROUP BY songId
        |              ORDER BY timeListened DESC
        |              LIMIT ? OFFSET ?) plays
        |        JOIN song ON song.id = plays.songId
        |        ORDER BY plays.timeListened DESC
        |    
        """.trimMargin()
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "event", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, fromTimeStamp)
        _argIndex = 2
        if (toTimeStamp == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindLong(_argIndex, toTimeStamp)
        }
        _argIndex = 3
        _stmt.bindLong(_argIndex, limit.toLong())
        _argIndex = 4
        _stmt.bindLong(_argIndex, offset.toLong())
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun forgottenFavorites(now: Long): Flow<List<Song>> {
    val _sql: String = """
        |
        |        SELECT song.*
        |        FROM (SELECT songId AS eid,
        |                     SUM(CASE WHEN timestamp < (? - 86400000 * 30 * 1) AND playTimeKnown = 1 THEN playTime ELSE 0 END) AS oldPlayTime,
        |                     SUM(CASE WHEN timestamp > (? - 86400000 * 30 * 1) AND playTimeKnown = 1 THEN playTime ELSE 0 END) AS newPlayTime
        |              FROM event
        |              GROUP BY songId
        |              HAVING SUM(timestamp < (? - 86400000 * 30 * 1)) > 0
        |              ORDER BY oldPlayTime) AS t
        |                 JOIN song on song.id = t.eid
        |        WHERE 0.2 * t.oldPlayTime > t.newPlayTime
        |        LIMIT 100
        |    
        """.trimMargin()
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "event", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, now)
        _argIndex = 2
        _stmt.bindLong(_argIndex, now)
        _argIndex = 3
        _stmt.bindLong(_argIndex, now)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun song(songId: String?): Flow<Song?> {
    val _sql: String = "SELECT * FROM song WHERE id = ?"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        if (songId == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, songId)
        }
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: Song?
        if (_stmt.step()) {
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _result = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getSongById(songId: String): Song? {
    val _sql: String = "SELECT * FROM song WHERE id = ? LIMIT 1"
    return performSuspending(__db, true, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, songId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: Song?
        if (_stmt.step()) {
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _result = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getSongsByIdsChunk(songIds: List<String>): List<Song> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT * FROM song WHERE id IN (")
    val _inputSize: Int = songIds.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: String in songIds) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item_1 = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun songEntitiesByIds(ids: List<String>): List<SongEntity> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT * FROM song WHERE id IN (")
    val _inputSize: Int = ids.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: String in ids) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _result: MutableList<SongEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _item_1 = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun artistEntitiesByIds(ids: List<String>): List<ArtistEntity> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT * FROM artist WHERE id IN (")
    val _inputSize: Int = ids.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: String in ids) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfChannelId: Int = getColumnIndexOrThrow(_stmt, "channelId")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsPodcastChannel: Int = getColumnIndexOrThrow(_stmt, "isPodcastChannel")
        val _result: MutableList<ArtistEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: ArtistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpChannelId: String?
          if (_stmt.isNull(_columnIndexOfChannelId)) {
            _tmpChannelId = null
          } else {
            _tmpChannelId = _stmt.getText(_columnIndexOfChannelId)
          }
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_1: LocalDateTime? = __converters.fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_1
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_2)
          val _tmpIsLocal: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_3 != 0
          val _tmpIsPodcastChannel: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsPodcastChannel).toInt()
          _tmpIsPodcastChannel = _tmp_4 != 0
          _item_1 = ArtistEntity(_tmpId,_tmpName,_tmpThumbnailUrl,_tmpChannelId,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpIsLocal,_tmpIsPodcastChannel)
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun albumEntitiesByIds(ids: List<String>): List<AlbumEntity> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT * FROM album WHERE id IN (")
    val _inputSize: Int = ids.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: String in ids) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfPlaylistId: Int = getColumnIndexOrThrow(_stmt, "playlistId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfThemeColor: Int = getColumnIndexOrThrow(_stmt, "themeColor")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfOtherVersions: Int = getColumnIndexOrThrow(_stmt, "otherVersions")
        val _columnIndexOfTracksComplete: Int = getColumnIndexOrThrow(_stmt, "tracksComplete")
        val _result: MutableList<AlbumEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: AlbumEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpPlaylistId: String?
          if (_stmt.isNull(_columnIndexOfPlaylistId)) {
            _tmpPlaylistId = null
          } else {
            _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          }
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpThemeColor: Int?
          if (_stmt.isNull(_columnIndexOfThemeColor)) {
            _tmpThemeColor = null
          } else {
            _tmpThemeColor = _stmt.getLong(_columnIndexOfThemeColor).toInt()
          }
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_2: LocalDateTime? = __converters.fromTimestamp(_tmp_1)
          if (_tmp_2 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_2
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpIsLocal: Boolean
          val _tmp_6: Int
          _tmp_6 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_6 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_7 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpOtherVersions: List<AlbumItem>?
          val _tmp_8: String?
          if (_stmt.isNull(_columnIndexOfOtherVersions)) {
            _tmp_8 = null
          } else {
            _tmp_8 = _stmt.getText(_columnIndexOfOtherVersions)
          }
          _tmpOtherVersions = __converters.albumListFromJson(_tmp_8)
          val _tmpTracksComplete: Boolean?
          val _tmp_9: Int?
          if (_stmt.isNull(_columnIndexOfTracksComplete)) {
            _tmp_9 = null
          } else {
            _tmp_9 = _stmt.getLong(_columnIndexOfTracksComplete).toInt()
          }
          _tmpTracksComplete = _tmp_9?.let { it != 0 }
          _item_1 = AlbumEntity(_tmpId,_tmpPlaylistId,_tmpTitle,_tmpYear,_tmpThumbnailUrl,_tmpThemeColor,_tmpSongCount,_tmpDuration,_tmpExplicit,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpLikedDate,_tmpInLibrary,_tmpIsLocal,_tmpIsUploaded,_tmpDescription,_tmpOtherVersions,_tmpTracksComplete)
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun songArtistMap(songId: String): List<SongArtistMap> {
    val _sql: String = "SELECT * FROM song_artist_map WHERE songId = ?"
    return performSuspending(__db, true, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, songId)
        val _columnIndexOfSongId: Int = getColumnIndexOrThrow(_stmt, "songId")
        val _columnIndexOfArtistId: Int = getColumnIndexOrThrow(_stmt, "artistId")
        val _columnIndexOfPosition: Int = getColumnIndexOrThrow(_stmt, "position")
        val _result: MutableList<SongArtistMap> = mutableListOf()
        while (_stmt.step()) {
          val _item: SongArtistMap
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpArtistId: String
          _tmpArtistId = _stmt.getText(_columnIndexOfArtistId)
          val _tmpPosition: Int
          _tmpPosition = _stmt.getLong(_columnIndexOfPosition).toInt()
          _item = SongArtistMap(_tmpSongId,_tmpArtistId,_tmpPosition)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun allSongs(): Flow<List<Song>> {
    val _sql: String = "SELECT * FROM song"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun artistsByCreateDateAsc(): Flow<List<Artist>> {
    val _sql: String = "SELECT *, (SELECT COUNT(1) FROM song_artist_map JOIN song ON song_artist_map.songId = song.id WHERE artistId = artist.id AND song.inLibrary IS NOT NULL) AS songCount FROM artist WHERE songCount > 0 ORDER BY rowId"
    return createFlow(__db, true, arrayOf("song_artist_map", "song", "artist")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfChannelId: Int = getColumnIndexOrThrow(_stmt, "channelId")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsPodcastChannel: Int = getColumnIndexOrThrow(_stmt, "isPodcastChannel")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _result: MutableList<Artist> = mutableListOf()
        while (_stmt.step()) {
          val _item: Artist
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpArtist: ArtistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpChannelId: String?
          if (_stmt.isNull(_columnIndexOfChannelId)) {
            _tmpChannelId = null
          } else {
            _tmpChannelId = _stmt.getText(_columnIndexOfChannelId)
          }
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_1: LocalDateTime? = __converters.fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_1
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_2)
          val _tmpIsLocal: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_3 != 0
          val _tmpIsPodcastChannel: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsPodcastChannel).toInt()
          _tmpIsPodcastChannel = _tmp_4 != 0
          _tmpArtist = ArtistEntity(_tmpId,_tmpName,_tmpThumbnailUrl,_tmpChannelId,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpIsLocal,_tmpIsPodcastChannel)
          _item = Artist(artist = _tmpArtist,songCount = _tmpSongCount)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun artistsByNameAsc(includeBookmarked: Boolean): Flow<List<Artist>> {
    val _sql: String = "SELECT *, (SELECT COUNT(1) FROM song_artist_map JOIN song ON song_artist_map.songId = song.id WHERE artistId = artist.id AND song.inLibrary IS NOT NULL) AS songCount FROM artist WHERE songCount > 0 OR (? AND bookmarkedAt IS NOT NULL) ORDER BY name"
    return createFlow(__db, true, arrayOf("song_artist_map", "song", "artist")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Int = if (includeBookmarked) 1 else 0
        _stmt.bindLong(_argIndex, _tmp.toLong())
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfChannelId: Int = getColumnIndexOrThrow(_stmt, "channelId")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsPodcastChannel: Int = getColumnIndexOrThrow(_stmt, "isPodcastChannel")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _result: MutableList<Artist> = mutableListOf()
        while (_stmt.step()) {
          val _item: Artist
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpArtist: ArtistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpChannelId: String?
          if (_stmt.isNull(_columnIndexOfChannelId)) {
            _tmpChannelId = null
          } else {
            _tmpChannelId = _stmt.getText(_columnIndexOfChannelId)
          }
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_2: LocalDateTime? = __converters.fromTimestamp(_tmp_1)
          if (_tmp_2 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_2
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpIsLocal: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_4 != 0
          val _tmpIsPodcastChannel: Boolean
          val _tmp_5: Int
          _tmp_5 = _stmt.getLong(_columnIndexOfIsPodcastChannel).toInt()
          _tmpIsPodcastChannel = _tmp_5 != 0
          _tmpArtist = ArtistEntity(_tmpId,_tmpName,_tmpThumbnailUrl,_tmpChannelId,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpIsLocal,_tmpIsPodcastChannel)
          _item = Artist(artist = _tmpArtist,songCount = _tmpSongCount)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun artistsBySongCountAsc(): Flow<List<Artist>> {
    val _sql: String = "SELECT *, (SELECT COUNT(1) FROM song_artist_map JOIN song ON song_artist_map.songId = song.id WHERE artistId = artist.id AND song.inLibrary IS NOT NULL) AS songCount FROM artist WHERE songCount > 0 ORDER BY songCount"
    return createFlow(__db, true, arrayOf("song_artist_map", "song", "artist")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfChannelId: Int = getColumnIndexOrThrow(_stmt, "channelId")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsPodcastChannel: Int = getColumnIndexOrThrow(_stmt, "isPodcastChannel")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _result: MutableList<Artist> = mutableListOf()
        while (_stmt.step()) {
          val _item: Artist
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpArtist: ArtistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpChannelId: String?
          if (_stmt.isNull(_columnIndexOfChannelId)) {
            _tmpChannelId = null
          } else {
            _tmpChannelId = _stmt.getText(_columnIndexOfChannelId)
          }
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_1: LocalDateTime? = __converters.fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_1
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_2)
          val _tmpIsLocal: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_3 != 0
          val _tmpIsPodcastChannel: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsPodcastChannel).toInt()
          _tmpIsPodcastChannel = _tmp_4 != 0
          _tmpArtist = ArtistEntity(_tmpId,_tmpName,_tmpThumbnailUrl,_tmpChannelId,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpIsLocal,_tmpIsPodcastChannel)
          _item = Artist(artist = _tmpArtist,songCount = _tmpSongCount)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun artistsByPlayTimeAsc(): Flow<List<Artist>> {
    val _sql: String = """
        |
        |        SELECT artist.*,
        |               (SELECT COUNT(1)
        |                FROM song_artist_map
        |                         JOIN song ON song_artist_map.songId = song.id
        |                WHERE artistId = artist.id
        |                  AND song.inLibrary IS NOT NULL) AS songCount
        |        FROM artist
        |                 JOIN(SELECT artistId, SUM(totalPlayTime) AS totalPlayTime
        |                      FROM song_artist_map
        |                               JOIN song
        |                                    ON song_artist_map.songId = song.id
        |                      GROUP BY artistId
        |                      ORDER BY totalPlayTime)
        |                     ON artist.id = artistId
        |        WHERE songCount > 0
        |    
        """.trimMargin()
    return createFlow(__db, true, arrayOf("song_artist_map", "song", "artist")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfChannelId: Int = getColumnIndexOrThrow(_stmt, "channelId")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsPodcastChannel: Int = getColumnIndexOrThrow(_stmt, "isPodcastChannel")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _result: MutableList<Artist> = mutableListOf()
        while (_stmt.step()) {
          val _item: Artist
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpArtist: ArtistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpChannelId: String?
          if (_stmt.isNull(_columnIndexOfChannelId)) {
            _tmpChannelId = null
          } else {
            _tmpChannelId = _stmt.getText(_columnIndexOfChannelId)
          }
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_1: LocalDateTime? = __converters.fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_1
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_2)
          val _tmpIsLocal: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_3 != 0
          val _tmpIsPodcastChannel: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsPodcastChannel).toInt()
          _tmpIsPodcastChannel = _tmp_4 != 0
          _tmpArtist = ArtistEntity(_tmpId,_tmpName,_tmpThumbnailUrl,_tmpChannelId,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpIsLocal,_tmpIsPodcastChannel)
          _item = Artist(artist = _tmpArtist,songCount = _tmpSongCount)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun artistsBookmarkedByCreateDateAsc(): Flow<List<Artist>> {
    val _sql: String = """
        |
        |        SELECT artist.*,
        |               (SELECT COUNT(1)
        |                FROM song_artist_map
        |                         JOIN song ON song_artist_map.songId = song.id
        |                WHERE artistId = artist.id
        |                  AND song.inLibrary IS NOT NULL) AS songCount,
        |               (SELECT SUM(song.totalPlayTime)
        |                FROM song_artist_map
        |                         JOIN song ON song_artist_map.songId = song.id
        |                WHERE artistId = artist.id) AS timeListened
        |        FROM artist
        |        WHERE bookmarkedAt IS NOT NULL
        |        ORDER BY bookmarkedAt
        |        
        """.trimMargin()
    return createFlow(__db, true, arrayOf("song_artist_map", "song", "artist")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfChannelId: Int = getColumnIndexOrThrow(_stmt, "channelId")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsPodcastChannel: Int = getColumnIndexOrThrow(_stmt, "isPodcastChannel")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _columnIndexOfTimeListened: Int = getColumnIndexOrThrow(_stmt, "timeListened")
        val _result: MutableList<Artist> = mutableListOf()
        while (_stmt.step()) {
          val _item: Artist
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpTimeListened: Long?
          if (_stmt.isNull(_columnIndexOfTimeListened)) {
            _tmpTimeListened = null
          } else {
            _tmpTimeListened = _stmt.getLong(_columnIndexOfTimeListened)
          }
          val _tmpArtist: ArtistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpChannelId: String?
          if (_stmt.isNull(_columnIndexOfChannelId)) {
            _tmpChannelId = null
          } else {
            _tmpChannelId = _stmt.getText(_columnIndexOfChannelId)
          }
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_1: LocalDateTime? = __converters.fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_1
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_2)
          val _tmpIsLocal: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_3 != 0
          val _tmpIsPodcastChannel: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsPodcastChannel).toInt()
          _tmpIsPodcastChannel = _tmp_4 != 0
          _tmpArtist = ArtistEntity(_tmpId,_tmpName,_tmpThumbnailUrl,_tmpChannelId,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpIsLocal,_tmpIsPodcastChannel)
          _item = Artist(_tmpArtist,_tmpSongCount,_tmpTimeListened)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun artist(id: String): Flow<Artist?> {
    val _sql: String = "SELECT *, (SELECT COUNT(1) FROM song_artist_map JOIN song ON song_artist_map.songId = song.id WHERE artistId = artist.id AND song.inLibrary IS NOT NULL) AS songCount FROM artist WHERE id = ?"
    return createFlow(__db, false, arrayOf("song_artist_map", "song", "artist")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfChannelId: Int = getColumnIndexOrThrow(_stmt, "channelId")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsPodcastChannel: Int = getColumnIndexOrThrow(_stmt, "isPodcastChannel")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _result: Artist?
        if (_stmt.step()) {
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpArtist: ArtistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpChannelId: String?
          if (_stmt.isNull(_columnIndexOfChannelId)) {
            _tmpChannelId = null
          } else {
            _tmpChannelId = _stmt.getText(_columnIndexOfChannelId)
          }
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_1: LocalDateTime? = __converters.fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_1
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_2)
          val _tmpIsLocal: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_3 != 0
          val _tmpIsPodcastChannel: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsPodcastChannel).toInt()
          _tmpIsPodcastChannel = _tmp_4 != 0
          _tmpArtist = ArtistEntity(_tmpId,_tmpName,_tmpThumbnailUrl,_tmpChannelId,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpIsLocal,_tmpIsPodcastChannel)
          _result = Artist(artist = _tmpArtist,songCount = _tmpSongCount)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun isArtistBookmarked(id: String): Flow<Boolean> {
    val _sql: String = "SELECT EXISTS(SELECT 1 FROM artist WHERE id = ? AND bookmarkedAt IS NOT NULL)"
    return createFlow(__db, false, arrayOf("artist")) { _connection ->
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

  public override suspend fun getArtistById(id: String): ArtistEntity? {
    val _sql: String = "SELECT * FROM artist WHERE id = ? LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfChannelId: Int = getColumnIndexOrThrow(_stmt, "channelId")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsPodcastChannel: Int = getColumnIndexOrThrow(_stmt, "isPodcastChannel")
        val _result: ArtistEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpChannelId: String?
          if (_stmt.isNull(_columnIndexOfChannelId)) {
            _tmpChannelId = null
          } else {
            _tmpChannelId = _stmt.getText(_columnIndexOfChannelId)
          }
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_1: LocalDateTime? = __converters.fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_1
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_2)
          val _tmpIsLocal: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_3 != 0
          val _tmpIsPodcastChannel: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsPodcastChannel).toInt()
          _tmpIsPodcastChannel = _tmp_4 != 0
          _result = ArtistEntity(_tmpId,_tmpName,_tmpThumbnailUrl,_tmpChannelId,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpIsLocal,_tmpIsPodcastChannel)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun albumsByCreateDateAsc(): Flow<List<Album>> {
    val _sql: String = "SELECT * FROM album WHERE EXISTS(SELECT * FROM song WHERE song.albumId = album.id AND song.inLibrary IS NOT NULL) ORDER BY rowId"
    return createFlow(__db, true, arrayOf("album_artist_map", "artist", "album", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfPlaylistId: Int = getColumnIndexOrThrow(_stmt, "playlistId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfThemeColor: Int = getColumnIndexOrThrow(_stmt, "themeColor")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfOtherVersions: Int = getColumnIndexOrThrow(_stmt, "otherVersions")
        val _columnIndexOfTracksComplete: Int = getColumnIndexOrThrow(_stmt, "tracksComplete")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithalbumArtistMap(_connection, _collectionArtists)
        val _result: MutableList<Album> = mutableListOf()
        while (_stmt.step()) {
          val _item: Album
          val _tmpAlbum: AlbumEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpPlaylistId: String?
          if (_stmt.isNull(_columnIndexOfPlaylistId)) {
            _tmpPlaylistId = null
          } else {
            _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          }
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpThemeColor: Int?
          if (_stmt.isNull(_columnIndexOfThemeColor)) {
            _tmpThemeColor = null
          } else {
            _tmpThemeColor = _stmt.getLong(_columnIndexOfThemeColor).toInt()
          }
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_2: LocalDateTime? = __converters.fromTimestamp(_tmp_1)
          if (_tmp_2 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_2
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpIsLocal: Boolean
          val _tmp_6: Int
          _tmp_6 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_6 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_7 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpOtherVersions: List<AlbumItem>?
          val _tmp_8: String?
          if (_stmt.isNull(_columnIndexOfOtherVersions)) {
            _tmp_8 = null
          } else {
            _tmp_8 = _stmt.getText(_columnIndexOfOtherVersions)
          }
          _tmpOtherVersions = __converters.albumListFromJson(_tmp_8)
          val _tmpTracksComplete: Boolean?
          val _tmp_9: Int?
          if (_stmt.isNull(_columnIndexOfTracksComplete)) {
            _tmp_9 = null
          } else {
            _tmp_9 = _stmt.getLong(_columnIndexOfTracksComplete).toInt()
          }
          _tmpTracksComplete = _tmp_9?.let { it != 0 }
          _tmpAlbum = AlbumEntity(_tmpId,_tmpPlaylistId,_tmpTitle,_tmpYear,_tmpThumbnailUrl,_tmpThemeColor,_tmpSongCount,_tmpDuration,_tmpExplicit,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpLikedDate,_tmpInLibrary,_tmpIsLocal,_tmpIsUploaded,_tmpDescription,_tmpOtherVersions,_tmpTracksComplete)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_1)
          _item = Album(album = _tmpAlbum,artists = _tmpArtistsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun albumsByNameAsc(includeBookmarked: Boolean): Flow<List<Album>> {
    val _sql: String = "SELECT * FROM album WHERE EXISTS(SELECT * FROM song WHERE song.albumId = album.id AND song.inLibrary IS NOT NULL) OR (? AND bookmarkedAt IS NOT NULL) ORDER BY title"
    return createFlow(__db, true, arrayOf("album_artist_map", "artist", "album", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Int = if (includeBookmarked) 1 else 0
        _stmt.bindLong(_argIndex, _tmp.toLong())
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfPlaylistId: Int = getColumnIndexOrThrow(_stmt, "playlistId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfThemeColor: Int = getColumnIndexOrThrow(_stmt, "themeColor")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfOtherVersions: Int = getColumnIndexOrThrow(_stmt, "otherVersions")
        val _columnIndexOfTracksComplete: Int = getColumnIndexOrThrow(_stmt, "tracksComplete")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithalbumArtistMap(_connection, _collectionArtists)
        val _result: MutableList<Album> = mutableListOf()
        while (_stmt.step()) {
          val _item: Album
          val _tmpAlbum: AlbumEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpPlaylistId: String?
          if (_stmt.isNull(_columnIndexOfPlaylistId)) {
            _tmpPlaylistId = null
          } else {
            _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          }
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpThemeColor: Int?
          if (_stmt.isNull(_columnIndexOfThemeColor)) {
            _tmpThemeColor = null
          } else {
            _tmpThemeColor = _stmt.getLong(_columnIndexOfThemeColor).toInt()
          }
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpExplicit: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp_1 != 0
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_3: LocalDateTime? = __converters.fromTimestamp(_tmp_2)
          if (_tmp_3 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_3
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_4)
          val _tmpLikedDate: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_5)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_8 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpOtherVersions: List<AlbumItem>?
          val _tmp_9: String?
          if (_stmt.isNull(_columnIndexOfOtherVersions)) {
            _tmp_9 = null
          } else {
            _tmp_9 = _stmt.getText(_columnIndexOfOtherVersions)
          }
          _tmpOtherVersions = __converters.albumListFromJson(_tmp_9)
          val _tmpTracksComplete: Boolean?
          val _tmp_10: Int?
          if (_stmt.isNull(_columnIndexOfTracksComplete)) {
            _tmp_10 = null
          } else {
            _tmp_10 = _stmt.getLong(_columnIndexOfTracksComplete).toInt()
          }
          _tmpTracksComplete = _tmp_10?.let { it != 0 }
          _tmpAlbum = AlbumEntity(_tmpId,_tmpPlaylistId,_tmpTitle,_tmpYear,_tmpThumbnailUrl,_tmpThemeColor,_tmpSongCount,_tmpDuration,_tmpExplicit,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpLikedDate,_tmpInLibrary,_tmpIsLocal,_tmpIsUploaded,_tmpDescription,_tmpOtherVersions,_tmpTracksComplete)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_1)
          _item = Album(album = _tmpAlbum,artists = _tmpArtistsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun albumsByYearAsc(): Flow<List<Album>> {
    val _sql: String = "SELECT * FROM album WHERE EXISTS(SELECT * FROM song WHERE song.albumId = album.id AND song.inLibrary IS NOT NULL) ORDER BY year"
    return createFlow(__db, true, arrayOf("album_artist_map", "artist", "album", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfPlaylistId: Int = getColumnIndexOrThrow(_stmt, "playlistId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfThemeColor: Int = getColumnIndexOrThrow(_stmt, "themeColor")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfOtherVersions: Int = getColumnIndexOrThrow(_stmt, "otherVersions")
        val _columnIndexOfTracksComplete: Int = getColumnIndexOrThrow(_stmt, "tracksComplete")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithalbumArtistMap(_connection, _collectionArtists)
        val _result: MutableList<Album> = mutableListOf()
        while (_stmt.step()) {
          val _item: Album
          val _tmpAlbum: AlbumEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpPlaylistId: String?
          if (_stmt.isNull(_columnIndexOfPlaylistId)) {
            _tmpPlaylistId = null
          } else {
            _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          }
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpThemeColor: Int?
          if (_stmt.isNull(_columnIndexOfThemeColor)) {
            _tmpThemeColor = null
          } else {
            _tmpThemeColor = _stmt.getLong(_columnIndexOfThemeColor).toInt()
          }
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_2: LocalDateTime? = __converters.fromTimestamp(_tmp_1)
          if (_tmp_2 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_2
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpIsLocal: Boolean
          val _tmp_6: Int
          _tmp_6 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_6 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_7 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpOtherVersions: List<AlbumItem>?
          val _tmp_8: String?
          if (_stmt.isNull(_columnIndexOfOtherVersions)) {
            _tmp_8 = null
          } else {
            _tmp_8 = _stmt.getText(_columnIndexOfOtherVersions)
          }
          _tmpOtherVersions = __converters.albumListFromJson(_tmp_8)
          val _tmpTracksComplete: Boolean?
          val _tmp_9: Int?
          if (_stmt.isNull(_columnIndexOfTracksComplete)) {
            _tmp_9 = null
          } else {
            _tmp_9 = _stmt.getLong(_columnIndexOfTracksComplete).toInt()
          }
          _tmpTracksComplete = _tmp_9?.let { it != 0 }
          _tmpAlbum = AlbumEntity(_tmpId,_tmpPlaylistId,_tmpTitle,_tmpYear,_tmpThumbnailUrl,_tmpThemeColor,_tmpSongCount,_tmpDuration,_tmpExplicit,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpLikedDate,_tmpInLibrary,_tmpIsLocal,_tmpIsUploaded,_tmpDescription,_tmpOtherVersions,_tmpTracksComplete)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_1)
          _item = Album(album = _tmpAlbum,artists = _tmpArtistsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun albumsBySongCountAsc(): Flow<List<Album>> {
    val _sql: String = "SELECT * FROM album WHERE EXISTS(SELECT * FROM song WHERE song.albumId = album.id AND song.inLibrary IS NOT NULL) ORDER BY songCount"
    return createFlow(__db, true, arrayOf("album_artist_map", "artist", "album", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfPlaylistId: Int = getColumnIndexOrThrow(_stmt, "playlistId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfThemeColor: Int = getColumnIndexOrThrow(_stmt, "themeColor")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfOtherVersions: Int = getColumnIndexOrThrow(_stmt, "otherVersions")
        val _columnIndexOfTracksComplete: Int = getColumnIndexOrThrow(_stmt, "tracksComplete")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithalbumArtistMap(_connection, _collectionArtists)
        val _result: MutableList<Album> = mutableListOf()
        while (_stmt.step()) {
          val _item: Album
          val _tmpAlbum: AlbumEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpPlaylistId: String?
          if (_stmt.isNull(_columnIndexOfPlaylistId)) {
            _tmpPlaylistId = null
          } else {
            _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          }
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpThemeColor: Int?
          if (_stmt.isNull(_columnIndexOfThemeColor)) {
            _tmpThemeColor = null
          } else {
            _tmpThemeColor = _stmt.getLong(_columnIndexOfThemeColor).toInt()
          }
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_2: LocalDateTime? = __converters.fromTimestamp(_tmp_1)
          if (_tmp_2 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_2
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpIsLocal: Boolean
          val _tmp_6: Int
          _tmp_6 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_6 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_7 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpOtherVersions: List<AlbumItem>?
          val _tmp_8: String?
          if (_stmt.isNull(_columnIndexOfOtherVersions)) {
            _tmp_8 = null
          } else {
            _tmp_8 = _stmt.getText(_columnIndexOfOtherVersions)
          }
          _tmpOtherVersions = __converters.albumListFromJson(_tmp_8)
          val _tmpTracksComplete: Boolean?
          val _tmp_9: Int?
          if (_stmt.isNull(_columnIndexOfTracksComplete)) {
            _tmp_9 = null
          } else {
            _tmp_9 = _stmt.getLong(_columnIndexOfTracksComplete).toInt()
          }
          _tmpTracksComplete = _tmp_9?.let { it != 0 }
          _tmpAlbum = AlbumEntity(_tmpId,_tmpPlaylistId,_tmpTitle,_tmpYear,_tmpThumbnailUrl,_tmpThemeColor,_tmpSongCount,_tmpDuration,_tmpExplicit,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpLikedDate,_tmpInLibrary,_tmpIsLocal,_tmpIsUploaded,_tmpDescription,_tmpOtherVersions,_tmpTracksComplete)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_1)
          _item = Album(album = _tmpAlbum,artists = _tmpArtistsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun albumsByLengthAsc(): Flow<List<Album>> {
    val _sql: String = "SELECT * FROM album WHERE EXISTS(SELECT * FROM song WHERE song.albumId = album.id AND song.inLibrary IS NOT NULL) ORDER BY duration"
    return createFlow(__db, true, arrayOf("album_artist_map", "artist", "album", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfPlaylistId: Int = getColumnIndexOrThrow(_stmt, "playlistId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfThemeColor: Int = getColumnIndexOrThrow(_stmt, "themeColor")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfOtherVersions: Int = getColumnIndexOrThrow(_stmt, "otherVersions")
        val _columnIndexOfTracksComplete: Int = getColumnIndexOrThrow(_stmt, "tracksComplete")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithalbumArtistMap(_connection, _collectionArtists)
        val _result: MutableList<Album> = mutableListOf()
        while (_stmt.step()) {
          val _item: Album
          val _tmpAlbum: AlbumEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpPlaylistId: String?
          if (_stmt.isNull(_columnIndexOfPlaylistId)) {
            _tmpPlaylistId = null
          } else {
            _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          }
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpThemeColor: Int?
          if (_stmt.isNull(_columnIndexOfThemeColor)) {
            _tmpThemeColor = null
          } else {
            _tmpThemeColor = _stmt.getLong(_columnIndexOfThemeColor).toInt()
          }
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_2: LocalDateTime? = __converters.fromTimestamp(_tmp_1)
          if (_tmp_2 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_2
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpIsLocal: Boolean
          val _tmp_6: Int
          _tmp_6 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_6 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_7 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpOtherVersions: List<AlbumItem>?
          val _tmp_8: String?
          if (_stmt.isNull(_columnIndexOfOtherVersions)) {
            _tmp_8 = null
          } else {
            _tmp_8 = _stmt.getText(_columnIndexOfOtherVersions)
          }
          _tmpOtherVersions = __converters.albumListFromJson(_tmp_8)
          val _tmpTracksComplete: Boolean?
          val _tmp_9: Int?
          if (_stmt.isNull(_columnIndexOfTracksComplete)) {
            _tmp_9 = null
          } else {
            _tmp_9 = _stmt.getLong(_columnIndexOfTracksComplete).toInt()
          }
          _tmpTracksComplete = _tmp_9?.let { it != 0 }
          _tmpAlbum = AlbumEntity(_tmpId,_tmpPlaylistId,_tmpTitle,_tmpYear,_tmpThumbnailUrl,_tmpThemeColor,_tmpSongCount,_tmpDuration,_tmpExplicit,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpLikedDate,_tmpInLibrary,_tmpIsLocal,_tmpIsUploaded,_tmpDescription,_tmpOtherVersions,_tmpTracksComplete)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_1)
          _item = Album(album = _tmpAlbum,artists = _tmpArtistsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun albumsByPlayTimeAsc(): Flow<List<Album>> {
    val _sql: String = """
        |
        |        SELECT album.*
        |        FROM album
        |                 JOIN song
        |                      ON song.albumId = album.id
        |        WHERE EXISTS(SELECT * FROM song WHERE song.albumId = album.id AND song.inLibrary IS NOT NULL)
        |        GROUP BY album.id
        |        ORDER BY SUM(song.totalPlayTime)
        |    
        """.trimMargin()
    return createFlow(__db, true, arrayOf("album_artist_map", "artist", "album", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfPlaylistId: Int = getColumnIndexOrThrow(_stmt, "playlistId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfThemeColor: Int = getColumnIndexOrThrow(_stmt, "themeColor")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfOtherVersions: Int = getColumnIndexOrThrow(_stmt, "otherVersions")
        val _columnIndexOfTracksComplete: Int = getColumnIndexOrThrow(_stmt, "tracksComplete")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithalbumArtistMap(_connection, _collectionArtists)
        val _result: MutableList<Album> = mutableListOf()
        while (_stmt.step()) {
          val _item: Album
          val _tmpAlbum: AlbumEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpPlaylistId: String?
          if (_stmt.isNull(_columnIndexOfPlaylistId)) {
            _tmpPlaylistId = null
          } else {
            _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          }
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpThemeColor: Int?
          if (_stmt.isNull(_columnIndexOfThemeColor)) {
            _tmpThemeColor = null
          } else {
            _tmpThemeColor = _stmt.getLong(_columnIndexOfThemeColor).toInt()
          }
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_2: LocalDateTime? = __converters.fromTimestamp(_tmp_1)
          if (_tmp_2 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_2
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpIsLocal: Boolean
          val _tmp_6: Int
          _tmp_6 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_6 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_7 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpOtherVersions: List<AlbumItem>?
          val _tmp_8: String?
          if (_stmt.isNull(_columnIndexOfOtherVersions)) {
            _tmp_8 = null
          } else {
            _tmp_8 = _stmt.getText(_columnIndexOfOtherVersions)
          }
          _tmpOtherVersions = __converters.albumListFromJson(_tmp_8)
          val _tmpTracksComplete: Boolean?
          val _tmp_9: Int?
          if (_stmt.isNull(_columnIndexOfTracksComplete)) {
            _tmp_9 = null
          } else {
            _tmp_9 = _stmt.getLong(_columnIndexOfTracksComplete).toInt()
          }
          _tmpTracksComplete = _tmp_9?.let { it != 0 }
          _tmpAlbum = AlbumEntity(_tmpId,_tmpPlaylistId,_tmpTitle,_tmpYear,_tmpThumbnailUrl,_tmpThemeColor,_tmpSongCount,_tmpDuration,_tmpExplicit,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpLikedDate,_tmpInLibrary,_tmpIsLocal,_tmpIsUploaded,_tmpDescription,_tmpOtherVersions,_tmpTracksComplete)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_1)
          _item = Album(album = _tmpAlbum,artists = _tmpArtistsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun albumsLikedByCreateDateAsc(includeSaved: Boolean): Flow<List<Album>> {
    val _sql: String = """
        |
        |        SELECT album.*,
        |               (SELECT MIN(song.inLibrary)
        |                FROM song
        |                WHERE song.id IN (
        |                    SELECT direct.id FROM song AS direct WHERE direct.albumId = album.id
        |                    UNION
        |                    SELECT songId FROM song_album_map WHERE albumId = album.id
        |                )) AS firstSongAddedAt,
        |               (SELECT SUM(song.totalPlayTime)
        |                FROM song
        |                WHERE song.albumId = album.id) AS timeListened
        |        FROM album
        |        WHERE bookmarkedAt IS NOT NULL OR (
        |            ? AND (
        |                album.inLibrary IS NOT NULL OR EXISTS (
        |                    SELECT 1 FROM song WHERE song.albumId = album.id AND song.inLibrary IS NOT NULL
        |                )
        |            )
        |        )
        |        ORDER BY rowId
        |        
        """.trimMargin()
    return createFlow(__db, true, arrayOf("album_artist_map", "artist", "song", "song_album_map", "album")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Int = if (includeSaved) 1 else 0
        _stmt.bindLong(_argIndex, _tmp.toLong())
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfPlaylistId: Int = getColumnIndexOrThrow(_stmt, "playlistId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfThemeColor: Int = getColumnIndexOrThrow(_stmt, "themeColor")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfOtherVersions: Int = getColumnIndexOrThrow(_stmt, "otherVersions")
        val _columnIndexOfTracksComplete: Int = getColumnIndexOrThrow(_stmt, "tracksComplete")
        val _columnIndexOfFirstSongAddedAt: Int = getColumnIndexOrThrow(_stmt, "firstSongAddedAt")
        val _columnIndexOfTimeListened: Int = getColumnIndexOrThrow(_stmt, "timeListened")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithalbumArtistMap(_connection, _collectionArtists)
        val _result: MutableList<Album> = mutableListOf()
        while (_stmt.step()) {
          val _item: Album
          val _tmpFirstSongAddedAt: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfFirstSongAddedAt)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfFirstSongAddedAt)
          }
          _tmpFirstSongAddedAt = __converters.fromTimestamp(_tmp_1)
          val _tmpTimeListened: Long?
          if (_stmt.isNull(_columnIndexOfTimeListened)) {
            _tmpTimeListened = null
          } else {
            _tmpTimeListened = _stmt.getLong(_columnIndexOfTimeListened)
          }
          val _tmpAlbum: AlbumEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpPlaylistId: String?
          if (_stmt.isNull(_columnIndexOfPlaylistId)) {
            _tmpPlaylistId = null
          } else {
            _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          }
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpThemeColor: Int?
          if (_stmt.isNull(_columnIndexOfThemeColor)) {
            _tmpThemeColor = null
          } else {
            _tmpThemeColor = _stmt.getLong(_columnIndexOfThemeColor).toInt()
          }
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpExplicit: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp_2 != 0
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_4: LocalDateTime? = __converters.fromTimestamp(_tmp_3)
          if (_tmp_4 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_4
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_5)
          val _tmpLikedDate: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_6)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_7: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_7 = null
          } else {
            _tmp_7 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_7)
          val _tmpIsLocal: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_8 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_9 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpOtherVersions: List<AlbumItem>?
          val _tmp_10: String?
          if (_stmt.isNull(_columnIndexOfOtherVersions)) {
            _tmp_10 = null
          } else {
            _tmp_10 = _stmt.getText(_columnIndexOfOtherVersions)
          }
          _tmpOtherVersions = __converters.albumListFromJson(_tmp_10)
          val _tmpTracksComplete: Boolean?
          val _tmp_11: Int?
          if (_stmt.isNull(_columnIndexOfTracksComplete)) {
            _tmp_11 = null
          } else {
            _tmp_11 = _stmt.getLong(_columnIndexOfTracksComplete).toInt()
          }
          _tmpTracksComplete = _tmp_11?.let { it != 0 }
          _tmpAlbum = AlbumEntity(_tmpId,_tmpPlaylistId,_tmpTitle,_tmpYear,_tmpThumbnailUrl,_tmpThemeColor,_tmpSongCount,_tmpDuration,_tmpExplicit,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpLikedDate,_tmpInLibrary,_tmpIsLocal,_tmpIsUploaded,_tmpDescription,_tmpOtherVersions,_tmpTracksComplete)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_1)
          _item = Album(album = _tmpAlbum,artists = _tmpArtistsCollection,firstSongAddedAt = _tmpFirstSongAddedAt,timeListened = _tmpTimeListened)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun album(id: String): Flow<Album?> {
    val _sql: String = "SELECT * FROM album WHERE id = ?"
    return createFlow(__db, true, arrayOf("album_artist_map", "artist", "album")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfPlaylistId: Int = getColumnIndexOrThrow(_stmt, "playlistId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfThemeColor: Int = getColumnIndexOrThrow(_stmt, "themeColor")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfOtherVersions: Int = getColumnIndexOrThrow(_stmt, "otherVersions")
        val _columnIndexOfTracksComplete: Int = getColumnIndexOrThrow(_stmt, "tracksComplete")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithalbumArtistMap(_connection, _collectionArtists)
        val _result: Album?
        if (_stmt.step()) {
          val _tmpAlbum: AlbumEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpPlaylistId: String?
          if (_stmt.isNull(_columnIndexOfPlaylistId)) {
            _tmpPlaylistId = null
          } else {
            _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          }
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpThemeColor: Int?
          if (_stmt.isNull(_columnIndexOfThemeColor)) {
            _tmpThemeColor = null
          } else {
            _tmpThemeColor = _stmt.getLong(_columnIndexOfThemeColor).toInt()
          }
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_2: LocalDateTime? = __converters.fromTimestamp(_tmp_1)
          if (_tmp_2 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_2
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpIsLocal: Boolean
          val _tmp_6: Int
          _tmp_6 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_6 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_7 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpOtherVersions: List<AlbumItem>?
          val _tmp_8: String?
          if (_stmt.isNull(_columnIndexOfOtherVersions)) {
            _tmp_8 = null
          } else {
            _tmp_8 = _stmt.getText(_columnIndexOfOtherVersions)
          }
          _tmpOtherVersions = __converters.albumListFromJson(_tmp_8)
          val _tmpTracksComplete: Boolean?
          val _tmp_9: Int?
          if (_stmt.isNull(_columnIndexOfTracksComplete)) {
            _tmp_9 = null
          } else {
            _tmp_9 = _stmt.getLong(_columnIndexOfTracksComplete).toInt()
          }
          _tmpTracksComplete = _tmp_9?.let { it != 0 }
          _tmpAlbum = AlbumEntity(_tmpId,_tmpPlaylistId,_tmpTitle,_tmpYear,_tmpThumbnailUrl,_tmpThemeColor,_tmpSongCount,_tmpDuration,_tmpExplicit,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpLikedDate,_tmpInLibrary,_tmpIsLocal,_tmpIsUploaded,_tmpDescription,_tmpOtherVersions,_tmpTracksComplete)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_1)
          _result = Album(album = _tmpAlbum,artists = _tmpArtistsCollection)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun searchSongs(query: String, previewSize: Int): Flow<List<Song>> {
    val _sql: String = "SELECT * FROM song WHERE (title LIKE '%' || ? || '%' OR customTitle LIKE '%' || ? || '%' OR customArtist LIKE '%' || ? || '%') AND inLibrary IS NOT NULL LIMIT ?"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, query)
        _argIndex = 2
        _stmt.bindText(_argIndex, query)
        _argIndex = 3
        _stmt.bindText(_argIndex, query)
        _argIndex = 4
        _stmt.bindLong(_argIndex, previewSize.toLong())
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun contentMatchedSongs(
    escapedQuery: String,
    limit: Int,
    offset: Int,
    descending: Boolean,
  ): List<Song> {
    val _sql: String = """
        |
        |        SELECT song.* FROM song
        |        WHERE song.inLibrary IS NOT NULL
        |          AND (
        |              song.title LIKE '%' || ? || '%' ESCAPE '!'
        |              OR song.customTitle LIKE '%' || ? || '%' ESCAPE '!'
        |              OR song.customArtist LIKE '%' || ? || '%' ESCAPE '!'
        |              OR song.albumName LIKE '%' || ? || '%' ESCAPE '!'
        |              OR EXISTS (
        |                  SELECT 1 FROM song_artist_map sam JOIN artist a ON a.id = sam.artistId
        |                  WHERE sam.songId = song.id AND a.name LIKE '%' || ? || '%' ESCAPE '!'
        |              )
        |          )
        |        ORDER BY
        |            CASE WHEN ? = 0 THEN COALESCE(song.customTitle, song.title) END COLLATE NOCASE ASC,
        |            CASE WHEN ? = 1 THEN COALESCE(song.customTitle, song.title) END COLLATE NOCASE DESC,
        |            song.id
        |        LIMIT ? OFFSET ?
        |        
        """.trimMargin()
    return performSuspending(__db, true, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, escapedQuery)
        _argIndex = 2
        _stmt.bindText(_argIndex, escapedQuery)
        _argIndex = 3
        _stmt.bindText(_argIndex, escapedQuery)
        _argIndex = 4
        _stmt.bindText(_argIndex, escapedQuery)
        _argIndex = 5
        _stmt.bindText(_argIndex, escapedQuery)
        _argIndex = 6
        val _tmp: Int = if (descending) 1 else 0
        _stmt.bindLong(_argIndex, _tmp.toLong())
        _argIndex = 7
        val _tmp_1: Int = if (descending) 1 else 0
        _stmt.bindLong(_argIndex, _tmp_1.toLong())
        _argIndex = 8
        _stmt.bindLong(_argIndex, limit.toLong())
        _argIndex = 9
        _stmt.bindLong(_argIndex, offset.toLong())
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp_2 != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_3)
          val _tmpDateModified: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_4)
          val _tmpLiked: Boolean
          val _tmp_5: Int
          _tmp_5 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_5 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_6)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_7: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_7 = null
          } else {
            _tmp_7 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_7)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_8: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_8 = null
          } else {
            _tmp_8 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_8)
          val _tmpIsLocal: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_9 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_10 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_11 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_12 != 0
          val _tmpIsVideo: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_13 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_14: Int
          _tmp_14 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_14 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_15 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_16: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_16 = null
          } else {
            _tmp_16 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_16?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_17: Int
          _tmp_17 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_17 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun downloadedSongsByCreateDateAsc(): Flow<List<Song>> {
    val _sql: String = "SELECT * FROM song WHERE isDownloaded = 1 AND (isEpisode = 0 OR isEpisode IS NULL) ORDER BY dateDownload"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun downloadedSongsByNameAsc(): Flow<List<Song>> {
    val _sql: String = "SELECT * FROM song WHERE isDownloaded = 1 AND (isEpisode = 0 OR isEpisode IS NULL) ORDER BY COALESCE(customTitle, title), id"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun downloadedSongsByPlayTimeAsc(): Flow<List<Song>> {
    val _sql: String = "SELECT * FROM song WHERE isDownloaded = 1 AND (isEpisode = 0 OR isEpisode IS NULL) ORDER BY totalPlayTime"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun uploadedSongsByNameAsc(): Flow<List<Song>> {
    val _sql: String = "SELECT * FROM song WHERE isUploaded = 1 AND inLibrary IS NOT NULL ORDER BY COALESCE(customTitle, title), id"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun downloadedPodcastEpisodesByCreateDateAsc(): Flow<List<Song>> {
    val _sql: String = "SELECT * FROM song WHERE isEpisode = 1 AND isDownloaded = 1 ORDER BY dateDownload"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun savedPodcastEpisodesByCreateDateAsc(): Flow<List<Song>> {
    val _sql: String = "SELECT * FROM song WHERE isEpisode = 1 AND inLibrary IS NOT NULL ORDER BY inLibrary DESC"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun subscribedPodcasts(): Flow<List<PodcastEntity>> {
    val _sql: String = "SELECT * FROM podcast WHERE bookmarkedAt IS NOT NULL ORDER BY bookmarkedAt DESC"
    return createFlow(__db, false, arrayOf("podcast")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfAuthor: Int = getColumnIndexOrThrow(_stmt, "author")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfChannelId: Int = getColumnIndexOrThrow(_stmt, "channelId")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _result: MutableList<PodcastEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: PodcastEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpAuthor: String?
          if (_stmt.isNull(_columnIndexOfAuthor)) {
            _tmpAuthor = null
          } else {
            _tmpAuthor = _stmt.getText(_columnIndexOfAuthor)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpChannelId: String?
          if (_stmt.isNull(_columnIndexOfChannelId)) {
            _tmpChannelId = null
          } else {
            _tmpChannelId = _stmt.getText(_columnIndexOfChannelId)
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp)
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_2: LocalDateTime? = __converters.fromTimestamp(_tmp_1)
          if (_tmp_2 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_2
          }
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          _item = PodcastEntity(_tmpId,_tmpTitle,_tmpAuthor,_tmpThumbnailUrl,_tmpChannelId,_tmpBookmarkedAt,_tmpLastUpdateTime,_tmpLibraryAddToken,_tmpLibraryRemoveToken)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun podcast(id: String): Flow<PodcastEntity?> {
    val _sql: String = "SELECT * FROM podcast WHERE id = ?"
    return createFlow(__db, false, arrayOf("podcast")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfAuthor: Int = getColumnIndexOrThrow(_stmt, "author")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfChannelId: Int = getColumnIndexOrThrow(_stmt, "channelId")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _result: PodcastEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpAuthor: String?
          if (_stmt.isNull(_columnIndexOfAuthor)) {
            _tmpAuthor = null
          } else {
            _tmpAuthor = _stmt.getText(_columnIndexOfAuthor)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpChannelId: String?
          if (_stmt.isNull(_columnIndexOfChannelId)) {
            _tmpChannelId = null
          } else {
            _tmpChannelId = _stmt.getText(_columnIndexOfChannelId)
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp)
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_2: LocalDateTime? = __converters.fromTimestamp(_tmp_1)
          if (_tmp_2 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_2
          }
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          _result = PodcastEntity(_tmpId,_tmpTitle,_tmpAuthor,_tmpThumbnailUrl,_tmpChannelId,_tmpBookmarkedAt,_tmpLastUpdateTime,_tmpLibraryAddToken,_tmpLibraryRemoveToken)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun bookmarkedPodcastChannels(): Flow<List<Artist>> {
    val _sql: String = """
        |
        |        SELECT *, (SELECT COUNT(1) FROM song_artist_map JOIN song ON song_artist_map.songId = song.id WHERE artistId = artist.id AND song.inLibrary IS NOT NULL) AS songCount
        |        FROM artist
        |        WHERE artist.bookmarkedAt IS NOT NULL
        |        AND artist.isPodcastChannel = 1
        |        ORDER BY artist.name COLLATE NOCASE ASC
        |    
        """.trimMargin()
    return createFlow(__db, true, arrayOf("song_artist_map", "song", "artist")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfChannelId: Int = getColumnIndexOrThrow(_stmt, "channelId")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsPodcastChannel: Int = getColumnIndexOrThrow(_stmt, "isPodcastChannel")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _result: MutableList<Artist> = mutableListOf()
        while (_stmt.step()) {
          val _item: Artist
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpArtist: ArtistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpChannelId: String?
          if (_stmt.isNull(_columnIndexOfChannelId)) {
            _tmpChannelId = null
          } else {
            _tmpChannelId = _stmt.getText(_columnIndexOfChannelId)
          }
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_1: LocalDateTime? = __converters.fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_1
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_2)
          val _tmpIsLocal: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_3 != 0
          val _tmpIsPodcastChannel: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsPodcastChannel).toInt()
          _tmpIsPodcastChannel = _tmp_4 != 0
          _tmpArtist = ArtistEntity(_tmpId,_tmpName,_tmpThumbnailUrl,_tmpChannelId,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpIsLocal,_tmpIsPodcastChannel)
          _item = Artist(artist = _tmpArtist,songCount = _tmpSongCount)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun relatedSongs(songId: String): List<Song> {
    val _sql: String = """
        |
        |        SELECT song.*
        |        FROM (SELECT *
        |              FROM related_song_map
        |              GROUP BY relatedSongId) map
        |                 JOIN
        |             song
        |             ON song.id = map.relatedSongId
        |        WHERE songId = ?
        |        
        """.trimMargin()
    return performSuspending(__db, true, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, songId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun hasRelatedSongs(songId: String): Boolean {
    val _sql: String = "SELECT EXISTS(SELECT 1 FROM related_song_map WHERE songId = ?)"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, songId)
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

  public override suspend fun songCustomMetadata(songId: String): SongCustomMetadata? {
    val _sql: String = "SELECT customTitle, customArtist FROM song WHERE id = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, songId)
        val _columnIndexOfCustomTitle: Int = 0
        val _columnIndexOfCustomArtist: Int = 1
        val _result: SongCustomMetadata?
        if (_stmt.step()) {
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          _result = SongCustomMetadata(_tmpCustomTitle,_tmpCustomArtist)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun allSongsWithCustomMetadata(): Flow<List<Song>> {
    val _sql: String = "SELECT * FROM song WHERE customTitle IS NOT NULL OR customArtist IS NOT NULL"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfCustomTitle: Int = getColumnIndexOrThrow(_stmt, "customTitle")
        val _columnIndexOfCustomArtist: Int = getColumnIndexOrThrow(_stmt, "customArtist")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfAlbumId: Int = getColumnIndexOrThrow(_stmt, "albumId")
        val _columnIndexOfAlbumName: Int = getColumnIndexOrThrow(_stmt, "albumName")
        val _columnIndexOfExplicit: Int = getColumnIndexOrThrow(_stmt, "explicit")
        val _columnIndexOfYear: Int = getColumnIndexOrThrow(_stmt, "year")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDateModified: Int = getColumnIndexOrThrow(_stmt, "dateModified")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _columnIndexOfLikedDate: Int = getColumnIndexOrThrow(_stmt, "likedDate")
        val _columnIndexOfTotalPlayTime: Int = getColumnIndexOrThrow(_stmt, "totalPlayTime")
        val _columnIndexOfInLibrary: Int = getColumnIndexOrThrow(_stmt, "inLibrary")
        val _columnIndexOfDateDownload: Int = getColumnIndexOrThrow(_stmt, "dateDownload")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfLibraryAddToken: Int = getColumnIndexOrThrow(_stmt, "libraryAddToken")
        val _columnIndexOfLibraryRemoveToken: Int = getColumnIndexOrThrow(_stmt, "libraryRemoveToken")
        val _columnIndexOfLyricsOffset: Int = getColumnIndexOrThrow(_stmt, "lyricsOffset")
        val _columnIndexOfRomanizeLyrics: Int = getColumnIndexOrThrow(_stmt, "romanizeLyrics")
        val _columnIndexOfIsDownloaded: Int = getColumnIndexOrThrow(_stmt, "isDownloaded")
        val _columnIndexOfIsUploaded: Int = getColumnIndexOrThrow(_stmt, "isUploaded")
        val _columnIndexOfIsVideo: Int = getColumnIndexOrThrow(_stmt, "isVideo")
        val _columnIndexOfIsEpisode: Int = getColumnIndexOrThrow(_stmt, "isEpisode")
        val _columnIndexOfPlaybackPosition: Int = getColumnIndexOrThrow(_stmt, "playbackPosition")
        val _columnIndexOfUploadEntityId: Int = getColumnIndexOrThrow(_stmt, "uploadEntityId")
        val _columnIndexOfIsCached: Int = getColumnIndexOrThrow(_stmt, "isCached")
        val _columnIndexOfExplicitness: Int = getColumnIndexOrThrow(_stmt, "explicitness")
        val _columnIndexOfIsUnavailable: Int = getColumnIndexOrThrow(_stmt, "isUnavailable")
        val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
        val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
        val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
        val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtists.containsKey(_tmpKey)) {
            _collectionArtists.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfId)
          if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
            _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
          }
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfId)
          if (!_collectionAlbums.containsKey(_tmpKey_2)) {
            _collectionAlbums.put(_tmpKey_2, mutableListOf())
          }
          val _tmpKey_3: String
          _tmpKey_3 = _stmt.getText(_columnIndexOfId)
          if (!_collectionFormats.containsKey(_tmpKey_3)) {
            _collectionFormats.put(_tmpKey_3, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
        val _result: MutableList<Song> = mutableListOf()
        while (_stmt.step()) {
          val _item: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_4: String
          _tmpKey_4 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_4)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_5)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_6)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_7)
          _item = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun knownSongDurations(): Flow<List<SongDuration>> {
    val _sql: String = "SELECT id, duration FROM song WHERE duration > 0"
    return createFlow(__db, false, arrayOf("song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = 0
        val _columnIndexOfDuration: Int = 1
        val _result: MutableList<SongDuration> = mutableListOf()
        while (_stmt.step()) {
          val _item: SongDuration
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpDuration: Long
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration)
          _item = SongDuration(_tmpId,_tmpDuration)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun songLibraryMemberships(): Flow<List<SongLibraryMembership>> {
    val _sql: String = "SELECT id, inLibrary IS NOT NULL AS inLibrary FROM song"
    return createFlow(__db, false, arrayOf("song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = 0
        val _columnIndexOfInLibrary: Int = 1
        val _result: MutableList<SongLibraryMembership> = mutableListOf()
        while (_stmt.step()) {
          val _item: SongLibraryMembership
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpInLibrary: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfInLibrary).toInt()
          _tmpInLibrary = _tmp != 0
          _item = SongLibraryMembership(_tmpId,_tmpInLibrary)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun songPlayTimes(): Flow<List<SongPlayTime>> {
    val _sql: String = "SELECT id, totalPlayTime FROM song WHERE totalPlayTime > 0"
    return createFlow(__db, false, arrayOf("song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = 0
        val _columnIndexOfTotalPlayTime: Int = 1
        val _result: MutableList<SongPlayTime> = mutableListOf()
        while (_stmt.step()) {
          val _item: SongPlayTime
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          _item = SongPlayTime(_tmpId,_tmpTotalPlayTime)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun widgetPlaylists(): Flow<List<WidgetPlaylist>> {
    val _sql: String = """
        |
        |        SELECT p.id, p.browseId, p.name, p.thumbnailUrl, p.customThumbnailUrl, p.isLocal FROM playlist p
        |        WHERE p.bookmarkedAt IS NOT NULL AND (
        |            p.rowid IN (
        |                SELECT MIN(rowid) FROM playlist WHERE bookmarkedAt IS NOT NULL
        |                GROUP BY CASE WHEN browseId IS NOT NULL AND NOT isLocal THEN 'online:' || browseId ELSE 'local:' || id END
        |                ORDER BY (browseId IS NOT NULL AND NOT isLocal), MIN(rowid) LIMIT 8
        |            ) OR p.id IN (
        |                SELECT id FROM speed_dial WHERE type IN ('PLAYLIST', 'LOCAL_PLAYLIST') ORDER BY `index`, createDate, id LIMIT 8
        |            ) OR p.browseId IN (
        |                SELECT id FROM speed_dial WHERE type IN ('PLAYLIST', 'LOCAL_PLAYLIST') ORDER BY `index`, createDate, id LIMIT 8
        |            )
        |        ) ORDER BY p.rowid
        |        
        """.trimMargin()
    return createFlow(__db, false, arrayOf("playlist", "speed_dial")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = 0
        val _columnIndexOfBrowseId: Int = 1
        val _columnIndexOfName: Int = 2
        val _columnIndexOfThumbnailUrl: Int = 3
        val _columnIndexOfCustomThumbnailUrl: Int = 4
        val _columnIndexOfIsLocal: Int = 5
        val _result: MutableList<WidgetPlaylist> = mutableListOf()
        while (_stmt.step()) {
          val _item: WidgetPlaylist
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpBrowseId: String?
          if (_stmt.isNull(_columnIndexOfBrowseId)) {
            _tmpBrowseId = null
          } else {
            _tmpBrowseId = _stmt.getText(_columnIndexOfBrowseId)
          }
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpCustomThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfCustomThumbnailUrl)) {
            _tmpCustomThumbnailUrl = null
          } else {
            _tmpCustomThumbnailUrl = _stmt.getText(_columnIndexOfCustomThumbnailUrl)
          }
          val _tmpIsLocal: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp != 0
          _item = WidgetPlaylist(_tmpId,_tmpBrowseId,_tmpName,_tmpThumbnailUrl,_tmpCustomThumbnailUrl,_tmpIsLocal)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun playlistSongs(playlistId: String): Flow<List<PlaylistSong>> {
    val _sql: String = "SELECT * FROM playlist_song_map WHERE playlistId = ? ORDER BY position, id"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song", "playlist_song_map")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, playlistId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfPlaylistId: Int = getColumnIndexOrThrow(_stmt, "playlistId")
        val _columnIndexOfSongId: Int = getColumnIndexOrThrow(_stmt, "songId")
        val _columnIndexOfPosition: Int = getColumnIndexOrThrow(_stmt, "position")
        val _columnIndexOfSetVideoId: Int = getColumnIndexOrThrow(_stmt, "setVideoId")
        val _collectionSongs: ArrayMap<String, MutableList<Song>> = ArrayMap<String, MutableList<Song>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfSongId)
          if (!_collectionSongs.containsKey(_tmpKey)) {
            _collectionSongs.put(_tmpKey, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipsongAscomMetrolistSharedDbEntitiesSong(_connection, _collectionSongs)
        val _result: MutableList<PlaylistSong> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaylistSong
          val _tmpMap: PlaylistSongMap
          val _tmpId: Int
          _tmpId = _stmt.getLong(_columnIndexOfId).toInt()
          val _tmpPlaylistId: String
          _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpPosition: Int
          _tmpPosition = _stmt.getLong(_columnIndexOfPosition).toInt()
          val _tmpSetVideoId: String?
          if (_stmt.isNull(_columnIndexOfSetVideoId)) {
            _tmpSetVideoId = null
          } else {
            _tmpSetVideoId = _stmt.getText(_columnIndexOfSetVideoId)
          }
          _tmpMap = PlaylistSongMap(_tmpId,_tmpPlaylistId,_tmpSongId,_tmpPosition,_tmpSetVideoId)
          val _tmpSongsCollection: MutableList<Song>
          val _tmpKey_1: String
          _tmpKey_1 = _stmt.getText(_columnIndexOfSongId)
          _tmpSongsCollection = _collectionSongs.getValue(_tmpKey_1)
          _item = PlaylistSong(_tmpMap,_tmpSongsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun playlistDownloadMembers(playlistId: String): Flow<List<PlaylistDownloadMember>> {
    val _sql: String = "SELECT playlist_song_map.songId, song.isLocal FROM playlist_song_map JOIN song ON song.id = playlist_song_map.songId WHERE playlistId = ? ORDER BY position"
    return createFlow(__db, false, arrayOf("playlist_song_map", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, playlistId)
        val _columnIndexOfSongId: Int = 0
        val _columnIndexOfIsLocal: Int = 1
        val _result: MutableList<PlaylistDownloadMember> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaylistDownloadMember
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpIsLocal: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp != 0
          _item = PlaylistDownloadMember(_tmpSongId,_tmpIsLocal)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun playlistsByCreateDateAsc(): Flow<List<Playlist>> {
    val _sql: String = "SELECT *, CASE WHEN isLocal OR browseId IS NULL THEN (SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = playlist.id) ELSE COALESCE(NULLIF(remoteSongCount, 0), NULLIF((SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = playlist.id), 0), remoteSongCount, 0) END AS songCount FROM playlist WHERE bookmarkedAt IS NOT NULL ORDER BY rowId"
    return createFlow(__db, true, arrayOf("playlist_song_map", "playlist")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfBrowseId: Int = getColumnIndexOrThrow(_stmt, "browseId")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfIsEditable: Int = getColumnIndexOrThrow(_stmt, "isEditable")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfRemoteSongCount: Int = getColumnIndexOrThrow(_stmt, "remoteSongCount")
        val _columnIndexOfPlayEndpointParams: Int = getColumnIndexOrThrow(_stmt, "playEndpointParams")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfShuffleEndpointParams: Int = getColumnIndexOrThrow(_stmt, "shuffleEndpointParams")
        val _columnIndexOfRadioEndpointParams: Int = getColumnIndexOrThrow(_stmt, "radioEndpointParams")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsAutoSync: Int = getColumnIndexOrThrow(_stmt, "isAutoSync")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfCustomThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "customThumbnailUrl")
        val _columnIndexOfRemoteHeader: Int = getColumnIndexOrThrow(_stmt, "remoteHeader")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _result: MutableList<Playlist> = mutableListOf()
        while (_stmt.step()) {
          val _item: Playlist
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpPlaylist: PlaylistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpBrowseId: String?
          if (_stmt.isNull(_columnIndexOfBrowseId)) {
            _tmpBrowseId = null
          } else {
            _tmpBrowseId = _stmt.getText(_columnIndexOfBrowseId)
          }
          val _tmpCreatedAt: LocalDateTime?
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfCreatedAt)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfCreatedAt)
          }
          _tmpCreatedAt = __converters.fromTimestamp(_tmp)
          val _tmpLastUpdateTime: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          _tmpLastUpdateTime = __converters.fromTimestamp(_tmp_1)
          val _tmpIsEditable: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsEditable).toInt()
          _tmpIsEditable = _tmp_2 != 0
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpRemoteSongCount: Int?
          if (_stmt.isNull(_columnIndexOfRemoteSongCount)) {
            _tmpRemoteSongCount = null
          } else {
            _tmpRemoteSongCount = _stmt.getLong(_columnIndexOfRemoteSongCount).toInt()
          }
          val _tmpPlayEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfPlayEndpointParams)) {
            _tmpPlayEndpointParams = null
          } else {
            _tmpPlayEndpointParams = _stmt.getText(_columnIndexOfPlayEndpointParams)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpShuffleEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfShuffleEndpointParams)) {
            _tmpShuffleEndpointParams = null
          } else {
            _tmpShuffleEndpointParams = _stmt.getText(_columnIndexOfShuffleEndpointParams)
          }
          val _tmpRadioEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfRadioEndpointParams)) {
            _tmpRadioEndpointParams = null
          } else {
            _tmpRadioEndpointParams = _stmt.getText(_columnIndexOfRadioEndpointParams)
          }
          val _tmpIsLocal: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_4 != 0
          val _tmpIsAutoSync: Boolean
          val _tmp_5: Int
          _tmp_5 = _stmt.getLong(_columnIndexOfIsAutoSync).toInt()
          _tmpIsAutoSync = _tmp_5 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpCustomThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfCustomThumbnailUrl)) {
            _tmpCustomThumbnailUrl = null
          } else {
            _tmpCustomThumbnailUrl = _stmt.getText(_columnIndexOfCustomThumbnailUrl)
          }
          val _tmpRemoteHeader: PlaylistItem?
          val _tmp_6: String?
          if (_stmt.isNull(_columnIndexOfRemoteHeader)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getText(_columnIndexOfRemoteHeader)
          }
          _tmpRemoteHeader = __converters.playlistHeaderFromJson(_tmp_6)
          _tmpPlaylist = PlaylistEntity(_tmpId,_tmpName,_tmpBrowseId,_tmpCreatedAt,_tmpLastUpdateTime,_tmpIsEditable,_tmpBookmarkedAt,_tmpRemoteSongCount,_tmpPlayEndpointParams,_tmpThumbnailUrl,_tmpShuffleEndpointParams,_tmpRadioEndpointParams,_tmpIsLocal,_tmpIsAutoSync,_tmpDescription,_tmpCustomThumbnailUrl,_tmpRemoteHeader)
          _item = Playlist(_tmpPlaylist,_tmpSongCount)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun playlistsByUpdatedDateAsc(): Flow<List<Playlist>> {
    val _sql: String = "SELECT *, CASE WHEN isLocal OR browseId IS NULL THEN (SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = playlist.id) ELSE COALESCE(NULLIF(remoteSongCount, 0), NULLIF((SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = playlist.id), 0), remoteSongCount, 0) END AS songCount FROM playlist WHERE bookmarkedAt IS NOT NULL ORDER BY lastUpdateTime"
    return createFlow(__db, true, arrayOf("playlist_song_map", "playlist")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfBrowseId: Int = getColumnIndexOrThrow(_stmt, "browseId")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfIsEditable: Int = getColumnIndexOrThrow(_stmt, "isEditable")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfRemoteSongCount: Int = getColumnIndexOrThrow(_stmt, "remoteSongCount")
        val _columnIndexOfPlayEndpointParams: Int = getColumnIndexOrThrow(_stmt, "playEndpointParams")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfShuffleEndpointParams: Int = getColumnIndexOrThrow(_stmt, "shuffleEndpointParams")
        val _columnIndexOfRadioEndpointParams: Int = getColumnIndexOrThrow(_stmt, "radioEndpointParams")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsAutoSync: Int = getColumnIndexOrThrow(_stmt, "isAutoSync")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfCustomThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "customThumbnailUrl")
        val _columnIndexOfRemoteHeader: Int = getColumnIndexOrThrow(_stmt, "remoteHeader")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _result: MutableList<Playlist> = mutableListOf()
        while (_stmt.step()) {
          val _item: Playlist
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpPlaylist: PlaylistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpBrowseId: String?
          if (_stmt.isNull(_columnIndexOfBrowseId)) {
            _tmpBrowseId = null
          } else {
            _tmpBrowseId = _stmt.getText(_columnIndexOfBrowseId)
          }
          val _tmpCreatedAt: LocalDateTime?
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfCreatedAt)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfCreatedAt)
          }
          _tmpCreatedAt = __converters.fromTimestamp(_tmp)
          val _tmpLastUpdateTime: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          _tmpLastUpdateTime = __converters.fromTimestamp(_tmp_1)
          val _tmpIsEditable: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsEditable).toInt()
          _tmpIsEditable = _tmp_2 != 0
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpRemoteSongCount: Int?
          if (_stmt.isNull(_columnIndexOfRemoteSongCount)) {
            _tmpRemoteSongCount = null
          } else {
            _tmpRemoteSongCount = _stmt.getLong(_columnIndexOfRemoteSongCount).toInt()
          }
          val _tmpPlayEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfPlayEndpointParams)) {
            _tmpPlayEndpointParams = null
          } else {
            _tmpPlayEndpointParams = _stmt.getText(_columnIndexOfPlayEndpointParams)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpShuffleEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfShuffleEndpointParams)) {
            _tmpShuffleEndpointParams = null
          } else {
            _tmpShuffleEndpointParams = _stmt.getText(_columnIndexOfShuffleEndpointParams)
          }
          val _tmpRadioEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfRadioEndpointParams)) {
            _tmpRadioEndpointParams = null
          } else {
            _tmpRadioEndpointParams = _stmt.getText(_columnIndexOfRadioEndpointParams)
          }
          val _tmpIsLocal: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_4 != 0
          val _tmpIsAutoSync: Boolean
          val _tmp_5: Int
          _tmp_5 = _stmt.getLong(_columnIndexOfIsAutoSync).toInt()
          _tmpIsAutoSync = _tmp_5 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpCustomThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfCustomThumbnailUrl)) {
            _tmpCustomThumbnailUrl = null
          } else {
            _tmpCustomThumbnailUrl = _stmt.getText(_columnIndexOfCustomThumbnailUrl)
          }
          val _tmpRemoteHeader: PlaylistItem?
          val _tmp_6: String?
          if (_stmt.isNull(_columnIndexOfRemoteHeader)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getText(_columnIndexOfRemoteHeader)
          }
          _tmpRemoteHeader = __converters.playlistHeaderFromJson(_tmp_6)
          _tmpPlaylist = PlaylistEntity(_tmpId,_tmpName,_tmpBrowseId,_tmpCreatedAt,_tmpLastUpdateTime,_tmpIsEditable,_tmpBookmarkedAt,_tmpRemoteSongCount,_tmpPlayEndpointParams,_tmpThumbnailUrl,_tmpShuffleEndpointParams,_tmpRadioEndpointParams,_tmpIsLocal,_tmpIsAutoSync,_tmpDescription,_tmpCustomThumbnailUrl,_tmpRemoteHeader)
          _item = Playlist(_tmpPlaylist,_tmpSongCount)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun playlistsByNameAsc(): Flow<List<Playlist>> {
    val _sql: String = "SELECT *, CASE WHEN isLocal OR browseId IS NULL THEN (SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = playlist.id) ELSE COALESCE(NULLIF(remoteSongCount, 0), NULLIF((SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = playlist.id), 0), remoteSongCount, 0) END AS songCount FROM playlist WHERE bookmarkedAt IS NOT NULL ORDER BY name"
    return createFlow(__db, true, arrayOf("playlist_song_map", "playlist")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfBrowseId: Int = getColumnIndexOrThrow(_stmt, "browseId")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfIsEditable: Int = getColumnIndexOrThrow(_stmt, "isEditable")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfRemoteSongCount: Int = getColumnIndexOrThrow(_stmt, "remoteSongCount")
        val _columnIndexOfPlayEndpointParams: Int = getColumnIndexOrThrow(_stmt, "playEndpointParams")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfShuffleEndpointParams: Int = getColumnIndexOrThrow(_stmt, "shuffleEndpointParams")
        val _columnIndexOfRadioEndpointParams: Int = getColumnIndexOrThrow(_stmt, "radioEndpointParams")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsAutoSync: Int = getColumnIndexOrThrow(_stmt, "isAutoSync")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfCustomThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "customThumbnailUrl")
        val _columnIndexOfRemoteHeader: Int = getColumnIndexOrThrow(_stmt, "remoteHeader")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _result: MutableList<Playlist> = mutableListOf()
        while (_stmt.step()) {
          val _item: Playlist
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpPlaylist: PlaylistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpBrowseId: String?
          if (_stmt.isNull(_columnIndexOfBrowseId)) {
            _tmpBrowseId = null
          } else {
            _tmpBrowseId = _stmt.getText(_columnIndexOfBrowseId)
          }
          val _tmpCreatedAt: LocalDateTime?
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfCreatedAt)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfCreatedAt)
          }
          _tmpCreatedAt = __converters.fromTimestamp(_tmp)
          val _tmpLastUpdateTime: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          _tmpLastUpdateTime = __converters.fromTimestamp(_tmp_1)
          val _tmpIsEditable: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsEditable).toInt()
          _tmpIsEditable = _tmp_2 != 0
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpRemoteSongCount: Int?
          if (_stmt.isNull(_columnIndexOfRemoteSongCount)) {
            _tmpRemoteSongCount = null
          } else {
            _tmpRemoteSongCount = _stmt.getLong(_columnIndexOfRemoteSongCount).toInt()
          }
          val _tmpPlayEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfPlayEndpointParams)) {
            _tmpPlayEndpointParams = null
          } else {
            _tmpPlayEndpointParams = _stmt.getText(_columnIndexOfPlayEndpointParams)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpShuffleEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfShuffleEndpointParams)) {
            _tmpShuffleEndpointParams = null
          } else {
            _tmpShuffleEndpointParams = _stmt.getText(_columnIndexOfShuffleEndpointParams)
          }
          val _tmpRadioEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfRadioEndpointParams)) {
            _tmpRadioEndpointParams = null
          } else {
            _tmpRadioEndpointParams = _stmt.getText(_columnIndexOfRadioEndpointParams)
          }
          val _tmpIsLocal: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_4 != 0
          val _tmpIsAutoSync: Boolean
          val _tmp_5: Int
          _tmp_5 = _stmt.getLong(_columnIndexOfIsAutoSync).toInt()
          _tmpIsAutoSync = _tmp_5 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpCustomThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfCustomThumbnailUrl)) {
            _tmpCustomThumbnailUrl = null
          } else {
            _tmpCustomThumbnailUrl = _stmt.getText(_columnIndexOfCustomThumbnailUrl)
          }
          val _tmpRemoteHeader: PlaylistItem?
          val _tmp_6: String?
          if (_stmt.isNull(_columnIndexOfRemoteHeader)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getText(_columnIndexOfRemoteHeader)
          }
          _tmpRemoteHeader = __converters.playlistHeaderFromJson(_tmp_6)
          _tmpPlaylist = PlaylistEntity(_tmpId,_tmpName,_tmpBrowseId,_tmpCreatedAt,_tmpLastUpdateTime,_tmpIsEditable,_tmpBookmarkedAt,_tmpRemoteSongCount,_tmpPlayEndpointParams,_tmpThumbnailUrl,_tmpShuffleEndpointParams,_tmpRadioEndpointParams,_tmpIsLocal,_tmpIsAutoSync,_tmpDescription,_tmpCustomThumbnailUrl,_tmpRemoteHeader)
          _item = Playlist(_tmpPlaylist,_tmpSongCount)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun playlistsBySongCountAsc(): Flow<List<Playlist>> {
    val _sql: String = "SELECT *, CASE WHEN isLocal OR browseId IS NULL THEN (SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = playlist.id) ELSE COALESCE(NULLIF(remoteSongCount, 0), NULLIF((SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = playlist.id), 0), remoteSongCount, 0) END AS songCount FROM playlist WHERE bookmarkedAt IS NOT NULL ORDER BY songCount"
    return createFlow(__db, true, arrayOf("playlist_song_map", "playlist")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfBrowseId: Int = getColumnIndexOrThrow(_stmt, "browseId")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfIsEditable: Int = getColumnIndexOrThrow(_stmt, "isEditable")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfRemoteSongCount: Int = getColumnIndexOrThrow(_stmt, "remoteSongCount")
        val _columnIndexOfPlayEndpointParams: Int = getColumnIndexOrThrow(_stmt, "playEndpointParams")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfShuffleEndpointParams: Int = getColumnIndexOrThrow(_stmt, "shuffleEndpointParams")
        val _columnIndexOfRadioEndpointParams: Int = getColumnIndexOrThrow(_stmt, "radioEndpointParams")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsAutoSync: Int = getColumnIndexOrThrow(_stmt, "isAutoSync")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfCustomThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "customThumbnailUrl")
        val _columnIndexOfRemoteHeader: Int = getColumnIndexOrThrow(_stmt, "remoteHeader")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _result: MutableList<Playlist> = mutableListOf()
        while (_stmt.step()) {
          val _item: Playlist
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpPlaylist: PlaylistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpBrowseId: String?
          if (_stmt.isNull(_columnIndexOfBrowseId)) {
            _tmpBrowseId = null
          } else {
            _tmpBrowseId = _stmt.getText(_columnIndexOfBrowseId)
          }
          val _tmpCreatedAt: LocalDateTime?
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfCreatedAt)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfCreatedAt)
          }
          _tmpCreatedAt = __converters.fromTimestamp(_tmp)
          val _tmpLastUpdateTime: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          _tmpLastUpdateTime = __converters.fromTimestamp(_tmp_1)
          val _tmpIsEditable: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsEditable).toInt()
          _tmpIsEditable = _tmp_2 != 0
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpRemoteSongCount: Int?
          if (_stmt.isNull(_columnIndexOfRemoteSongCount)) {
            _tmpRemoteSongCount = null
          } else {
            _tmpRemoteSongCount = _stmt.getLong(_columnIndexOfRemoteSongCount).toInt()
          }
          val _tmpPlayEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfPlayEndpointParams)) {
            _tmpPlayEndpointParams = null
          } else {
            _tmpPlayEndpointParams = _stmt.getText(_columnIndexOfPlayEndpointParams)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpShuffleEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfShuffleEndpointParams)) {
            _tmpShuffleEndpointParams = null
          } else {
            _tmpShuffleEndpointParams = _stmt.getText(_columnIndexOfShuffleEndpointParams)
          }
          val _tmpRadioEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfRadioEndpointParams)) {
            _tmpRadioEndpointParams = null
          } else {
            _tmpRadioEndpointParams = _stmt.getText(_columnIndexOfRadioEndpointParams)
          }
          val _tmpIsLocal: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_4 != 0
          val _tmpIsAutoSync: Boolean
          val _tmp_5: Int
          _tmp_5 = _stmt.getLong(_columnIndexOfIsAutoSync).toInt()
          _tmpIsAutoSync = _tmp_5 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpCustomThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfCustomThumbnailUrl)) {
            _tmpCustomThumbnailUrl = null
          } else {
            _tmpCustomThumbnailUrl = _stmt.getText(_columnIndexOfCustomThumbnailUrl)
          }
          val _tmpRemoteHeader: PlaylistItem?
          val _tmp_6: String?
          if (_stmt.isNull(_columnIndexOfRemoteHeader)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getText(_columnIndexOfRemoteHeader)
          }
          _tmpRemoteHeader = __converters.playlistHeaderFromJson(_tmp_6)
          _tmpPlaylist = PlaylistEntity(_tmpId,_tmpName,_tmpBrowseId,_tmpCreatedAt,_tmpLastUpdateTime,_tmpIsEditable,_tmpBookmarkedAt,_tmpRemoteSongCount,_tmpPlayEndpointParams,_tmpThumbnailUrl,_tmpShuffleEndpointParams,_tmpRadioEndpointParams,_tmpIsLocal,_tmpIsAutoSync,_tmpDescription,_tmpCustomThumbnailUrl,_tmpRemoteHeader)
          _item = Playlist(_tmpPlaylist,_tmpSongCount)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun playlist(playlistId: String): Flow<Playlist?> {
    val _sql: String = "SELECT *, CASE WHEN isLocal OR browseId IS NULL THEN (SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = playlist.id) ELSE COALESCE(NULLIF(remoteSongCount, 0), NULLIF((SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = playlist.id), 0), remoteSongCount, 0) END AS songCount FROM playlist WHERE id = ?"
    return createFlow(__db, true, arrayOf("playlist_song_map", "playlist")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, playlistId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfBrowseId: Int = getColumnIndexOrThrow(_stmt, "browseId")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfIsEditable: Int = getColumnIndexOrThrow(_stmt, "isEditable")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfRemoteSongCount: Int = getColumnIndexOrThrow(_stmt, "remoteSongCount")
        val _columnIndexOfPlayEndpointParams: Int = getColumnIndexOrThrow(_stmt, "playEndpointParams")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfShuffleEndpointParams: Int = getColumnIndexOrThrow(_stmt, "shuffleEndpointParams")
        val _columnIndexOfRadioEndpointParams: Int = getColumnIndexOrThrow(_stmt, "radioEndpointParams")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsAutoSync: Int = getColumnIndexOrThrow(_stmt, "isAutoSync")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfCustomThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "customThumbnailUrl")
        val _columnIndexOfRemoteHeader: Int = getColumnIndexOrThrow(_stmt, "remoteHeader")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _result: Playlist?
        if (_stmt.step()) {
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpPlaylist: PlaylistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpBrowseId: String?
          if (_stmt.isNull(_columnIndexOfBrowseId)) {
            _tmpBrowseId = null
          } else {
            _tmpBrowseId = _stmt.getText(_columnIndexOfBrowseId)
          }
          val _tmpCreatedAt: LocalDateTime?
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfCreatedAt)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfCreatedAt)
          }
          _tmpCreatedAt = __converters.fromTimestamp(_tmp)
          val _tmpLastUpdateTime: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          _tmpLastUpdateTime = __converters.fromTimestamp(_tmp_1)
          val _tmpIsEditable: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsEditable).toInt()
          _tmpIsEditable = _tmp_2 != 0
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpRemoteSongCount: Int?
          if (_stmt.isNull(_columnIndexOfRemoteSongCount)) {
            _tmpRemoteSongCount = null
          } else {
            _tmpRemoteSongCount = _stmt.getLong(_columnIndexOfRemoteSongCount).toInt()
          }
          val _tmpPlayEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfPlayEndpointParams)) {
            _tmpPlayEndpointParams = null
          } else {
            _tmpPlayEndpointParams = _stmt.getText(_columnIndexOfPlayEndpointParams)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpShuffleEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfShuffleEndpointParams)) {
            _tmpShuffleEndpointParams = null
          } else {
            _tmpShuffleEndpointParams = _stmt.getText(_columnIndexOfShuffleEndpointParams)
          }
          val _tmpRadioEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfRadioEndpointParams)) {
            _tmpRadioEndpointParams = null
          } else {
            _tmpRadioEndpointParams = _stmt.getText(_columnIndexOfRadioEndpointParams)
          }
          val _tmpIsLocal: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_4 != 0
          val _tmpIsAutoSync: Boolean
          val _tmp_5: Int
          _tmp_5 = _stmt.getLong(_columnIndexOfIsAutoSync).toInt()
          _tmpIsAutoSync = _tmp_5 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpCustomThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfCustomThumbnailUrl)) {
            _tmpCustomThumbnailUrl = null
          } else {
            _tmpCustomThumbnailUrl = _stmt.getText(_columnIndexOfCustomThumbnailUrl)
          }
          val _tmpRemoteHeader: PlaylistItem?
          val _tmp_6: String?
          if (_stmt.isNull(_columnIndexOfRemoteHeader)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getText(_columnIndexOfRemoteHeader)
          }
          _tmpRemoteHeader = __converters.playlistHeaderFromJson(_tmp_6)
          _tmpPlaylist = PlaylistEntity(_tmpId,_tmpName,_tmpBrowseId,_tmpCreatedAt,_tmpLastUpdateTime,_tmpIsEditable,_tmpBookmarkedAt,_tmpRemoteSongCount,_tmpPlayEndpointParams,_tmpThumbnailUrl,_tmpShuffleEndpointParams,_tmpRadioEndpointParams,_tmpIsLocal,_tmpIsAutoSync,_tmpDescription,_tmpCustomThumbnailUrl,_tmpRemoteHeader)
          _result = Playlist(_tmpPlaylist,_tmpSongCount)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun editablePlaylistsByCreateDateAsc(): Flow<List<Playlist>> {
    val _sql: String = "SELECT *, CASE WHEN isLocal OR browseId IS NULL THEN (SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = playlist.id) ELSE COALESCE(NULLIF(remoteSongCount, 0), NULLIF((SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = playlist.id), 0), remoteSongCount, 0) END AS songCount FROM playlist WHERE isEditable AND bookmarkedAt IS NOT NULL ORDER BY rowId"
    return createFlow(__db, true, arrayOf("playlist_song_map", "playlist")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfBrowseId: Int = getColumnIndexOrThrow(_stmt, "browseId")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfIsEditable: Int = getColumnIndexOrThrow(_stmt, "isEditable")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfRemoteSongCount: Int = getColumnIndexOrThrow(_stmt, "remoteSongCount")
        val _columnIndexOfPlayEndpointParams: Int = getColumnIndexOrThrow(_stmt, "playEndpointParams")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfShuffleEndpointParams: Int = getColumnIndexOrThrow(_stmt, "shuffleEndpointParams")
        val _columnIndexOfRadioEndpointParams: Int = getColumnIndexOrThrow(_stmt, "radioEndpointParams")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsAutoSync: Int = getColumnIndexOrThrow(_stmt, "isAutoSync")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfCustomThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "customThumbnailUrl")
        val _columnIndexOfRemoteHeader: Int = getColumnIndexOrThrow(_stmt, "remoteHeader")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _result: MutableList<Playlist> = mutableListOf()
        while (_stmt.step()) {
          val _item: Playlist
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpPlaylist: PlaylistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpBrowseId: String?
          if (_stmt.isNull(_columnIndexOfBrowseId)) {
            _tmpBrowseId = null
          } else {
            _tmpBrowseId = _stmt.getText(_columnIndexOfBrowseId)
          }
          val _tmpCreatedAt: LocalDateTime?
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfCreatedAt)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfCreatedAt)
          }
          _tmpCreatedAt = __converters.fromTimestamp(_tmp)
          val _tmpLastUpdateTime: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          _tmpLastUpdateTime = __converters.fromTimestamp(_tmp_1)
          val _tmpIsEditable: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsEditable).toInt()
          _tmpIsEditable = _tmp_2 != 0
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpRemoteSongCount: Int?
          if (_stmt.isNull(_columnIndexOfRemoteSongCount)) {
            _tmpRemoteSongCount = null
          } else {
            _tmpRemoteSongCount = _stmt.getLong(_columnIndexOfRemoteSongCount).toInt()
          }
          val _tmpPlayEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfPlayEndpointParams)) {
            _tmpPlayEndpointParams = null
          } else {
            _tmpPlayEndpointParams = _stmt.getText(_columnIndexOfPlayEndpointParams)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpShuffleEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfShuffleEndpointParams)) {
            _tmpShuffleEndpointParams = null
          } else {
            _tmpShuffleEndpointParams = _stmt.getText(_columnIndexOfShuffleEndpointParams)
          }
          val _tmpRadioEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfRadioEndpointParams)) {
            _tmpRadioEndpointParams = null
          } else {
            _tmpRadioEndpointParams = _stmt.getText(_columnIndexOfRadioEndpointParams)
          }
          val _tmpIsLocal: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_4 != 0
          val _tmpIsAutoSync: Boolean
          val _tmp_5: Int
          _tmp_5 = _stmt.getLong(_columnIndexOfIsAutoSync).toInt()
          _tmpIsAutoSync = _tmp_5 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpCustomThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfCustomThumbnailUrl)) {
            _tmpCustomThumbnailUrl = null
          } else {
            _tmpCustomThumbnailUrl = _stmt.getText(_columnIndexOfCustomThumbnailUrl)
          }
          val _tmpRemoteHeader: PlaylistItem?
          val _tmp_6: String?
          if (_stmt.isNull(_columnIndexOfRemoteHeader)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getText(_columnIndexOfRemoteHeader)
          }
          _tmpRemoteHeader = __converters.playlistHeaderFromJson(_tmp_6)
          _tmpPlaylist = PlaylistEntity(_tmpId,_tmpName,_tmpBrowseId,_tmpCreatedAt,_tmpLastUpdateTime,_tmpIsEditable,_tmpBookmarkedAt,_tmpRemoteSongCount,_tmpPlayEndpointParams,_tmpThumbnailUrl,_tmpShuffleEndpointParams,_tmpRadioEndpointParams,_tmpIsLocal,_tmpIsAutoSync,_tmpDescription,_tmpCustomThumbnailUrl,_tmpRemoteHeader)
          _item = Playlist(_tmpPlaylist,_tmpSongCount)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun playlistByBrowseId(browseId: String): Flow<Playlist?> {
    val _sql: String = "SELECT *, CASE WHEN isLocal OR browseId IS NULL THEN (SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = playlist.id) ELSE COALESCE(NULLIF(remoteSongCount, 0), NULLIF((SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = playlist.id), 0), remoteSongCount, 0) END AS songCount FROM playlist WHERE browseId = ?"
    return createFlow(__db, true, arrayOf("playlist_song_map", "playlist")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, browseId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfBrowseId: Int = getColumnIndexOrThrow(_stmt, "browseId")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfIsEditable: Int = getColumnIndexOrThrow(_stmt, "isEditable")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfRemoteSongCount: Int = getColumnIndexOrThrow(_stmt, "remoteSongCount")
        val _columnIndexOfPlayEndpointParams: Int = getColumnIndexOrThrow(_stmt, "playEndpointParams")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfShuffleEndpointParams: Int = getColumnIndexOrThrow(_stmt, "shuffleEndpointParams")
        val _columnIndexOfRadioEndpointParams: Int = getColumnIndexOrThrow(_stmt, "radioEndpointParams")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsAutoSync: Int = getColumnIndexOrThrow(_stmt, "isAutoSync")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfCustomThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "customThumbnailUrl")
        val _columnIndexOfRemoteHeader: Int = getColumnIndexOrThrow(_stmt, "remoteHeader")
        val _columnIndexOfSongCount: Int = getColumnIndexOrThrow(_stmt, "songCount")
        val _result: Playlist?
        if (_stmt.step()) {
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpPlaylist: PlaylistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpBrowseId: String?
          if (_stmt.isNull(_columnIndexOfBrowseId)) {
            _tmpBrowseId = null
          } else {
            _tmpBrowseId = _stmt.getText(_columnIndexOfBrowseId)
          }
          val _tmpCreatedAt: LocalDateTime?
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfCreatedAt)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfCreatedAt)
          }
          _tmpCreatedAt = __converters.fromTimestamp(_tmp)
          val _tmpLastUpdateTime: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          _tmpLastUpdateTime = __converters.fromTimestamp(_tmp_1)
          val _tmpIsEditable: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsEditable).toInt()
          _tmpIsEditable = _tmp_2 != 0
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpRemoteSongCount: Int?
          if (_stmt.isNull(_columnIndexOfRemoteSongCount)) {
            _tmpRemoteSongCount = null
          } else {
            _tmpRemoteSongCount = _stmt.getLong(_columnIndexOfRemoteSongCount).toInt()
          }
          val _tmpPlayEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfPlayEndpointParams)) {
            _tmpPlayEndpointParams = null
          } else {
            _tmpPlayEndpointParams = _stmt.getText(_columnIndexOfPlayEndpointParams)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpShuffleEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfShuffleEndpointParams)) {
            _tmpShuffleEndpointParams = null
          } else {
            _tmpShuffleEndpointParams = _stmt.getText(_columnIndexOfShuffleEndpointParams)
          }
          val _tmpRadioEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfRadioEndpointParams)) {
            _tmpRadioEndpointParams = null
          } else {
            _tmpRadioEndpointParams = _stmt.getText(_columnIndexOfRadioEndpointParams)
          }
          val _tmpIsLocal: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_4 != 0
          val _tmpIsAutoSync: Boolean
          val _tmp_5: Int
          _tmp_5 = _stmt.getLong(_columnIndexOfIsAutoSync).toInt()
          _tmpIsAutoSync = _tmp_5 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpCustomThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfCustomThumbnailUrl)) {
            _tmpCustomThumbnailUrl = null
          } else {
            _tmpCustomThumbnailUrl = _stmt.getText(_columnIndexOfCustomThumbnailUrl)
          }
          val _tmpRemoteHeader: PlaylistItem?
          val _tmp_6: String?
          if (_stmt.isNull(_columnIndexOfRemoteHeader)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getText(_columnIndexOfRemoteHeader)
          }
          _tmpRemoteHeader = __converters.playlistHeaderFromJson(_tmp_6)
          _tmpPlaylist = PlaylistEntity(_tmpId,_tmpName,_tmpBrowseId,_tmpCreatedAt,_tmpLastUpdateTime,_tmpIsEditable,_tmpBookmarkedAt,_tmpRemoteSongCount,_tmpPlayEndpointParams,_tmpThumbnailUrl,_tmpShuffleEndpointParams,_tmpRadioEndpointParams,_tmpIsLocal,_tmpIsAutoSync,_tmpDescription,_tmpCustomThumbnailUrl,_tmpRemoteHeader)
          _result = Playlist(_tmpPlaylist,_tmpSongCount)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun checkInPlaylist(playlistId: String, songId: String): Int {
    val _sql: String = "SELECT COUNT(*) from playlist_song_map WHERE playlistId = ? AND songId = ? LIMIT 1"
    return performSuspending(__db, true, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, playlistId)
        _argIndex = 2
        _stmt.bindText(_argIndex, songId)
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

  public override suspend fun localPlaylistSongCount(playlistId: String): Int {
    val _sql: String = "SELECT COUNT(*) FROM playlist_song_map WHERE playlistId = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, playlistId)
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

  public override suspend fun playlistLibraryStatsChunk(playlistIds: List<String>): List<PlaylistLibraryStats> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("""
        |
        |""".trimMargin())
    _stringBuilder.append("        SELECT playlist.id AS playlistId,")
    _stringBuilder.append("""
        |
        |""".trimMargin())
    _stringBuilder.append("               COUNT(playlist_song_map.position) AS songCount,")
    _stringBuilder.append("""
        |
        |""".trimMargin())
    _stringBuilder.append("               CASE WHEN COUNT(playlist_song_map.position) = 0 THEN NULL")
    _stringBuilder.append("""
        |
        |""".trimMargin())
    _stringBuilder.append("                    ELSE SUM(CASE WHEN song.totalPlayTime > 0 THEN song.totalPlayTime ELSE 0 END)")
    _stringBuilder.append("""
        |
        |""".trimMargin())
    _stringBuilder.append("               END AS playtime")
    _stringBuilder.append("""
        |
        |""".trimMargin())
    _stringBuilder.append("        FROM playlist")
    _stringBuilder.append("""
        |
        |""".trimMargin())
    _stringBuilder.append("        LEFT JOIN playlist_song_map ON playlist_song_map.playlistId = playlist.id")
    _stringBuilder.append("""
        |
        |""".trimMargin())
    _stringBuilder.append("        LEFT JOIN song ON song.id = playlist_song_map.songId")
    _stringBuilder.append("""
        |
        |""".trimMargin())
    _stringBuilder.append("        WHERE playlist.id IN (")
    val _inputSize: Int = playlistIds.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    _stringBuilder.append("""
        |
        |""".trimMargin())
    _stringBuilder.append("        GROUP BY playlist.id")
    _stringBuilder.append("""
        |
        |""".trimMargin())
    _stringBuilder.append("        ")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: String in playlistIds) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        val _columnIndexOfPlaylistId: Int = 0
        val _columnIndexOfSongCount: Int = 1
        val _columnIndexOfPlaytime: Int = 2
        val _result: MutableList<PlaylistLibraryStats> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: PlaylistLibraryStats
          val _tmpPlaylistId: String
          _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpPlaytime: Long?
          if (_stmt.isNull(_columnIndexOfPlaytime)) {
            _tmpPlaytime = null
          } else {
            _tmpPlaytime = _stmt.getLong(_columnIndexOfPlaytime)
          }
          _item_1 = PlaylistLibraryStats(_tmpPlaylistId,_tmpSongCount,_tmpPlaytime)
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun playlistSongMaps(songId: String): List<PlaylistSongMap> {
    val _sql: String = "SELECT * FROM playlist_song_map WHERE songId = ?"
    return performSuspending(__db, true, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, songId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfPlaylistId: Int = getColumnIndexOrThrow(_stmt, "playlistId")
        val _columnIndexOfSongId: Int = getColumnIndexOrThrow(_stmt, "songId")
        val _columnIndexOfPosition: Int = getColumnIndexOrThrow(_stmt, "position")
        val _columnIndexOfSetVideoId: Int = getColumnIndexOrThrow(_stmt, "setVideoId")
        val _result: MutableList<PlaylistSongMap> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaylistSongMap
          val _tmpId: Int
          _tmpId = _stmt.getLong(_columnIndexOfId).toInt()
          val _tmpPlaylistId: String
          _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpPosition: Int
          _tmpPosition = _stmt.getLong(_columnIndexOfPosition).toInt()
          val _tmpSetVideoId: String?
          if (_stmt.isNull(_columnIndexOfSetVideoId)) {
            _tmpSetVideoId = null
          } else {
            _tmpSetVideoId = _stmt.getText(_columnIndexOfSetVideoId)
          }
          _item = PlaylistSongMap(_tmpId,_tmpPlaylistId,_tmpSongId,_tmpPosition,_tmpSetVideoId)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun playlistSongMaps(playlistId: String, from: Int): List<PlaylistSongMap> {
    val _sql: String = "SELECT * FROM playlist_song_map WHERE playlistId = ? AND position >= ? ORDER BY position, id"
    return performSuspending(__db, true, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, playlistId)
        _argIndex = 2
        _stmt.bindLong(_argIndex, from.toLong())
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfPlaylistId: Int = getColumnIndexOrThrow(_stmt, "playlistId")
        val _columnIndexOfSongId: Int = getColumnIndexOrThrow(_stmt, "songId")
        val _columnIndexOfPosition: Int = getColumnIndexOrThrow(_stmt, "position")
        val _columnIndexOfSetVideoId: Int = getColumnIndexOrThrow(_stmt, "setVideoId")
        val _result: MutableList<PlaylistSongMap> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaylistSongMap
          val _tmpId: Int
          _tmpId = _stmt.getLong(_columnIndexOfId).toInt()
          val _tmpPlaylistId: String
          _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpPosition: Int
          _tmpPosition = _stmt.getLong(_columnIndexOfPosition).toInt()
          val _tmpSetVideoId: String?
          if (_stmt.isNull(_columnIndexOfSetVideoId)) {
            _tmpSetVideoId = null
          } else {
            _tmpSetVideoId = _stmt.getText(_columnIndexOfSetVideoId)
          }
          _item = PlaylistSongMap(_tmpId,_tmpPlaylistId,_tmpSongId,_tmpPosition,_tmpSetVideoId)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun findPlaylistEntity(id: String, normalizedId: String): PlaylistEntity? {
    val _sql: String = "SELECT * FROM playlist WHERE id = ? OR browseId = ? OR browseId = ? OR browseId = 'VL' || ? LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        _argIndex = 2
        _stmt.bindText(_argIndex, id)
        _argIndex = 3
        _stmt.bindText(_argIndex, normalizedId)
        _argIndex = 4
        _stmt.bindText(_argIndex, normalizedId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfBrowseId: Int = getColumnIndexOrThrow(_stmt, "browseId")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfIsEditable: Int = getColumnIndexOrThrow(_stmt, "isEditable")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfRemoteSongCount: Int = getColumnIndexOrThrow(_stmt, "remoteSongCount")
        val _columnIndexOfPlayEndpointParams: Int = getColumnIndexOrThrow(_stmt, "playEndpointParams")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfShuffleEndpointParams: Int = getColumnIndexOrThrow(_stmt, "shuffleEndpointParams")
        val _columnIndexOfRadioEndpointParams: Int = getColumnIndexOrThrow(_stmt, "radioEndpointParams")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsAutoSync: Int = getColumnIndexOrThrow(_stmt, "isAutoSync")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfCustomThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "customThumbnailUrl")
        val _columnIndexOfRemoteHeader: Int = getColumnIndexOrThrow(_stmt, "remoteHeader")
        val _result: PlaylistEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpBrowseId: String?
          if (_stmt.isNull(_columnIndexOfBrowseId)) {
            _tmpBrowseId = null
          } else {
            _tmpBrowseId = _stmt.getText(_columnIndexOfBrowseId)
          }
          val _tmpCreatedAt: LocalDateTime?
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfCreatedAt)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfCreatedAt)
          }
          _tmpCreatedAt = __converters.fromTimestamp(_tmp)
          val _tmpLastUpdateTime: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          _tmpLastUpdateTime = __converters.fromTimestamp(_tmp_1)
          val _tmpIsEditable: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsEditable).toInt()
          _tmpIsEditable = _tmp_2 != 0
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpRemoteSongCount: Int?
          if (_stmt.isNull(_columnIndexOfRemoteSongCount)) {
            _tmpRemoteSongCount = null
          } else {
            _tmpRemoteSongCount = _stmt.getLong(_columnIndexOfRemoteSongCount).toInt()
          }
          val _tmpPlayEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfPlayEndpointParams)) {
            _tmpPlayEndpointParams = null
          } else {
            _tmpPlayEndpointParams = _stmt.getText(_columnIndexOfPlayEndpointParams)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpShuffleEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfShuffleEndpointParams)) {
            _tmpShuffleEndpointParams = null
          } else {
            _tmpShuffleEndpointParams = _stmt.getText(_columnIndexOfShuffleEndpointParams)
          }
          val _tmpRadioEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfRadioEndpointParams)) {
            _tmpRadioEndpointParams = null
          } else {
            _tmpRadioEndpointParams = _stmt.getText(_columnIndexOfRadioEndpointParams)
          }
          val _tmpIsLocal: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_4 != 0
          val _tmpIsAutoSync: Boolean
          val _tmp_5: Int
          _tmp_5 = _stmt.getLong(_columnIndexOfIsAutoSync).toInt()
          _tmpIsAutoSync = _tmp_5 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpCustomThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfCustomThumbnailUrl)) {
            _tmpCustomThumbnailUrl = null
          } else {
            _tmpCustomThumbnailUrl = _stmt.getText(_columnIndexOfCustomThumbnailUrl)
          }
          val _tmpRemoteHeader: PlaylistItem?
          val _tmp_6: String?
          if (_stmt.isNull(_columnIndexOfRemoteHeader)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getText(_columnIndexOfRemoteHeader)
          }
          _tmpRemoteHeader = __converters.playlistHeaderFromJson(_tmp_6)
          _result = PlaylistEntity(_tmpId,_tmpName,_tmpBrowseId,_tmpCreatedAt,_tmpLastUpdateTime,_tmpIsEditable,_tmpBookmarkedAt,_tmpRemoteSongCount,_tmpPlayEndpointParams,_tmpThumbnailUrl,_tmpShuffleEndpointParams,_tmpRadioEndpointParams,_tmpIsLocal,_tmpIsAutoSync,_tmpDescription,_tmpCustomThumbnailUrl,_tmpRemoteHeader)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun findRemotePlaylistEntities(id: String, normalizedId: String): List<PlaylistEntity> {
    val _sql: String = "SELECT * FROM playlist WHERE NOT isLocal AND (id = ? OR browseId = ? OR browseId = ? OR browseId = 'VL' || ?)"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        _argIndex = 2
        _stmt.bindText(_argIndex, id)
        _argIndex = 3
        _stmt.bindText(_argIndex, normalizedId)
        _argIndex = 4
        _stmt.bindText(_argIndex, normalizedId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfBrowseId: Int = getColumnIndexOrThrow(_stmt, "browseId")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfIsEditable: Int = getColumnIndexOrThrow(_stmt, "isEditable")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfRemoteSongCount: Int = getColumnIndexOrThrow(_stmt, "remoteSongCount")
        val _columnIndexOfPlayEndpointParams: Int = getColumnIndexOrThrow(_stmt, "playEndpointParams")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfShuffleEndpointParams: Int = getColumnIndexOrThrow(_stmt, "shuffleEndpointParams")
        val _columnIndexOfRadioEndpointParams: Int = getColumnIndexOrThrow(_stmt, "radioEndpointParams")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsAutoSync: Int = getColumnIndexOrThrow(_stmt, "isAutoSync")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfCustomThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "customThumbnailUrl")
        val _columnIndexOfRemoteHeader: Int = getColumnIndexOrThrow(_stmt, "remoteHeader")
        val _result: MutableList<PlaylistEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaylistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpBrowseId: String?
          if (_stmt.isNull(_columnIndexOfBrowseId)) {
            _tmpBrowseId = null
          } else {
            _tmpBrowseId = _stmt.getText(_columnIndexOfBrowseId)
          }
          val _tmpCreatedAt: LocalDateTime?
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfCreatedAt)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfCreatedAt)
          }
          _tmpCreatedAt = __converters.fromTimestamp(_tmp)
          val _tmpLastUpdateTime: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          _tmpLastUpdateTime = __converters.fromTimestamp(_tmp_1)
          val _tmpIsEditable: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsEditable).toInt()
          _tmpIsEditable = _tmp_2 != 0
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpRemoteSongCount: Int?
          if (_stmt.isNull(_columnIndexOfRemoteSongCount)) {
            _tmpRemoteSongCount = null
          } else {
            _tmpRemoteSongCount = _stmt.getLong(_columnIndexOfRemoteSongCount).toInt()
          }
          val _tmpPlayEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfPlayEndpointParams)) {
            _tmpPlayEndpointParams = null
          } else {
            _tmpPlayEndpointParams = _stmt.getText(_columnIndexOfPlayEndpointParams)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpShuffleEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfShuffleEndpointParams)) {
            _tmpShuffleEndpointParams = null
          } else {
            _tmpShuffleEndpointParams = _stmt.getText(_columnIndexOfShuffleEndpointParams)
          }
          val _tmpRadioEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfRadioEndpointParams)) {
            _tmpRadioEndpointParams = null
          } else {
            _tmpRadioEndpointParams = _stmt.getText(_columnIndexOfRadioEndpointParams)
          }
          val _tmpIsLocal: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_4 != 0
          val _tmpIsAutoSync: Boolean
          val _tmp_5: Int
          _tmp_5 = _stmt.getLong(_columnIndexOfIsAutoSync).toInt()
          _tmpIsAutoSync = _tmp_5 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpCustomThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfCustomThumbnailUrl)) {
            _tmpCustomThumbnailUrl = null
          } else {
            _tmpCustomThumbnailUrl = _stmt.getText(_columnIndexOfCustomThumbnailUrl)
          }
          val _tmpRemoteHeader: PlaylistItem?
          val _tmp_6: String?
          if (_stmt.isNull(_columnIndexOfRemoteHeader)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getText(_columnIndexOfRemoteHeader)
          }
          _tmpRemoteHeader = __converters.playlistHeaderFromJson(_tmp_6)
          _item = PlaylistEntity(_tmpId,_tmpName,_tmpBrowseId,_tmpCreatedAt,_tmpLastUpdateTime,_tmpIsEditable,_tmpBookmarkedAt,_tmpRemoteSongCount,_tmpPlayEndpointParams,_tmpThumbnailUrl,_tmpShuffleEndpointParams,_tmpRadioEndpointParams,_tmpIsLocal,_tmpIsAutoSync,_tmpDescription,_tmpCustomThumbnailUrl,_tmpRemoteHeader)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun findPlaylistByName(name: String): PlaylistEntity? {
    val _sql: String = "SELECT * FROM playlist WHERE name = ? COLLATE NOCASE LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, name)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfBrowseId: Int = getColumnIndexOrThrow(_stmt, "browseId")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfIsEditable: Int = getColumnIndexOrThrow(_stmt, "isEditable")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfRemoteSongCount: Int = getColumnIndexOrThrow(_stmt, "remoteSongCount")
        val _columnIndexOfPlayEndpointParams: Int = getColumnIndexOrThrow(_stmt, "playEndpointParams")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfShuffleEndpointParams: Int = getColumnIndexOrThrow(_stmt, "shuffleEndpointParams")
        val _columnIndexOfRadioEndpointParams: Int = getColumnIndexOrThrow(_stmt, "radioEndpointParams")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsAutoSync: Int = getColumnIndexOrThrow(_stmt, "isAutoSync")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfCustomThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "customThumbnailUrl")
        val _columnIndexOfRemoteHeader: Int = getColumnIndexOrThrow(_stmt, "remoteHeader")
        val _result: PlaylistEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpBrowseId: String?
          if (_stmt.isNull(_columnIndexOfBrowseId)) {
            _tmpBrowseId = null
          } else {
            _tmpBrowseId = _stmt.getText(_columnIndexOfBrowseId)
          }
          val _tmpCreatedAt: LocalDateTime?
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfCreatedAt)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfCreatedAt)
          }
          _tmpCreatedAt = __converters.fromTimestamp(_tmp)
          val _tmpLastUpdateTime: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          _tmpLastUpdateTime = __converters.fromTimestamp(_tmp_1)
          val _tmpIsEditable: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsEditable).toInt()
          _tmpIsEditable = _tmp_2 != 0
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpRemoteSongCount: Int?
          if (_stmt.isNull(_columnIndexOfRemoteSongCount)) {
            _tmpRemoteSongCount = null
          } else {
            _tmpRemoteSongCount = _stmt.getLong(_columnIndexOfRemoteSongCount).toInt()
          }
          val _tmpPlayEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfPlayEndpointParams)) {
            _tmpPlayEndpointParams = null
          } else {
            _tmpPlayEndpointParams = _stmt.getText(_columnIndexOfPlayEndpointParams)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpShuffleEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfShuffleEndpointParams)) {
            _tmpShuffleEndpointParams = null
          } else {
            _tmpShuffleEndpointParams = _stmt.getText(_columnIndexOfShuffleEndpointParams)
          }
          val _tmpRadioEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfRadioEndpointParams)) {
            _tmpRadioEndpointParams = null
          } else {
            _tmpRadioEndpointParams = _stmt.getText(_columnIndexOfRadioEndpointParams)
          }
          val _tmpIsLocal: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_4 != 0
          val _tmpIsAutoSync: Boolean
          val _tmp_5: Int
          _tmp_5 = _stmt.getLong(_columnIndexOfIsAutoSync).toInt()
          _tmpIsAutoSync = _tmp_5 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpCustomThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfCustomThumbnailUrl)) {
            _tmpCustomThumbnailUrl = null
          } else {
            _tmpCustomThumbnailUrl = _stmt.getText(_columnIndexOfCustomThumbnailUrl)
          }
          val _tmpRemoteHeader: PlaylistItem?
          val _tmp_6: String?
          if (_stmt.isNull(_columnIndexOfRemoteHeader)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getText(_columnIndexOfRemoteHeader)
          }
          _tmpRemoteHeader = __converters.playlistHeaderFromJson(_tmp_6)
          _result = PlaylistEntity(_tmpId,_tmpName,_tmpBrowseId,_tmpCreatedAt,_tmpLastUpdateTime,_tmpIsEditable,_tmpBookmarkedAt,_tmpRemoteSongCount,_tmpPlayEndpointParams,_tmpThumbnailUrl,_tmpShuffleEndpointParams,_tmpRadioEndpointParams,_tmpIsLocal,_tmpIsAutoSync,_tmpDescription,_tmpCustomThumbnailUrl,_tmpRemoteHeader)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun findEditableLocalPlaylistByName(name: String): PlaylistEntity? {
    val _sql: String = "SELECT * FROM playlist WHERE name = ? COLLATE NOCASE AND browseId IS NULL AND isEditable ORDER BY rowId LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, name)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfBrowseId: Int = getColumnIndexOrThrow(_stmt, "browseId")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfIsEditable: Int = getColumnIndexOrThrow(_stmt, "isEditable")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfRemoteSongCount: Int = getColumnIndexOrThrow(_stmt, "remoteSongCount")
        val _columnIndexOfPlayEndpointParams: Int = getColumnIndexOrThrow(_stmt, "playEndpointParams")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfShuffleEndpointParams: Int = getColumnIndexOrThrow(_stmt, "shuffleEndpointParams")
        val _columnIndexOfRadioEndpointParams: Int = getColumnIndexOrThrow(_stmt, "radioEndpointParams")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsAutoSync: Int = getColumnIndexOrThrow(_stmt, "isAutoSync")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfCustomThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "customThumbnailUrl")
        val _columnIndexOfRemoteHeader: Int = getColumnIndexOrThrow(_stmt, "remoteHeader")
        val _result: PlaylistEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpBrowseId: String?
          if (_stmt.isNull(_columnIndexOfBrowseId)) {
            _tmpBrowseId = null
          } else {
            _tmpBrowseId = _stmt.getText(_columnIndexOfBrowseId)
          }
          val _tmpCreatedAt: LocalDateTime?
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfCreatedAt)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfCreatedAt)
          }
          _tmpCreatedAt = __converters.fromTimestamp(_tmp)
          val _tmpLastUpdateTime: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          _tmpLastUpdateTime = __converters.fromTimestamp(_tmp_1)
          val _tmpIsEditable: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsEditable).toInt()
          _tmpIsEditable = _tmp_2 != 0
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpRemoteSongCount: Int?
          if (_stmt.isNull(_columnIndexOfRemoteSongCount)) {
            _tmpRemoteSongCount = null
          } else {
            _tmpRemoteSongCount = _stmt.getLong(_columnIndexOfRemoteSongCount).toInt()
          }
          val _tmpPlayEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfPlayEndpointParams)) {
            _tmpPlayEndpointParams = null
          } else {
            _tmpPlayEndpointParams = _stmt.getText(_columnIndexOfPlayEndpointParams)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpShuffleEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfShuffleEndpointParams)) {
            _tmpShuffleEndpointParams = null
          } else {
            _tmpShuffleEndpointParams = _stmt.getText(_columnIndexOfShuffleEndpointParams)
          }
          val _tmpRadioEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfRadioEndpointParams)) {
            _tmpRadioEndpointParams = null
          } else {
            _tmpRadioEndpointParams = _stmt.getText(_columnIndexOfRadioEndpointParams)
          }
          val _tmpIsLocal: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_4 != 0
          val _tmpIsAutoSync: Boolean
          val _tmp_5: Int
          _tmp_5 = _stmt.getLong(_columnIndexOfIsAutoSync).toInt()
          _tmpIsAutoSync = _tmp_5 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpCustomThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfCustomThumbnailUrl)) {
            _tmpCustomThumbnailUrl = null
          } else {
            _tmpCustomThumbnailUrl = _stmt.getText(_columnIndexOfCustomThumbnailUrl)
          }
          val _tmpRemoteHeader: PlaylistItem?
          val _tmp_6: String?
          if (_stmt.isNull(_columnIndexOfRemoteHeader)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getText(_columnIndexOfRemoteHeader)
          }
          _tmpRemoteHeader = __converters.playlistHeaderFromJson(_tmp_6)
          _result = PlaylistEntity(_tmpId,_tmpName,_tmpBrowseId,_tmpCreatedAt,_tmpLastUpdateTime,_tmpIsEditable,_tmpBookmarkedAt,_tmpRemoteSongCount,_tmpPlayEndpointParams,_tmpThumbnailUrl,_tmpShuffleEndpointParams,_tmpRadioEndpointParams,_tmpIsLocal,_tmpIsAutoSync,_tmpDescription,_tmpCustomThumbnailUrl,_tmpRemoteHeader)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun allPlaylists(): Flow<List<PlaylistEntity>> {
    val _sql: String = "SELECT * FROM playlist ORDER BY name"
    return createFlow(__db, false, arrayOf("playlist")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfBrowseId: Int = getColumnIndexOrThrow(_stmt, "browseId")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfLastUpdateTime: Int = getColumnIndexOrThrow(_stmt, "lastUpdateTime")
        val _columnIndexOfIsEditable: Int = getColumnIndexOrThrow(_stmt, "isEditable")
        val _columnIndexOfBookmarkedAt: Int = getColumnIndexOrThrow(_stmt, "bookmarkedAt")
        val _columnIndexOfRemoteSongCount: Int = getColumnIndexOrThrow(_stmt, "remoteSongCount")
        val _columnIndexOfPlayEndpointParams: Int = getColumnIndexOrThrow(_stmt, "playEndpointParams")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfShuffleEndpointParams: Int = getColumnIndexOrThrow(_stmt, "shuffleEndpointParams")
        val _columnIndexOfRadioEndpointParams: Int = getColumnIndexOrThrow(_stmt, "radioEndpointParams")
        val _columnIndexOfIsLocal: Int = getColumnIndexOrThrow(_stmt, "isLocal")
        val _columnIndexOfIsAutoSync: Int = getColumnIndexOrThrow(_stmt, "isAutoSync")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfCustomThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "customThumbnailUrl")
        val _columnIndexOfRemoteHeader: Int = getColumnIndexOrThrow(_stmt, "remoteHeader")
        val _result: MutableList<PlaylistEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaylistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpBrowseId: String?
          if (_stmt.isNull(_columnIndexOfBrowseId)) {
            _tmpBrowseId = null
          } else {
            _tmpBrowseId = _stmt.getText(_columnIndexOfBrowseId)
          }
          val _tmpCreatedAt: LocalDateTime?
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfCreatedAt)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfCreatedAt)
          }
          _tmpCreatedAt = __converters.fromTimestamp(_tmp)
          val _tmpLastUpdateTime: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          _tmpLastUpdateTime = __converters.fromTimestamp(_tmp_1)
          val _tmpIsEditable: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsEditable).toInt()
          _tmpIsEditable = _tmp_2 != 0
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpRemoteSongCount: Int?
          if (_stmt.isNull(_columnIndexOfRemoteSongCount)) {
            _tmpRemoteSongCount = null
          } else {
            _tmpRemoteSongCount = _stmt.getLong(_columnIndexOfRemoteSongCount).toInt()
          }
          val _tmpPlayEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfPlayEndpointParams)) {
            _tmpPlayEndpointParams = null
          } else {
            _tmpPlayEndpointParams = _stmt.getText(_columnIndexOfPlayEndpointParams)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpShuffleEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfShuffleEndpointParams)) {
            _tmpShuffleEndpointParams = null
          } else {
            _tmpShuffleEndpointParams = _stmt.getText(_columnIndexOfShuffleEndpointParams)
          }
          val _tmpRadioEndpointParams: String?
          if (_stmt.isNull(_columnIndexOfRadioEndpointParams)) {
            _tmpRadioEndpointParams = null
          } else {
            _tmpRadioEndpointParams = _stmt.getText(_columnIndexOfRadioEndpointParams)
          }
          val _tmpIsLocal: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_4 != 0
          val _tmpIsAutoSync: Boolean
          val _tmp_5: Int
          _tmp_5 = _stmt.getLong(_columnIndexOfIsAutoSync).toInt()
          _tmpIsAutoSync = _tmp_5 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpCustomThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfCustomThumbnailUrl)) {
            _tmpCustomThumbnailUrl = null
          } else {
            _tmpCustomThumbnailUrl = _stmt.getText(_columnIndexOfCustomThumbnailUrl)
          }
          val _tmpRemoteHeader: PlaylistItem?
          val _tmp_6: String?
          if (_stmt.isNull(_columnIndexOfRemoteHeader)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getText(_columnIndexOfRemoteHeader)
          }
          _tmpRemoteHeader = __converters.playlistHeaderFromJson(_tmp_6)
          _item = PlaylistEntity(_tmpId,_tmpName,_tmpBrowseId,_tmpCreatedAt,_tmpLastUpdateTime,_tmpIsEditable,_tmpBookmarkedAt,_tmpRemoteSongCount,_tmpPlayEndpointParams,_tmpThumbnailUrl,_tmpShuffleEndpointParams,_tmpRadioEndpointParams,_tmpIsLocal,_tmpIsAutoSync,_tmpDescription,_tmpCustomThumbnailUrl,_tmpRemoteHeader)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun nextPlaylistPosition(playlistId: String): Int {
    val _sql: String = "SELECT COALESCE(MAX(position) + 1, 0) FROM playlist_song_map WHERE playlistId = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, playlistId)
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

  public override suspend fun playlistPreviewThumbnails(playlistId: String): List<String> {
    val _sql: String = "SELECT song.thumbnailUrl FROM playlist_song_map JOIN song ON song.id = playlist_song_map.songId WHERE playlist_song_map.playlistId = ? AND song.thumbnailUrl IS NOT NULL AND song.thumbnailUrl != '' GROUP BY song.thumbnailUrl ORDER BY MIN(playlist_song_map.position) LIMIT 4"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, playlistId)
        val _result: MutableList<String> = mutableListOf()
        while (_stmt.step()) {
          val _item: String
          _item = _stmt.getText(0)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historyExclusionScope(): String? {
    val _sql: String = "SELECT encodedValue FROM history_stat_exclusion WHERE kind = 'prepared' AND value = 'scope'"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: String?
        if (_stmt.step()) {
          if (_stmt.isNull(0)) {
            _result = null
          } else {
            _result = _stmt.getText(0)
          }
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun songListeningTotals(songId: String): Flow<HistoryTotals> {
    val _sql: String = "SELECT COUNT(*) AS playCount, COALESCE(SUM(CASE WHEN playTimeKnown THEN playTime ELSE 0 END), 0) AS playTimeMs FROM event WHERE songId = ?"
    return createFlow(__db, false, arrayOf("event")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, songId)
        val _columnIndexOfPlayCount: Int = 0
        val _columnIndexOfPlayTimeMs: Int = 1
        val _result: HistoryTotals
        if (_stmt.step()) {
          val _tmpPlayCount: Int
          _tmpPlayCount = _stmt.getLong(_columnIndexOfPlayCount).toInt()
          val _tmpPlayTimeMs: Long
          _tmpPlayTimeMs = _stmt.getLong(_columnIndexOfPlayTimeMs)
          _result = HistoryTotals(_tmpPlayCount,_tmpPlayTimeMs)
        } else {
          error("The query result was empty, but expected a single row to return a NON-NULL object of type 'com.metrolist.shared.db.HistoryTotals'.")
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historyArtistCredits(songIds: List<String>): List<HistoryArtistCredit> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT m.songId, a.id, a.name, a.thumbnailUrl FROM song_artist_map m JOIN artist a ON a.id = m.artistId WHERE m.songId IN (")
    val _inputSize: Int = songIds.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(") ORDER BY m.songId, m.position")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: String in songIds) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        val _columnIndexOfSongId: Int = 0
        val _columnIndexOfId: Int = 1
        val _columnIndexOfName: Int = 2
        val _columnIndexOfThumbnailUrl: Int = 3
        val _result: MutableList<HistoryArtistCredit> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: HistoryArtistCredit
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          _item_1 = HistoryArtistCredit(_tmpSongId,_tmpId,_tmpName,_tmpThumbnailUrl)
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historySnapshotCredits(sinceMs: Long, untilMs: Long): List<HistorySnapshotCredit> {
    val _sql: String = "SELECT DISTINCT e.songId, h.artists, h.artistNamesJson FROM history_snapshot h JOIN event e ON e.id = h.eventId WHERE e.timestamp BETWEEN ? AND ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, sinceMs)
        _argIndex = 2
        _stmt.bindLong(_argIndex, untilMs)
        val _columnIndexOfSongId: Int = 0
        val _columnIndexOfArtists: Int = 1
        val _columnIndexOfArtistNamesJson: Int = 2
        val _result: MutableList<HistorySnapshotCredit> = mutableListOf()
        while (_stmt.step()) {
          val _item: HistorySnapshotCredit
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpArtists: String
          _tmpArtists = _stmt.getText(_columnIndexOfArtists)
          val _tmpArtistNamesJson: String?
          if (_stmt.isNull(_columnIndexOfArtistNamesJson)) {
            _tmpArtistNamesJson = null
          } else {
            _tmpArtistNamesJson = _stmt.getText(_columnIndexOfArtistNamesJson)
          }
          _item = HistorySnapshotCredit(_tmpSongId,_tmpArtists,_tmpArtistNamesJson)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historyBlockedArtistCredits(
    ids: List<String>,
    sinceMs: Long,
    untilMs: Long,
  ): List<HistoryArtistCredit> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT m.songId, a.id, a.name, a.thumbnailUrl FROM song_artist_map m JOIN artist a ON a.id = m.artistId WHERE m.artistId IN (")
    val _inputSize: Int = ids.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(") AND EXISTS (SELECT 1 FROM event e WHERE e.songId = m.songId AND e.timestamp BETWEEN ")
    _stringBuilder.append("?")
    _stringBuilder.append(" AND ")
    _stringBuilder.append("?")
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: String in ids) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        _argIndex = 1 + _inputSize
        _stmt.bindLong(_argIndex, sinceMs)
        _argIndex = 2 + _inputSize
        _stmt.bindLong(_argIndex, untilMs)
        val _columnIndexOfSongId: Int = 0
        val _columnIndexOfId: Int = 1
        val _columnIndexOfName: Int = 2
        val _columnIndexOfThumbnailUrl: Int = 3
        val _result: MutableList<HistoryArtistCredit> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: HistoryArtistCredit
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          _item_1 = HistoryArtistCredit(_tmpSongId,_tmpId,_tmpName,_tmpThumbnailUrl)
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historyCatalogNames(sinceMs: Long, untilMs: Long): List<HistoryCatalogNames> {
    val _sql: String = """
        |
        |        SELECT DISTINCT e.songId, a.name AS artists FROM event e
        |        JOIN song_artist_map m ON m.songId = e.songId JOIN artist a ON a.id = m.artistId
        |        WHERE e.timestamp BETWEEN ? AND ?
        |        AND NOT EXISTS (SELECT 1 FROM history_snapshot h WHERE h.eventId = e.id)
        |        
        """.trimMargin()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, sinceMs)
        _argIndex = 2
        _stmt.bindLong(_argIndex, untilMs)
        val _columnIndexOfSongId: Int = 0
        val _columnIndexOfArtists: Int = 1
        val _result: MutableList<HistoryCatalogNames> = mutableListOf()
        while (_stmt.step()) {
          val _item: HistoryCatalogNames
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpArtists: String
          _tmpArtists = _stmt.getText(_columnIndexOfArtists)
          _item = HistoryCatalogNames(_tmpSongId,_tmpArtists)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun events(): Flow<List<EventWithSong>> {
    val _sql: String = "SELECT * FROM event ORDER BY rowId DESC"
    return createFlow(__db, true, arrayOf("sorted_song_artist_map", "artist", "song_artist_map", "song_album_map", "album", "format", "song", "history_snapshot", "event")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfSongId: Int = getColumnIndexOrThrow(_stmt, "songId")
        val _columnIndexOfTimestamp: Int = getColumnIndexOrThrow(_stmt, "timestamp")
        val _columnIndexOfPlayTime: Int = getColumnIndexOrThrow(_stmt, "playTime")
        val _columnIndexOfPlayTimeKnown: Int = getColumnIndexOrThrow(_stmt, "playTimeKnown")
        val _columnIndexOfSource: Int = getColumnIndexOrThrow(_stmt, "source")
        val _columnIndexOfRemoteFeedbackToken: Int = getColumnIndexOrThrow(_stmt, "remoteFeedbackToken")
        val _columnIndexOfRemoteSynced: Int = getColumnIndexOrThrow(_stmt, "remoteSynced")
        val _columnIndexOfRemoteDateLabel: Int = getColumnIndexOrThrow(_stmt, "remoteDateLabel")
        val _columnIndexOfRemoteAccountKey: Int = getColumnIndexOrThrow(_stmt, "remoteAccountKey")
        val _columnIndexOfRemoteOrder: Int = getColumnIndexOrThrow(_stmt, "remoteOrder")
        val _collectionSongs: ArrayMap<String, MutableList<Song>> = ArrayMap<String, MutableList<Song>>()
        val _collectionSnapshots: LongSparseArray<MutableList<HistorySnapshot>> = LongSparseArray<MutableList<HistorySnapshot>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfSongId)
          if (!_collectionSongs.containsKey(_tmpKey)) {
            _collectionSongs.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: Long
          _tmpKey_1 = _stmt.getLong(_columnIndexOfId)
          if (!_collectionSnapshots.containsKey(_tmpKey_1)) {
            _collectionSnapshots.put(_tmpKey_1, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipsongAscomMetrolistSharedDbEntitiesSong(_connection, _collectionSongs)
        __fetchRelationshiphistorySnapshotAscomMetrolistSharedDbEntitiesHistorySnapshot(_connection, _collectionSnapshots)
        val _result: MutableList<EventWithSong> = mutableListOf()
        while (_stmt.step()) {
          val _item: EventWithSong
          val _tmpEvent: Event
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpTimestamp: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfTimestamp)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfTimestamp)
          }
          val _tmp_1: LocalDateTime? = __converters.fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpTimestamp = _tmp_1
          }
          val _tmpPlayTime: Long
          _tmpPlayTime = _stmt.getLong(_columnIndexOfPlayTime)
          val _tmpPlayTimeKnown: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfPlayTimeKnown).toInt()
          _tmpPlayTimeKnown = _tmp_2 != 0
          val _tmpSource: String
          _tmpSource = _stmt.getText(_columnIndexOfSource)
          val _tmpRemoteFeedbackToken: String?
          if (_stmt.isNull(_columnIndexOfRemoteFeedbackToken)) {
            _tmpRemoteFeedbackToken = null
          } else {
            _tmpRemoteFeedbackToken = _stmt.getText(_columnIndexOfRemoteFeedbackToken)
          }
          val _tmpRemoteSynced: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfRemoteSynced).toInt()
          _tmpRemoteSynced = _tmp_3 != 0
          val _tmpRemoteDateLabel: String?
          if (_stmt.isNull(_columnIndexOfRemoteDateLabel)) {
            _tmpRemoteDateLabel = null
          } else {
            _tmpRemoteDateLabel = _stmt.getText(_columnIndexOfRemoteDateLabel)
          }
          val _tmpRemoteAccountKey: String?
          if (_stmt.isNull(_columnIndexOfRemoteAccountKey)) {
            _tmpRemoteAccountKey = null
          } else {
            _tmpRemoteAccountKey = _stmt.getText(_columnIndexOfRemoteAccountKey)
          }
          val _tmpRemoteOrder: Int
          _tmpRemoteOrder = _stmt.getLong(_columnIndexOfRemoteOrder).toInt()
          _tmpEvent = Event(_tmpId,_tmpSongId,_tmpTimestamp,_tmpPlayTime,_tmpPlayTimeKnown,_tmpSource,_tmpRemoteFeedbackToken,_tmpRemoteSynced,_tmpRemoteDateLabel,_tmpRemoteAccountKey,_tmpRemoteOrder)
          val _tmpSongsCollection: MutableList<Song>
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfSongId)
          _tmpSongsCollection = _collectionSongs.getValue(_tmpKey_2)
          val _tmpSnapshotsCollection: MutableList<HistorySnapshot>
          val _tmpKey_3: Long
          _tmpKey_3 = _stmt.getLong(_columnIndexOfId)
          _tmpSnapshotsCollection = checkNotNull(_collectionSnapshots.get(_tmpKey_3))
          _item = EventWithSong(_tmpEvent,_tmpSongsCollection,_tmpSnapshotsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historyEventsById(ids: List<Long>): List<EventWithSong> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT * FROM event WHERE id IN (")
    val _inputSize: Int = ids.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: Long in ids) {
          _stmt.bindLong(_argIndex, _item)
          _argIndex++
        }
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfSongId: Int = getColumnIndexOrThrow(_stmt, "songId")
        val _columnIndexOfTimestamp: Int = getColumnIndexOrThrow(_stmt, "timestamp")
        val _columnIndexOfPlayTime: Int = getColumnIndexOrThrow(_stmt, "playTime")
        val _columnIndexOfPlayTimeKnown: Int = getColumnIndexOrThrow(_stmt, "playTimeKnown")
        val _columnIndexOfSource: Int = getColumnIndexOrThrow(_stmt, "source")
        val _columnIndexOfRemoteFeedbackToken: Int = getColumnIndexOrThrow(_stmt, "remoteFeedbackToken")
        val _columnIndexOfRemoteSynced: Int = getColumnIndexOrThrow(_stmt, "remoteSynced")
        val _columnIndexOfRemoteDateLabel: Int = getColumnIndexOrThrow(_stmt, "remoteDateLabel")
        val _columnIndexOfRemoteAccountKey: Int = getColumnIndexOrThrow(_stmt, "remoteAccountKey")
        val _columnIndexOfRemoteOrder: Int = getColumnIndexOrThrow(_stmt, "remoteOrder")
        val _collectionSongs: ArrayMap<String, MutableList<Song>> = ArrayMap<String, MutableList<Song>>()
        val _collectionSnapshots: LongSparseArray<MutableList<HistorySnapshot>> = LongSparseArray<MutableList<HistorySnapshot>>()
        while (_stmt.step()) {
          val _tmpKey: String
          _tmpKey = _stmt.getText(_columnIndexOfSongId)
          if (!_collectionSongs.containsKey(_tmpKey)) {
            _collectionSongs.put(_tmpKey, mutableListOf())
          }
          val _tmpKey_1: Long
          _tmpKey_1 = _stmt.getLong(_columnIndexOfId)
          if (!_collectionSnapshots.containsKey(_tmpKey_1)) {
            _collectionSnapshots.put(_tmpKey_1, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshipsongAscomMetrolistSharedDbEntitiesSong(_connection, _collectionSongs)
        __fetchRelationshiphistorySnapshotAscomMetrolistSharedDbEntitiesHistorySnapshot(_connection, _collectionSnapshots)
        val _result: MutableList<EventWithSong> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: EventWithSong
          val _tmpEvent: Event
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpTimestamp: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfTimestamp)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfTimestamp)
          }
          val _tmp_1: LocalDateTime? = __converters.fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpTimestamp = _tmp_1
          }
          val _tmpPlayTime: Long
          _tmpPlayTime = _stmt.getLong(_columnIndexOfPlayTime)
          val _tmpPlayTimeKnown: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfPlayTimeKnown).toInt()
          _tmpPlayTimeKnown = _tmp_2 != 0
          val _tmpSource: String
          _tmpSource = _stmt.getText(_columnIndexOfSource)
          val _tmpRemoteFeedbackToken: String?
          if (_stmt.isNull(_columnIndexOfRemoteFeedbackToken)) {
            _tmpRemoteFeedbackToken = null
          } else {
            _tmpRemoteFeedbackToken = _stmt.getText(_columnIndexOfRemoteFeedbackToken)
          }
          val _tmpRemoteSynced: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfRemoteSynced).toInt()
          _tmpRemoteSynced = _tmp_3 != 0
          val _tmpRemoteDateLabel: String?
          if (_stmt.isNull(_columnIndexOfRemoteDateLabel)) {
            _tmpRemoteDateLabel = null
          } else {
            _tmpRemoteDateLabel = _stmt.getText(_columnIndexOfRemoteDateLabel)
          }
          val _tmpRemoteAccountKey: String?
          if (_stmt.isNull(_columnIndexOfRemoteAccountKey)) {
            _tmpRemoteAccountKey = null
          } else {
            _tmpRemoteAccountKey = _stmt.getText(_columnIndexOfRemoteAccountKey)
          }
          val _tmpRemoteOrder: Int
          _tmpRemoteOrder = _stmt.getLong(_columnIndexOfRemoteOrder).toInt()
          _tmpEvent = Event(_tmpId,_tmpSongId,_tmpTimestamp,_tmpPlayTime,_tmpPlayTimeKnown,_tmpSource,_tmpRemoteFeedbackToken,_tmpRemoteSynced,_tmpRemoteDateLabel,_tmpRemoteAccountKey,_tmpRemoteOrder)
          val _tmpSongsCollection: MutableList<Song>
          val _tmpKey_2: String
          _tmpKey_2 = _stmt.getText(_columnIndexOfSongId)
          _tmpSongsCollection = _collectionSongs.getValue(_tmpKey_2)
          val _tmpSnapshotsCollection: MutableList<HistorySnapshot>
          val _tmpKey_3: Long
          _tmpKey_3 = _stmt.getLong(_columnIndexOfId)
          _tmpSnapshotsCollection = checkNotNull(_collectionSnapshots.get(_tmpKey_3))
          _item_1 = EventWithSong(_tmpEvent,_tmpSongsCollection,_tmpSnapshotsCollection)
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun eventCount(): Flow<Int> {
    val _sql: String = "SELECT COUNT(*) FROM event"
    return createFlow(__db, false, arrayOf("event")) { _connection ->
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

  public override fun recognitionHistory(): Flow<List<RecognitionHistory>> {
    val _sql: String = "SELECT * FROM recognition_history ORDER BY recognizedAt DESC"
    return createFlow(__db, true, arrayOf("recognition_history")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTrackId: Int = getColumnIndexOrThrow(_stmt, "trackId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfArtist: Int = getColumnIndexOrThrow(_stmt, "artist")
        val _columnIndexOfAlbum: Int = getColumnIndexOrThrow(_stmt, "album")
        val _columnIndexOfCoverArtUrl: Int = getColumnIndexOrThrow(_stmt, "coverArtUrl")
        val _columnIndexOfCoverArtHqUrl: Int = getColumnIndexOrThrow(_stmt, "coverArtHqUrl")
        val _columnIndexOfGenre: Int = getColumnIndexOrThrow(_stmt, "genre")
        val _columnIndexOfReleaseDate: Int = getColumnIndexOrThrow(_stmt, "releaseDate")
        val _columnIndexOfLabel: Int = getColumnIndexOrThrow(_stmt, "label")
        val _columnIndexOfShazamUrl: Int = getColumnIndexOrThrow(_stmt, "shazamUrl")
        val _columnIndexOfAppleMusicUrl: Int = getColumnIndexOrThrow(_stmt, "appleMusicUrl")
        val _columnIndexOfSpotifyUrl: Int = getColumnIndexOrThrow(_stmt, "spotifyUrl")
        val _columnIndexOfIsrc: Int = getColumnIndexOrThrow(_stmt, "isrc")
        val _columnIndexOfYoutubeVideoId: Int = getColumnIndexOrThrow(_stmt, "youtubeVideoId")
        val _columnIndexOfRecognizedAt: Int = getColumnIndexOrThrow(_stmt, "recognizedAt")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _result: MutableList<RecognitionHistory> = mutableListOf()
        while (_stmt.step()) {
          val _item: RecognitionHistory
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTrackId: String
          _tmpTrackId = _stmt.getText(_columnIndexOfTrackId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpArtist: String
          _tmpArtist = _stmt.getText(_columnIndexOfArtist)
          val _tmpAlbum: String?
          if (_stmt.isNull(_columnIndexOfAlbum)) {
            _tmpAlbum = null
          } else {
            _tmpAlbum = _stmt.getText(_columnIndexOfAlbum)
          }
          val _tmpCoverArtUrl: String?
          if (_stmt.isNull(_columnIndexOfCoverArtUrl)) {
            _tmpCoverArtUrl = null
          } else {
            _tmpCoverArtUrl = _stmt.getText(_columnIndexOfCoverArtUrl)
          }
          val _tmpCoverArtHqUrl: String?
          if (_stmt.isNull(_columnIndexOfCoverArtHqUrl)) {
            _tmpCoverArtHqUrl = null
          } else {
            _tmpCoverArtHqUrl = _stmt.getText(_columnIndexOfCoverArtHqUrl)
          }
          val _tmpGenre: String?
          if (_stmt.isNull(_columnIndexOfGenre)) {
            _tmpGenre = null
          } else {
            _tmpGenre = _stmt.getText(_columnIndexOfGenre)
          }
          val _tmpReleaseDate: String?
          if (_stmt.isNull(_columnIndexOfReleaseDate)) {
            _tmpReleaseDate = null
          } else {
            _tmpReleaseDate = _stmt.getText(_columnIndexOfReleaseDate)
          }
          val _tmpLabel: String?
          if (_stmt.isNull(_columnIndexOfLabel)) {
            _tmpLabel = null
          } else {
            _tmpLabel = _stmt.getText(_columnIndexOfLabel)
          }
          val _tmpShazamUrl: String?
          if (_stmt.isNull(_columnIndexOfShazamUrl)) {
            _tmpShazamUrl = null
          } else {
            _tmpShazamUrl = _stmt.getText(_columnIndexOfShazamUrl)
          }
          val _tmpAppleMusicUrl: String?
          if (_stmt.isNull(_columnIndexOfAppleMusicUrl)) {
            _tmpAppleMusicUrl = null
          } else {
            _tmpAppleMusicUrl = _stmt.getText(_columnIndexOfAppleMusicUrl)
          }
          val _tmpSpotifyUrl: String?
          if (_stmt.isNull(_columnIndexOfSpotifyUrl)) {
            _tmpSpotifyUrl = null
          } else {
            _tmpSpotifyUrl = _stmt.getText(_columnIndexOfSpotifyUrl)
          }
          val _tmpIsrc: String?
          if (_stmt.isNull(_columnIndexOfIsrc)) {
            _tmpIsrc = null
          } else {
            _tmpIsrc = _stmt.getText(_columnIndexOfIsrc)
          }
          val _tmpYoutubeVideoId: String?
          if (_stmt.isNull(_columnIndexOfYoutubeVideoId)) {
            _tmpYoutubeVideoId = null
          } else {
            _tmpYoutubeVideoId = _stmt.getText(_columnIndexOfYoutubeVideoId)
          }
          val _tmpRecognizedAt: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfRecognizedAt)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfRecognizedAt)
          }
          val _tmp_1: LocalDateTime? = __converters.fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpRecognizedAt = _tmp_1
          }
          val _tmpLiked: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_2 != 0
          _item = RecognitionHistory(_tmpId,_tmpTrackId,_tmpTitle,_tmpArtist,_tmpAlbum,_tmpCoverArtUrl,_tmpCoverArtHqUrl,_tmpGenre,_tmpReleaseDate,_tmpLabel,_tmpShazamUrl,_tmpAppleMusicUrl,_tmpSpotifyUrl,_tmpIsrc,_tmpYoutubeVideoId,_tmpRecognizedAt,_tmpLiked)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun searchRecognitionHistory(query: String): Flow<List<RecognitionHistory>> {
    val _sql: String = """
        |
        |        SELECT * FROM recognition_history
        |        WHERE instr(lower(title), lower(?)) > 0 OR instr(lower(artist), lower(?)) > 0
        |        ORDER BY recognizedAt DESC
        |        
        """.trimMargin()
    return createFlow(__db, true, arrayOf("recognition_history")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, query)
        _argIndex = 2
        _stmt.bindText(_argIndex, query)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTrackId: Int = getColumnIndexOrThrow(_stmt, "trackId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfArtist: Int = getColumnIndexOrThrow(_stmt, "artist")
        val _columnIndexOfAlbum: Int = getColumnIndexOrThrow(_stmt, "album")
        val _columnIndexOfCoverArtUrl: Int = getColumnIndexOrThrow(_stmt, "coverArtUrl")
        val _columnIndexOfCoverArtHqUrl: Int = getColumnIndexOrThrow(_stmt, "coverArtHqUrl")
        val _columnIndexOfGenre: Int = getColumnIndexOrThrow(_stmt, "genre")
        val _columnIndexOfReleaseDate: Int = getColumnIndexOrThrow(_stmt, "releaseDate")
        val _columnIndexOfLabel: Int = getColumnIndexOrThrow(_stmt, "label")
        val _columnIndexOfShazamUrl: Int = getColumnIndexOrThrow(_stmt, "shazamUrl")
        val _columnIndexOfAppleMusicUrl: Int = getColumnIndexOrThrow(_stmt, "appleMusicUrl")
        val _columnIndexOfSpotifyUrl: Int = getColumnIndexOrThrow(_stmt, "spotifyUrl")
        val _columnIndexOfIsrc: Int = getColumnIndexOrThrow(_stmt, "isrc")
        val _columnIndexOfYoutubeVideoId: Int = getColumnIndexOrThrow(_stmt, "youtubeVideoId")
        val _columnIndexOfRecognizedAt: Int = getColumnIndexOrThrow(_stmt, "recognizedAt")
        val _columnIndexOfLiked: Int = getColumnIndexOrThrow(_stmt, "liked")
        val _result: MutableList<RecognitionHistory> = mutableListOf()
        while (_stmt.step()) {
          val _item: RecognitionHistory
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTrackId: String
          _tmpTrackId = _stmt.getText(_columnIndexOfTrackId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpArtist: String
          _tmpArtist = _stmt.getText(_columnIndexOfArtist)
          val _tmpAlbum: String?
          if (_stmt.isNull(_columnIndexOfAlbum)) {
            _tmpAlbum = null
          } else {
            _tmpAlbum = _stmt.getText(_columnIndexOfAlbum)
          }
          val _tmpCoverArtUrl: String?
          if (_stmt.isNull(_columnIndexOfCoverArtUrl)) {
            _tmpCoverArtUrl = null
          } else {
            _tmpCoverArtUrl = _stmt.getText(_columnIndexOfCoverArtUrl)
          }
          val _tmpCoverArtHqUrl: String?
          if (_stmt.isNull(_columnIndexOfCoverArtHqUrl)) {
            _tmpCoverArtHqUrl = null
          } else {
            _tmpCoverArtHqUrl = _stmt.getText(_columnIndexOfCoverArtHqUrl)
          }
          val _tmpGenre: String?
          if (_stmt.isNull(_columnIndexOfGenre)) {
            _tmpGenre = null
          } else {
            _tmpGenre = _stmt.getText(_columnIndexOfGenre)
          }
          val _tmpReleaseDate: String?
          if (_stmt.isNull(_columnIndexOfReleaseDate)) {
            _tmpReleaseDate = null
          } else {
            _tmpReleaseDate = _stmt.getText(_columnIndexOfReleaseDate)
          }
          val _tmpLabel: String?
          if (_stmt.isNull(_columnIndexOfLabel)) {
            _tmpLabel = null
          } else {
            _tmpLabel = _stmt.getText(_columnIndexOfLabel)
          }
          val _tmpShazamUrl: String?
          if (_stmt.isNull(_columnIndexOfShazamUrl)) {
            _tmpShazamUrl = null
          } else {
            _tmpShazamUrl = _stmt.getText(_columnIndexOfShazamUrl)
          }
          val _tmpAppleMusicUrl: String?
          if (_stmt.isNull(_columnIndexOfAppleMusicUrl)) {
            _tmpAppleMusicUrl = null
          } else {
            _tmpAppleMusicUrl = _stmt.getText(_columnIndexOfAppleMusicUrl)
          }
          val _tmpSpotifyUrl: String?
          if (_stmt.isNull(_columnIndexOfSpotifyUrl)) {
            _tmpSpotifyUrl = null
          } else {
            _tmpSpotifyUrl = _stmt.getText(_columnIndexOfSpotifyUrl)
          }
          val _tmpIsrc: String?
          if (_stmt.isNull(_columnIndexOfIsrc)) {
            _tmpIsrc = null
          } else {
            _tmpIsrc = _stmt.getText(_columnIndexOfIsrc)
          }
          val _tmpYoutubeVideoId: String?
          if (_stmt.isNull(_columnIndexOfYoutubeVideoId)) {
            _tmpYoutubeVideoId = null
          } else {
            _tmpYoutubeVideoId = _stmt.getText(_columnIndexOfYoutubeVideoId)
          }
          val _tmpRecognizedAt: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfRecognizedAt)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfRecognizedAt)
          }
          val _tmp_1: LocalDateTime? = __converters.fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpRecognizedAt = _tmp_1
          }
          val _tmpLiked: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_2 != 0
          _item = RecognitionHistory(_tmpId,_tmpTrackId,_tmpTitle,_tmpArtist,_tmpAlbum,_tmpCoverArtUrl,_tmpCoverArtHqUrl,_tmpGenre,_tmpReleaseDate,_tmpLabel,_tmpShazamUrl,_tmpAppleMusicUrl,_tmpSpotifyUrl,_tmpIsrc,_tmpYoutubeVideoId,_tmpRecognizedAt,_tmpLiked)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historyProvenance(source: String, id: Long): HistoryProvenance? {
    val _sql: String = "SELECT * FROM history_provenance WHERE source = ? AND legacyId = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, source)
        _argIndex = 2
        _stmt.bindLong(_argIndex, id)
        val _columnIndexOfSource: Int = getColumnIndexOrThrow(_stmt, "source")
        val _columnIndexOfLegacyId: Int = getColumnIndexOrThrow(_stmt, "legacyId")
        val _columnIndexOfSongId: Int = getColumnIndexOrThrow(_stmt, "songId")
        val _columnIndexOfPlayedAt: Int = getColumnIndexOrThrow(_stmt, "playedAt")
        val _columnIndexOfRemoteFeedbackToken: Int = getColumnIndexOrThrow(_stmt, "remoteFeedbackToken")
        val _columnIndexOfEventId: Int = getColumnIndexOrThrow(_stmt, "eventId")
        val _result: HistoryProvenance?
        if (_stmt.step()) {
          val _tmpSource: String
          _tmpSource = _stmt.getText(_columnIndexOfSource)
          val _tmpLegacyId: Long
          _tmpLegacyId = _stmt.getLong(_columnIndexOfLegacyId)
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpPlayedAt: Long
          _tmpPlayedAt = _stmt.getLong(_columnIndexOfPlayedAt)
          val _tmpRemoteFeedbackToken: String?
          if (_stmt.isNull(_columnIndexOfRemoteFeedbackToken)) {
            _tmpRemoteFeedbackToken = null
          } else {
            _tmpRemoteFeedbackToken = _stmt.getText(_columnIndexOfRemoteFeedbackToken)
          }
          val _tmpEventId: Long?
          if (_stmt.isNull(_columnIndexOfEventId)) {
            _tmpEventId = null
          } else {
            _tmpEventId = _stmt.getLong(_columnIndexOfEventId)
          }
          _result = HistoryProvenance(_tmpSource,_tmpLegacyId,_tmpSongId,_tmpPlayedAt,_tmpRemoteFeedbackToken,_tmpEventId)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun copiedHistoryProvenance(
    source: String,
    id: Long,
    songId: String,
    playedAt: Long,
    token: String?,
  ): HistoryProvenance? {
    val _sql: String = "SELECT * FROM history_provenance WHERE source != ? AND legacyId = ? AND songId = ? AND remoteFeedbackToken IS ? AND (playedAt = ? OR (? IS NOT NULL AND ? != '')) LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, source)
        _argIndex = 2
        _stmt.bindLong(_argIndex, id)
        _argIndex = 3
        _stmt.bindText(_argIndex, songId)
        _argIndex = 4
        if (token == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, token)
        }
        _argIndex = 5
        _stmt.bindLong(_argIndex, playedAt)
        _argIndex = 6
        if (token == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, token)
        }
        _argIndex = 7
        if (token == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, token)
        }
        val _columnIndexOfSource: Int = getColumnIndexOrThrow(_stmt, "source")
        val _columnIndexOfLegacyId: Int = getColumnIndexOrThrow(_stmt, "legacyId")
        val _columnIndexOfSongId: Int = getColumnIndexOrThrow(_stmt, "songId")
        val _columnIndexOfPlayedAt: Int = getColumnIndexOrThrow(_stmt, "playedAt")
        val _columnIndexOfRemoteFeedbackToken: Int = getColumnIndexOrThrow(_stmt, "remoteFeedbackToken")
        val _columnIndexOfEventId: Int = getColumnIndexOrThrow(_stmt, "eventId")
        val _result: HistoryProvenance?
        if (_stmt.step()) {
          val _tmpSource: String
          _tmpSource = _stmt.getText(_columnIndexOfSource)
          val _tmpLegacyId: Long
          _tmpLegacyId = _stmt.getLong(_columnIndexOfLegacyId)
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpPlayedAt: Long
          _tmpPlayedAt = _stmt.getLong(_columnIndexOfPlayedAt)
          val _tmpRemoteFeedbackToken: String?
          if (_stmt.isNull(_columnIndexOfRemoteFeedbackToken)) {
            _tmpRemoteFeedbackToken = null
          } else {
            _tmpRemoteFeedbackToken = _stmt.getText(_columnIndexOfRemoteFeedbackToken)
          }
          val _tmpEventId: Long?
          if (_stmt.isNull(_columnIndexOfEventId)) {
            _tmpEventId = null
          } else {
            _tmpEventId = _stmt.getLong(_columnIndexOfEventId)
          }
          _result = HistoryProvenance(_tmpSource,_tmpLegacyId,_tmpSongId,_tmpPlayedAt,_tmpRemoteFeedbackToken,_tmpEventId)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historyTokens(ids: List<Long>): List<String> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT COALESCE(h.remoteFeedbackToken, e.remoteFeedbackToken) FROM event e LEFT JOIN history_snapshot h ON h.eventId = e.id WHERE e.id IN (")
    val _inputSize: Int = ids.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(") AND COALESCE(h.remoteFeedbackToken, e.remoteFeedbackToken) IS NOT NULL")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: Long in ids) {
          _stmt.bindLong(_argIndex, _item)
          _argIndex++
        }
        val _result: MutableList<String> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: String
          val _tmp: String
          _tmp = _stmt.getText(0)
          _item_1 = _tmp
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun eventIdForToken(token: String): Long? {
    val _sql: String = "SELECT id FROM event WHERE remoteFeedbackToken = ? LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, token)
        val _result: Long?
        if (_stmt.step()) {
          if (_stmt.isNull(0)) {
            _result = null
          } else {
            _result = _stmt.getLong(0)
          }
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun snapshotEventIdForToken(token: String): Long? {
    val _sql: String = "SELECT eventId FROM history_snapshot WHERE remoteFeedbackToken = ? LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, token)
        val _result: Long?
        if (_stmt.step()) {
          if (_stmt.isNull(0)) {
            _result = null
          } else {
            _result = _stmt.getLong(0)
          }
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historyImportEnabled(): Boolean? {
    val _sql: String = "SELECT enabled FROM history_import_policy WHERE id = 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: Boolean?
        if (_stmt.step()) {
          val _tmp: Int?
          if (_stmt.isNull(0)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(0).toInt()
          }
          _result = _tmp?.let { it != 0 }
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historyRows(): List<HistoryRow> {
    val _sql: String = "SELECT e.*, s.title AS title, s.albumName AS album, s.duration AS duration, s.thumbnailUrl AS thumbnailUrl, (SELECT GROUP_CONCAT(a.name, ', ') FROM song_artist_map m JOIN artist a ON a.id = m.artistId WHERE m.songId = e.songId ORDER BY m.position) AS artists, h.eventId AS snapshotEventId, h.title AS snapshotTitle, h.artists AS snapshotArtists, h.album AS snapshotAlbum, h.duration AS snapshotDuration, h.thumbnailUrl AS snapshotThumbnailUrl, h.remoteFeedbackToken AS snapshotToken, h.artistNamesJson AS snapshotArtistNamesJson, h.albumId AS snapshotAlbumId, s.albumId AS catalogAlbumId FROM event e JOIN song s ON s.id = e.songId LEFT JOIN history_snapshot h ON h.eventId = e.id ORDER BY e.timestamp DESC, e.remoteOrder DESC, e.id DESC"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfSongId: Int = getColumnIndexOrThrow(_stmt, "songId")
        val _columnIndexOfTimestamp: Int = getColumnIndexOrThrow(_stmt, "timestamp")
        val _columnIndexOfPlayTime: Int = getColumnIndexOrThrow(_stmt, "playTime")
        val _columnIndexOfPlayTimeKnown: Int = getColumnIndexOrThrow(_stmt, "playTimeKnown")
        val _columnIndexOfSource: Int = getColumnIndexOrThrow(_stmt, "source")
        val _columnIndexOfRemoteFeedbackToken: Int = getColumnIndexOrThrow(_stmt, "remoteFeedbackToken")
        val _columnIndexOfRemoteSynced: Int = getColumnIndexOrThrow(_stmt, "remoteSynced")
        val _columnIndexOfRemoteDateLabel: Int = getColumnIndexOrThrow(_stmt, "remoteDateLabel")
        val _columnIndexOfRemoteAccountKey: Int = getColumnIndexOrThrow(_stmt, "remoteAccountKey")
        val _columnIndexOfRemoteOrder: Int = getColumnIndexOrThrow(_stmt, "remoteOrder")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfAlbum: Int = getColumnIndexOrThrow(_stmt, "album")
        val _columnIndexOfDuration: Int = getColumnIndexOrThrow(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfArtists: Int = getColumnIndexOrThrow(_stmt, "artists")
        val _columnIndexOfSnapshotEventId: Int = getColumnIndexOrThrow(_stmt, "snapshotEventId")
        val _columnIndexOfSnapshotTitle: Int = getColumnIndexOrThrow(_stmt, "snapshotTitle")
        val _columnIndexOfSnapshotArtists: Int = getColumnIndexOrThrow(_stmt, "snapshotArtists")
        val _columnIndexOfSnapshotAlbum: Int = getColumnIndexOrThrow(_stmt, "snapshotAlbum")
        val _columnIndexOfSnapshotDuration: Int = getColumnIndexOrThrow(_stmt, "snapshotDuration")
        val _columnIndexOfSnapshotThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "snapshotThumbnailUrl")
        val _columnIndexOfSnapshotToken: Int = getColumnIndexOrThrow(_stmt, "snapshotToken")
        val _columnIndexOfSnapshotArtistNamesJson: Int = getColumnIndexOrThrow(_stmt, "snapshotArtistNamesJson")
        val _columnIndexOfSnapshotAlbumId: Int = getColumnIndexOrThrow(_stmt, "snapshotAlbumId")
        val _columnIndexOfCatalogAlbumId: Int = getColumnIndexOrThrow(_stmt, "catalogAlbumId")
        val _result: MutableList<HistoryRow> = mutableListOf()
        while (_stmt.step()) {
          val _item: HistoryRow
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpAlbum: String?
          if (_stmt.isNull(_columnIndexOfAlbum)) {
            _tmpAlbum = null
          } else {
            _tmpAlbum = _stmt.getText(_columnIndexOfAlbum)
          }
          val _tmpDuration: Long?
          if (_stmt.isNull(_columnIndexOfDuration)) {
            _tmpDuration = null
          } else {
            _tmpDuration = _stmt.getLong(_columnIndexOfDuration)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpArtists: String?
          if (_stmt.isNull(_columnIndexOfArtists)) {
            _tmpArtists = null
          } else {
            _tmpArtists = _stmt.getText(_columnIndexOfArtists)
          }
          val _tmpSnapshotEventId: Long?
          if (_stmt.isNull(_columnIndexOfSnapshotEventId)) {
            _tmpSnapshotEventId = null
          } else {
            _tmpSnapshotEventId = _stmt.getLong(_columnIndexOfSnapshotEventId)
          }
          val _tmpSnapshotTitle: String?
          if (_stmt.isNull(_columnIndexOfSnapshotTitle)) {
            _tmpSnapshotTitle = null
          } else {
            _tmpSnapshotTitle = _stmt.getText(_columnIndexOfSnapshotTitle)
          }
          val _tmpSnapshotArtists: String?
          if (_stmt.isNull(_columnIndexOfSnapshotArtists)) {
            _tmpSnapshotArtists = null
          } else {
            _tmpSnapshotArtists = _stmt.getText(_columnIndexOfSnapshotArtists)
          }
          val _tmpSnapshotAlbum: String?
          if (_stmt.isNull(_columnIndexOfSnapshotAlbum)) {
            _tmpSnapshotAlbum = null
          } else {
            _tmpSnapshotAlbum = _stmt.getText(_columnIndexOfSnapshotAlbum)
          }
          val _tmpSnapshotDuration: Long?
          if (_stmt.isNull(_columnIndexOfSnapshotDuration)) {
            _tmpSnapshotDuration = null
          } else {
            _tmpSnapshotDuration = _stmt.getLong(_columnIndexOfSnapshotDuration)
          }
          val _tmpSnapshotThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfSnapshotThumbnailUrl)) {
            _tmpSnapshotThumbnailUrl = null
          } else {
            _tmpSnapshotThumbnailUrl = _stmt.getText(_columnIndexOfSnapshotThumbnailUrl)
          }
          val _tmpSnapshotToken: String?
          if (_stmt.isNull(_columnIndexOfSnapshotToken)) {
            _tmpSnapshotToken = null
          } else {
            _tmpSnapshotToken = _stmt.getText(_columnIndexOfSnapshotToken)
          }
          val _tmpSnapshotArtistNamesJson: String?
          if (_stmt.isNull(_columnIndexOfSnapshotArtistNamesJson)) {
            _tmpSnapshotArtistNamesJson = null
          } else {
            _tmpSnapshotArtistNamesJson = _stmt.getText(_columnIndexOfSnapshotArtistNamesJson)
          }
          val _tmpSnapshotAlbumId: String?
          if (_stmt.isNull(_columnIndexOfSnapshotAlbumId)) {
            _tmpSnapshotAlbumId = null
          } else {
            _tmpSnapshotAlbumId = _stmt.getText(_columnIndexOfSnapshotAlbumId)
          }
          val _tmpCatalogAlbumId: String?
          if (_stmt.isNull(_columnIndexOfCatalogAlbumId)) {
            _tmpCatalogAlbumId = null
          } else {
            _tmpCatalogAlbumId = _stmt.getText(_columnIndexOfCatalogAlbumId)
          }
          val _tmpEvent: Event
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpTimestamp: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfTimestamp)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfTimestamp)
          }
          val _tmp_1: LocalDateTime? = __converters.fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpTimestamp = _tmp_1
          }
          val _tmpPlayTime: Long
          _tmpPlayTime = _stmt.getLong(_columnIndexOfPlayTime)
          val _tmpPlayTimeKnown: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfPlayTimeKnown).toInt()
          _tmpPlayTimeKnown = _tmp_2 != 0
          val _tmpSource: String
          _tmpSource = _stmt.getText(_columnIndexOfSource)
          val _tmpRemoteFeedbackToken: String?
          if (_stmt.isNull(_columnIndexOfRemoteFeedbackToken)) {
            _tmpRemoteFeedbackToken = null
          } else {
            _tmpRemoteFeedbackToken = _stmt.getText(_columnIndexOfRemoteFeedbackToken)
          }
          val _tmpRemoteSynced: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfRemoteSynced).toInt()
          _tmpRemoteSynced = _tmp_3 != 0
          val _tmpRemoteDateLabel: String?
          if (_stmt.isNull(_columnIndexOfRemoteDateLabel)) {
            _tmpRemoteDateLabel = null
          } else {
            _tmpRemoteDateLabel = _stmt.getText(_columnIndexOfRemoteDateLabel)
          }
          val _tmpRemoteAccountKey: String?
          if (_stmt.isNull(_columnIndexOfRemoteAccountKey)) {
            _tmpRemoteAccountKey = null
          } else {
            _tmpRemoteAccountKey = _stmt.getText(_columnIndexOfRemoteAccountKey)
          }
          val _tmpRemoteOrder: Int
          _tmpRemoteOrder = _stmt.getLong(_columnIndexOfRemoteOrder).toInt()
          _tmpEvent = Event(_tmpId,_tmpSongId,_tmpTimestamp,_tmpPlayTime,_tmpPlayTimeKnown,_tmpSource,_tmpRemoteFeedbackToken,_tmpRemoteSynced,_tmpRemoteDateLabel,_tmpRemoteAccountKey,_tmpRemoteOrder)
          _item = HistoryRow(_tmpEvent,_tmpTitle,_tmpArtists,_tmpAlbum,_tmpDuration,_tmpThumbnailUrl,_tmpSnapshotEventId,_tmpSnapshotTitle,_tmpSnapshotArtists,_tmpSnapshotAlbum,_tmpSnapshotDuration,_tmpSnapshotThumbnailUrl,_tmpSnapshotToken,_tmpSnapshotArtistNamesJson,_tmpSnapshotAlbumId,_tmpCatalogAlbumId)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historySongId(id: Long): String? {
    val _sql: String = "SELECT songId FROM event WHERE id = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id)
        val _result: String?
        if (_stmt.step()) {
          if (_stmt.isNull(0)) {
            _result = null
          } else {
            _result = _stmt.getText(0)
          }
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun format(id: String?): Flow<FormatEntity?> {
    val _sql: String = "SELECT * FROM format WHERE id = ?"
    return createFlow(__db, true, arrayOf("format")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        if (id == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, id)
        }
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfItag: Int = getColumnIndexOrThrow(_stmt, "itag")
        val _columnIndexOfMimeType: Int = getColumnIndexOrThrow(_stmt, "mimeType")
        val _columnIndexOfCodecs: Int = getColumnIndexOrThrow(_stmt, "codecs")
        val _columnIndexOfBitrate: Int = getColumnIndexOrThrow(_stmt, "bitrate")
        val _columnIndexOfSampleRate: Int = getColumnIndexOrThrow(_stmt, "sampleRate")
        val _columnIndexOfContentLength: Int = getColumnIndexOrThrow(_stmt, "contentLength")
        val _columnIndexOfLoudnessDb: Int = getColumnIndexOrThrow(_stmt, "loudnessDb")
        val _columnIndexOfPerceptualLoudnessDb: Int = getColumnIndexOrThrow(_stmt, "perceptualLoudnessDb")
        val _columnIndexOfPlaybackUrl: Int = getColumnIndexOrThrow(_stmt, "playbackUrl")
        val _result: FormatEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpItag: Int
          _tmpItag = _stmt.getLong(_columnIndexOfItag).toInt()
          val _tmpMimeType: String
          _tmpMimeType = _stmt.getText(_columnIndexOfMimeType)
          val _tmpCodecs: String
          _tmpCodecs = _stmt.getText(_columnIndexOfCodecs)
          val _tmpBitrate: Int
          _tmpBitrate = _stmt.getLong(_columnIndexOfBitrate).toInt()
          val _tmpSampleRate: Int?
          if (_stmt.isNull(_columnIndexOfSampleRate)) {
            _tmpSampleRate = null
          } else {
            _tmpSampleRate = _stmt.getLong(_columnIndexOfSampleRate).toInt()
          }
          val _tmpContentLength: Long
          _tmpContentLength = _stmt.getLong(_columnIndexOfContentLength)
          val _tmpLoudnessDb: Double?
          if (_stmt.isNull(_columnIndexOfLoudnessDb)) {
            _tmpLoudnessDb = null
          } else {
            _tmpLoudnessDb = _stmt.getDouble(_columnIndexOfLoudnessDb)
          }
          val _tmpPerceptualLoudnessDb: Double?
          if (_stmt.isNull(_columnIndexOfPerceptualLoudnessDb)) {
            _tmpPerceptualLoudnessDb = null
          } else {
            _tmpPerceptualLoudnessDb = _stmt.getDouble(_columnIndexOfPerceptualLoudnessDb)
          }
          val _tmpPlaybackUrl: String?
          if (_stmt.isNull(_columnIndexOfPlaybackUrl)) {
            _tmpPlaybackUrl = null
          } else {
            _tmpPlaybackUrl = _stmt.getText(_columnIndexOfPlaybackUrl)
          }
          _result = FormatEntity(_tmpId,_tmpItag,_tmpMimeType,_tmpCodecs,_tmpBitrate,_tmpSampleRate,_tmpContentLength,_tmpLoudnessDb,_tmpPerceptualLoudnessDb,_tmpPlaybackUrl)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun lyrics(id: String?): Flow<LyricsEntity?> {
    val _sql: String = "SELECT * FROM lyrics WHERE id = ?"
    return createFlow(__db, true, arrayOf("lyrics")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        if (id == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, id)
        }
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfLyrics: Int = getColumnIndexOrThrow(_stmt, "lyrics")
        val _columnIndexOfProvider: Int = getColumnIndexOrThrow(_stmt, "provider")
        val _columnIndexOfTranslatedLyrics: Int = getColumnIndexOrThrow(_stmt, "translatedLyrics")
        val _columnIndexOfTranslationLanguage: Int = getColumnIndexOrThrow(_stmt, "translationLanguage")
        val _columnIndexOfTranslationMode: Int = getColumnIndexOrThrow(_stmt, "translationMode")
        val _columnIndexOfTranslationSourceHash: Int = getColumnIndexOrThrow(_stmt, "translationSourceHash")
        val _columnIndexOfTranslationConfigKey: Int = getColumnIndexOrThrow(_stmt, "translationConfigKey")
        val _columnIndexOfTranslationNotNeeded: Int = getColumnIndexOrThrow(_stmt, "translationNotNeeded")
        val _columnIndexOfOffsetMs: Int = getColumnIndexOrThrow(_stmt, "offsetMs")
        val _columnIndexOfIsUserSelected: Int = getColumnIndexOrThrow(_stmt, "isUserSelected")
        val _columnIndexOfIsLegacyProtected: Int = getColumnIndexOrThrow(_stmt, "isLegacyProtected")
        val _columnIndexOfUserLyrics: Int = getColumnIndexOrThrow(_stmt, "userLyrics")
        val _columnIndexOfUserLyricsDraft: Int = getColumnIndexOrThrow(_stmt, "userLyricsDraft")
        val _columnIndexOfStashedUserLyrics: Int = getColumnIndexOrThrow(_stmt, "stashedUserLyrics")
        val _columnIndexOfStashedUserLyricsDraft: Int = getColumnIndexOrThrow(_stmt, "stashedUserLyricsDraft")
        val _columnIndexOfMissLookupKey: Int = getColumnIndexOrThrow(_stmt, "missLookupKey")
        val _columnIndexOfMissExpiresAt: Int = getColumnIndexOrThrow(_stmt, "missExpiresAt")
        val _result: LyricsEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpLyrics: String
          _tmpLyrics = _stmt.getText(_columnIndexOfLyrics)
          val _tmpProvider: String
          _tmpProvider = _stmt.getText(_columnIndexOfProvider)
          val _tmpTranslatedLyrics: String
          _tmpTranslatedLyrics = _stmt.getText(_columnIndexOfTranslatedLyrics)
          val _tmpTranslationLanguage: String
          _tmpTranslationLanguage = _stmt.getText(_columnIndexOfTranslationLanguage)
          val _tmpTranslationMode: String
          _tmpTranslationMode = _stmt.getText(_columnIndexOfTranslationMode)
          val _tmpTranslationSourceHash: String
          _tmpTranslationSourceHash = _stmt.getText(_columnIndexOfTranslationSourceHash)
          val _tmpTranslationConfigKey: String
          _tmpTranslationConfigKey = _stmt.getText(_columnIndexOfTranslationConfigKey)
          val _tmpTranslationNotNeeded: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfTranslationNotNeeded).toInt()
          _tmpTranslationNotNeeded = _tmp != 0
          val _tmpOffsetMs: Int
          _tmpOffsetMs = _stmt.getLong(_columnIndexOfOffsetMs).toInt()
          val _tmpIsUserSelected: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfIsUserSelected).toInt()
          _tmpIsUserSelected = _tmp_1 != 0
          val _tmpIsLegacyProtected: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsLegacyProtected).toInt()
          _tmpIsLegacyProtected = _tmp_2 != 0
          val _tmpUserLyrics: String?
          if (_stmt.isNull(_columnIndexOfUserLyrics)) {
            _tmpUserLyrics = null
          } else {
            _tmpUserLyrics = _stmt.getText(_columnIndexOfUserLyrics)
          }
          val _tmpUserLyricsDraft: String?
          if (_stmt.isNull(_columnIndexOfUserLyricsDraft)) {
            _tmpUserLyricsDraft = null
          } else {
            _tmpUserLyricsDraft = _stmt.getText(_columnIndexOfUserLyricsDraft)
          }
          val _tmpStashedUserLyrics: String?
          if (_stmt.isNull(_columnIndexOfStashedUserLyrics)) {
            _tmpStashedUserLyrics = null
          } else {
            _tmpStashedUserLyrics = _stmt.getText(_columnIndexOfStashedUserLyrics)
          }
          val _tmpStashedUserLyricsDraft: String?
          if (_stmt.isNull(_columnIndexOfStashedUserLyricsDraft)) {
            _tmpStashedUserLyricsDraft = null
          } else {
            _tmpStashedUserLyricsDraft = _stmt.getText(_columnIndexOfStashedUserLyricsDraft)
          }
          val _tmpMissLookupKey: String?
          if (_stmt.isNull(_columnIndexOfMissLookupKey)) {
            _tmpMissLookupKey = null
          } else {
            _tmpMissLookupKey = _stmt.getText(_columnIndexOfMissLookupKey)
          }
          val _tmpMissExpiresAt: Long?
          if (_stmt.isNull(_columnIndexOfMissExpiresAt)) {
            _tmpMissExpiresAt = null
          } else {
            _tmpMissExpiresAt = _stmt.getLong(_columnIndexOfMissExpiresAt)
          }
          _result = LyricsEntity(_tmpId,_tmpLyrics,_tmpProvider,_tmpTranslatedLyrics,_tmpTranslationLanguage,_tmpTranslationMode,_tmpTranslationSourceHash,_tmpTranslationConfigKey,_tmpTranslationNotNeeded,_tmpOffsetMs,_tmpIsUserSelected,_tmpIsLegacyProtected,_tmpUserLyrics,_tmpUserLyricsDraft,_tmpStashedUserLyrics,_tmpStashedUserLyricsDraft,_tmpMissLookupKey,_tmpMissExpiresAt)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun cachedLyrics(id: String): LyricsEntity? {
    val _sql: String = "SELECT * FROM lyrics WHERE id = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfLyrics: Int = getColumnIndexOrThrow(_stmt, "lyrics")
        val _columnIndexOfProvider: Int = getColumnIndexOrThrow(_stmt, "provider")
        val _columnIndexOfTranslatedLyrics: Int = getColumnIndexOrThrow(_stmt, "translatedLyrics")
        val _columnIndexOfTranslationLanguage: Int = getColumnIndexOrThrow(_stmt, "translationLanguage")
        val _columnIndexOfTranslationMode: Int = getColumnIndexOrThrow(_stmt, "translationMode")
        val _columnIndexOfTranslationSourceHash: Int = getColumnIndexOrThrow(_stmt, "translationSourceHash")
        val _columnIndexOfTranslationConfigKey: Int = getColumnIndexOrThrow(_stmt, "translationConfigKey")
        val _columnIndexOfTranslationNotNeeded: Int = getColumnIndexOrThrow(_stmt, "translationNotNeeded")
        val _columnIndexOfOffsetMs: Int = getColumnIndexOrThrow(_stmt, "offsetMs")
        val _columnIndexOfIsUserSelected: Int = getColumnIndexOrThrow(_stmt, "isUserSelected")
        val _columnIndexOfIsLegacyProtected: Int = getColumnIndexOrThrow(_stmt, "isLegacyProtected")
        val _columnIndexOfUserLyrics: Int = getColumnIndexOrThrow(_stmt, "userLyrics")
        val _columnIndexOfUserLyricsDraft: Int = getColumnIndexOrThrow(_stmt, "userLyricsDraft")
        val _columnIndexOfStashedUserLyrics: Int = getColumnIndexOrThrow(_stmt, "stashedUserLyrics")
        val _columnIndexOfStashedUserLyricsDraft: Int = getColumnIndexOrThrow(_stmt, "stashedUserLyricsDraft")
        val _columnIndexOfMissLookupKey: Int = getColumnIndexOrThrow(_stmt, "missLookupKey")
        val _columnIndexOfMissExpiresAt: Int = getColumnIndexOrThrow(_stmt, "missExpiresAt")
        val _result: LyricsEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpLyrics: String
          _tmpLyrics = _stmt.getText(_columnIndexOfLyrics)
          val _tmpProvider: String
          _tmpProvider = _stmt.getText(_columnIndexOfProvider)
          val _tmpTranslatedLyrics: String
          _tmpTranslatedLyrics = _stmt.getText(_columnIndexOfTranslatedLyrics)
          val _tmpTranslationLanguage: String
          _tmpTranslationLanguage = _stmt.getText(_columnIndexOfTranslationLanguage)
          val _tmpTranslationMode: String
          _tmpTranslationMode = _stmt.getText(_columnIndexOfTranslationMode)
          val _tmpTranslationSourceHash: String
          _tmpTranslationSourceHash = _stmt.getText(_columnIndexOfTranslationSourceHash)
          val _tmpTranslationConfigKey: String
          _tmpTranslationConfigKey = _stmt.getText(_columnIndexOfTranslationConfigKey)
          val _tmpTranslationNotNeeded: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfTranslationNotNeeded).toInt()
          _tmpTranslationNotNeeded = _tmp != 0
          val _tmpOffsetMs: Int
          _tmpOffsetMs = _stmt.getLong(_columnIndexOfOffsetMs).toInt()
          val _tmpIsUserSelected: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfIsUserSelected).toInt()
          _tmpIsUserSelected = _tmp_1 != 0
          val _tmpIsLegacyProtected: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsLegacyProtected).toInt()
          _tmpIsLegacyProtected = _tmp_2 != 0
          val _tmpUserLyrics: String?
          if (_stmt.isNull(_columnIndexOfUserLyrics)) {
            _tmpUserLyrics = null
          } else {
            _tmpUserLyrics = _stmt.getText(_columnIndexOfUserLyrics)
          }
          val _tmpUserLyricsDraft: String?
          if (_stmt.isNull(_columnIndexOfUserLyricsDraft)) {
            _tmpUserLyricsDraft = null
          } else {
            _tmpUserLyricsDraft = _stmt.getText(_columnIndexOfUserLyricsDraft)
          }
          val _tmpStashedUserLyrics: String?
          if (_stmt.isNull(_columnIndexOfStashedUserLyrics)) {
            _tmpStashedUserLyrics = null
          } else {
            _tmpStashedUserLyrics = _stmt.getText(_columnIndexOfStashedUserLyrics)
          }
          val _tmpStashedUserLyricsDraft: String?
          if (_stmt.isNull(_columnIndexOfStashedUserLyricsDraft)) {
            _tmpStashedUserLyricsDraft = null
          } else {
            _tmpStashedUserLyricsDraft = _stmt.getText(_columnIndexOfStashedUserLyricsDraft)
          }
          val _tmpMissLookupKey: String?
          if (_stmt.isNull(_columnIndexOfMissLookupKey)) {
            _tmpMissLookupKey = null
          } else {
            _tmpMissLookupKey = _stmt.getText(_columnIndexOfMissLookupKey)
          }
          val _tmpMissExpiresAt: Long?
          if (_stmt.isNull(_columnIndexOfMissExpiresAt)) {
            _tmpMissExpiresAt = null
          } else {
            _tmpMissExpiresAt = _stmt.getLong(_columnIndexOfMissExpiresAt)
          }
          _result = LyricsEntity(_tmpId,_tmpLyrics,_tmpProvider,_tmpTranslatedLyrics,_tmpTranslationLanguage,_tmpTranslationMode,_tmpTranslationSourceHash,_tmpTranslationConfigKey,_tmpTranslationNotNeeded,_tmpOffsetMs,_tmpIsUserSelected,_tmpIsLegacyProtected,_tmpUserLyrics,_tmpUserLyricsDraft,_tmpStashedUserLyrics,_tmpStashedUserLyricsDraft,_tmpMissLookupKey,_tmpMissExpiresAt)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun cachedLyricsIds(ids: List<String>): List<String> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT id FROM lyrics WHERE id IN (")
    val _inputSize: Int = ids.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: String in ids) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        val _result: MutableList<String> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: String
          _item_1 = _stmt.getText(0)
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun lyricsOffset(id: String): Int? {
    val _sql: String = "SELECT offsetMs FROM lyrics WHERE id = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        val _result: Int?
        if (_stmt.step()) {
          if (_stmt.isNull(0)) {
            _result = null
          } else {
            _result = _stmt.getLong(0).toInt()
          }
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun legacyLyricsOffset(id: String): Int? {
    val _sql: String = "SELECT lyricsOffset FROM song WHERE id = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        val _result: Int?
        if (_stmt.step()) {
          if (_stmt.isNull(0)) {
            _result = null
          } else {
            _result = _stmt.getLong(0).toInt()
          }
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun downloadedCollectionKeys(): Flow<List<String>> {
    val _sql: String = """
        |
        |        SELECT 'playlist:' || COALESCE(p.browseId, p.id) FROM playlist p
        |        JOIN playlist_song_map m ON m.playlistId = p.id
        |        JOIN song s ON s.id = m.songId
        |        LEFT JOIN cached_audio c ON c.songId = m.songId AND c.kind = 'DOWNLOAD' AND c.fileSize > 0
        |        GROUP BY p.id
        |        HAVING COUNT(*) = SUM(s.isUnavailable OR c.songId IS NOT NULL) AND SUM(NOT s.isUnavailable) > 0
        |          AND (p.isLocal = 1 OR p.browseId IS NULL OR (p.remoteSongCount > 0 AND COUNT(*) >= p.remoteSongCount))
        |        UNION
        |        SELECT 'album:' || a.id FROM album a
        |        JOIN (
        |            SELECT albumId, songId FROM song_album_map
        |            UNION
        |            SELECT s.albumId, s.id AS songId FROM song s
        |            JOIN album a ON a.id = s.albumId
        |            WHERE (SELECT COUNT(*) FROM song_album_map WHERE albumId = a.id) < a.songCount
        |        ) tracks ON tracks.albumId = a.id
        |        JOIN song s ON s.id = tracks.songId
        |        LEFT JOIN cached_audio c ON c.songId = s.id AND c.kind = 'DOWNLOAD' AND c.fileSize > 0
        |        GROUP BY a.id
        |        HAVING a.songCount > 0 AND COUNT(*) >= a.songCount
        |            AND COUNT(*) = SUM(s.isUnavailable OR c.songId IS NOT NULL) AND SUM(NOT s.isUnavailable) > 0
        |        
        """.trimMargin()
    return createFlow(__db, false, arrayOf("playlist", "playlist_song_map", "song", "cached_audio", "album", "song_album_map")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: MutableList<String> = mutableListOf()
        while (_stmt.step()) {
          val _item: String
          val _tmp: String
          _tmp = _stmt.getText(0)
          _item = _tmp
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun isPlaylistDownloaded(id: String): Flow<Boolean> {
    val _sql: String = """
        |
        |        SELECT EXISTS(
        |            SELECT p.id FROM playlist p JOIN playlist_song_map m ON m.playlistId = p.id
        |            JOIN song s ON s.id = m.songId
        |            LEFT JOIN cached_audio c ON c.songId = m.songId AND c.kind = 'DOWNLOAD' AND c.fileSize > 0
        |            WHERE p.id = ? OR p.browseId = ? OR p.browseId = 'VL' || ?
        |            GROUP BY p.id
        |            HAVING COUNT(*) = SUM(s.isUnavailable OR c.songId IS NOT NULL) AND SUM(NOT s.isUnavailable) > 0
        |            AND (p.isLocal = 1 OR p.browseId IS NULL OR (p.remoteSongCount > 0 AND COUNT(*) >= p.remoteSongCount))
        |        )
        |        
        """.trimMargin()
    return createFlow(__db, false, arrayOf("playlist", "playlist_song_map", "song", "cached_audio")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        _argIndex = 2
        _stmt.bindText(_argIndex, id)
        _argIndex = 3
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

  public override fun isAlbumDownloaded(id: String): Flow<Boolean> {
    val _sql: String = """
        |
        |        SELECT EXISTS(
        |            SELECT a.id FROM album a
        |            JOIN (
        |                SELECT albumId, songId FROM song_album_map
        |                UNION
        |                SELECT s.albumId, s.id AS songId FROM song s
        |                JOIN album a ON a.id = s.albumId
        |                WHERE (SELECT COUNT(*) FROM song_album_map WHERE albumId = a.id) < a.songCount
        |            ) tracks ON tracks.albumId = a.id
        |            JOIN song s ON s.id = tracks.songId
        |            LEFT JOIN cached_audio c ON c.songId = s.id AND c.kind = 'DOWNLOAD' AND c.fileSize > 0
        |            WHERE a.id = ? GROUP BY a.id
        |            HAVING a.songCount > 0 AND COUNT(*) >= a.songCount
        |            AND COUNT(*) = SUM(s.isUnavailable OR c.songId IS NOT NULL) AND SUM(NOT s.isUnavailable) > 0
        |        )
        |        
        """.trimMargin()
    return createFlow(__db, false, arrayOf("album", "song_album_map", "song", "cached_audio")) { _connection ->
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

  public override suspend fun playlistDownloadIds(id: String): List<String> {
    val _sql: String = """
        |
        |        SELECT DISTINCT c.songId FROM playlist p JOIN playlist_song_map m ON m.playlistId = p.id
        |        JOIN cached_audio c ON c.songId = m.songId AND c.kind = 'DOWNLOAD' AND c.fileSize > 0
        |        WHERE p.id = ? OR p.browseId = ? OR p.browseId = 'VL' || ?
        |        
        """.trimMargin()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        _argIndex = 2
        _stmt.bindText(_argIndex, id)
        _argIndex = 3
        _stmt.bindText(_argIndex, id)
        val _result: MutableList<String> = mutableListOf()
        while (_stmt.step()) {
          val _item: String
          _item = _stmt.getText(0)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun albumDownloadIds(id: String): List<String> {
    val _sql: String = """
        |
        |        SELECT c.songId FROM song s
        |        JOIN cached_audio c ON c.songId = s.id AND c.kind = 'DOWNLOAD' AND c.fileSize > 0
        |        WHERE s.id IN (
        |            SELECT songId FROM song_album_map WHERE albumId = ?
        |            UNION
        |            SELECT id FROM song WHERE albumId = ?
        |        )
        |        
        """.trimMargin()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        _argIndex = 2
        _stmt.bindText(_argIndex, id)
        val _result: MutableList<String> = mutableListOf()
        while (_stmt.step()) {
          val _item: String
          _item = _stmt.getText(0)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun isSongDownloaded(songId: String): Flow<Boolean> {
    val _sql: String = "SELECT EXISTS(SELECT 1 FROM cached_audio WHERE songId = ? AND kind = 'DOWNLOAD' AND fileSize > 0)"
    return createFlow(__db, false, arrayOf("cached_audio")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, songId)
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

  public override suspend fun cachedAudio(songId: String): CachedAudioEntity? {
    val _sql: String = "SELECT * FROM cached_audio WHERE songId = ?"
    return performSuspending(__db, true, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, songId)
        val _columnIndexOfSongId: Int = getColumnIndexOrThrow(_stmt, "songId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfArtist: Int = getColumnIndexOrThrow(_stmt, "artist")
        val _columnIndexOfAlbum: Int = getColumnIndexOrThrow(_stmt, "album")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfFilePath: Int = getColumnIndexOrThrow(_stmt, "filePath")
        val _columnIndexOfMimeType: Int = getColumnIndexOrThrow(_stmt, "mimeType")
        val _columnIndexOfFileSize: Int = getColumnIndexOrThrow(_stmt, "fileSize")
        val _columnIndexOfCachedAt: Int = getColumnIndexOrThrow(_stmt, "cachedAt")
        val _columnIndexOfLastAccessedAt: Int = getColumnIndexOrThrow(_stmt, "lastAccessedAt")
        val _columnIndexOfCacheLocation: Int = getColumnIndexOrThrow(_stmt, "cacheLocation")
        val _columnIndexOfKind: Int = getColumnIndexOrThrow(_stmt, "kind")
        val _result: CachedAudioEntity?
        if (_stmt.step()) {
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpArtist: String
          _tmpArtist = _stmt.getText(_columnIndexOfArtist)
          val _tmpAlbum: String?
          if (_stmt.isNull(_columnIndexOfAlbum)) {
            _tmpAlbum = null
          } else {
            _tmpAlbum = _stmt.getText(_columnIndexOfAlbum)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpFilePath: String
          _tmpFilePath = _stmt.getText(_columnIndexOfFilePath)
          val _tmpMimeType: String?
          if (_stmt.isNull(_columnIndexOfMimeType)) {
            _tmpMimeType = null
          } else {
            _tmpMimeType = _stmt.getText(_columnIndexOfMimeType)
          }
          val _tmpFileSize: Long
          _tmpFileSize = _stmt.getLong(_columnIndexOfFileSize)
          val _tmpCachedAt: Long
          _tmpCachedAt = _stmt.getLong(_columnIndexOfCachedAt)
          val _tmpLastAccessedAt: Long
          _tmpLastAccessedAt = _stmt.getLong(_columnIndexOfLastAccessedAt)
          val _tmpCacheLocation: String
          _tmpCacheLocation = _stmt.getText(_columnIndexOfCacheLocation)
          val _tmpKind: String
          _tmpKind = _stmt.getText(_columnIndexOfKind)
          _result = CachedAudioEntity(_tmpSongId,_tmpTitle,_tmpArtist,_tmpAlbum,_tmpThumbnailUrl,_tmpFilePath,_tmpMimeType,_tmpFileSize,_tmpCachedAt,_tmpLastAccessedAt,_tmpCacheLocation,_tmpKind)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun cachedAudio(): Flow<List<CachedAudioEntity>> {
    val _sql: String = "SELECT * FROM cached_audio ORDER BY cachedAt DESC"
    return createFlow(__db, true, arrayOf("cached_audio")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfSongId: Int = getColumnIndexOrThrow(_stmt, "songId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfArtist: Int = getColumnIndexOrThrow(_stmt, "artist")
        val _columnIndexOfAlbum: Int = getColumnIndexOrThrow(_stmt, "album")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfFilePath: Int = getColumnIndexOrThrow(_stmt, "filePath")
        val _columnIndexOfMimeType: Int = getColumnIndexOrThrow(_stmt, "mimeType")
        val _columnIndexOfFileSize: Int = getColumnIndexOrThrow(_stmt, "fileSize")
        val _columnIndexOfCachedAt: Int = getColumnIndexOrThrow(_stmt, "cachedAt")
        val _columnIndexOfLastAccessedAt: Int = getColumnIndexOrThrow(_stmt, "lastAccessedAt")
        val _columnIndexOfCacheLocation: Int = getColumnIndexOrThrow(_stmt, "cacheLocation")
        val _columnIndexOfKind: Int = getColumnIndexOrThrow(_stmt, "kind")
        val _result: MutableList<CachedAudioEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: CachedAudioEntity
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpArtist: String
          _tmpArtist = _stmt.getText(_columnIndexOfArtist)
          val _tmpAlbum: String?
          if (_stmt.isNull(_columnIndexOfAlbum)) {
            _tmpAlbum = null
          } else {
            _tmpAlbum = _stmt.getText(_columnIndexOfAlbum)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpFilePath: String
          _tmpFilePath = _stmt.getText(_columnIndexOfFilePath)
          val _tmpMimeType: String?
          if (_stmt.isNull(_columnIndexOfMimeType)) {
            _tmpMimeType = null
          } else {
            _tmpMimeType = _stmt.getText(_columnIndexOfMimeType)
          }
          val _tmpFileSize: Long
          _tmpFileSize = _stmt.getLong(_columnIndexOfFileSize)
          val _tmpCachedAt: Long
          _tmpCachedAt = _stmt.getLong(_columnIndexOfCachedAt)
          val _tmpLastAccessedAt: Long
          _tmpLastAccessedAt = _stmt.getLong(_columnIndexOfLastAccessedAt)
          val _tmpCacheLocation: String
          _tmpCacheLocation = _stmt.getText(_columnIndexOfCacheLocation)
          val _tmpKind: String
          _tmpKind = _stmt.getText(_columnIndexOfKind)
          _item = CachedAudioEntity(_tmpSongId,_tmpTitle,_tmpArtist,_tmpAlbum,_tmpThumbnailUrl,_tmpFilePath,_tmpMimeType,_tmpFileSize,_tmpCachedAt,_tmpLastAccessedAt,_tmpCacheLocation,_tmpKind)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun cachedAudioByKind(kind: String): Flow<List<CachedAudioEntity>> {
    val _sql: String = "SELECT * FROM cached_audio WHERE kind = ? ORDER BY cachedAt DESC"
    return createFlow(__db, true, arrayOf("cached_audio")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, kind)
        val _columnIndexOfSongId: Int = getColumnIndexOrThrow(_stmt, "songId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfArtist: Int = getColumnIndexOrThrow(_stmt, "artist")
        val _columnIndexOfAlbum: Int = getColumnIndexOrThrow(_stmt, "album")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfFilePath: Int = getColumnIndexOrThrow(_stmt, "filePath")
        val _columnIndexOfMimeType: Int = getColumnIndexOrThrow(_stmt, "mimeType")
        val _columnIndexOfFileSize: Int = getColumnIndexOrThrow(_stmt, "fileSize")
        val _columnIndexOfCachedAt: Int = getColumnIndexOrThrow(_stmt, "cachedAt")
        val _columnIndexOfLastAccessedAt: Int = getColumnIndexOrThrow(_stmt, "lastAccessedAt")
        val _columnIndexOfCacheLocation: Int = getColumnIndexOrThrow(_stmt, "cacheLocation")
        val _columnIndexOfKind: Int = getColumnIndexOrThrow(_stmt, "kind")
        val _result: MutableList<CachedAudioEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: CachedAudioEntity
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpArtist: String
          _tmpArtist = _stmt.getText(_columnIndexOfArtist)
          val _tmpAlbum: String?
          if (_stmt.isNull(_columnIndexOfAlbum)) {
            _tmpAlbum = null
          } else {
            _tmpAlbum = _stmt.getText(_columnIndexOfAlbum)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpFilePath: String
          _tmpFilePath = _stmt.getText(_columnIndexOfFilePath)
          val _tmpMimeType: String?
          if (_stmt.isNull(_columnIndexOfMimeType)) {
            _tmpMimeType = null
          } else {
            _tmpMimeType = _stmt.getText(_columnIndexOfMimeType)
          }
          val _tmpFileSize: Long
          _tmpFileSize = _stmt.getLong(_columnIndexOfFileSize)
          val _tmpCachedAt: Long
          _tmpCachedAt = _stmt.getLong(_columnIndexOfCachedAt)
          val _tmpLastAccessedAt: Long
          _tmpLastAccessedAt = _stmt.getLong(_columnIndexOfLastAccessedAt)
          val _tmpCacheLocation: String
          _tmpCacheLocation = _stmt.getText(_columnIndexOfCacheLocation)
          val _tmpKind: String
          _tmpKind = _stmt.getText(_columnIndexOfKind)
          _item = CachedAudioEntity(_tmpSongId,_tmpTitle,_tmpArtist,_tmpAlbum,_tmpThumbnailUrl,_tmpFilePath,_tmpMimeType,_tmpFileSize,_tmpCachedAt,_tmpLastAccessedAt,_tmpCacheLocation,_tmpKind)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun cachedAudioCandidates(songIds: List<String>, kind: String): List<CachedAudioPath> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT songId, filePath FROM cached_audio WHERE kind = ")
    _stringBuilder.append("?")
    _stringBuilder.append(" AND songId IN (")
    val _inputSize: Int = songIds.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, kind)
        _argIndex = 2
        for (_item: String in songIds) {
          _stmt.bindText(_argIndex, _item)
          _argIndex++
        }
        val _columnIndexOfSongId: Int = 0
        val _columnIndexOfFilePath: Int = 1
        val _result: MutableList<CachedAudioPath> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: CachedAudioPath
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpFilePath: String
          _tmpFilePath = _stmt.getText(_columnIndexOfFilePath)
          _item_1 = CachedAudioPath(_tmpSongId,_tmpFilePath)
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun cachedAudioIdsByKind(kind: String): Flow<List<String>> {
    val _sql: String = "SELECT songId FROM cached_audio WHERE kind = ? ORDER BY songId"
    return createFlow(__db, false, arrayOf("cached_audio")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, kind)
        val _result: MutableList<String> = mutableListOf()
        while (_stmt.step()) {
          val _item: String
          _item = _stmt.getText(0)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun cachedAudioIds(): Flow<List<String>> {
    val _sql: String = "SELECT songId FROM cached_audio"
    return createFlow(__db, false, arrayOf("cached_audio")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: MutableList<String> = mutableListOf()
        while (_stmt.step()) {
          val _item: String
          _item = _stmt.getText(0)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun cachedAudioByLastAccessed(kind: String): List<CachedAudioEntity> {
    val _sql: String = "SELECT * FROM cached_audio WHERE kind = ? ORDER BY lastAccessedAt ASC"
    return performSuspending(__db, true, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, kind)
        val _columnIndexOfSongId: Int = getColumnIndexOrThrow(_stmt, "songId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfArtist: Int = getColumnIndexOrThrow(_stmt, "artist")
        val _columnIndexOfAlbum: Int = getColumnIndexOrThrow(_stmt, "album")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndexOrThrow(_stmt, "thumbnailUrl")
        val _columnIndexOfFilePath: Int = getColumnIndexOrThrow(_stmt, "filePath")
        val _columnIndexOfMimeType: Int = getColumnIndexOrThrow(_stmt, "mimeType")
        val _columnIndexOfFileSize: Int = getColumnIndexOrThrow(_stmt, "fileSize")
        val _columnIndexOfCachedAt: Int = getColumnIndexOrThrow(_stmt, "cachedAt")
        val _columnIndexOfLastAccessedAt: Int = getColumnIndexOrThrow(_stmt, "lastAccessedAt")
        val _columnIndexOfCacheLocation: Int = getColumnIndexOrThrow(_stmt, "cacheLocation")
        val _columnIndexOfKind: Int = getColumnIndexOrThrow(_stmt, "kind")
        val _result: MutableList<CachedAudioEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: CachedAudioEntity
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpArtist: String
          _tmpArtist = _stmt.getText(_columnIndexOfArtist)
          val _tmpAlbum: String?
          if (_stmt.isNull(_columnIndexOfAlbum)) {
            _tmpAlbum = null
          } else {
            _tmpAlbum = _stmt.getText(_columnIndexOfAlbum)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpFilePath: String
          _tmpFilePath = _stmt.getText(_columnIndexOfFilePath)
          val _tmpMimeType: String?
          if (_stmt.isNull(_columnIndexOfMimeType)) {
            _tmpMimeType = null
          } else {
            _tmpMimeType = _stmt.getText(_columnIndexOfMimeType)
          }
          val _tmpFileSize: Long
          _tmpFileSize = _stmt.getLong(_columnIndexOfFileSize)
          val _tmpCachedAt: Long
          _tmpCachedAt = _stmt.getLong(_columnIndexOfCachedAt)
          val _tmpLastAccessedAt: Long
          _tmpLastAccessedAt = _stmt.getLong(_columnIndexOfLastAccessedAt)
          val _tmpCacheLocation: String
          _tmpCacheLocation = _stmt.getText(_columnIndexOfCacheLocation)
          val _tmpKind: String
          _tmpKind = _stmt.getText(_columnIndexOfKind)
          _item = CachedAudioEntity(_tmpSongId,_tmpTitle,_tmpArtist,_tmpAlbum,_tmpThumbnailUrl,_tmpFilePath,_tmpMimeType,_tmpFileSize,_tmpCachedAt,_tmpLastAccessedAt,_tmpCacheLocation,_tmpKind)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun cachedAudioSize(kind: String): Long {
    val _sql: String = "SELECT COALESCE(SUM(fileSize), 0) FROM cached_audio WHERE kind = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, kind)
        val _result: Long
        if (_stmt.step()) {
          val _tmp: Long
          _tmp = _stmt.getLong(0)
          _result = _tmp
        } else {
          _result = 0L
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun clearAlbumSongs(albumId: String) {
    val _sql: String = "DELETE FROM song_album_map WHERE albumId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, albumId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun clearAlbumArtists(albumId: String) {
    val _sql: String = "DELETE FROM album_artist_map WHERE albumId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, albumId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateDownloadedInfo(
    songId: String,
    downloaded: Boolean,
    date: LocalDateTime?,
  ) {
    val _sql: String = "UPDATE song SET isDownloaded = ?, dateDownload = ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Int = if (downloaded) 1 else 0
        _stmt.bindLong(_argIndex, _tmp.toLong())
        _argIndex = 2
        val _tmp_1: Long? = __converters.dateToTimestamp(date)
        if (_tmp_1 == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindLong(_argIndex, _tmp_1)
        }
        _argIndex = 3
        _stmt.bindText(_argIndex, songId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateCachedInfo(songId: String, cached: Boolean) {
    val _sql: String = "UPDATE song SET isCached = ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Int = if (cached) 1 else 0
        _stmt.bindLong(_argIndex, _tmp.toLong())
        _argIndex = 2
        _stmt.bindText(_argIndex, songId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updatePlaybackPosition(songId: String, position: Long?): Int {
    val _sql: String = "UPDATE song SET playbackPosition = ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        if (position == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindLong(_argIndex, position)
        }
        _argIndex = 2
        _stmt.bindText(_argIndex, songId)
        _stmt.step()
        getTotalChangedRows(_connection)
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun incrementTotalPlayTime(songId: String, playTime: Long) {
    val _sql: String = "UPDATE song SET totalPlayTime = totalPlayTime + ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, playTime)
        _argIndex = 2
        _stmt.bindText(_argIndex, songId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun inLibrary(songId: String, inLibrary: LocalDateTime?) {
    val _sql: String = "UPDATE song SET inLibrary = ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Long? = __converters.dateToTimestamp(inLibrary)
        if (_tmp == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindLong(_argIndex, _tmp)
        }
        _argIndex = 2
        _stmt.bindText(_argIndex, songId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updatePlaylistLastUpdated(playlistId: String, now: LocalDateTime) {
    val _sql: String = "UPDATE playlist SET lastUpdateTime = ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Long? = __converters.dateToTimestamp(now)
        if (_tmp == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindLong(_argIndex, _tmp)
        }
        _argIndex = 2
        _stmt.bindText(_argIndex, playlistId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateMappingPosition(
    playlistId: String,
    mappingId: Int,
    position: Int,
  ) {
    val _sql: String = "UPDATE playlist_song_map SET position = ? WHERE playlistId = ? AND id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, position.toLong())
        _argIndex = 2
        _stmt.bindText(_argIndex, playlistId)
        _argIndex = 3
        _stmt.bindLong(_argIndex, mappingId.toLong())
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun move(
    playlistId: String,
    fromPosition: Int,
    toPosition: Int,
  ) {
    val _sql: String = """
        |
        |        UPDATE playlist_song_map SET position =
        |            CASE
        |                WHEN position < ? THEN position + 1
        |                WHEN position > ? THEN position - 1
        |                ELSE ?
        |            END
        |        WHERE playlistId = ? AND position BETWEEN MIN(?, ?) AND MAX(?, ?)
        |    
        """.trimMargin()
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, fromPosition.toLong())
        _argIndex = 2
        _stmt.bindLong(_argIndex, fromPosition.toLong())
        _argIndex = 3
        _stmt.bindLong(_argIndex, toPosition.toLong())
        _argIndex = 4
        _stmt.bindText(_argIndex, playlistId)
        _argIndex = 5
        _stmt.bindLong(_argIndex, fromPosition.toLong())
        _argIndex = 6
        _stmt.bindLong(_argIndex, toPosition.toLong())
        _argIndex = 7
        _stmt.bindLong(_argIndex, fromPosition.toLong())
        _argIndex = 8
        _stmt.bindLong(_argIndex, toPosition.toLong())
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun clearPlaylist(playlistId: String) {
    val _sql: String = "DELETE FROM playlist_song_map WHERE playlistId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, playlistId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun decrementPositionsAfter(playlistId: String, fromPosition: Int) {
    val _sql: String = "UPDATE playlist_song_map SET position = position - 1 WHERE playlistId = ? AND position > ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, playlistId)
        _argIndex = 2
        _stmt.bindLong(_argIndex, fromPosition.toLong())
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deletePlaylistById(id: String, normalizedId: String) {
    val _sql: String = "DELETE FROM playlist WHERE id = ? OR browseId = ? OR browseId = ? OR browseId = 'VL' || ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        _argIndex = 2
        _stmt.bindText(_argIndex, id)
        _argIndex = 3
        _stmt.bindText(_argIndex, normalizedId)
        _argIndex = 4
        _stmt.bindText(_argIndex, normalizedId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deletePlaylistMappingsChunk(playlistId: String, mappingIds: List<Int>) {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("DELETE FROM playlist_song_map WHERE playlistId = ")
    _stringBuilder.append("?")
    _stringBuilder.append(" AND id IN (")
    val _inputSize: Int = mappingIds.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, playlistId)
        _argIndex = 2
        for (_item: Int in mappingIds) {
          _stmt.bindLong(_argIndex, _item.toLong())
          _argIndex++
        }
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updatePlaylistMappingPosition(mappingId: Int, position: Int) {
    val _sql: String = "UPDATE playlist_song_map SET position = ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, position.toLong())
        _argIndex = 2
        _stmt.bindLong(_argIndex, mappingId.toLong())
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun clearHistoryStatExclusions() {
    val _sql: String = "DELETE FROM history_stat_exclusion"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun clearSearchHistory() {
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

  public override suspend fun clearRecognitionHistory() {
    val _sql: String = "DELETE FROM recognition_history"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteRecognitionHistoryById(id: Long) {
    val _sql: String = "DELETE FROM recognition_history WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateRecognitionHistoryLikedByTrack(trackId: String, liked: Boolean) {
    val _sql: String = "UPDATE recognition_history SET liked = ? WHERE trackId = ? OR (youtubeVideoId IS NOT NULL AND youtubeVideoId = ?)"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Int = if (liked) 1 else 0
        _stmt.bindLong(_argIndex, _tmp.toLong())
        _argIndex = 2
        _stmt.bindText(_argIndex, trackId)
        _argIndex = 3
        _stmt.bindText(_argIndex, trackId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateRecognitionHistoryVideoId(trackId: String, youtubeVideoId: String) {
    val _sql: String = "UPDATE recognition_history SET youtubeVideoId = ? WHERE trackId = ? AND (youtubeVideoId IS NULL OR youtubeVideoId = '')"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, youtubeVideoId)
        _argIndex = 2
        _stmt.bindText(_argIndex, trackId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun finishLegacyHistoryImport() {
    val _sql: String = "INSERT OR REPLACE INTO history_import_policy (id, enabled) VALUES (1, 0)"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteHistoryIds(ids: List<Long>) {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("DELETE FROM event WHERE id IN (")
    val _inputSize: Int = ids.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: Long in ids) {
          _stmt.bindLong(_argIndex, _item)
          _argIndex++
        }
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateHistorySnapshot(
    id: Long,
    title: String,
    artists: String,
    album: String?,
    artistNamesJson: String,
  ): Int {
    val _sql: String = "UPDATE history_snapshot SET title = ?, artists = ?, artistNamesJson = ?, albumId = CASE WHEN album IS ? THEN albumId ELSE NULL END, album = ? WHERE eventId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, title)
        _argIndex = 2
        _stmt.bindText(_argIndex, artists)
        _argIndex = 3
        _stmt.bindText(_argIndex, artistNamesJson)
        _argIndex = 4
        if (album == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, album)
        }
        _argIndex = 5
        if (album == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, album)
        }
        _argIndex = 6
        _stmt.bindLong(_argIndex, id)
        _stmt.step()
        getTotalChangedRows(_connection)
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateCopiedHistoryEvent(
    id: Long,
    timestamp: LocalDateTime,
    source: String,
    remoteSynced: Boolean,
  ) {
    val _sql: String = "UPDATE event SET timestamp = ?, source = ?, remoteSynced = ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Long? = __converters.dateToTimestamp(timestamp)
        if (_tmp == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindLong(_argIndex, _tmp)
        }
        _argIndex = 2
        _stmt.bindText(_argIndex, source)
        _argIndex = 3
        val _tmp_1: Int = if (remoteSynced) 1 else 0
        _stmt.bindLong(_argIndex, _tmp_1.toLong())
        _argIndex = 4
        _stmt.bindLong(_argIndex, id)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateHistoryTimestamp(
    id: Long,
    timestamp: LocalDateTime,
    label: String,
    remoteOrder: Int,
    accountKey: String?,
  ) {
    val _sql: String = "UPDATE event SET timestamp = ?, remoteDateLabel = ?, remoteOrder = ?, remoteSynced = 1, remoteAccountKey = ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Long? = __converters.dateToTimestamp(timestamp)
        if (_tmp == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindLong(_argIndex, _tmp)
        }
        _argIndex = 2
        _stmt.bindText(_argIndex, label)
        _argIndex = 3
        _stmt.bindLong(_argIndex, remoteOrder.toLong())
        _argIndex = 4
        if (accountKey == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, accountKey)
        }
        _argIndex = 5
        _stmt.bindLong(_argIndex, id)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateHistoryEventToken(id: Long, token: String?) {
    val _sql: String = "UPDATE event SET remoteFeedbackToken = ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        if (token == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, token)
        }
        _argIndex = 2
        _stmt.bindLong(_argIndex, id)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateHistorySnapshotToken(id: Long, token: String?) {
    val _sql: String = "UPDATE history_snapshot SET remoteFeedbackToken = ? WHERE eventId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        if (token == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, token)
        }
        _argIndex = 2
        _stmt.bindLong(_argIndex, id)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteFetchedLyricsRows(): Int {
    val _sql: String = """
        |DELETE FROM lyrics WHERE offsetMs = 0 AND isUserSelected = 0 AND isLegacyProtected = 0
        |        AND userLyrics IS NULL AND userLyricsDraft IS NULL AND stashedUserLyrics IS NULL AND stashedUserLyricsDraft IS NULL
        """.trimMargin()
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        _stmt.step()
        getTotalChangedRows(_connection)
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun resetFetchedLyricsWithOffset(): Int {
    val _sql: String = """
        |UPDATE lyrics SET lyrics = '', provider = 'Unknown', translatedLyrics = '', translationLanguage = '',
        |        translationMode = '', translationSourceHash = '', translationConfigKey = '', translationNotNeeded = 0,
        |        missLookupKey = NULL, missExpiresAt = NULL
        |        WHERE offsetMs != 0 AND isUserSelected = 0 AND isLegacyProtected = 0
        |        AND userLyrics IS NULL AND userLyricsDraft IS NULL AND stashedUserLyrics IS NULL AND stashedUserLyricsDraft IS NULL
        """.trimMargin()
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        _stmt.step()
        getTotalChangedRows(_connection)
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateLyricsOffset(id: String, offsetMs: Int): Int {
    val _sql: String = "UPDATE lyrics SET offsetMs = ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, offsetMs.toLong())
        _argIndex = 2
        _stmt.bindText(_argIndex, id)
        _stmt.step()
        getTotalChangedRows(_connection)
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun restoreDownloadDates() {
    val _sql: String = """
        |
        |        UPDATE cached_audio SET cachedAt = (SELECT dateDownload FROM song WHERE id = cached_audio.songId)
        |        WHERE kind = 'DOWNLOAD' AND EXISTS (
        |            SELECT 1 FROM song WHERE id = cached_audio.songId AND dateDownload < cached_audio.cachedAt
        |        )
        |        
        """.trimMargin()
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun touchCachedAudio(
    songId: String,
    timestamp: Long,
    before: Long,
  ) {
    val _sql: String = "UPDATE cached_audio SET lastAccessedAt = ? WHERE songId = ? AND lastAccessedAt < ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, timestamp)
        _argIndex = 2
        _stmt.bindText(_argIndex, songId)
        _argIndex = 3
        _stmt.bindLong(_argIndex, before)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateCachedAudioLastAccessed(songId: String, timestamp: Long) {
    val _sql: String = "UPDATE cached_audio SET lastAccessedAt = ? WHERE songId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, timestamp)
        _argIndex = 2
        _stmt.bindText(_argIndex, songId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteCachedAudio(songId: String) {
    val _sql: String = "DELETE FROM cached_audio WHERE songId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, songId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteFormat(id: String) {
    val _sql: String = "DELETE FROM format WHERE id = ?"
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

  public override suspend fun clearCachedAudio(kind: String) {
    val _sql: String = "DELETE FROM cached_audio WHERE kind = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, kind)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun playlistPreviewThumbnails(query: RoomRawQuery): List<PlaylistPreviewThumbnail> {
    val _sql: String = query.sql
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        query.getBindingFunction().invoke(_stmt)
        val _columnIndexOfPlaylistId: Int = getColumnIndex(_stmt, "playlistId")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndex(_stmt, "thumbnailUrl")
        val _result: MutableList<PlaylistPreviewThumbnail> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaylistPreviewThumbnail
          val _tmpPlaylistId: String
          if (_columnIndexOfPlaylistId == -1) {
            error("Missing column 'playlistId' for a NON-NULL value, column not found in result.")
          } else {
            _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          }
          val _tmpThumbnailUrl: String
          if (_columnIndexOfThumbnailUrl == -1) {
            error("Missing column 'thumbnailUrl' for a NON-NULL value, column not found in result.")
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          _item = PlaylistPreviewThumbnail(_tmpPlaylistId,_tmpThumbnailUrl)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historySyncRows(query: RoomRawQuery): List<HistorySyncRow> {
    val _sql: String = query.sql
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        query.getBindingFunction().invoke(_stmt)
        val _columnIndexOfId: Int = getColumnIndex(_stmt, "id")
        val _columnIndexOfSongId: Int = getColumnIndex(_stmt, "songId")
        val _columnIndexOfPlayedAt: Int = getColumnIndex(_stmt, "playedAt")
        val _columnIndexOfSource: Int = getColumnIndex(_stmt, "source")
        val _columnIndexOfRemoteFeedbackToken: Int = getColumnIndex(_stmt, "remoteFeedbackToken")
        val _columnIndexOfPlayTimeMs: Int = getColumnIndex(_stmt, "playTimeMs")
        val _columnIndexOfRemoteSynced: Int = getColumnIndex(_stmt, "remoteSynced")
        val _columnIndexOfRemoteAccountKey: Int = getColumnIndex(_stmt, "remoteAccountKey")
        val _columnIndexOfRemoteDateLabel: Int = getColumnIndex(_stmt, "remoteDateLabel")
        val _columnIndexOfRemoteOrder: Int = getColumnIndex(_stmt, "remoteOrder")
        val _result: MutableList<HistorySyncRow> = mutableListOf()
        while (_stmt.step()) {
          val _item: HistorySyncRow
          val _tmpId: Long
          if (_columnIndexOfId == -1) {
            _tmpId = 0
          } else {
            _tmpId = _stmt.getLong(_columnIndexOfId)
          }
          val _tmpSongId: String
          if (_columnIndexOfSongId == -1) {
            error("Missing column 'songId' for a NON-NULL value, column not found in result.")
          } else {
            _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          }
          val _tmpPlayedAt: Long
          if (_columnIndexOfPlayedAt == -1) {
            _tmpPlayedAt = 0
          } else {
            _tmpPlayedAt = _stmt.getLong(_columnIndexOfPlayedAt)
          }
          val _tmpSource: String
          if (_columnIndexOfSource == -1) {
            error("Missing column 'source' for a NON-NULL value, column not found in result.")
          } else {
            _tmpSource = _stmt.getText(_columnIndexOfSource)
          }
          val _tmpRemoteFeedbackToken: String?
          if (_columnIndexOfRemoteFeedbackToken == -1) {
            _tmpRemoteFeedbackToken = null
          } else {
            if (_stmt.isNull(_columnIndexOfRemoteFeedbackToken)) {
              _tmpRemoteFeedbackToken = null
            } else {
              _tmpRemoteFeedbackToken = _stmt.getText(_columnIndexOfRemoteFeedbackToken)
            }
          }
          val _tmpPlayTimeMs: Long?
          if (_columnIndexOfPlayTimeMs == -1) {
            _tmpPlayTimeMs = null
          } else {
            if (_stmt.isNull(_columnIndexOfPlayTimeMs)) {
              _tmpPlayTimeMs = null
            } else {
              _tmpPlayTimeMs = _stmt.getLong(_columnIndexOfPlayTimeMs)
            }
          }
          val _tmpRemoteSynced: Boolean
          if (_columnIndexOfRemoteSynced == -1) {
            _tmpRemoteSynced = false
          } else {
            val _tmp: Int
            _tmp = _stmt.getLong(_columnIndexOfRemoteSynced).toInt()
            _tmpRemoteSynced = _tmp != 0
          }
          val _tmpRemoteAccountKey: String?
          if (_columnIndexOfRemoteAccountKey == -1) {
            _tmpRemoteAccountKey = null
          } else {
            if (_stmt.isNull(_columnIndexOfRemoteAccountKey)) {
              _tmpRemoteAccountKey = null
            } else {
              _tmpRemoteAccountKey = _stmt.getText(_columnIndexOfRemoteAccountKey)
            }
          }
          val _tmpRemoteDateLabel: String?
          if (_columnIndexOfRemoteDateLabel == -1) {
            _tmpRemoteDateLabel = null
          } else {
            if (_stmt.isNull(_columnIndexOfRemoteDateLabel)) {
              _tmpRemoteDateLabel = null
            } else {
              _tmpRemoteDateLabel = _stmt.getText(_columnIndexOfRemoteDateLabel)
            }
          }
          val _tmpRemoteOrder: Int
          if (_columnIndexOfRemoteOrder == -1) {
            _tmpRemoteOrder = 0
          } else {
            _tmpRemoteOrder = _stmt.getLong(_columnIndexOfRemoteOrder).toInt()
          }
          _item = HistorySyncRow(_tmpId,_tmpSongId,_tmpPlayedAt,_tmpSource,_tmpRemoteFeedbackToken,_tmpPlayTimeMs,_tmpRemoteSynced,_tmpRemoteAccountKey,_tmpRemoteDateLabel,_tmpRemoteOrder)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historySongCounts(query: RoomRawQuery): List<HistorySongCount> {
    val _sql: String = query.sql
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        query.getBindingFunction().invoke(_stmt)
        val _columnIndexOfSongId: Int = getColumnIndex(_stmt, "songId")
        val _columnIndexOfPlayCount: Int = getColumnIndex(_stmt, "playCount")
        val _result: MutableList<HistorySongCount> = mutableListOf()
        while (_stmt.step()) {
          val _item: HistorySongCount
          val _tmpSongId: String
          if (_columnIndexOfSongId == -1) {
            error("Missing column 'songId' for a NON-NULL value, column not found in result.")
          } else {
            _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          }
          val _tmpPlayCount: Int
          if (_columnIndexOfPlayCount == -1) {
            _tmpPlayCount = 0
          } else {
            _tmpPlayCount = _stmt.getLong(_columnIndexOfPlayCount).toInt()
          }
          _item = HistorySongCount(_tmpSongId,_tmpPlayCount)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historyStatGroups(query: RoomRawQuery): List<HistoryStatGroup> {
    val _sql: String = query.sql
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        query.getBindingFunction().invoke(_stmt)
        val _columnIndexOfSongId: Int = getColumnIndex(_stmt, "songId")
        val _columnIndexOfTitle: Int = getColumnIndex(_stmt, "title")
        val _columnIndexOfArtists: Int = getColumnIndex(_stmt, "artists")
        val _columnIndexOfArtistNamesJson: Int = getColumnIndex(_stmt, "artistNamesJson")
        val _columnIndexOfAlbum: Int = getColumnIndex(_stmt, "album")
        val _columnIndexOfAlbumId: Int = getColumnIndex(_stmt, "albumId")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndex(_stmt, "thumbnailUrl")
        val _columnIndexOfHasSnapshot: Int = getColumnIndex(_stmt, "hasSnapshot")
        val _columnIndexOfPlayCount: Int = getColumnIndex(_stmt, "playCount")
        val _columnIndexOfPlayTimeMs: Int = getColumnIndex(_stmt, "playTimeMs")
        val _columnIndexOfLastPlayedAt: Int = getColumnIndex(_stmt, "lastPlayedAt")
        val _columnIndexOfLastEventId: Int = getColumnIndex(_stmt, "lastEventId")
        val _columnIndexOfDuration: Int = getColumnIndex(_stmt, "duration")
        val _columnIndexOfMeasuredPlayCount: Int = getColumnIndex(_stmt, "measuredPlayCount")
        val _result: MutableList<HistoryStatGroup> = mutableListOf()
        while (_stmt.step()) {
          val _item: HistoryStatGroup
          val _tmpSongId: String
          if (_columnIndexOfSongId == -1) {
            error("Missing column 'songId' for a NON-NULL value, column not found in result.")
          } else {
            _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          }
          val _tmpTitle: String
          if (_columnIndexOfTitle == -1) {
            error("Missing column 'title' for a NON-NULL value, column not found in result.")
          } else {
            _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          }
          val _tmpArtists: String
          if (_columnIndexOfArtists == -1) {
            error("Missing column 'artists' for a NON-NULL value, column not found in result.")
          } else {
            _tmpArtists = _stmt.getText(_columnIndexOfArtists)
          }
          val _tmpArtistNamesJson: String?
          if (_columnIndexOfArtistNamesJson == -1) {
            _tmpArtistNamesJson = null
          } else {
            if (_stmt.isNull(_columnIndexOfArtistNamesJson)) {
              _tmpArtistNamesJson = null
            } else {
              _tmpArtistNamesJson = _stmt.getText(_columnIndexOfArtistNamesJson)
            }
          }
          val _tmpAlbum: String?
          if (_columnIndexOfAlbum == -1) {
            _tmpAlbum = null
          } else {
            if (_stmt.isNull(_columnIndexOfAlbum)) {
              _tmpAlbum = null
            } else {
              _tmpAlbum = _stmt.getText(_columnIndexOfAlbum)
            }
          }
          val _tmpAlbumId: String?
          if (_columnIndexOfAlbumId == -1) {
            _tmpAlbumId = null
          } else {
            if (_stmt.isNull(_columnIndexOfAlbumId)) {
              _tmpAlbumId = null
            } else {
              _tmpAlbumId = _stmt.getText(_columnIndexOfAlbumId)
            }
          }
          val _tmpThumbnailUrl: String?
          if (_columnIndexOfThumbnailUrl == -1) {
            _tmpThumbnailUrl = null
          } else {
            if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
              _tmpThumbnailUrl = null
            } else {
              _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
            }
          }
          val _tmpHasSnapshot: Boolean
          if (_columnIndexOfHasSnapshot == -1) {
            _tmpHasSnapshot = false
          } else {
            val _tmp: Int
            _tmp = _stmt.getLong(_columnIndexOfHasSnapshot).toInt()
            _tmpHasSnapshot = _tmp != 0
          }
          val _tmpPlayCount: Int
          if (_columnIndexOfPlayCount == -1) {
            _tmpPlayCount = 0
          } else {
            _tmpPlayCount = _stmt.getLong(_columnIndexOfPlayCount).toInt()
          }
          val _tmpPlayTimeMs: Long
          if (_columnIndexOfPlayTimeMs == -1) {
            _tmpPlayTimeMs = 0
          } else {
            _tmpPlayTimeMs = _stmt.getLong(_columnIndexOfPlayTimeMs)
          }
          val _tmpLastPlayedAt: Long
          if (_columnIndexOfLastPlayedAt == -1) {
            _tmpLastPlayedAt = 0
          } else {
            _tmpLastPlayedAt = _stmt.getLong(_columnIndexOfLastPlayedAt)
          }
          val _tmpLastEventId: Long
          if (_columnIndexOfLastEventId == -1) {
            _tmpLastEventId = 0
          } else {
            _tmpLastEventId = _stmt.getLong(_columnIndexOfLastEventId)
          }
          val _tmpDuration: Long?
          if (_columnIndexOfDuration == -1) {
            _tmpDuration = null
          } else {
            if (_stmt.isNull(_columnIndexOfDuration)) {
              _tmpDuration = null
            } else {
              _tmpDuration = _stmt.getLong(_columnIndexOfDuration)
            }
          }
          val _tmpMeasuredPlayCount: Int
          if (_columnIndexOfMeasuredPlayCount == -1) {
            _tmpMeasuredPlayCount = 0
          } else {
            _tmpMeasuredPlayCount = _stmt.getLong(_columnIndexOfMeasuredPlayCount).toInt()
          }
          _item = HistoryStatGroup(_tmpSongId,_tmpTitle,_tmpArtists,_tmpArtistNamesJson,_tmpAlbum,_tmpAlbumId,_tmpThumbnailUrl,_tmpHasSnapshot,_tmpPlayCount,_tmpPlayTimeMs,_tmpLastPlayedAt,_tmpLastEventId,_tmpDuration,_tmpMeasuredPlayCount)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historyStatsTotals(query: RoomRawQuery): HistoryTotals {
    val _sql: String = query.sql
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        query.getBindingFunction().invoke(_stmt)
        val _columnIndexOfPlayCount: Int = getColumnIndex(_stmt, "playCount")
        val _columnIndexOfPlayTimeMs: Int = getColumnIndex(_stmt, "playTimeMs")
        val _result: HistoryTotals
        if (_stmt.step()) {
          val _tmpPlayCount: Int
          if (_columnIndexOfPlayCount == -1) {
            _tmpPlayCount = 0
          } else {
            _tmpPlayCount = _stmt.getLong(_columnIndexOfPlayCount).toInt()
          }
          val _tmpPlayTimeMs: Long
          if (_columnIndexOfPlayTimeMs == -1) {
            _tmpPlayTimeMs = 0
          } else {
            _tmpPlayTimeMs = _stmt.getLong(_columnIndexOfPlayTimeMs)
          }
          _result = HistoryTotals(_tmpPlayCount,_tmpPlayTimeMs)
        } else {
          error("The query result was empty, but expected a single row to return a NON-NULL object of type 'com.metrolist.shared.db.HistoryTotals'.")
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historyStatBuckets(query: RoomRawQuery): List<HistoryBucket> {
    val _sql: String = query.sql
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        query.getBindingFunction().invoke(_stmt)
        val _columnIndexOfBucket: Int = getColumnIndex(_stmt, "bucket")
        val _columnIndexOfPlayCount: Int = getColumnIndex(_stmt, "playCount")
        val _result: MutableList<HistoryBucket> = mutableListOf()
        while (_stmt.step()) {
          val _item: HistoryBucket
          val _tmpBucket: String
          if (_columnIndexOfBucket == -1) {
            error("Missing column 'bucket' for a NON-NULL value, column not found in result.")
          } else {
            _tmpBucket = _stmt.getText(_columnIndexOfBucket)
          }
          val _tmpPlayCount: Int
          if (_columnIndexOfPlayCount == -1) {
            _tmpPlayCount = 0
          } else {
            _tmpPlayCount = _stmt.getLong(_columnIndexOfPlayCount).toInt()
          }
          _item = HistoryBucket(_tmpBucket,_tmpPlayCount)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historyRowsPage(query: RoomRawQuery): List<HistoryRow> {
    val _sql: String = query.sql
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        query.getBindingFunction().invoke(_stmt)
        val _columnIndexOfTitle: Int = getColumnIndex(_stmt, "title")
        val _columnIndexOfArtists: Int = getColumnIndex(_stmt, "artists")
        val _columnIndexOfAlbum: Int = getColumnIndex(_stmt, "album")
        val _columnIndexOfDuration: Int = getColumnIndex(_stmt, "duration")
        val _columnIndexOfThumbnailUrl: Int = getColumnIndex(_stmt, "thumbnailUrl")
        val _columnIndexOfSnapshotEventId: Int = getColumnIndex(_stmt, "snapshotEventId")
        val _columnIndexOfSnapshotTitle: Int = getColumnIndex(_stmt, "snapshotTitle")
        val _columnIndexOfSnapshotArtists: Int = getColumnIndex(_stmt, "snapshotArtists")
        val _columnIndexOfSnapshotAlbum: Int = getColumnIndex(_stmt, "snapshotAlbum")
        val _columnIndexOfSnapshotDuration: Int = getColumnIndex(_stmt, "snapshotDuration")
        val _columnIndexOfSnapshotThumbnailUrl: Int = getColumnIndex(_stmt, "snapshotThumbnailUrl")
        val _columnIndexOfSnapshotToken: Int = getColumnIndex(_stmt, "snapshotToken")
        val _columnIndexOfSnapshotArtistNamesJson: Int = getColumnIndex(_stmt, "snapshotArtistNamesJson")
        val _columnIndexOfSnapshotAlbumId: Int = getColumnIndex(_stmt, "snapshotAlbumId")
        val _columnIndexOfCatalogAlbumId: Int = getColumnIndex(_stmt, "catalogAlbumId")
        val _columnIndexOfId: Int = getColumnIndex(_stmt, "id")
        val _columnIndexOfSongId: Int = getColumnIndex(_stmt, "songId")
        val _columnIndexOfTimestamp: Int = getColumnIndex(_stmt, "timestamp")
        val _columnIndexOfPlayTime: Int = getColumnIndex(_stmt, "playTime")
        val _columnIndexOfPlayTimeKnown: Int = getColumnIndex(_stmt, "playTimeKnown")
        val _columnIndexOfSource: Int = getColumnIndex(_stmt, "source")
        val _columnIndexOfRemoteFeedbackToken: Int = getColumnIndex(_stmt, "remoteFeedbackToken")
        val _columnIndexOfRemoteSynced: Int = getColumnIndex(_stmt, "remoteSynced")
        val _columnIndexOfRemoteDateLabel: Int = getColumnIndex(_stmt, "remoteDateLabel")
        val _columnIndexOfRemoteAccountKey: Int = getColumnIndex(_stmt, "remoteAccountKey")
        val _columnIndexOfRemoteOrder: Int = getColumnIndex(_stmt, "remoteOrder")
        val _result: MutableList<HistoryRow> = mutableListOf()
        while (_stmt.step()) {
          val _item: HistoryRow
          val _tmpTitle: String
          if (_columnIndexOfTitle == -1) {
            error("Missing column 'title' for a NON-NULL value, column not found in result.")
          } else {
            _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          }
          val _tmpArtists: String?
          if (_columnIndexOfArtists == -1) {
            _tmpArtists = null
          } else {
            if (_stmt.isNull(_columnIndexOfArtists)) {
              _tmpArtists = null
            } else {
              _tmpArtists = _stmt.getText(_columnIndexOfArtists)
            }
          }
          val _tmpAlbum: String?
          if (_columnIndexOfAlbum == -1) {
            _tmpAlbum = null
          } else {
            if (_stmt.isNull(_columnIndexOfAlbum)) {
              _tmpAlbum = null
            } else {
              _tmpAlbum = _stmt.getText(_columnIndexOfAlbum)
            }
          }
          val _tmpDuration: Long?
          if (_columnIndexOfDuration == -1) {
            _tmpDuration = null
          } else {
            if (_stmt.isNull(_columnIndexOfDuration)) {
              _tmpDuration = null
            } else {
              _tmpDuration = _stmt.getLong(_columnIndexOfDuration)
            }
          }
          val _tmpThumbnailUrl: String?
          if (_columnIndexOfThumbnailUrl == -1) {
            _tmpThumbnailUrl = null
          } else {
            if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
              _tmpThumbnailUrl = null
            } else {
              _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
            }
          }
          val _tmpSnapshotEventId: Long?
          if (_columnIndexOfSnapshotEventId == -1) {
            _tmpSnapshotEventId = null
          } else {
            if (_stmt.isNull(_columnIndexOfSnapshotEventId)) {
              _tmpSnapshotEventId = null
            } else {
              _tmpSnapshotEventId = _stmt.getLong(_columnIndexOfSnapshotEventId)
            }
          }
          val _tmpSnapshotTitle: String?
          if (_columnIndexOfSnapshotTitle == -1) {
            _tmpSnapshotTitle = null
          } else {
            if (_stmt.isNull(_columnIndexOfSnapshotTitle)) {
              _tmpSnapshotTitle = null
            } else {
              _tmpSnapshotTitle = _stmt.getText(_columnIndexOfSnapshotTitle)
            }
          }
          val _tmpSnapshotArtists: String?
          if (_columnIndexOfSnapshotArtists == -1) {
            _tmpSnapshotArtists = null
          } else {
            if (_stmt.isNull(_columnIndexOfSnapshotArtists)) {
              _tmpSnapshotArtists = null
            } else {
              _tmpSnapshotArtists = _stmt.getText(_columnIndexOfSnapshotArtists)
            }
          }
          val _tmpSnapshotAlbum: String?
          if (_columnIndexOfSnapshotAlbum == -1) {
            _tmpSnapshotAlbum = null
          } else {
            if (_stmt.isNull(_columnIndexOfSnapshotAlbum)) {
              _tmpSnapshotAlbum = null
            } else {
              _tmpSnapshotAlbum = _stmt.getText(_columnIndexOfSnapshotAlbum)
            }
          }
          val _tmpSnapshotDuration: Long?
          if (_columnIndexOfSnapshotDuration == -1) {
            _tmpSnapshotDuration = null
          } else {
            if (_stmt.isNull(_columnIndexOfSnapshotDuration)) {
              _tmpSnapshotDuration = null
            } else {
              _tmpSnapshotDuration = _stmt.getLong(_columnIndexOfSnapshotDuration)
            }
          }
          val _tmpSnapshotThumbnailUrl: String?
          if (_columnIndexOfSnapshotThumbnailUrl == -1) {
            _tmpSnapshotThumbnailUrl = null
          } else {
            if (_stmt.isNull(_columnIndexOfSnapshotThumbnailUrl)) {
              _tmpSnapshotThumbnailUrl = null
            } else {
              _tmpSnapshotThumbnailUrl = _stmt.getText(_columnIndexOfSnapshotThumbnailUrl)
            }
          }
          val _tmpSnapshotToken: String?
          if (_columnIndexOfSnapshotToken == -1) {
            _tmpSnapshotToken = null
          } else {
            if (_stmt.isNull(_columnIndexOfSnapshotToken)) {
              _tmpSnapshotToken = null
            } else {
              _tmpSnapshotToken = _stmt.getText(_columnIndexOfSnapshotToken)
            }
          }
          val _tmpSnapshotArtistNamesJson: String?
          if (_columnIndexOfSnapshotArtistNamesJson == -1) {
            _tmpSnapshotArtistNamesJson = null
          } else {
            if (_stmt.isNull(_columnIndexOfSnapshotArtistNamesJson)) {
              _tmpSnapshotArtistNamesJson = null
            } else {
              _tmpSnapshotArtistNamesJson = _stmt.getText(_columnIndexOfSnapshotArtistNamesJson)
            }
          }
          val _tmpSnapshotAlbumId: String?
          if (_columnIndexOfSnapshotAlbumId == -1) {
            _tmpSnapshotAlbumId = null
          } else {
            if (_stmt.isNull(_columnIndexOfSnapshotAlbumId)) {
              _tmpSnapshotAlbumId = null
            } else {
              _tmpSnapshotAlbumId = _stmt.getText(_columnIndexOfSnapshotAlbumId)
            }
          }
          val _tmpCatalogAlbumId: String?
          if (_columnIndexOfCatalogAlbumId == -1) {
            _tmpCatalogAlbumId = null
          } else {
            if (_stmt.isNull(_columnIndexOfCatalogAlbumId)) {
              _tmpCatalogAlbumId = null
            } else {
              _tmpCatalogAlbumId = _stmt.getText(_columnIndexOfCatalogAlbumId)
            }
          }
          val _tmpEvent: Event
          val _tmpId: Long
          if (_columnIndexOfId == -1) {
            _tmpId = 0
          } else {
            _tmpId = _stmt.getLong(_columnIndexOfId)
          }
          val _tmpSongId: String
          if (_columnIndexOfSongId == -1) {
            error("Missing column 'songId' for a NON-NULL value, column not found in result.")
          } else {
            _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          }
          val _tmpTimestamp: LocalDateTime
          if (_columnIndexOfTimestamp == -1) {
            error("Missing column 'timestamp' for a NON-NULL value, column not found in result.")
          } else {
            val _tmp: Long?
            if (_stmt.isNull(_columnIndexOfTimestamp)) {
              _tmp = null
            } else {
              _tmp = _stmt.getLong(_columnIndexOfTimestamp)
            }
            val _tmp_1: LocalDateTime? = __converters.fromTimestamp(_tmp)
            if (_tmp_1 == null) {
              error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
            } else {
              _tmpTimestamp = _tmp_1
            }
          }
          val _tmpPlayTime: Long
          if (_columnIndexOfPlayTime == -1) {
            _tmpPlayTime = 0
          } else {
            _tmpPlayTime = _stmt.getLong(_columnIndexOfPlayTime)
          }
          val _tmpPlayTimeKnown: Boolean
          if (_columnIndexOfPlayTimeKnown == -1) {
            _tmpPlayTimeKnown = false
          } else {
            val _tmp_2: Int
            _tmp_2 = _stmt.getLong(_columnIndexOfPlayTimeKnown).toInt()
            _tmpPlayTimeKnown = _tmp_2 != 0
          }
          val _tmpSource: String
          if (_columnIndexOfSource == -1) {
            error("Missing column 'source' for a NON-NULL value, column not found in result.")
          } else {
            _tmpSource = _stmt.getText(_columnIndexOfSource)
          }
          val _tmpRemoteFeedbackToken: String?
          if (_columnIndexOfRemoteFeedbackToken == -1) {
            _tmpRemoteFeedbackToken = null
          } else {
            if (_stmt.isNull(_columnIndexOfRemoteFeedbackToken)) {
              _tmpRemoteFeedbackToken = null
            } else {
              _tmpRemoteFeedbackToken = _stmt.getText(_columnIndexOfRemoteFeedbackToken)
            }
          }
          val _tmpRemoteSynced: Boolean
          if (_columnIndexOfRemoteSynced == -1) {
            _tmpRemoteSynced = false
          } else {
            val _tmp_3: Int
            _tmp_3 = _stmt.getLong(_columnIndexOfRemoteSynced).toInt()
            _tmpRemoteSynced = _tmp_3 != 0
          }
          val _tmpRemoteDateLabel: String?
          if (_columnIndexOfRemoteDateLabel == -1) {
            _tmpRemoteDateLabel = null
          } else {
            if (_stmt.isNull(_columnIndexOfRemoteDateLabel)) {
              _tmpRemoteDateLabel = null
            } else {
              _tmpRemoteDateLabel = _stmt.getText(_columnIndexOfRemoteDateLabel)
            }
          }
          val _tmpRemoteAccountKey: String?
          if (_columnIndexOfRemoteAccountKey == -1) {
            _tmpRemoteAccountKey = null
          } else {
            if (_stmt.isNull(_columnIndexOfRemoteAccountKey)) {
              _tmpRemoteAccountKey = null
            } else {
              _tmpRemoteAccountKey = _stmt.getText(_columnIndexOfRemoteAccountKey)
            }
          }
          val _tmpRemoteOrder: Int
          if (_columnIndexOfRemoteOrder == -1) {
            _tmpRemoteOrder = 0
          } else {
            _tmpRemoteOrder = _stmt.getLong(_columnIndexOfRemoteOrder).toInt()
          }
          _tmpEvent = Event(_tmpId,_tmpSongId,_tmpTimestamp,_tmpPlayTime,_tmpPlayTimeKnown,_tmpSource,_tmpRemoteFeedbackToken,_tmpRemoteSynced,_tmpRemoteDateLabel,_tmpRemoteAccountKey,_tmpRemoteOrder)
          _item = HistoryRow(_tmpEvent,_tmpTitle,_tmpArtists,_tmpAlbum,_tmpDuration,_tmpThumbnailUrl,_tmpSnapshotEventId,_tmpSnapshotTitle,_tmpSnapshotArtists,_tmpSnapshotAlbum,_tmpSnapshotDuration,_tmpSnapshotThumbnailUrl,_tmpSnapshotToken,_tmpSnapshotArtistNamesJson,_tmpSnapshotAlbumId,_tmpCatalogAlbumId)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historyOrderRows(query: RoomRawQuery): List<HistoryOrderRow> {
    val _sql: String = query.sql
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        query.getBindingFunction().invoke(_stmt)
        val _columnIndexOfId: Int = getColumnIndex(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndex(_stmt, "title")
        val _columnIndexOfArtists: Int = getColumnIndex(_stmt, "artists")
        val _columnIndexOfAlbum: Int = getColumnIndex(_stmt, "album")
        val _columnIndexOfPlayedAt: Int = getColumnIndex(_stmt, "playedAt")
        val _columnIndexOfPlayTimeMs: Int = getColumnIndex(_stmt, "playTimeMs")
        val _columnIndexOfRemoteOrder: Int = getColumnIndex(_stmt, "remoteOrder")
        val _result: MutableList<HistoryOrderRow> = mutableListOf()
        while (_stmt.step()) {
          val _item: HistoryOrderRow
          val _tmpId: Long
          if (_columnIndexOfId == -1) {
            _tmpId = 0
          } else {
            _tmpId = _stmt.getLong(_columnIndexOfId)
          }
          val _tmpTitle: String
          if (_columnIndexOfTitle == -1) {
            error("Missing column 'title' for a NON-NULL value, column not found in result.")
          } else {
            _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          }
          val _tmpArtists: String
          if (_columnIndexOfArtists == -1) {
            error("Missing column 'artists' for a NON-NULL value, column not found in result.")
          } else {
            _tmpArtists = _stmt.getText(_columnIndexOfArtists)
          }
          val _tmpAlbum: String?
          if (_columnIndexOfAlbum == -1) {
            _tmpAlbum = null
          } else {
            if (_stmt.isNull(_columnIndexOfAlbum)) {
              _tmpAlbum = null
            } else {
              _tmpAlbum = _stmt.getText(_columnIndexOfAlbum)
            }
          }
          val _tmpPlayedAt: Long
          if (_columnIndexOfPlayedAt == -1) {
            _tmpPlayedAt = 0
          } else {
            _tmpPlayedAt = _stmt.getLong(_columnIndexOfPlayedAt)
          }
          val _tmpPlayTimeMs: Long?
          if (_columnIndexOfPlayTimeMs == -1) {
            _tmpPlayTimeMs = null
          } else {
            if (_stmt.isNull(_columnIndexOfPlayTimeMs)) {
              _tmpPlayTimeMs = null
            } else {
              _tmpPlayTimeMs = _stmt.getLong(_columnIndexOfPlayTimeMs)
            }
          }
          val _tmpRemoteOrder: Int
          if (_columnIndexOfRemoteOrder == -1) {
            _tmpRemoteOrder = 0
          } else {
            _tmpRemoteOrder = _stmt.getLong(_columnIndexOfRemoteOrder).toInt()
          }
          _item = HistoryOrderRow(_tmpId,_tmpTitle,_tmpArtists,_tmpAlbum,_tmpPlayedAt,_tmpPlayTimeMs,_tmpRemoteOrder)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun historyIds(query: RoomRawQuery): List<Long> {
    val _sql: String = query.sql
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        query.getBindingFunction().invoke(_stmt)
        val _result: MutableList<Long> = mutableListOf()
        while (_stmt.step()) {
          val _item: Long
          _item = _stmt.getLong(0)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun downloadedCollectionKeys(query: RoomRawQuery): Flow<List<String>> {
    val _sql: String = query.sql
    return createFlow(__db, false, arrayOf("playlist", "playlist_song_map", "album", "song_album_map", "song")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        query.getBindingFunction().invoke(_stmt)
        val _result: MutableList<String> = mutableListOf()
        while (_stmt.step()) {
          val _item: String
          _item = _stmt.getText(0)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  private suspend fun __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection: SQLiteConnection, _map: ArrayMap<String, MutableList<ArtistEntity>>) {
    val __mapKeySet: Set<String> = _map.keys
    if (__mapKeySet.isEmpty()) {
      return
    }
    if (_map.size > 999) {
      recursiveFetchArrayMap(_map, true) { _tmpMap ->
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _tmpMap)
      }
      return
    }
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT `artist`.`id` AS `id`, `artist`.`name` AS `name`, `artist`.`thumbnailUrl` AS `thumbnailUrl`, `artist`.`channelId` AS `channelId`, `artist`.`lastUpdateTime` AS `lastUpdateTime`, `artist`.`bookmarkedAt` AS `bookmarkedAt`, `artist`.`isLocal` AS `isLocal`, `artist`.`isPodcastChannel` AS `isPodcastChannel`, _junction.`songId` FROM `sorted_song_artist_map` AS _junction INNER JOIN `artist` ON _junction.`artistId` = `artist`.`id`")
    _stringBuilder.append(" WHERE _junction.`songId` IN (")
    val _inputSize: Int = __mapKeySet.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    val _stmt: SQLiteStatement = _connection.prepare(_sql)
    var _argIndex: Int = 1
    for (_item: String in __mapKeySet) {
      _stmt.bindText(_argIndex, _item)
      _argIndex++
    }
    try {
      val _itemKeyIndex_0: Int = 8
      if (_itemKeyIndex_0 == -1) {
        return
      }
      val _columnIndexOfId: Int = 0
      val _columnIndexOfName: Int = 1
      val _columnIndexOfThumbnailUrl: Int = 2
      val _columnIndexOfChannelId: Int = 3
      val _columnIndexOfLastUpdateTime: Int = 4
      val _columnIndexOfBookmarkedAt: Int = 5
      val _columnIndexOfIsLocal: Int = 6
      val _columnIndexOfIsPodcastChannel: Int = 7
      while (_stmt.step()) {
        val _tmpKey: String
        _tmpKey = _stmt.getText(_itemKeyIndex_0)
        val _tmpRelation: MutableList<ArtistEntity>? = _map.get(_tmpKey)
        if (_tmpRelation != null) {
          val _item_1: ArtistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpChannelId: String?
          if (_stmt.isNull(_columnIndexOfChannelId)) {
            _tmpChannelId = null
          } else {
            _tmpChannelId = _stmt.getText(_columnIndexOfChannelId)
          }
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_1: LocalDateTime? = __converters.fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_1
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_2)
          val _tmpIsLocal: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_3 != 0
          val _tmpIsPodcastChannel: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsPodcastChannel).toInt()
          _tmpIsPodcastChannel = _tmp_4 != 0
          _item_1 = ArtistEntity(_tmpId,_tmpName,_tmpThumbnailUrl,_tmpChannelId,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpIsLocal,_tmpIsPodcastChannel)
          _tmpRelation.add(_item_1)
        }
      }
    } finally {
      _stmt.close()
    }
  }

  private suspend fun __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection: SQLiteConnection, _map: ArrayMap<String, MutableList<SongArtistMap>>) {
    val __mapKeySet: Set<String> = _map.keys
    if (__mapKeySet.isEmpty()) {
      return
    }
    if (_map.size > 999) {
      recursiveFetchArrayMap(_map, true) { _tmpMap ->
        __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _tmpMap)
      }
      return
    }
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT `songId`, `artistId`, `position` FROM `song_artist_map`")
    _stringBuilder.append(" WHERE `songId` IN (")
    val _inputSize: Int = __mapKeySet.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    val _stmt: SQLiteStatement = _connection.prepare(_sql)
    var _argIndex: Int = 1
    for (_item: String in __mapKeySet) {
      _stmt.bindText(_argIndex, _item)
      _argIndex++
    }
    try {
      val _itemKeyIndex_0: Int = getColumnIndex(_stmt, "songId")
      if (_itemKeyIndex_0 == -1) {
        return
      }
      val _columnIndexOfSongId: Int = 0
      val _columnIndexOfArtistId: Int = 1
      val _columnIndexOfPosition: Int = 2
      while (_stmt.step()) {
        val _tmpKey: String
        _tmpKey = _stmt.getText(_itemKeyIndex_0)
        val _tmpRelation: MutableList<SongArtistMap>? = _map.get(_tmpKey)
        if (_tmpRelation != null) {
          val _item_1: SongArtistMap
          val _tmpSongId: String
          _tmpSongId = _stmt.getText(_columnIndexOfSongId)
          val _tmpArtistId: String
          _tmpArtistId = _stmt.getText(_columnIndexOfArtistId)
          val _tmpPosition: Int
          _tmpPosition = _stmt.getLong(_columnIndexOfPosition).toInt()
          _item_1 = SongArtistMap(_tmpSongId,_tmpArtistId,_tmpPosition)
          _tmpRelation.add(_item_1)
        }
      }
    } finally {
      _stmt.close()
    }
  }

  private suspend fun __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection: SQLiteConnection, _map: ArrayMap<String, MutableList<AlbumEntity>>) {
    val __mapKeySet: Set<String> = _map.keys
    if (__mapKeySet.isEmpty()) {
      return
    }
    if (_map.size > 999) {
      recursiveFetchArrayMap(_map, true) { _tmpMap ->
        __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _tmpMap)
      }
      return
    }
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT `album`.`id` AS `id`, `album`.`playlistId` AS `playlistId`, `album`.`title` AS `title`, `album`.`year` AS `year`, `album`.`thumbnailUrl` AS `thumbnailUrl`, `album`.`themeColor` AS `themeColor`, `album`.`songCount` AS `songCount`, `album`.`duration` AS `duration`, `album`.`explicit` AS `explicit`, `album`.`lastUpdateTime` AS `lastUpdateTime`, `album`.`bookmarkedAt` AS `bookmarkedAt`, `album`.`likedDate` AS `likedDate`, `album`.`inLibrary` AS `inLibrary`, `album`.`isLocal` AS `isLocal`, `album`.`isUploaded` AS `isUploaded`, `album`.`description` AS `description`, `album`.`otherVersions` AS `otherVersions`, `album`.`tracksComplete` AS `tracksComplete`, _junction.`songId` FROM `song_album_map` AS _junction INNER JOIN `album` ON _junction.`albumId` = `album`.`id`")
    _stringBuilder.append(" WHERE _junction.`songId` IN (")
    val _inputSize: Int = __mapKeySet.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    val _stmt: SQLiteStatement = _connection.prepare(_sql)
    var _argIndex: Int = 1
    for (_item: String in __mapKeySet) {
      _stmt.bindText(_argIndex, _item)
      _argIndex++
    }
    try {
      val _itemKeyIndex_0: Int = 18
      if (_itemKeyIndex_0 == -1) {
        return
      }
      val _columnIndexOfId: Int = 0
      val _columnIndexOfPlaylistId: Int = 1
      val _columnIndexOfTitle: Int = 2
      val _columnIndexOfYear: Int = 3
      val _columnIndexOfThumbnailUrl: Int = 4
      val _columnIndexOfThemeColor: Int = 5
      val _columnIndexOfSongCount: Int = 6
      val _columnIndexOfDuration: Int = 7
      val _columnIndexOfExplicit: Int = 8
      val _columnIndexOfLastUpdateTime: Int = 9
      val _columnIndexOfBookmarkedAt: Int = 10
      val _columnIndexOfLikedDate: Int = 11
      val _columnIndexOfInLibrary: Int = 12
      val _columnIndexOfIsLocal: Int = 13
      val _columnIndexOfIsUploaded: Int = 14
      val _columnIndexOfDescription: Int = 15
      val _columnIndexOfOtherVersions: Int = 16
      val _columnIndexOfTracksComplete: Int = 17
      while (_stmt.step()) {
        val _tmpKey: String
        _tmpKey = _stmt.getText(_itemKeyIndex_0)
        val _tmpRelation: MutableList<AlbumEntity>? = _map.get(_tmpKey)
        if (_tmpRelation != null) {
          val _item_1: AlbumEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpPlaylistId: String?
          if (_stmt.isNull(_columnIndexOfPlaylistId)) {
            _tmpPlaylistId = null
          } else {
            _tmpPlaylistId = _stmt.getText(_columnIndexOfPlaylistId)
          }
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpThemeColor: Int?
          if (_stmt.isNull(_columnIndexOfThemeColor)) {
            _tmpThemeColor = null
          } else {
            _tmpThemeColor = _stmt.getLong(_columnIndexOfThemeColor).toInt()
          }
          val _tmpSongCount: Int
          _tmpSongCount = _stmt.getLong(_columnIndexOfSongCount).toInt()
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_2: LocalDateTime? = __converters.fromTimestamp(_tmp_1)
          if (_tmp_2 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_2
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_3: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_3 = null
          } else {
            _tmp_3 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_3)
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpIsLocal: Boolean
          val _tmp_6: Int
          _tmp_6 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_6 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_7 != 0
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpOtherVersions: List<AlbumItem>?
          val _tmp_8: String?
          if (_stmt.isNull(_columnIndexOfOtherVersions)) {
            _tmp_8 = null
          } else {
            _tmp_8 = _stmt.getText(_columnIndexOfOtherVersions)
          }
          _tmpOtherVersions = __converters.albumListFromJson(_tmp_8)
          val _tmpTracksComplete: Boolean?
          val _tmp_9: Int?
          if (_stmt.isNull(_columnIndexOfTracksComplete)) {
            _tmp_9 = null
          } else {
            _tmp_9 = _stmt.getLong(_columnIndexOfTracksComplete).toInt()
          }
          _tmpTracksComplete = _tmp_9?.let { it != 0 }
          _item_1 = AlbumEntity(_tmpId,_tmpPlaylistId,_tmpTitle,_tmpYear,_tmpThumbnailUrl,_tmpThemeColor,_tmpSongCount,_tmpDuration,_tmpExplicit,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpLikedDate,_tmpInLibrary,_tmpIsLocal,_tmpIsUploaded,_tmpDescription,_tmpOtherVersions,_tmpTracksComplete)
          _tmpRelation.add(_item_1)
        }
      }
    } finally {
      _stmt.close()
    }
  }

  private suspend fun __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection: SQLiteConnection, _map: ArrayMap<String, MutableList<FormatEntity>>) {
    val __mapKeySet: Set<String> = _map.keys
    if (__mapKeySet.isEmpty()) {
      return
    }
    if (_map.size > 999) {
      recursiveFetchArrayMap(_map, true) { _tmpMap ->
        __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _tmpMap)
      }
      return
    }
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT `id`, `itag`, `mimeType`, `codecs`, `bitrate`, `sampleRate`, `contentLength`, `loudnessDb`, `perceptualLoudnessDb`, `playbackUrl` FROM `format`")
    _stringBuilder.append(" WHERE `id` IN (")
    val _inputSize: Int = __mapKeySet.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    val _stmt: SQLiteStatement = _connection.prepare(_sql)
    var _argIndex: Int = 1
    for (_item: String in __mapKeySet) {
      _stmt.bindText(_argIndex, _item)
      _argIndex++
    }
    try {
      val _itemKeyIndex_0: Int = getColumnIndex(_stmt, "id")
      if (_itemKeyIndex_0 == -1) {
        return
      }
      val _columnIndexOfId: Int = 0
      val _columnIndexOfItag: Int = 1
      val _columnIndexOfMimeType: Int = 2
      val _columnIndexOfCodecs: Int = 3
      val _columnIndexOfBitrate: Int = 4
      val _columnIndexOfSampleRate: Int = 5
      val _columnIndexOfContentLength: Int = 6
      val _columnIndexOfLoudnessDb: Int = 7
      val _columnIndexOfPerceptualLoudnessDb: Int = 8
      val _columnIndexOfPlaybackUrl: Int = 9
      while (_stmt.step()) {
        val _tmpKey: String
        _tmpKey = _stmt.getText(_itemKeyIndex_0)
        val _tmpRelation: MutableList<FormatEntity>? = _map.get(_tmpKey)
        if (_tmpRelation != null) {
          val _item_1: FormatEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpItag: Int
          _tmpItag = _stmt.getLong(_columnIndexOfItag).toInt()
          val _tmpMimeType: String
          _tmpMimeType = _stmt.getText(_columnIndexOfMimeType)
          val _tmpCodecs: String
          _tmpCodecs = _stmt.getText(_columnIndexOfCodecs)
          val _tmpBitrate: Int
          _tmpBitrate = _stmt.getLong(_columnIndexOfBitrate).toInt()
          val _tmpSampleRate: Int?
          if (_stmt.isNull(_columnIndexOfSampleRate)) {
            _tmpSampleRate = null
          } else {
            _tmpSampleRate = _stmt.getLong(_columnIndexOfSampleRate).toInt()
          }
          val _tmpContentLength: Long
          _tmpContentLength = _stmt.getLong(_columnIndexOfContentLength)
          val _tmpLoudnessDb: Double?
          if (_stmt.isNull(_columnIndexOfLoudnessDb)) {
            _tmpLoudnessDb = null
          } else {
            _tmpLoudnessDb = _stmt.getDouble(_columnIndexOfLoudnessDb)
          }
          val _tmpPerceptualLoudnessDb: Double?
          if (_stmt.isNull(_columnIndexOfPerceptualLoudnessDb)) {
            _tmpPerceptualLoudnessDb = null
          } else {
            _tmpPerceptualLoudnessDb = _stmt.getDouble(_columnIndexOfPerceptualLoudnessDb)
          }
          val _tmpPlaybackUrl: String?
          if (_stmt.isNull(_columnIndexOfPlaybackUrl)) {
            _tmpPlaybackUrl = null
          } else {
            _tmpPlaybackUrl = _stmt.getText(_columnIndexOfPlaybackUrl)
          }
          _item_1 = FormatEntity(_tmpId,_tmpItag,_tmpMimeType,_tmpCodecs,_tmpBitrate,_tmpSampleRate,_tmpContentLength,_tmpLoudnessDb,_tmpPerceptualLoudnessDb,_tmpPlaybackUrl)
          _tmpRelation.add(_item_1)
        }
      }
    } finally {
      _stmt.close()
    }
  }

  private suspend fun __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithalbumArtistMap(_connection: SQLiteConnection, _map: ArrayMap<String, MutableList<ArtistEntity>>) {
    val __mapKeySet: Set<String> = _map.keys
    if (__mapKeySet.isEmpty()) {
      return
    }
    if (_map.size > 999) {
      recursiveFetchArrayMap(_map, true) { _tmpMap ->
        __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithalbumArtistMap(_connection, _tmpMap)
      }
      return
    }
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT `artist`.`id` AS `id`, `artist`.`name` AS `name`, `artist`.`thumbnailUrl` AS `thumbnailUrl`, `artist`.`channelId` AS `channelId`, `artist`.`lastUpdateTime` AS `lastUpdateTime`, `artist`.`bookmarkedAt` AS `bookmarkedAt`, `artist`.`isLocal` AS `isLocal`, `artist`.`isPodcastChannel` AS `isPodcastChannel`, _junction.`albumId` FROM `album_artist_map` AS _junction INNER JOIN `artist` ON _junction.`artistId` = `artist`.`id`")
    _stringBuilder.append(" WHERE _junction.`albumId` IN (")
    val _inputSize: Int = __mapKeySet.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    val _stmt: SQLiteStatement = _connection.prepare(_sql)
    var _argIndex: Int = 1
    for (_item: String in __mapKeySet) {
      _stmt.bindText(_argIndex, _item)
      _argIndex++
    }
    try {
      val _itemKeyIndex_0: Int = 8
      if (_itemKeyIndex_0 == -1) {
        return
      }
      val _columnIndexOfId: Int = 0
      val _columnIndexOfName: Int = 1
      val _columnIndexOfThumbnailUrl: Int = 2
      val _columnIndexOfChannelId: Int = 3
      val _columnIndexOfLastUpdateTime: Int = 4
      val _columnIndexOfBookmarkedAt: Int = 5
      val _columnIndexOfIsLocal: Int = 6
      val _columnIndexOfIsPodcastChannel: Int = 7
      while (_stmt.step()) {
        val _tmpKey: String
        _tmpKey = _stmt.getText(_itemKeyIndex_0)
        val _tmpRelation: MutableList<ArtistEntity>? = _map.get(_tmpKey)
        if (_tmpRelation != null) {
          val _item_1: ArtistEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpChannelId: String?
          if (_stmt.isNull(_columnIndexOfChannelId)) {
            _tmpChannelId = null
          } else {
            _tmpChannelId = _stmt.getText(_columnIndexOfChannelId)
          }
          val _tmpLastUpdateTime: LocalDateTime
          val _tmp: Long?
          if (_stmt.isNull(_columnIndexOfLastUpdateTime)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(_columnIndexOfLastUpdateTime)
          }
          val _tmp_1: LocalDateTime? = __converters.fromTimestamp(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'kotlinx.datetime.LocalDateTime', but it was NULL.")
          } else {
            _tmpLastUpdateTime = _tmp_1
          }
          val _tmpBookmarkedAt: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfBookmarkedAt)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfBookmarkedAt)
          }
          _tmpBookmarkedAt = __converters.fromTimestamp(_tmp_2)
          val _tmpIsLocal: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_3 != 0
          val _tmpIsPodcastChannel: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsPodcastChannel).toInt()
          _tmpIsPodcastChannel = _tmp_4 != 0
          _item_1 = ArtistEntity(_tmpId,_tmpName,_tmpThumbnailUrl,_tmpChannelId,_tmpLastUpdateTime,_tmpBookmarkedAt,_tmpIsLocal,_tmpIsPodcastChannel)
          _tmpRelation.add(_item_1)
        }
      }
    } finally {
      _stmt.close()
    }
  }

  private suspend fun __fetchRelationshipsongAscomMetrolistSharedDbEntitiesSong(_connection: SQLiteConnection, _map: ArrayMap<String, MutableList<Song>>) {
    val __mapKeySet: Set<String> = _map.keys
    if (__mapKeySet.isEmpty()) {
      return
    }
    if (_map.size > 999) {
      recursiveFetchArrayMap(_map, true) { _tmpMap ->
        __fetchRelationshipsongAscomMetrolistSharedDbEntitiesSong(_connection, _tmpMap)
      }
      return
    }
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT `id`, `title`, `customTitle`, `customArtist`, `duration`, `thumbnailUrl`, `albumId`, `albumName`, `explicit`, `year`, `date`, `dateModified`, `liked`, `likedDate`, `totalPlayTime`, `inLibrary`, `dateDownload`, `isLocal`, `libraryAddToken`, `libraryRemoveToken`, `lyricsOffset`, `romanizeLyrics`, `isDownloaded`, `isUploaded`, `isVideo`, `isEpisode`, `playbackPosition`, `uploadEntityId`, `isCached`, `explicitness`, `isUnavailable` FROM `song`")
    _stringBuilder.append(" WHERE `id` IN (")
    val _inputSize: Int = __mapKeySet.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    val _stmt: SQLiteStatement = _connection.prepare(_sql)
    var _argIndex: Int = 1
    for (_item: String in __mapKeySet) {
      _stmt.bindText(_argIndex, _item)
      _argIndex++
    }
    try {
      val _itemKeyIndex_0: Int = getColumnIndex(_stmt, "id")
      if (_itemKeyIndex_0 == -1) {
        return
      }
      val _columnIndexOfId: Int = 0
      val _columnIndexOfTitle: Int = 1
      val _columnIndexOfCustomTitle: Int = 2
      val _columnIndexOfCustomArtist: Int = 3
      val _columnIndexOfDuration: Int = 4
      val _columnIndexOfThumbnailUrl: Int = 5
      val _columnIndexOfAlbumId: Int = 6
      val _columnIndexOfAlbumName: Int = 7
      val _columnIndexOfExplicit: Int = 8
      val _columnIndexOfYear: Int = 9
      val _columnIndexOfDate: Int = 10
      val _columnIndexOfDateModified: Int = 11
      val _columnIndexOfLiked: Int = 12
      val _columnIndexOfLikedDate: Int = 13
      val _columnIndexOfTotalPlayTime: Int = 14
      val _columnIndexOfInLibrary: Int = 15
      val _columnIndexOfDateDownload: Int = 16
      val _columnIndexOfIsLocal: Int = 17
      val _columnIndexOfLibraryAddToken: Int = 18
      val _columnIndexOfLibraryRemoveToken: Int = 19
      val _columnIndexOfLyricsOffset: Int = 20
      val _columnIndexOfRomanizeLyrics: Int = 21
      val _columnIndexOfIsDownloaded: Int = 22
      val _columnIndexOfIsUploaded: Int = 23
      val _columnIndexOfIsVideo: Int = 24
      val _columnIndexOfIsEpisode: Int = 25
      val _columnIndexOfPlaybackPosition: Int = 26
      val _columnIndexOfUploadEntityId: Int = 27
      val _columnIndexOfIsCached: Int = 28
      val _columnIndexOfExplicitness: Int = 29
      val _columnIndexOfIsUnavailable: Int = 30
      val _collectionArtists: ArrayMap<String, MutableList<ArtistEntity>> = ArrayMap<String, MutableList<ArtistEntity>>()
      val _collectionArtistMaps: ArrayMap<String, MutableList<SongArtistMap>> = ArrayMap<String, MutableList<SongArtistMap>>()
      val _collectionAlbums: ArrayMap<String, MutableList<AlbumEntity>> = ArrayMap<String, MutableList<AlbumEntity>>()
      val _collectionFormats: ArrayMap<String, MutableList<FormatEntity>> = ArrayMap<String, MutableList<FormatEntity>>()
      while (_stmt.step()) {
        val _tmpKey: String
        _tmpKey = _stmt.getText(_columnIndexOfId)
        if (!_collectionArtists.containsKey(_tmpKey)) {
          _collectionArtists.put(_tmpKey, mutableListOf())
        }
        val _tmpKey_1: String
        _tmpKey_1 = _stmt.getText(_columnIndexOfId)
        if (!_collectionArtistMaps.containsKey(_tmpKey_1)) {
          _collectionArtistMaps.put(_tmpKey_1, mutableListOf())
        }
        val _tmpKey_2: String
        _tmpKey_2 = _stmt.getText(_columnIndexOfId)
        if (!_collectionAlbums.containsKey(_tmpKey_2)) {
          _collectionAlbums.put(_tmpKey_2, mutableListOf())
        }
        val _tmpKey_3: String
        _tmpKey_3 = _stmt.getText(_columnIndexOfId)
        if (!_collectionFormats.containsKey(_tmpKey_3)) {
          _collectionFormats.put(_tmpKey_3, mutableListOf())
        }
      }
      _stmt.reset()
      __fetchRelationshipartistAscomMetrolistSharedDbEntitiesArtistEntityWithsortedSongArtistMap(_connection, _collectionArtists)
      __fetchRelationshipsongArtistMapAscomMetrolistSharedDbEntitiesSongArtistMap(_connection, _collectionArtistMaps)
      __fetchRelationshipalbumAscomMetrolistSharedDbEntitiesAlbumEntityWithsongAlbumMap(_connection, _collectionAlbums)
      __fetchRelationshipformatAscomMetrolistSharedDbEntitiesFormatEntity(_connection, _collectionFormats)
      while (_stmt.step()) {
        val _tmpKey_4: String
        _tmpKey_4 = _stmt.getText(_itemKeyIndex_0)
        val _tmpRelation: MutableList<Song>? = _map.get(_tmpKey_4)
        if (_tmpRelation != null) {
          val _item_1: Song
          val _tmpSong: SongEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpCustomTitle: String?
          if (_stmt.isNull(_columnIndexOfCustomTitle)) {
            _tmpCustomTitle = null
          } else {
            _tmpCustomTitle = _stmt.getText(_columnIndexOfCustomTitle)
          }
          val _tmpCustomArtist: String?
          if (_stmt.isNull(_columnIndexOfCustomArtist)) {
            _tmpCustomArtist = null
          } else {
            _tmpCustomArtist = _stmt.getText(_columnIndexOfCustomArtist)
          }
          val _tmpDuration: Int
          _tmpDuration = _stmt.getLong(_columnIndexOfDuration).toInt()
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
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
          val _tmpExplicit: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfExplicit).toInt()
          _tmpExplicit = _tmp != 0
          val _tmpYear: Int?
          if (_stmt.isNull(_columnIndexOfYear)) {
            _tmpYear = null
          } else {
            _tmpYear = _stmt.getLong(_columnIndexOfYear).toInt()
          }
          val _tmpDate: LocalDateTime?
          val _tmp_1: Long?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getLong(_columnIndexOfDate)
          }
          _tmpDate = __converters.fromTimestamp(_tmp_1)
          val _tmpDateModified: LocalDateTime?
          val _tmp_2: Long?
          if (_stmt.isNull(_columnIndexOfDateModified)) {
            _tmp_2 = null
          } else {
            _tmp_2 = _stmt.getLong(_columnIndexOfDateModified)
          }
          _tmpDateModified = __converters.fromTimestamp(_tmp_2)
          val _tmpLiked: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfLiked).toInt()
          _tmpLiked = _tmp_3 != 0
          val _tmpLikedDate: LocalDateTime?
          val _tmp_4: Long?
          if (_stmt.isNull(_columnIndexOfLikedDate)) {
            _tmp_4 = null
          } else {
            _tmp_4 = _stmt.getLong(_columnIndexOfLikedDate)
          }
          _tmpLikedDate = __converters.fromTimestamp(_tmp_4)
          val _tmpTotalPlayTime: Long
          _tmpTotalPlayTime = _stmt.getLong(_columnIndexOfTotalPlayTime)
          val _tmpInLibrary: LocalDateTime?
          val _tmp_5: Long?
          if (_stmt.isNull(_columnIndexOfInLibrary)) {
            _tmp_5 = null
          } else {
            _tmp_5 = _stmt.getLong(_columnIndexOfInLibrary)
          }
          _tmpInLibrary = __converters.fromTimestamp(_tmp_5)
          val _tmpDateDownload: LocalDateTime?
          val _tmp_6: Long?
          if (_stmt.isNull(_columnIndexOfDateDownload)) {
            _tmp_6 = null
          } else {
            _tmp_6 = _stmt.getLong(_columnIndexOfDateDownload)
          }
          _tmpDateDownload = __converters.fromTimestamp(_tmp_6)
          val _tmpIsLocal: Boolean
          val _tmp_7: Int
          _tmp_7 = _stmt.getLong(_columnIndexOfIsLocal).toInt()
          _tmpIsLocal = _tmp_7 != 0
          val _tmpLibraryAddToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryAddToken)) {
            _tmpLibraryAddToken = null
          } else {
            _tmpLibraryAddToken = _stmt.getText(_columnIndexOfLibraryAddToken)
          }
          val _tmpLibraryRemoveToken: String?
          if (_stmt.isNull(_columnIndexOfLibraryRemoveToken)) {
            _tmpLibraryRemoveToken = null
          } else {
            _tmpLibraryRemoveToken = _stmt.getText(_columnIndexOfLibraryRemoveToken)
          }
          val _tmpLyricsOffset: Int
          _tmpLyricsOffset = _stmt.getLong(_columnIndexOfLyricsOffset).toInt()
          val _tmpRomanizeLyrics: Boolean
          val _tmp_8: Int
          _tmp_8 = _stmt.getLong(_columnIndexOfRomanizeLyrics).toInt()
          _tmpRomanizeLyrics = _tmp_8 != 0
          val _tmpIsDownloaded: Boolean
          val _tmp_9: Int
          _tmp_9 = _stmt.getLong(_columnIndexOfIsDownloaded).toInt()
          _tmpIsDownloaded = _tmp_9 != 0
          val _tmpIsUploaded: Boolean
          val _tmp_10: Int
          _tmp_10 = _stmt.getLong(_columnIndexOfIsUploaded).toInt()
          _tmpIsUploaded = _tmp_10 != 0
          val _tmpIsVideo: Boolean
          val _tmp_11: Int
          _tmp_11 = _stmt.getLong(_columnIndexOfIsVideo).toInt()
          _tmpIsVideo = _tmp_11 != 0
          val _tmpIsEpisode: Boolean
          val _tmp_12: Int
          _tmp_12 = _stmt.getLong(_columnIndexOfIsEpisode).toInt()
          _tmpIsEpisode = _tmp_12 != 0
          val _tmpPlaybackPosition: Long?
          if (_stmt.isNull(_columnIndexOfPlaybackPosition)) {
            _tmpPlaybackPosition = null
          } else {
            _tmpPlaybackPosition = _stmt.getLong(_columnIndexOfPlaybackPosition)
          }
          val _tmpUploadEntityId: String?
          if (_stmt.isNull(_columnIndexOfUploadEntityId)) {
            _tmpUploadEntityId = null
          } else {
            _tmpUploadEntityId = _stmt.getText(_columnIndexOfUploadEntityId)
          }
          val _tmpIsCached: Boolean
          val _tmp_13: Int
          _tmp_13 = _stmt.getLong(_columnIndexOfIsCached).toInt()
          _tmpIsCached = _tmp_13 != 0
          val _tmpExplicitness: Boolean?
          val _tmp_14: Int?
          if (_stmt.isNull(_columnIndexOfExplicitness)) {
            _tmp_14 = null
          } else {
            _tmp_14 = _stmt.getLong(_columnIndexOfExplicitness).toInt()
          }
          _tmpExplicitness = _tmp_14?.let { it != 0 }
          val _tmpIsUnavailable: Boolean
          val _tmp_15: Int
          _tmp_15 = _stmt.getLong(_columnIndexOfIsUnavailable).toInt()
          _tmpIsUnavailable = _tmp_15 != 0
          _tmpSong = SongEntity(_tmpId,_tmpTitle,_tmpCustomTitle,_tmpCustomArtist,_tmpDuration,_tmpThumbnailUrl,_tmpAlbumId,_tmpAlbumName,_tmpExplicit,_tmpYear,_tmpDate,_tmpDateModified,_tmpLiked,_tmpLikedDate,_tmpTotalPlayTime,_tmpInLibrary,_tmpDateDownload,_tmpIsLocal,_tmpLibraryAddToken,_tmpLibraryRemoveToken,_tmpLyricsOffset,_tmpRomanizeLyrics,_tmpIsDownloaded,_tmpIsUploaded,_tmpIsVideo,_tmpIsEpisode,_tmpPlaybackPosition,_tmpUploadEntityId,_tmpIsCached,_tmpExplicitness,_tmpIsUnavailable)
          val _tmpArtistsCollection: MutableList<ArtistEntity>
          val _tmpKey_5: String
          _tmpKey_5 = _stmt.getText(_columnIndexOfId)
          _tmpArtistsCollection = _collectionArtists.getValue(_tmpKey_5)
          val _tmpArtistMapsCollection: MutableList<SongArtistMap>
          val _tmpKey_6: String
          _tmpKey_6 = _stmt.getText(_columnIndexOfId)
          _tmpArtistMapsCollection = _collectionArtistMaps.getValue(_tmpKey_6)
          val _tmpAlbumsCollection: MutableList<AlbumEntity>
          val _tmpKey_7: String
          _tmpKey_7 = _stmt.getText(_columnIndexOfId)
          _tmpAlbumsCollection = _collectionAlbums.getValue(_tmpKey_7)
          val _tmpFormatsCollection: MutableList<FormatEntity>
          val _tmpKey_8: String
          _tmpKey_8 = _stmt.getText(_columnIndexOfId)
          _tmpFormatsCollection = _collectionFormats.getValue(_tmpKey_8)
          _item_1 = Song(_tmpSong,_tmpArtistsCollection,_tmpArtistMapsCollection,_tmpAlbumsCollection,_tmpFormatsCollection)
          _tmpRelation.add(_item_1)
        }
      }
    } finally {
      _stmt.close()
    }
  }

  private suspend fun __fetchRelationshiphistorySnapshotAscomMetrolistSharedDbEntitiesHistorySnapshot(_connection: SQLiteConnection, _map: LongSparseArray<MutableList<HistorySnapshot>>) {
    if (_map.isEmpty()) {
      return
    }
    if (_map.size() > 999) {
      recursiveFetchLongSparseArray(_map, true) { _tmpMap ->
        __fetchRelationshiphistorySnapshotAscomMetrolistSharedDbEntitiesHistorySnapshot(_connection, _tmpMap)
      }
      return
    }
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT `eventId`, `title`, `artists`, `album`, `duration`, `thumbnailUrl`, `remoteFeedbackToken`, `artistNamesJson`, `albumId` FROM `history_snapshot`")
    _stringBuilder.append(" WHERE `eventId` IN (")
    val _inputSize: Int = _map.size()
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    val _stmt: SQLiteStatement = _connection.prepare(_sql)
    var _argIndex: Int = 1
    for (i in 0 until _map.size()) {
      val _item: Long = _map.keyAt(i)
      _stmt.bindLong(_argIndex, _item)
      _argIndex++
    }
    try {
      val _itemKeyIndex_0: Int = getColumnIndex(_stmt, "eventId")
      if (_itemKeyIndex_0 == -1) {
        return
      }
      val _columnIndexOfEventId: Int = 0
      val _columnIndexOfTitle: Int = 1
      val _columnIndexOfArtists: Int = 2
      val _columnIndexOfAlbum: Int = 3
      val _columnIndexOfDuration: Int = 4
      val _columnIndexOfThumbnailUrl: Int = 5
      val _columnIndexOfRemoteFeedbackToken: Int = 6
      val _columnIndexOfArtistNamesJson: Int = 7
      val _columnIndexOfAlbumId: Int = 8
      while (_stmt.step()) {
        val _tmpKey: Long
        _tmpKey = _stmt.getLong(_itemKeyIndex_0)
        val _tmpRelation: MutableList<HistorySnapshot>? = _map.get(_tmpKey)
        if (_tmpRelation != null) {
          val _item_1: HistorySnapshot
          val _tmpEventId: Long
          _tmpEventId = _stmt.getLong(_columnIndexOfEventId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpArtists: String
          _tmpArtists = _stmt.getText(_columnIndexOfArtists)
          val _tmpAlbum: String?
          if (_stmt.isNull(_columnIndexOfAlbum)) {
            _tmpAlbum = null
          } else {
            _tmpAlbum = _stmt.getText(_columnIndexOfAlbum)
          }
          val _tmpDuration: Long?
          if (_stmt.isNull(_columnIndexOfDuration)) {
            _tmpDuration = null
          } else {
            _tmpDuration = _stmt.getLong(_columnIndexOfDuration)
          }
          val _tmpThumbnailUrl: String?
          if (_stmt.isNull(_columnIndexOfThumbnailUrl)) {
            _tmpThumbnailUrl = null
          } else {
            _tmpThumbnailUrl = _stmt.getText(_columnIndexOfThumbnailUrl)
          }
          val _tmpRemoteFeedbackToken: String?
          if (_stmt.isNull(_columnIndexOfRemoteFeedbackToken)) {
            _tmpRemoteFeedbackToken = null
          } else {
            _tmpRemoteFeedbackToken = _stmt.getText(_columnIndexOfRemoteFeedbackToken)
          }
          val _tmpArtistNamesJson: String?
          if (_stmt.isNull(_columnIndexOfArtistNamesJson)) {
            _tmpArtistNamesJson = null
          } else {
            _tmpArtistNamesJson = _stmt.getText(_columnIndexOfArtistNamesJson)
          }
          val _tmpAlbumId: String?
          if (_stmt.isNull(_columnIndexOfAlbumId)) {
            _tmpAlbumId = null
          } else {
            _tmpAlbumId = _stmt.getText(_columnIndexOfAlbumId)
          }
          _item_1 = HistorySnapshot(_tmpEventId,_tmpTitle,_tmpArtists,_tmpAlbum,_tmpDuration,_tmpThumbnailUrl,_tmpRemoteFeedbackToken,_tmpArtistNamesJson,_tmpAlbumId)
          _tmpRelation.add(_item_1)
        }
      }
    } finally {
      _stmt.close()
    }
  }

  public companion object {
    public fun getRequiredColumnConverters(): List<KClass<*>> = emptyList()

    public fun getRequiredDaoReturnTypeConverters(): List<KClass<*>> = emptyList()
  }
}

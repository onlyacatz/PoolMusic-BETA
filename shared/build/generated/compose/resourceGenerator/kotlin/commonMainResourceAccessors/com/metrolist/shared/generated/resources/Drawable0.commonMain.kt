@file:OptIn(InternalResourceApi::class)

package com.metrolist.shared.generated.resources

import kotlin.OptIn
import kotlin.String
import kotlin.collections.MutableMap
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.InternalResourceApi
import org.jetbrains.compose.resources.ResourceContentHash
import org.jetbrains.compose.resources.ResourceItem

private const val MD: String = "composeResources/com.metrolist.shared.generated.resources/"

@delegate:ResourceContentHash(-1_321_795_993)
public val Res.drawable.ic_launcher_blank: DrawableResource by lazy {
      DrawableResource("drawable:ic_launcher_blank", setOf(
        ResourceItem(setOf(), "${MD}drawable/ic_launcher_blank.xml", -1, -1),
      ))
    }

@delegate:ResourceContentHash(1_769_861_943)
public val Res.drawable.library_cover_cached: DrawableResource by lazy {
      DrawableResource("drawable:library_cover_cached", setOf(
        ResourceItem(setOf(), "${MD}drawable/library_cover_cached.webp", -1, -1),
      ))
    }

@delegate:ResourceContentHash(-619_134_863)
public val Res.drawable.library_cover_downloaded: DrawableResource by lazy {
      DrawableResource("drawable:library_cover_downloaded", setOf(
        ResourceItem(setOf(), "${MD}drawable/library_cover_downloaded.webp", -1, -1),
      ))
    }

@delegate:ResourceContentHash(-454_020_165)
public val Res.drawable.library_cover_episodes_for_later: DrawableResource by lazy {
      DrawableResource("drawable:library_cover_episodes_for_later", setOf(
        ResourceItem(setOf(), "${MD}drawable/library_cover_episodes_for_later.webp", -1, -1),
      ))
    }

@delegate:ResourceContentHash(-1_564_468_142)
public val Res.drawable.library_cover_liked: DrawableResource by lazy {
      DrawableResource("drawable:library_cover_liked", setOf(
        ResourceItem(setOf(), "${MD}drawable/library_cover_liked.webp", -1, -1),
      ))
    }

@delegate:ResourceContentHash(358_881_112)
public val Res.drawable.library_cover_podcasts: DrawableResource by lazy {
      DrawableResource("drawable:library_cover_podcasts", setOf(
        ResourceItem(setOf(), "${MD}drawable/library_cover_podcasts.webp", -1, -1),
      ))
    }

@delegate:ResourceContentHash(501_184_219)
public val Res.drawable.library_cover_top100: DrawableResource by lazy {
      DrawableResource("drawable:library_cover_top100", setOf(
        ResourceItem(setOf(), "${MD}drawable/library_cover_top100.webp", -1, -1),
      ))
    }

@delegate:ResourceContentHash(-1_645_379_625)
public val Res.drawable.library_cover_uploaded: DrawableResource by lazy {
      DrawableResource("drawable:library_cover_uploaded", setOf(
        ResourceItem(setOf(), "${MD}drawable/library_cover_uploaded.webp", -1, -1),
      ))
    }

@delegate:ResourceContentHash(1_098_736_860)
public val Res.drawable.logo: DrawableResource by lazy {
      DrawableResource("drawable:logo", setOf(
        ResourceItem(setOf(), "${MD}drawable/logo.png", -1, -1),
      ))
    }

@InternalResourceApi
internal fun _collectCommonMainDrawable0Resources(map: MutableMap<String, DrawableResource>) {
  map.put("ic_launcher_blank", Res.drawable.ic_launcher_blank)
  map.put("library_cover_cached", Res.drawable.library_cover_cached)
  map.put("library_cover_downloaded", Res.drawable.library_cover_downloaded)
  map.put("library_cover_episodes_for_later", Res.drawable.library_cover_episodes_for_later)
  map.put("library_cover_liked", Res.drawable.library_cover_liked)
  map.put("library_cover_podcasts", Res.drawable.library_cover_podcasts)
  map.put("library_cover_top100", Res.drawable.library_cover_top100)
  map.put("library_cover_uploaded", Res.drawable.library_cover_uploaded)
  map.put("logo", Res.drawable.logo)
}

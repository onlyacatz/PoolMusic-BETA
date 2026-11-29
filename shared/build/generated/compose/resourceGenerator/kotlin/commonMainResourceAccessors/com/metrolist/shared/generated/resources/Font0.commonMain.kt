@file:OptIn(InternalResourceApi::class)

package com.metrolist.shared.generated.resources

import kotlin.OptIn
import kotlin.String
import kotlin.collections.MutableMap
import org.jetbrains.compose.resources.FontResource
import org.jetbrains.compose.resources.InternalResourceApi
import org.jetbrains.compose.resources.ResourceContentHash
import org.jetbrains.compose.resources.ResourceItem

private const val MD: String = "composeResources/com.metrolist.shared.generated.resources/"

@delegate:ResourceContentHash(1_937_186_221)
public val Res.font.wrapped_flex: FontResource by lazy {
      FontResource("font:wrapped_flex", setOf(
        ResourceItem(setOf(), "${MD}font/wrapped_flex.ttf", -1, -1),
      ))
    }

@InternalResourceApi
internal fun _collectCommonMainFont0Resources(map: MutableMap<String, FontResource>) {
  map.put("wrapped_flex", Res.font.wrapped_flex)
}

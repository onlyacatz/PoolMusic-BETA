package com.metrolist.shared

import kotlin.experimental.ExperimentalObjCRefinement
import kotlin.native.HiddenFromObjC

@OptIn(ExperimentalObjCRefinement::class)
@HiddenFromObjC
object BuildConfig {
    const val LASTFM_API_KEY = ""
    const val LASTFM_SECRET = ""
    const val LYPRIO_BASE_URL = ""
    const val LYPRIO_HMAC_KEY = ""
    const val APP_VERSION = "14.0.1"
    const val SOURCE_REVISION = "3bf2bd25fedf1ecc9c78c086a63bd45acdca4692"
    const val BUNDLED_LANGUAGE_TAGS = "ar,be,bg,bn,bn-IN,bs,ca,cs,da,de,el,en,en-CA,es,es-US,et,fa,fi,fil,fr,he,hi,hi-Latn,hr,hu,id,it,ja,ko,lt,lv,ml,ms,nb-NO,ne,nl,nn,pa,pl,pt,pt-BR,ro,ru,si,sk,sl,sr,sv,ta,te,th,tr,uk,ur,vi,zh-CN,zh-TW"
    const val DEBUG = true
}
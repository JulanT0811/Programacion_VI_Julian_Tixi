// data/remote/MediaUrl.kt
package com.Tixi.shopapp.data.remote

import com.Tixi.shopapp.BuildConfig

/**
 * Convierte la ruta relativa que ShopAPI devuelve en `image_url` / `avatar_url`
 * ("/media/products/x.jpg") en una URL absoluta que Coil pueda descargar.
 *
 * `BuildConfig.API_BASE_URL` es "http://10.0.2.2:8000/api/", pero los archivos
 * estáticos cuelgan de la raíz, así que hay que quitarle el "api/" final.
 */
fun resolveMediaUrl(path: String?): String? {
    if (path.isNullOrBlank()) return null
    // Si algún día el backend sirve las imágenes desde un CDN y ya devuelve
    // URLs absolutas, las dejamos pasar intactas.
    if (path.startsWith("http://") || path.startsWith("https://")) return path

    val origin = BuildConfig.API_BASE_URL.trimEnd('/').removeSuffix("/api")
    return origin + if (path.startsWith("/")) path else "/$path"
}

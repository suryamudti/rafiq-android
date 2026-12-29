package com.smiledev.rafiq_quran.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GithubAssetDto(
    @SerialName("name") val name: String,
    @SerialName("browser_download_url") val browserDownloadUrl: String,
    @SerialName("content_type") val contentType: String? = null,
    @SerialName("size") val size: Long? = null
)

@Serializable
data class GithubReleaseDto(
    @SerialName("tag_name") val tagName: String,
    @SerialName("name") val name: String? = null,
    @SerialName("body") val body: String? = null,
    @SerialName("html_url") val htmlUrl: String,
    @SerialName("published_at") val publishedAt: String? = null,
    @SerialName("assets") val assets: List<GithubAssetDto>? = null
)

interface GithubReleaseApiService {
    suspend fun getLatestRelease(): GithubReleaseDto
}

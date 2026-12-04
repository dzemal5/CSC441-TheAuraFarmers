

package edu.lemoyne.gametracker

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName


@Serializable
data class Game (

    @SerialName("id"           ) var id          : Int,
    @SerialName("title"        ) var title       : String,
    @SerialName("description"  ) var description : String,
    @SerialName("genre"        ) var genre       : String,
    @SerialName("platform"     ) var platform    : String,
    @SerialName("developer"    ) var developer   : String,
    @SerialName("release_year" ) var release_year : String,
    @SerialName("rating"       ) var rating      : String,
    @SerialName("price"        ) var price       : String,
    @SerialName("created_at"   ) var createdAt   : String,
    @SerialName("img_url"      ) var img_url      : String? = null
)
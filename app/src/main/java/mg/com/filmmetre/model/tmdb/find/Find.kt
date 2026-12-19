package mg.com.filmmetre.model.tmdb.find

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity
import mg.com.filmmetre.model.tmdb.movies.Results

class Find {

    @SerializedName("movie_results")
    var movie_results: List<Results>? = null

    @SerializedName("person_results")
    var person_results: List<Any>? = null

    @SerializedName("tv_results")
    var tv_results: List<Any>? = null

    @SerializedName("tv_episode_results")
    var tv_episode_results: List<Any>? = null

    @SerializedName("tv_season_results")
    var tv_season_results: List<Any>? = null
}
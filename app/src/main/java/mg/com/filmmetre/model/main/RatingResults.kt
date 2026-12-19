package mg.com.filmmetre.model.main

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.tmdb.find.Find
import mg.com.filmmetre.model.tmdb.movies.Details


class RatingResults {

    var tmdbDetails: Details? = null
    var imdbDetails : mg.com.filmmetre.model.imdb.movies.Details? = null
    var tmdbFind: Find? = null
}
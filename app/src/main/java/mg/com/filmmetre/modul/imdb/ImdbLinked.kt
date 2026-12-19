package mg.com.filmmetre.modul.imdb

import android.annotation.SuppressLint
import mg.com.filmmetre.BuildConfig
import java.text.SimpleDateFormat
import java.util.*

object ImdbLinked {
    private val api_key = BuildConfig.IMDB_API_KEY
    public const val base_url = "https://www.myapifilms.com/";

    fun InTheaters(language:String): String {
        return String.format(
            "imdb/inTheaters?token=%1\$s&format=json&language=%2\$s",
            api_key,language
        )
    }

    fun ComingSoon(language:String): String {
        val today = Date()
        @SuppressLint("SimpleDateFormat")
        val sdf = SimpleDateFormat("yyyy-MM")
        val date = sdf.format(today)
        return String.format(
            "imdb/comingSoon?token=%1\$s&format=json&language=%3\$s&date=%2\$s",
            api_key,
            date,language
        )
    }

    fun Top(): String {

        return String.format(
            "imdb/top?token=%1\$s&format=json&data=1",
            api_key
        )

    }

    fun Bottom(): String {
        return String.format(
            "imdb/bottom?token=%1\$s&format=json&data=1",
            api_key
        )
    }

    fun Movie(id: String?,language: String): String {
        return String.format(
            "imdb/idIMDB?idIMDB=%1\$s&token=%2\$s&format=json&language=%3\$s&aka=0&business=0&seasons=0&seasonYear=0&technical=0&trailers=0&movieTrivia=0&awards=0&moviePhotos=0&movieVideos=0&actors=1&biography=0&uniqueName=0&filmography=0&bornDied=0&starSign=0&actorActress=1&actorTrivia=0&similarMovies=1&goofs=0&keyword=0&quotes=0&fullSize=0&companyCredits=0&filmingLocations=0&directors=1&writers=1",
            id,
            api_key,language
        )
    }

    fun Person(id: String?,language: String): String {
        return String.format(
            "imdb/idIMDB?idName=%1\$s&token=%2\$s&format=json&language=%3\$s&filmography=1&bornDied=1&starSign=1&uniqueName=1&actorActress=1&actorTrivia=1&actorPhotos=0&actorVideos=0&salary=1&spouses=1&tradeMark=1&fullSize=1&alternateNames=1",
            id,
            api_key,language
        )
    }

    fun Search(title: String?,language: String): String {
        return String.format(
            "imdb/idIMDB?title=%1\$s&token=%2\$s&format=json&language=%3\$s&aka=0&business=0&seasons=0&seasonYear=0&technical=0&filter=3&exactFilter=1&limit=10&forceYear=1&trailers=0&movieTrivia=0&awards=0&moviePhotos=0&movieVideos=0&actors=0&biography=0&uniqueName=0&filmography=0&bornAndDead=0&starSign=0&actorActress=0&actorTrivia=0&similarMovies=0&adultSearch=0&goofs=0&keyword=0&quotes=0&fullSize=0&companyCredits=0&filmingLocations=0",
            title?.replace(" ","+") ?: title,
            api_key,language
        )
    }
}
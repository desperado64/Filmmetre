package mg.com.filmmetre.util.retrofit;

import io.reactivex.Single;
import mg.com.filmmetre.model.tmdb.find.Find;
import mg.com.filmmetre.model.tmdb.movies.Credits;
import mg.com.filmmetre.model.tmdb.movies.Details;
import mg.com.filmmetre.model.tmdb.movies.NowPlaying;
import mg.com.filmmetre.model.tmdb.movies.Popular;
import mg.com.filmmetre.model.tmdb.movies.Recommendations;
import mg.com.filmmetre.model.tmdb.movies.Reviews;
import mg.com.filmmetre.model.tmdb.movies.Search;
import mg.com.filmmetre.model.tmdb.movies.Similar;
import mg.com.filmmetre.model.tmdb.movies.TopRated;
import mg.com.filmmetre.model.tmdb.movies.UpComing;
import mg.com.filmmetre.model.tmdb.people.MovieCredits;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Url;

public interface IRTmdbService {

    @GET
    public Single<NowPlaying> getNowPlaying(@Url String url);

    @GET
    public Single<UpComing> getUpComing(@Url String url);

    @GET
    public Single<Popular> getPopular(@Url String url);

    @GET
    public Single<TopRated> getTopRating(@Url String url);

    @GET
    public Single<Details> getDetails(@Url String url);

    @GET
    public Single<Similar> getSimilarNovies(@Url String url);

    @GET
    public Single<Recommendations> getRecommendationsNovies(@Url String url);

    @GET
    public Single<Credits> getMovieCredits(@Url String url);

    @GET
    public Single<Reviews> getReviewsMovie(@Url String url);

    @GET
    public Single<mg.com.filmmetre.model.tmdb.people.Details> getPersonDetails(@Url String url);

    @GET
    public Single<MovieCredits> getPeopleMovieCredits(@Url String url);

    @GET
    public Single<Search> getSearchMovie(@Url String url);

    @GET
    public Single<Find> getFind(@Url String url);
}

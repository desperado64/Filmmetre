package mg.com.filmmetre.util.retrofit;


import io.reactivex.Single;
import mg.com.filmmetre.model.imdb.movies.Bottom;
import mg.com.filmmetre.model.imdb.movies.ComingSoon;
import mg.com.filmmetre.model.imdb.movies.Details;
import mg.com.filmmetre.model.imdb.movies.InTheater;
import mg.com.filmmetre.model.imdb.movies.Search;
import mg.com.filmmetre.model.imdb.movies.Top;
import mg.com.filmmetre.model.imdb.names.Person;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Url;

public interface IRImdbService {

    @GET
    public Single<Top> getTop(@Url String url);

    @GET
    public Single<Bottom> getBottom(@Url String url);

    @GET
    public Single<InTheater> getInTheater(@Url String url);

    @GET
    public Single<ComingSoon> getComingSoon(@Url String url);

    @GET
    public Single<Details> getDetails(@Url String url);

    @GET
    public Single<Person> getPerson(@Url String url);

    @GET
    public Single<Search> getSearchMovie(@Url String url);

//    @GET
//    public Call<Details> getDetails(@Url String url);

}

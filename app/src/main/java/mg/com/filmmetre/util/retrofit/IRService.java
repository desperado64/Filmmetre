package mg.com.filmmetre.util.retrofit;

import io.reactivex.Single;
import mg.com.filmmetre.model.Abstract.IEntity;
import mg.com.filmmetre.model.Concrete.Entity;
import retrofit2.http.GET;
import retrofit2.http.Url;

public interface IRService{

    @GET
    public <T> Single<T> Get(@Url String url);
}

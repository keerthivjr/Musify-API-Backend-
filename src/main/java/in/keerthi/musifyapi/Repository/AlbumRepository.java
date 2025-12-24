package in.keerthi.musifyapi.Repository;

import in.keerthi.musifyapi.document.Album;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AlbumRepository extends MongoRepository<Album,String> {


}

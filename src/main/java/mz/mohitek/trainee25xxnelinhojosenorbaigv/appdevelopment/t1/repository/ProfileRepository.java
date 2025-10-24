package mz.mohitek.trainee25xxnelinhojosenorbaigv.appdevelopment.t1.repository;

import mz.mohitek.trainee25xxnelinhojosenorbaigv.appdevelopment.t1.model.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {
}
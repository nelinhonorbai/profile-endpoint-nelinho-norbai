package mz.mohitek.trainee25xxnelinhojosenorbaigv.appdevelopment.t1.service;

import mz.mohitek.trainee25xxnelinhojosenorbaigv.appdevelopment.t1.model.Profile;
import mz.mohitek.trainee25xxnelinhojosenorbaigv.appdevelopment.t1.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProfileService {
    
    @Autowired
    private ProfileRepository profileRepository;
    
    public Profile saveProfile(Profile profile) {
        return profileRepository.save(profile);
    }
    
    public List<Profile> getAllProfiles() {
        return profileRepository.findAll();
    }
    
    public Optional<Profile> getProfileById(Long id) {
        return profileRepository.findById(id);
    }
    
    public Profile updateProfile(Long id, Profile profileDetails) {
        Optional<Profile> optionalProfile = profileRepository.findById(id);
        if (optionalProfile.isPresent()) {
            Profile profile = optionalProfile.get();
            profile.setName(profileDetails.getName());
            profile.setEmail(profileDetails.getEmail());
            profile.setPhone(profileDetails.getPhone());
            return profileRepository.save(profile);
        }
        return null;
    }
    
    public boolean deleteProfile(Long id) {
        if (profileRepository.existsById(id)) {
            profileRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
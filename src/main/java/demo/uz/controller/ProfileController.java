package demo.uz.controller;

import demo.uz.conteiner.ComponentContainer;
import demo.uz.dto.Profile;
import demo.uz.enums.ProfileRole;
import demo.uz.enums.ProfileStatus;
import demo.uz.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class ProfileController {
    @Autowired
    private ComponentContainer componentContainer;
    @Autowired
    private ProfileRepository profileRepository;

    public void start(Profile actor){
        boolean loop = true;
        while (loop){
            System.out.println("1. Foydalanuvchilar ro'yxati  2. Bloklash/blokdan chiqarish  0. Orqaga");
            switch (componentContainer.readInt("Amal: ")) {
                case 1 -> listProfiles(actor);
                case 2 -> changeStatus(actor);
                case 0 -> loop = false;
                default -> System.out.println("Noto'g'ri amal.");
            }
        }
    }

    private void listProfiles(Profile actor) {
        var profiles = actor.getRole() == ProfileRole.ADMIN
                ? profileRepository.listAll() : profileRepository.listByRole(ProfileRole.STUDENT);
        if (profiles.isEmpty()) {
            System.out.println("Foydalanuvchilar topilmadi.");
            return;
        }
        profiles.forEach(profile -> System.out.println(profile.getId() + " | " + profile.getName() + " "
                + profile.getSurname() + " | " + profile.getLogin() + " | " + profile.getRole() + " | " + profile.getStatus()));
    }

    private void changeStatus(Profile actor) {
        Profile currentActor = actor == null || actor.getId() == null ? null : profileRepository.getById(actor.getId());
        if (currentActor == null || currentActor.getStatus() != ProfileStatus.ACTIVE
                || (currentActor.getRole() != ProfileRole.ADMIN && currentActor.getRole() != ProfileRole.STAFF)) {
            System.out.println("Hisob faol emas yoki profil boshqarishga ruxsat yo'q.");
            return;
        }
        actor = currentActor;
        int id = componentContainer.readInt("Profil ID: ");
        Profile target = profileRepository.getById(id);
        if (target == null || target.getId().equals(actor.getId())
                || (actor.getRole() == ProfileRole.STAFF && target.getRole() != ProfileRole.STUDENT)) {
            System.out.println("Bu profilni boshqarish mumkin emas yoki profil topilmadi.");
            return;
        }
        ProfileStatus status = target.getStatus() == ProfileStatus.ACTIVE ? ProfileStatus.BLOCK : ProfileStatus.ACTIVE;
        int rows = profileRepository.updateStatus(id, status);
        System.out.println(rows == 1 ? "Hisob holati: " + status : "Hisob holati o'zgarmadi.");
    }
}

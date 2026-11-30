package com.nathdev.nathandev.me.service;

import com.nathdev.nathandev.common.enums.Available;
import com.nathdev.nathandev.common.enums.Language;
import com.nathdev.nathandev.common.exceptions.classes.RequestNotValidException;
import com.nathdev.nathandev.common.exceptions.classes.ResourceNotFoundException;
import com.nathdev.nathandev.me.dto.MeRequest;
import com.nathdev.nathandev.me.dto.MeResponse;
import com.nathdev.nathandev.me.entity.Me;
import com.nathdev.nathandev.me.repository.MeRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MeService {

    private final MeRepository meRepository;

    @Transactional
    public MeResponse create(MeRequest request, Language language) {

        canCreateMe();
        removeFeature();

        Me bio = new Me(
                request.name(),
                request.lastName(),
                request.fullName(),
                request.pseudo(),
                request.bioFr(),
                request.bioEn(),
                request.status() == Available.AVAILABLE
                        ? request.status()
                        : Available.UNAVAILABLE,
                request.salutationFr(),
                request.salutationEn(),
                request.avatar(),
                true
        );

        Me savedBio =  meRepository.save(bio);

        return toResponse(savedBio, language);
    }

    public MeResponse getMe(Language language) {

        Me me = meRepository.findByFeature(true)
                .orElseThrow(() -> new ResourceNotFoundException("Informations on feature not found"));

        return toResponse(me, language);
    }



    public MeResponse toResponse(Me bio, Language lang){
        return new MeResponse(
                bio.getName(),
                bio.getLastName(),
                bio.getFullName(),
                bio.getPseudo(),

                lang == Language.FR
                        ? bio.getBioFr()
                        : bio.getBioEn(),

                bio.getStatus(),

                lang == Language.FR
                        ? bio.getSalutationFr()
                        : bio.getSalutationEn(),

                bio.getAvatar()

        );
    }



    @Transactional
    public void removeFeature() {

        Optional<Me> currentMeFeature = meRepository.findByFeature(true);

        if (currentMeFeature.isPresent()) {
            currentMeFeature.ifPresent(me -> {me.setFeature(false);});
            meRepository.save(currentMeFeature.get());
        };
    }

    public void canCreateMe() {

        List<Me> meList = meRepository.findAll();

        if (meList.size() >= 5) {
            throw new RequestNotValidException("Vous avez atteint le nombre maximum de bio.");
        }
    }

}

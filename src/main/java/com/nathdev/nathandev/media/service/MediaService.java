package com.nathdev.nathandev.media.service;

import com.nathdev.nathandev.common.exceptions.classes.ResourceNotFoundException;
import com.nathdev.nathandev.media.dto.MediaRequest;
import com.nathdev.nathandev.media.dto.MediaResponse;
import com.nathdev.nathandev.media.entity.Media;
import com.nathdev.nathandev.media.repository.MediaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MediaService {

    private final MediaRepository mediaRepository;

    public MediaResponse addMedia(
            MediaRequest request
    ) {

        validateMedia(request);

        Media media = new Media(
                request.name(),
                request.userName(),
                request.icon(),
                request.link()
        );

        Media mediaSaved = mediaRepository.save(media);

        return toMediaResponse(mediaSaved);
    }

    public List<MediaResponse> getMedia(){
        return mediaRepository.findAll()
                .stream()
                .map(this::toMediaResponse)
                .toList();
    }


    private MediaResponse toMediaResponse(Media media) {
        return new MediaResponse(
                media.getName(),
                media.getUserName(),
                media.getIcon(),
                media.getLink()
        );
    }


    public void validateMedia(MediaRequest request) {

        if (mediaRepository.existsByNameIgnoreCase(request.name())){
            throw new ResourceNotFoundException("Media name already exists");
        }

        if (mediaRepository.existsByLinkIgnoreCase(request.link())){
            throw new ResourceNotFoundException("Media link already exists");
        }
    }
}

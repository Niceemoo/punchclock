package ch.zli.m223.service;

import ch.zli.m223.model.Tag;
import ch.zli.m223.repository.TagRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class TagService {

    @Inject
    TagRepository tagRepository;

    /**
     * Alle Tags abfragen.
     */
    public List<Tag> findAll() {
        return tagRepository.listAll();
    }

    /**
     * Einen Tag nach ID abfragen.
     */
    public Tag findById(Long id) {
        return tagRepository.findById(id);
    }

    /**
     * Neuen Tag erstellen.
     */
    @Transactional
    public Tag createTag(Tag tag) {
        tagRepository.persist(tag);
        return tag;
    }

    /**
     * Tag bearbeiten.
     */
    @Transactional
    public Tag updateTag(Long id, Tag tag) {
        Tag existingTag = tagRepository.findById(id);
        if (existingTag == null) {
            return null;
        }
        existingTag.setTitle(tag.getTitle());
        return existingTag;
    }

    /**
     * Tag löschen.
     */
    @Transactional
    public boolean deleteTag(Long id) {
        return tagRepository.deleteById(id);
    }
}

